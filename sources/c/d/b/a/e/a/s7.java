package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s7 implements f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8 f7222a = new s7();

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        ps psVar = (ps) obj;
        f8<ir> f8Var = e8.f4270a;
        String str = (String) map.get("tx");
        String str2 = (String) map.get("ty");
        String str3 = (String) map.get("td");
        try {
            int i = Integer.parseInt(str);
            int i2 = Integer.parseInt(str2);
            int i3 = Integer.parseInt(str3);
            ga2 ga2VarD = psVar.D();
            if (ga2VarD != null) {
                ga2VarD.f4733b.d(i, i2, i3);
            }
        } catch (NumberFormatException unused) {
            b.v.c.t1("Could not parse touch parameters from gmsg.");
        }
    }
}
