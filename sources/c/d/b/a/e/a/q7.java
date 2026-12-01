package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q7 implements f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8 f6823a = new q7();

    /* JADX WARN: Type inference failed for: r3v1, types: [c.d.b.a.e.a.ks, c.d.b.a.e.a.zq] */
    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        ?? r3 = (zq) obj;
        f8<ir> f8Var = e8.f4270a;
        String str = (String) map.get("u");
        if (str == null) {
            b.v.c.t1("URL missing from click GMSG.");
        } else {
            new c.d.b.a.a.v.b.k0(((ks) r3).getContext(), ((qs) r3).o().f7519b, e8.a(r3, str)).b();
        }
    }
}
