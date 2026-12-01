package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class dk1 implements q92<bk1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f4126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ak1> f4127b;

    public dk1(w92<dt1> w92Var, w92<ScheduledExecutorService> w92Var2, w92<ak1> w92Var3) {
        this.f4126a = w92Var2;
        this.f4127b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new bk1(dt1Var, this.f4126a.a(), new ak1(((u92) ((ek1) this.f4127b).f4349a).a()));
    }
}
