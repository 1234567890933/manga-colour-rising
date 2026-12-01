package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class yg0 implements q92<xg0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<dt1> f8555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<hh0> f8556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<mh0> f8557c;

    public yg0(w92<dt1> w92Var, w92<hh0> w92Var2, w92<mh0> w92Var3) {
        this.f8555a = w92Var;
        this.f8556b = w92Var2;
        this.f8557c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final xg0 a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        hh0 hh0VarA = ((ih0) this.f8556b).a();
        nh0 nh0Var = (nh0) this.f8557c;
        Objects.requireNonNull(nh0Var);
        return new xg0(dt1Var, hh0VarA, new mh0(dt1Var, ((ih0) nh0Var.f6264b).a()));
    }
}
