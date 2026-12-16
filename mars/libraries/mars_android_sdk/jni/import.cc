/**
 * created on : 2012-07-19
 * author : yanguoyue
 */

void ImportLibs() {
    extern void ExportSTN();
    ExportSTN();

    extern void ExportBaseEvent();
    ExportBaseEvent();

    extern void ExportJniContext();
    ExportJniContext();

    extern void ExportAppManager();
    ExportAppManager();

    extern void ExportStnManager();
    ExportStnManager();

    extern void ExportSdtManager();
    ExportSdtManager();

    extern void ExportSDT();
    ExportSDT();
}
