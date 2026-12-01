package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ot1 extends bt1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Callable f6546e;
    public final /* synthetic */ pt1 f;

    public ot1(pt1 pt1Var, Callable callable) {
        this.f = pt1Var;
        Objects.requireNonNull(callable);
        this.f6546e = callable;
    }

    @Override // c.d.b.a.e.a.bt1
    public final Object a() {
        return this.f6546e.call();
    }

    @Override // c.d.b.a.e.a.bt1
    public final String b() {
        return this.f6546e.toString();
    }

    @Override // c.d.b.a.e.a.bt1
    public final boolean c() {
        return this.f.isDone();
    }

    @Override // c.d.b.a.e.a.bt1
    public final void d(Object obj, Throwable th) {
        if (th == null) {
            this.f.k(obj);
        } else {
            this.f.l(th);
        }
    }
}
