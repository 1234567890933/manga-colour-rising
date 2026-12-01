package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g40 implements q92<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<i20> f4697a;

    public g40(d40 d40Var, w92<i20> w92Var) {
        this.f4697a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String a() {
        String str = this.f4697a.a().f5112c.f7964e;
        Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
        return str;
    }
}
