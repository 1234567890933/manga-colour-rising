package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum u82 implements z42 {
    UNKNOWN(0),
    URL_PHISHING(1),
    URL_MALWARE(2),
    URL_UNWANTED(3),
    CLIENT_SIDE_PHISHING_URL(4),
    CLIENT_SIDE_MALWARE_URL(5),
    DANGEROUS_DOWNLOAD_RECOVERY(6),
    DANGEROUS_DOWNLOAD_WARNING(7),
    OCTAGON_AD(8),
    OCTAGON_AD_SB_MATCH(9);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7644b;

    u82(int i) {
        this.f7644b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + u82.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f7644b + " name=" + name() + '>';
    }
}
