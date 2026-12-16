package com.tencent.mars;

import android.content.Context;

import com.tencent.mars.app.AppLogic;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.sdt.SdtManager;
import com.tencent.mars.stn.Mars2StnManagerCallBack;
import com.tencent.mars.stn.StnManager;

public final class Mars2ManagerBootstrap {
    private static boolean initialized;
    private static com.tencent.mars.app.Context marsContext;
    private static AppManager appManager;
    private static StnManager stnManager;
    private static SdtManager sdtManager;

    private Mars2ManagerBootstrap() {
    }

    public static synchronized void initialize(Context androidContext) {
        if (initialized) {
            return;
        }

        marsContext = new com.tencent.mars.app.Context("default");
        appManager = new AppManager(marsContext);
        appManager.setCallback(new AppManager.CallBack() {
            @Override
            public String getAppFilePath() {
                return AppLogic.getAppFilePath();
            }

            @Override
            public AppLogic.AccountInfo getAccountInfo() {
                return AppLogic.getAccountInfo();
            }

            @Override
            public int getClientVersion() {
                return AppLogic.getClientVersion();
            }

            @Override
            public AppLogic.DeviceInfo getDeviceType() {
                return AppLogic.getDeviceType();
            }
        });
        stnManager = new StnManager(marsContext);
        stnManager.setCallback(new Mars2StnManagerCallBack());
        sdtManager = new SdtManager(marsContext);
        sdtManager.setCallback(new SdtManager.CallBack() {
            @Override
            public void reportSignalDetectResults(String result) {
            }
        });

        marsContext.addManager("AppManager", appManager);
        marsContext.addManager("StnManager", stnManager);
        marsContext.addManager("SdtManager", sdtManager);
        initialized = true;
    }
}
