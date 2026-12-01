package c.d.b.a.e.a;

import java.io.PrintWriter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b32 extends y22 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a32 f3626a = new a32();

    @Override // c.d.b.a.e.a.y22
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f3626a.a(th, true).add(th2);
    }

    @Override // c.d.b.a.e.a.y22
    public final void b(Throwable th) {
        th.printStackTrace();
        List<Throwable> listA = this.f3626a.a(th, false);
        if (listA == null) {
            return;
        }
        synchronized (listA) {
            for (Throwable th2 : listA) {
                System.err.print("Suppressed: ");
                th2.printStackTrace();
            }
        }
    }

    @Override // c.d.b.a.e.a.y22
    public final void c(Throwable th, PrintWriter printWriter) {
        th.printStackTrace(printWriter);
        List<Throwable> listA = this.f3626a.a(th, false);
        if (listA == null) {
            return;
        }
        synchronized (listA) {
            for (Throwable th2 : listA) {
                printWriter.print("Suppressed: ");
                th2.printStackTrace(printWriter);
            }
        }
    }
}
