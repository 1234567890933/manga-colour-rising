package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class t2 implements t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f7404a;

    public t2(u2 u2Var) {
        this.f7404a = u2Var;
    }

    @Override // c.d.b.a.e.a.t4
    public final Long a(String str, long j) {
        try {
            return Long.valueOf(this.f7404a.f7609e.getLong(str, j));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.f7404a.f7609e.getInt(str, (int) j));
        }
    }

    @Override // c.d.b.a.e.a.t4
    public final String b(String str, String str2) {
        return this.f7404a.f7609e.getString(str, str2);
    }

    @Override // c.d.b.a.e.a.t4
    public final Double c(String str, double d2) {
        return Double.valueOf(this.f7404a.f7609e.getFloat(str, (float) d2));
    }

    @Override // c.d.b.a.e.a.t4
    public final Boolean d(String str, boolean z) {
        return Boolean.valueOf(this.f7404a.f7609e.getBoolean(str, z));
    }
}
