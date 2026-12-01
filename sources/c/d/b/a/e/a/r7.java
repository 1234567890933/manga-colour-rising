package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r7 implements f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8 f7021a = new r7();

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        ks ksVar = (ks) obj;
        f8<ir> f8Var = e8.f4270a;
        String str = (String) map.get("u");
        if (str == null) {
            b.v.c.t1("URL missing from httpTrack GMSG.");
        } else {
            new c.d.b.a.a.v.b.k0(ksVar.getContext(), ((qs) ksVar).o().f7519b, str).b();
        }
    }
}
