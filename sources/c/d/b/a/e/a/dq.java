package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class dq extends av {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final dq f4161c = new dq();

    @Override // c.d.b.a.e.a.av
    public final ty a(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new t00();
        }
        return "mvhd".equals(str) ? new u10() : new u20(str);
    }
}
