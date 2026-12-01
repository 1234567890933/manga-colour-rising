package c.d.b.a.e.a;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public final class d32 extends y22 {
    @Override // c.d.b.a.e.a.y22
    public final void a(Throwable th, Throwable th2) {
        th.addSuppressed(th2);
    }

    @Override // c.d.b.a.e.a.y22
    public final void b(Throwable th) {
        th.printStackTrace();
    }

    @Override // c.d.b.a.e.a.y22
    public final void c(Throwable th, PrintWriter printWriter) {
        th.printStackTrace(printWriter);
    }
}
