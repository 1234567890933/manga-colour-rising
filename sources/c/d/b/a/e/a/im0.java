package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class im0 implements q92<hm0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<yn2> f5225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Map<vj1, gm0>> f5226b;

    public im0(w92<yn2> w92Var, w92<Map<vj1, gm0>> w92Var2) {
        this.f5225a = w92Var;
        this.f5226b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hm0 a() {
        return new hm0(this.f5225a.a(), ((t92) this.f5226b).a());
    }
}
