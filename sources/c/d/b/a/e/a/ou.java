package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ou {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<hg1> f6547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<wf1> f6548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<Set<la0<l50>>> f6549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<p50> f6550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<Set<la0<e60>>> f6551e;
    public final w92<c60> f;
    public final w92<String> g;
    public final w92<k40> h;
    public final w92<p70> i;
    public final w92<Set<la0<i60>>> j;
    public final w92<g60> k;
    public final w92<w00> l;
    public final w92<u6> m;
    public final w92<Runnable> n;
    public final w92<g00> o;
    public final /* synthetic */ pu p;

    public ou(pu puVar, m10 m10Var, h00 h00Var) {
        this.p = puVar;
        q10 q10Var = new q10(m10Var);
        this.f6547a = q10Var;
        n10 n10Var = new n10(m10Var);
        this.f6548b = n10Var;
        int i = u92.f7646c;
        List listEmptyList = Collections.emptyList();
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(puVar.M1);
        arrayList.add(puVar.N1);
        u92 u92Var = new u92(listEmptyList, arrayList);
        this.f6549c = u92Var;
        q50 q50Var = new q50(u92Var);
        Object obj = p92.f6633c;
        w92<p50> p92Var = q50Var instanceof p92 ? q50Var : new p92<>(q50Var);
        this.f6550d = p92Var;
        ArrayList arrayList2 = new ArrayList(5);
        ArrayList arrayList3 = new ArrayList(3);
        arrayList2.add(puVar.A2.o0);
        arrayList2.add(puVar.b2);
        arrayList2.add(puVar.c2);
        arrayList2.add(puVar.d2);
        arrayList3.add(puVar.o2);
        arrayList3.add(puVar.p2);
        arrayList3.add(puVar.q2);
        arrayList2.add(puVar.e2);
        u92 u92Var2 = new u92(arrayList2, arrayList3);
        this.f6551e = u92Var2;
        d60 d60Var = new d60(u92Var2);
        w92<c60> p92Var2 = d60Var instanceof p92 ? d60Var : new p92<>(d60Var);
        this.f = p92Var2;
        o10 o10Var = new o10(m10Var);
        this.g = o10Var;
        l40 l40Var = new l40(n10Var, o10Var, puVar.X0);
        this.h = l40Var;
        r70 r70Var = q70.f6824a;
        w92<p70> p92Var3 = r70Var instanceof p92 ? r70Var : new p92(r70Var);
        this.i = p92Var3;
        ArrayList arrayList4 = new ArrayList(1);
        ArrayList arrayList5 = new ArrayList(1);
        arrayList5.add(puVar.s2);
        arrayList4.add(puVar.t2);
        u92 u92Var3 = new u92(arrayList4, arrayList5);
        this.j = u92Var3;
        h60 h60Var = new h60(u92Var3);
        this.k = h60Var;
        q20 q20Var = new q20(q10Var, n10Var, p92Var, p92Var2, puVar.r2, l40Var, p92Var3, h60Var);
        this.l = q20Var;
        j00 j00Var = new j00(h00Var);
        this.m = j00Var;
        i00 i00Var = new i00(h00Var);
        this.n = i00Var;
        w92<g00> k00Var = new k00(q20Var, j00Var, i00Var, puVar.A2.o);
        this.o = k00Var instanceof p92 ? k00Var : new p92(k00Var);
    }
}
