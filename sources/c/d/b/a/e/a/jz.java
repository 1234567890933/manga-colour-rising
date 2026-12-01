package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class jz implements q92<v00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fz f5506a;

    public jz(fz fzVar) {
        this.f5506a = fzVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        v00 v00Var = this.f5506a.f4666a;
        Objects.requireNonNull(v00Var, "Cannot return null from a non-@Nullable @Provides method");
        return v00Var;
    }
}
