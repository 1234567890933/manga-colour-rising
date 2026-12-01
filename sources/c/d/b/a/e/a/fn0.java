package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class fn0 implements q92<cn0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<sm> f4597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<uk1> f4598b;

    public fn0(w92<Executor> w92Var, w92<sm> w92Var2, w92<uk1> w92Var3, w92<wk1> w92Var4) {
        this.f4597a = w92Var2;
        this.f4598b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new cn0(dt1Var, this.f4597a.a(), ((vk1) this.f4598b).a(), new wk1());
    }
}
