package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum fo2 implements z42 {
    AD_INITIATER_UNSPECIFIED(0),
    BANNER(1),
    DFP_BANNER(2),
    INTERSTITIAL(3),
    DFP_INTERSTITIAL(4),
    NATIVE_EXPRESS(5),
    AD_LOADER(6),
    REWARD_BASED_VIDEO_AD(7),
    BANNER_SEARCH_ADS(8),
    GOOGLE_MOBILE_ADS_SDK_ADAPTER(9),
    APP_OPEN(10),
    REWARDED_INTERSTITIAL(11);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4614b;

    fo2(int i) {
        this.f4614b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + fo2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f4614b + " name=" + name() + '>';
    }
}
