package c.d.b.a.e.a;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class vs1<V> implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Future<V> f8018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final us1<? super V> f8019c;

    public vs1(Future<V> future, us1<? super V> us1Var) {
        this.f8018b = future;
        this.f8019c = us1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thA;
        Future<V> future = this.f8018b;
        if ((future instanceof rt1) && (thA = ((rt1) future).a()) != null) {
            this.f8019c.a(thA);
            return;
        }
        try {
            this.f8019c.b(hu0.x(this.f8018b));
        } catch (Error e2) {
            e = e2;
            this.f8019c.a(e);
        } catch (RuntimeException e3) {
            e = e3;
            this.f8019c.a(e);
        } catch (ExecutionException e4) {
            this.f8019c.a(e4.getCause());
        }
    }

    public final String toString() {
        vp1 vp1Var = new vp1(vs1.class.getSimpleName());
        us1<? super V> us1Var = this.f8019c;
        up1 up1Var = new up1();
        vp1Var.f7999c.f7769b = up1Var;
        vp1Var.f7999c = up1Var;
        up1Var.f7768a = us1Var;
        return vp1Var.toString();
    }
}
