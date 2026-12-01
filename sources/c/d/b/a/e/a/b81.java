package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b81 implements q92<y71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<yk> f3655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f3656b;

    public b81(w92<yk> w92Var, w92<dt1> w92Var2, w92<Context> w92Var3) {
        this.f3655a = w92Var;
        this.f3656b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        yk ykVarA = this.f3655a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new y71(ykVarA, dt1Var, ((kh1) this.f3656b).b());
    }
}
