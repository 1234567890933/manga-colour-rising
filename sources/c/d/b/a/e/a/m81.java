package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m81 implements q92<l81> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6002a;

    public m81(w92<dt1> w92Var, w92<Context> w92Var2) {
        this.f6002a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new l81(dt1Var, ((kh1) this.f6002a).b());
    }
}
