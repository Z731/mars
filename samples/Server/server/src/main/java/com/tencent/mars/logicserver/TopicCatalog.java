package com.tencent.mars.logicserver;

import com.tencent.mars.sample.proto.Main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The single list of topics the server knows about. Both the conversation list interface and the
 * push subscriptions are driven by it, so every listed topic can also receive pushes.
 */
public class TopicCatalog {

    public static class Topic {
        public final String id;
        public final String name;
        public final String notice;

        private final boolean inDefault;
        private final boolean hot;
        private final boolean nearBy;
        private final boolean friends;

        private Topic(String id, String name, String notice,
                      boolean inDefault, boolean hot, boolean nearBy, boolean friends) {
            this.id = id;
            this.name = name;
            this.notice = notice;
            this.inDefault = inDefault;
            this.hot = hot;
            this.nearBy = nearBy;
            this.friends = friends;
        }

        boolean matches(int filterType) {
            switch (filterType) {
                case Main.ConversationListRequest.FilterType.DEFAULT_VALUE:
                    return inDefault;
                case Main.ConversationListRequest.FilterType.ALL_VALUE:
                    return true;
                case Main.ConversationListRequest.FilterType.NEAR_BY_VALUE:
                    return nearBy;
                case Main.ConversationListRequest.FilterType.FRIENDS_VALUE:
                    return friends;
                case Main.ConversationListRequest.FilterType.HOT_VALUE:
                    return hot;
                default:
                    return false;
            }
        }
    }

    // Topic ids "0", "1" and "2" and the DEFAULT list stay as they always were.
    private static final List<Topic> TOPICS = Collections.unmodifiableList(java.util.Arrays.asList(
            new Topic("0", "Mars", "STN Discuss", true, true, true, false),
            new Topic("1", "Mars", "Xlog Discuss", true, false, false, true),
            new Topic("2", "Mars", "SDT Discuss", true, true, false, true),
            new Topic("3", "Mars", "Android Discuss", false, false, true, false),
            new Topic("4", "Mars", "iOS Discuss", false, true, false, true)
    ));

    private TopicCatalog() {
    }

    public static List<Topic> all() {
        return TOPICS;
    }

    /**
     * @param filterType a {@link Main.ConversationListRequest.FilterType} value; unknown values match nothing
     */
    public static List<Topic> forFilter(int filterType) {
        List<Topic> result = new ArrayList<Topic>();
        for (Topic topic : TOPICS) {
            if (topic.matches(filterType)) {
                result.add(topic);
            }
        }
        return result;
    }
}
