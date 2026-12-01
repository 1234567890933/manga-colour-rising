package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class fl1 implements q92<el1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<sm> f4585a;

    public fl1(w92<Executor> w92Var, w92<sm> w92Var2) {
        this.f4585a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new el1(dt1Var, this.f4585a.a());
    }
}
