package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8<ir> f4270a = n7.f6206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f8<ir> f4271b = o7.f6420a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f8<ir> f4272c = p7.f6617a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f8<ir> f4273d = q7.f6823a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f8<ir> f4274e = new v7();
    public static final f8<ir> f = new w7();
    public static final f8<ir> g = r7.f7021a;
    public static final f8<Object> h = new x7();
    public static final f8<ir> i = new y7();
    public static final f8<ir> j = s7.f7222a;
    public static final f8<ir> k = new z7();
    public static final f8<ir> l = new a8();
    public static final f8<so> m = new eq();
    public static final f8<so> n = new fq();
    public static final f8<ir> o = new m7();
    public static final s8 p = new s8();
    public static final f8<ir> q = new b8();
    public static final f8<ir> r = new c8();
    public static final f8<ir> s = new d8();
    public static final f8<ir> t = new t7();

    public static <T extends ks & ps & rs> String a(T t2, String str) {
        String strI;
        Uri uriB = Uri.parse(str);
        try {
            ga2 ga2VarD = t2.D();
            if (ga2VarD != null && ga2VarD.a(uriB)) {
                uriB = ga2VarD.b(uriB, t2.getContext(), t2.J(), t2.h());
            }
        } catch (ha2 unused) {
            b.v.c.t1(str.length() != 0 ? "Unable to append parameter to URL: ".concat(str) : new String("Unable to append parameter to URL: "));
        }
        Context context = t2.getContext();
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        if (uVar.x.f(context) && (strI = uVar.x.i(context)) != null) {
            o2<Boolean> o2Var = w2.V;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                String str2 = (String) ct2Var.f.a(w2.W);
                String string = uriB.toString();
                if (string.contains(str2)) {
                    uVar.x.n(context, "_ac", strI, null);
                    return b.v.c.e1(string, context).replace(str2, strI);
                }
            } else if (TextUtils.isEmpty(uriB.getQueryParameter("fbs_aeid"))) {
                String string2 = b.v.c.R0(b.v.c.e1(uriB.toString(), context), "fbs_aeid", strI).toString();
                uVar.x.n(context, "_ac", strI, null);
                return string2;
            }
        }
        return uriB.toString();
    }
}
