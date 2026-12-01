package c.d.b.a.e.a;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class uj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f7714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public sj2<? extends vh2> f7715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f7716c;

    public uj2() {
        int i = hk2.f5025a;
        this.f7714a = Executors.newSingleThreadExecutor(new gk2());
    }

    public final boolean a() {
        return this.f7715b != null;
    }

    public final void b(int i) {
        IOException iOException = this.f7716c;
        if (iOException != null) {
            throw iOException;
        }
        sj2<? extends vh2> sj2Var = this.f7715b;
        if (sj2Var != null) {
            int i2 = sj2Var.f7305d;
            IOException iOException2 = sj2Var.f;
            if (iOException2 != null && sj2Var.g > i2) {
                throw iOException2;
            }
        }
    }
}
