package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p81 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o81 f6630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6631c;

    public p81(o81 o81Var, long j) {
        this.f6630b = o81Var;
        this.f6631c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o81 o81Var = this.f6630b;
        long j = this.f6631c;
        String canonicalName = o81Var.getClass().getCanonicalName();
        long jC = c.d.b.a.a.v.u.B.j.c();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 40);
        sb.append("Signal runtime : ");
        sb.append(canonicalName);
        sb.append(" = ");
        sb.append(jC - j);
        b.v.c.w0(sb.toString());
    }
}
