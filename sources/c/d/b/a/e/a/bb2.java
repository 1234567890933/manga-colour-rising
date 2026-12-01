package c.d.b.a.e.a;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class bb2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eb2 f3673b;

    public bb2(eb2 eb2Var) {
        this.f3673b = eb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eb2 eb2Var = this.f3673b;
        Objects.requireNonNull(eb2Var);
        try {
            if (eb2Var.f == null && eb2Var.i) {
                c.d.b.a.a.u.a aVar = new c.d.b.a.a.u.a(eb2Var.f4295a, 30000L, false, false);
                aVar.h(true);
                eb2Var.f = aVar;
            }
        } catch (c.d.b.a.b.e | IOException unused) {
            eb2Var.f = null;
        }
    }
}
