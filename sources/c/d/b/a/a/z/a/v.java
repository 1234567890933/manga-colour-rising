package c.d.b.a.a.z.a;

import c.d.b.a.e.a.fo2;
import c.d.b.a.e.a.q92;

/* JADX INFO: loaded from: classes.dex */
public final class v implements q92<fo2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3243a;

    public v(u uVar) {
        this.f3243a = uVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        byte b2;
        switch (this.f3243a.f3242a) {
            case "NATIVE":
                b2 = 2;
                break;
            case "INTERSTITIAL":
                b2 = 1;
                break;
            case "REWARDED":
                b2 = 3;
                break;
            case "BANNER":
                b2 = 0;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return fo2.BANNER;
        }
        if (b2 == 1) {
            return fo2.INTERSTITIAL;
        }
        if (b2 != 2) {
            return b2 != 3 ? fo2.AD_INITIATER_UNSPECIFIED : fo2.REWARD_BASED_VIDEO_AD;
        }
        return fo2.AD_LOADER;
    }
}
