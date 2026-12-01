package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class eo2 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f4385a = new eo2();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        fo2 fo2Var;
        switch (i) {
            case 0:
                fo2Var = fo2.AD_INITIATER_UNSPECIFIED;
                break;
            case 1:
                fo2Var = fo2.BANNER;
                break;
            case 2:
                fo2Var = fo2.DFP_BANNER;
                break;
            case 3:
                fo2Var = fo2.INTERSTITIAL;
                break;
            case 4:
                fo2Var = fo2.DFP_INTERSTITIAL;
                break;
            case 5:
                fo2Var = fo2.NATIVE_EXPRESS;
                break;
            case 6:
                fo2Var = fo2.AD_LOADER;
                break;
            case 7:
                fo2Var = fo2.REWARD_BASED_VIDEO_AD;
                break;
            case 8:
                fo2Var = fo2.BANNER_SEARCH_ADS;
                break;
            case 9:
                fo2Var = fo2.GOOGLE_MOBILE_ADS_SDK_ADAPTER;
                break;
            case 10:
                fo2Var = fo2.APP_OPEN;
                break;
            case 11:
                fo2Var = fo2.REWARDED_INTERSTITIAL;
                break;
            default:
                fo2Var = null;
                break;
        }
        return fo2Var != null;
    }
}
