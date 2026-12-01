package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rp1 extends qp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f7150a;

    public rp1(char c2) {
        this.f7150a = c2;
    }

    @Override // c.d.b.a.e.a.qp1
    public final boolean a(char c2) {
        return c2 == this.f7150a;
    }

    public final String toString() {
        int i = this.f7150a;
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        String strCopyValueOf = String.copyValueOf(cArr);
        return c.a.a.a.a.g(new StringBuilder(String.valueOf(strCopyValueOf).length() + 18), "CharMatcher.is('", strCopyValueOf, "')");
    }
}
