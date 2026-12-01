package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kd0 implements q92<jd0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f5601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ue0> f5602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<JSONObject> f5603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<ej0> f5604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<ke0> f5605e;
    public final w92<ga2> f;
    public final w92<i50> g;
    public final w92<p40> h;
    public final w92<wf1> i;
    public final w92<tm> j;
    public final w92<mg1> k;
    public final w92<kx> l;
    public final w92<mf0> m;
    public final w92<c.d.b.a.b.k.b> n;
    public final w92<na0> o;
    public final w92<el1> p;

    public kd0(w92<Context> w92Var, w92<ue0> w92Var2, w92<JSONObject> w92Var3, w92<ej0> w92Var4, w92<ke0> w92Var5, w92<ga2> w92Var6, w92<i50> w92Var7, w92<p40> w92Var8, w92<wf1> w92Var9, w92<tm> w92Var10, w92<mg1> w92Var11, w92<kx> w92Var12, w92<mf0> w92Var13, w92<c.d.b.a.b.k.b> w92Var14, w92<na0> w92Var15, w92<el1> w92Var16) {
        this.f5601a = w92Var;
        this.f5602b = w92Var2;
        this.f5603c = w92Var3;
        this.f5604d = w92Var4;
        this.f5605e = w92Var5;
        this.f = w92Var6;
        this.g = w92Var7;
        this.h = w92Var8;
        this.i = w92Var9;
        this.j = w92Var10;
        this.k = w92Var11;
        this.l = w92Var12;
        this.m = w92Var13;
        this.n = w92Var14;
        this.o = w92Var15;
        this.p = w92Var16;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextA = this.f5601a.a();
        ue0 ue0VarB = ((yc0) this.f5602b).b();
        JSONObject jSONObject = ((nd0) this.f5603c).f6246a.f5819a;
        Objects.requireNonNull(jSONObject, "Cannot return null from a non-@Nullable @Provides method");
        return new jd0(contextA, ue0VarB, jSONObject, ((qd0) this.f5604d).b(), ((cf0) this.f5605e).b(), this.f.a(), this.g.a(), this.h.a(), ((n10) this.i).b(), ((pt) this.j).b(), ((i40) this.k).b(), this.l.a(), this.m.a(), this.n.a(), this.o.a(), this.p.a());
    }
}
