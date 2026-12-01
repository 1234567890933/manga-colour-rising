package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class w81 implements q92<v81> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<dt1> f8108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f8109b;

    public w81(w92<dt1> w92Var, w92<Context> w92Var2) {
        this.f8108a = w92Var;
        this.f8109b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new v81(dt1Var, ((gt) this.f8109b).b());
    }
}
