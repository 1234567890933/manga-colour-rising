package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class t82 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f7430a = new t82();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        u82 u82Var;
        switch (i) {
            case 0:
                u82Var = u82.UNKNOWN;
                break;
            case 1:
                u82Var = u82.URL_PHISHING;
                break;
            case 2:
                u82Var = u82.URL_MALWARE;
                break;
            case 3:
                u82Var = u82.URL_UNWANTED;
                break;
            case 4:
                u82Var = u82.CLIENT_SIDE_PHISHING_URL;
                break;
            case 5:
                u82Var = u82.CLIENT_SIDE_MALWARE_URL;
                break;
            case 6:
                u82Var = u82.DANGEROUS_DOWNLOAD_RECOVERY;
                break;
            case 7:
                u82Var = u82.DANGEROUS_DOWNLOAD_WARNING;
                break;
            case 8:
                u82Var = u82.OCTAGON_AD;
                break;
            case 9:
                u82Var = u82.OCTAGON_AD_SB_MATCH;
                break;
            default:
                u82Var = null;
                break;
        }
        return u82Var != null;
    }
}
