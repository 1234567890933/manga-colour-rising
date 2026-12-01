package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class oa1 implements q92<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final na1 f6439a;

    public oa1(na1 na1Var) {
        this.f6439a = na1Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        String str = this.f6439a.f6219a.f8374e;
        Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
        return str;
    }
}
