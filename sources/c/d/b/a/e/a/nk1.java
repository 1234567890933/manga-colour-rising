package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class nk1 implements q92<mk1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<sk1> f6293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<zk1> f6294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f6295c;

    public nk1(w92<sk1> w92Var, w92<zk1> w92Var2, w92<ScheduledExecutorService> w92Var3) {
        this.f6293a = w92Var;
        this.f6294b = w92Var2;
        this.f6295c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        m92 m92VarC = p92.c(this.f6293a);
        m92 m92VarC2 = p92.c(this.f6294b);
        Object pk1Var = ((Boolean) ct2.j.f.a(w2.a5)).booleanValue() ? new pk1((mk1) m92VarC.a(), this.f6295c.a()) : (mk1) m92VarC2.a();
        Objects.requireNonNull(pk1Var, "Cannot return null from a non-@Nullable @Provides method");
        return pk1Var;
    }
}
