package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class iz implements q92<xf1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fz f5285a;

    public iz(fz fzVar) {
        this.f5285a = fzVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        xf1 xf1Var = this.f5285a.f4668c;
        Objects.requireNonNull(xf1Var, "Cannot return null from a non-@Nullable @Provides method");
        return xf1Var;
    }
}
