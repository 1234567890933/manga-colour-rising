package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fa1 implements q92<da1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<String> f4512a;

    public fa1(w92<rl> w92Var, w92<dt1> w92Var2, w92<String> w92Var3) {
        this.f4512a = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        rl rlVar = new rl();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        String str = ((oa1) this.f4512a).f6439a.f6219a.f8374e;
        Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
        return new da1(rlVar, dt1Var, str);
    }
}
