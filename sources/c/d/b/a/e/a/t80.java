package c.d.b.a.e.a;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class t80 implements q92<t40> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s80 f7423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Set<la0<u40>>> f7424b;

    public t80(s80 s80Var, w92<Set<la0<u40>>> w92Var) {
        this.f7423a = s80Var;
        this.f7424b = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        s80 s80Var = this.f7423a;
        Set setA = ((u92) this.f7424b).a();
        if (s80Var.o == null) {
            s80Var.o = new t40(setA);
        }
        t40 t40Var = s80Var.o;
        Objects.requireNonNull(t40Var, "Cannot return null from a non-@Nullable @Provides method");
        return t40Var;
    }
}
