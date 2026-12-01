package c.d.b.a.e.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final na1 f4413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Integer> f4414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<d91> f4415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<String> f4416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<l91> f4417e;
    public final w92<r91> f;
    public final w92<v91> g;
    public final w92<da1> h;
    public final w92<ka1> i;
    public final w92<ua1> j;
    public final w92<String> k;
    public final w92<gm0> l;
    public final w92<gm0> m;
    public final w92<gm0> n;
    public final w92<gm0> o;
    public final w92<Map<vj1, gm0>> p;
    public final w92<Set<la0<ck1>>> q;
    public final w92<Set<la0<ck1>>> r;
    public final w92 s;
    public final w92<bk1> t;
    public final /* synthetic */ hv u;

    public eu(hv hvVar, na1 na1Var) {
        this.u = hvVar;
        this.f4413a = na1Var;
        pa1 pa1Var = new pa1(na1Var);
        this.f4414b = pa1Var;
        fw fwVar = ew.f4431a;
        w92<Context> w92Var = hvVar.g;
        w92<ScheduledExecutorService> w92Var2 = hvVar.m;
        yi1 yi1Var = xi1.f8387a;
        this.f4415c = new f91(fwVar, w92Var, w92Var2, yi1Var, pa1Var);
        oa1 oa1Var = new oa1(na1Var);
        this.f4416d = oa1Var;
        this.f4417e = new n91(rt.f7161a, w92Var, oa1Var, yi1Var);
        this.f = new t91(fwVar, pa1Var, w92Var, hvVar.X, w92Var2, yi1Var);
        this.g = new x91(xv.f8446a, yi1Var, w92Var);
        this.h = new fa1(aw.f3596a, yi1Var, oa1Var);
        this.i = new ma1(cw.f3991a, w92Var2, w92Var);
        this.j = new wa1(yi1Var);
        qa1 qa1Var = new qa1(na1Var);
        this.k = qa1Var;
        w92<gm0> p92Var = yl0.f8577a;
        Object obj = p92.f6633c;
        p92Var = p92Var instanceof p92 ? p92Var : new p92(p92Var);
        this.l = p92Var;
        w92<gm0> p92Var2 = vl0.f7965a;
        p92Var2 = p92Var2 instanceof p92 ? p92Var2 : new p92(p92Var2);
        this.m = p92Var2;
        w92<gm0> p92Var3 = am0.f3528a;
        p92Var3 = p92Var3 instanceof p92 ? p92Var3 : new p92(p92Var3);
        this.n = p92Var3;
        w92<gm0> p92Var4 = cm0.f3936a;
        p92Var4 = p92Var4 instanceof p92 ? p92Var4 : new p92(p92Var4);
        this.o = p92Var4;
        int i = t92.f7438b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(wh1.X0(4));
        linkedHashMap.put(vj1.GMS_SIGNALS, p92Var);
        linkedHashMap.put(vj1.BUILD_URL, p92Var2);
        linkedHashMap.put(vj1.HTTP, p92Var3);
        linkedHashMap.put(vj1.PRE_PROCESS, p92Var4);
        t92 t92Var = new t92(linkedHashMap);
        this.p = t92Var;
        w92<Set<la0<ck1>>> em0Var = new em0(qa1Var, hvVar.g, yi1Var, t92Var);
        em0Var = em0Var instanceof p92 ? em0Var : new p92(em0Var);
        this.q = em0Var;
        int i2 = u92.f7646c;
        List listEmptyList = Collections.emptyList();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(em0Var);
        u92 u92Var = new u92(listEmptyList, arrayList);
        this.r = u92Var;
        ek1 ek1Var = new ek1(u92Var);
        this.s = ek1Var;
        w92<bk1> dk1Var = new dk1(yi1Var, hvVar.m, ek1Var);
        this.t = dk1Var instanceof p92 ? dk1Var : new p92(dk1Var);
    }

    public final bk1 a() {
        return this.t.a();
    }

    public final ha1 b() {
        i2 i2Var = new i2();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        List<String> list = this.f4413a.f6219a.f;
        Objects.requireNonNull(list, "Cannot return null from a non-@Nullable @Provides method");
        return new ha1(i2Var, dt1Var, list);
    }

    public final i91 c() {
        tl tlVar = new tl();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        String string = this.f4413a.f6219a.f8371b.getString("ms");
        Objects.requireNonNull(string, "Cannot return null from a non-@Nullable @Provides method");
        na1 na1Var = this.f4413a;
        PackageInfo packageInfo = na1Var.f6219a.g;
        int i = na1Var.f6220b;
        return new i91(tlVar, dt1Var, string, packageInfo);
    }
}
