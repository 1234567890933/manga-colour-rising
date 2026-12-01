package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e40 implements q92<Context> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d40 f4248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f4249b;

    public e40(d40 d40Var, w92<Context> w92Var) {
        this.f4248a = d40Var;
        this.f4249b = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        d40 d40Var = this.f4248a;
        ((kh1) this.f4249b).b();
        Context context = d40Var.f4030a;
        Objects.requireNonNull(context, "Cannot return null from a non-@Nullable @Provides method");
        return context;
    }
}
