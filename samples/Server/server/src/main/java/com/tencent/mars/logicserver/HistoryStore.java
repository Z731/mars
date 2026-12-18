package com.tencent.mars.logicserver;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/**
 * Chat messages stored on the server so a user can get them back after reinstalling the app.
 * Every accepted message gets a growing id; clients pull "everything after id N".
 * Messages are appended to {@code history.log} (tab separated, text in Base64) in the data directory,
 * which defaults to {@code ~/.mars-sample} and can be changed with -Dmars.data.dir.
 */
public class HistoryStore {

    public static class Entry {
        public final long id;
        public final String topic;
        public final String from;
        public final String text;
        public final long time;

        Entry(long id, String topic, String from, String text, long time) {
            this.id = id;
            this.topic = topic;
            this.from = from;
            this.text = text;
            this.time = time;
        }
    }

    public static class Page {
        public final List<Entry> entries;
        public final boolean hasMore;

        Page(List<Entry> entries, boolean hasMore) {
            this.entries = entries;
            this.hasMore = hasMore;
        }
    }

    public static final int MAX_PAGE = 200;

    private static final Logger LOGGER = Logger.getLogger(HistoryStore.class.getName());
    private static final HistoryStore INSTANCE = new HistoryStore(
            new File(System.getProperty("mars.data.dir", System.getProperty("user.home") + "/.mars-sample")));

    public static HistoryStore getInstance() {
        return INSTANCE;
    }

    private final List<Entry> entries = new ArrayList<Entry>();
    private final File file;
    private Writer writer;
    private long lastId = 0;

    public HistoryStore(File dataDir) {
        file = new File(dataDir, "history.log");
        load();
    }

    private void load() {
        if (!file.exists()) {
            return;
        }
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] f = line.split("\t", -1);
                if (f.length != 5) {
                    continue;
                }
                long id = Long.parseLong(f[0]);
                entries.add(new Entry(id, f[1], f[2], new String(Base64.decodeBase64(f[3]), "UTF-8"), Long.parseLong(f[4])));
                lastId = Math.max(lastId, id);
            }
        } catch (Exception e) {
            LOGGER.warn("cannot fully read " + file + ": " + e);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    /** Stores a message and returns it with its new id and time. */
    public synchronized Entry append(String topic, String from, String text) {
        Entry entry = new Entry(++lastId, topic, from, text, System.currentTimeMillis());
        entries.add(entry);
        try {
            if (writer == null) {
                File dir = file.getParentFile();
                if (!dir.isDirectory() && !dir.mkdirs()) {
                    throw new IOException("cannot create " + dir);
                }
                writer = new OutputStreamWriter(new FileOutputStream(file, true), "UTF-8");
            }
            // Topic and sender never contain tabs or line breaks after this cleanup, the text is Base64.
            writer.write(entry.id + "\t" + clean(topic) + "\t" + clean(from) + "\t"
                    + new String(Base64.encodeBase64(text.getBytes("UTF-8")), "US-ASCII") + "\t" + entry.time + "\n");
            writer.flush();
        } catch (IOException e) {
            LOGGER.warn("cannot persist message " + entry.id + ": " + e);
        }
        return entry;
    }

    /** Entries with id greater than afterId, oldest first; an empty topic matches every topic. */
    public synchronized Page query(String topic, long afterId, int limit) {
        int max = Math.max(1, Math.min(limit, MAX_PAGE));
        List<Entry> result = new ArrayList<Entry>();
        boolean hasMore = false;
        for (Entry e : entries) {
            if (e.id <= afterId || (!topic.isEmpty() && !e.topic.equals(topic))) {
                continue;
            }
            if (result.size() == max) {
                hasMore = true;
                break;
            }
            result.add(e);
        }
        return new Page(result, hasMore);
    }

    private static String clean(String s) {
        return s.replaceAll("[\\t\\r\\n]", " ");
    }
}
