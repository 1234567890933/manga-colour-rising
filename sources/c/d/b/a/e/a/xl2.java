package c.d.b.a.e.a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class xl2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yl2 f8393b;

    public xl2(yl2 yl2Var) {
        this.f8393b = yl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8393b.f8580d) {
            try {
                yl2 yl2Var = this.f8393b;
                if (yl2Var.f8581e && yl2Var.f) {
                    yl2Var.f8581e = false;
                    b.v.c.h1("App went background");
                    Iterator<am2> it = this.f8393b.g.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().a(false);
                        } catch (Exception e2) {
                            b.v.c.p1("", e2);
                        }
                    }
                } else {
                    b.v.c.h1("App is still foreground");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
