package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qa1 implements q92<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final na1 f6838a;

    public qa1(na1 na1Var) {
        this.f6838a = na1Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        String str = this.f6838a.f6219a.i;
        Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
        return str;
    }
}
