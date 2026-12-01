package c.d.b.a.e.a;

import c.d.b.a.e.a.a60;

/* JADX INFO: loaded from: classes.dex */
public final class j01<AdT, AdapterT, ListenerT extends a60> implements q92<i01<AdT, AdapterT, ListenerT>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<bk1> f5292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<dt1> f5293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<jv0<AdapterT, ListenerT>> f5294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<pv0<AdT, AdapterT, ListenerT>> f5295d;

    public j01(w92<bk1> w92Var, w92<dt1> w92Var2, w92<jv0<AdapterT, ListenerT>> w92Var3, w92<pv0<AdT, AdapterT, ListenerT>> w92Var4) {
        this.f5292a = w92Var;
        this.f5293b = w92Var2;
        this.f5294c = w92Var3;
        this.f5295d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i01<AdT, AdapterT, ListenerT> a() {
        return new i01<>(this.f5292a.a(), this.f5293b.a(), this.f5294c.a(), this.f5295d.a());
    }
}
