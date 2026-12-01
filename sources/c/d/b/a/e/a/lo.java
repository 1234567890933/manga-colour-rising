package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class lo implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zn f5897b;

    public lo(zn znVar) {
        this.f5897b = znVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io ioVar = (io) this.f5897b;
        if (ioVar.h) {
            if (ioVar.q.getParent() != null) {
                ioVar.f5236c.removeView(ioVar.q);
            }
        }
        if (ioVar.p == null) {
            return;
        }
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        long jC = uVar.j.c();
        if (ioVar.g.getBitmap(ioVar.p) != null) {
            ioVar.r = true;
        }
        long jC2 = uVar.j.c() - jC;
        if (b.v.c.a1()) {
            StringBuilder sb = new StringBuilder(46);
            sb.append("Spinner frame grab took ");
            sb.append(jC2);
            sb.append("ms");
            b.v.c.w0(sb.toString());
        }
        if (jC2 > ioVar.f) {
            b.v.c.t1("Spinner frame grab crossed jank threshold! Suspending spinner.");
            ioVar.k = false;
            ioVar.p = null;
            j3 j3Var = ioVar.f5237d;
            if (j3Var != null) {
                j3Var.c("spinner_jank", Long.toString(jC2));
            }
        }
    }
}
