package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class mt implements q92<hw> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ct> f6140a;

    public mt(et etVar, w92<ct> w92Var) {
        this.f6140a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ct ctVarA = this.f6140a.a();
        Objects.requireNonNull(ctVarA, "Cannot return null from a non-@Nullable @Provides method");
        return ctVarA;
    }
}
