package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class rz implements q92<la0<gl2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<s00> f7177a;

    public rz(fz fzVar, w92<s00> w92Var, w92<Executor> w92Var2) {
        this.f7177a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        s00 s00VarA = this.f7177a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(s00VarA, dt1Var);
    }
}
