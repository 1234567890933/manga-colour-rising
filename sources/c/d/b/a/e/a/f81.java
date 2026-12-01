package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f81 implements q92<d81> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f4500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f4501b;

    public f81(w92<dt1> w92Var, w92<Context> w92Var2, w92<tm> w92Var3) {
        this.f4500a = w92Var2;
        this.f4501b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new d81(dt1Var, ((kh1) this.f4500a).b(), ((pt) this.f4501b).b());
    }
}
