package c.d.b.a.f.b;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.d.b.a.e.d.g1 f9466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BitSet f9467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BitSet f9468e;
    public Map<Integer, Long> f;
    public Map<Integer, List<Long>> g;
    public final /* synthetic */ fa h;

    /* JADX WARN: Multi-variable type inference failed */
    public ha(fa faVar, String str, c.d.b.a.e.d.g1 g1Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, ea eaVar) {
        this.h = faVar;
        this.f9464a = str;
        this.f9467d = bitSet;
        this.f9468e = bitSet2;
        this.f = map;
        this.g = new b.f.a();
        Iterator it = ((b.f.g.c) ((b.f.a) map2).keySet()).iterator();
        while (true) {
            b.f.g.a aVar = (b.f.g.a) it;
            if (!aVar.hasNext()) {
                this.f9465b = false;
                this.f9466c = g1Var;
                return;
            } else {
                Integer num = (Integer) aVar.next();
                ArrayList arrayList = new ArrayList();
                arrayList.add((Long) ((b.f.h) map2).get(num));
                this.g.put(num, arrayList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    public final c.d.b.a.e.d.y0 a(int i) {
        ArrayList arrayList;
        ?? arrayList2;
        c.d.b.a.e.d.y0.a aVarC = c.d.b.a.e.d.y0.C();
        if (aVarC.f9197d) {
            aVarC.h();
            aVarC.f9197d = false;
        }
        c.d.b.a.e.d.y0.r((c.d.b.a.e.d.y0) aVarC.f9196c, i);
        boolean z = this.f9465b;
        if (aVarC.f9197d) {
            aVarC.h();
            aVarC.f9197d = false;
        }
        c.d.b.a.e.d.y0.t((c.d.b.a.e.d.y0) aVarC.f9196c, z);
        c.d.b.a.e.d.g1 g1Var = this.f9466c;
        if (g1Var != null) {
            if (aVarC.f9197d) {
                aVarC.h();
                aVarC.f9197d = false;
            }
            c.d.b.a.e.d.y0.w((c.d.b.a.e.d.y0) aVarC.f9196c, g1Var);
        }
        c.d.b.a.e.d.g1.a aVarJ = c.d.b.a.e.d.g1.J();
        List<Long> listB = s9.B(this.f9467d);
        if (aVarJ.f9197d) {
            aVarJ.h();
            aVarJ.f9197d = false;
        }
        c.d.b.a.e.d.g1.A((c.d.b.a.e.d.g1) aVarJ.f9196c, listB);
        List<Long> listB2 = s9.B(this.f9468e);
        if (aVarJ.f9197d) {
            aVarJ.h();
            aVarJ.f9197d = false;
        }
        c.d.b.a.e.d.g1.v((c.d.b.a.e.d.g1) aVarJ.f9196c, listB2);
        if (this.f == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.f.size());
            Iterator<Integer> it = this.f.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                c.d.b.a.e.d.z0.a aVarX = c.d.b.a.e.d.z0.x();
                if (aVarX.f9197d) {
                    aVarX.h();
                    aVarX.f9197d = false;
                }
                c.d.b.a.e.d.z0.r((c.d.b.a.e.d.z0) aVarX.f9196c, iIntValue);
                long jLongValue = this.f.get(Integer.valueOf(iIntValue)).longValue();
                if (aVarX.f9197d) {
                    aVarX.h();
                    aVarX.f9197d = false;
                }
                c.d.b.a.e.d.z0.s((c.d.b.a.e.d.z0) aVarX.f9196c, jLongValue);
                arrayList.add((c.d.b.a.e.d.z0) ((c.d.b.a.e.d.u4) aVarX.j()));
            }
        }
        if (aVarJ.f9197d) {
            aVarJ.h();
            aVarJ.f9197d = false;
        }
        c.d.b.a.e.d.g1.C((c.d.b.a.e.d.g1) aVarJ.f9196c, arrayList);
        if (this.g == null) {
            arrayList2 = Collections.emptyList();
        } else {
            arrayList2 = new ArrayList(this.g.size());
            for (Integer num : this.g.keySet()) {
                c.d.b.a.e.d.h1.a aVarY = c.d.b.a.e.d.h1.y();
                int iIntValue2 = num.intValue();
                if (aVarY.f9197d) {
                    aVarY.h();
                    aVarY.f9197d = false;
                }
                c.d.b.a.e.d.h1.s((c.d.b.a.e.d.h1) aVarY.f9196c, iIntValue2);
                List<Long> list = this.g.get(num);
                if (list != null) {
                    Collections.sort(list);
                    if (aVarY.f9197d) {
                        aVarY.h();
                        aVarY.f9197d = false;
                    }
                    c.d.b.a.e.d.h1.t((c.d.b.a.e.d.h1) aVarY.f9196c, list);
                }
                arrayList2.add((c.d.b.a.e.d.h1) ((c.d.b.a.e.d.u4) aVarY.j()));
            }
        }
        if (aVarJ.f9197d) {
            aVarJ.h();
            aVarJ.f9197d = false;
        }
        c.d.b.a.e.d.g1.E((c.d.b.a.e.d.g1) aVarJ.f9196c, arrayList2);
        if (aVarC.f9197d) {
            aVarC.h();
            aVarC.f9197d = false;
        }
        c.d.b.a.e.d.y0.s((c.d.b.a.e.d.y0) aVarC.f9196c, (c.d.b.a.e.d.g1) ((c.d.b.a.e.d.u4) aVarJ.j()));
        return (c.d.b.a.e.d.y0) ((c.d.b.a.e.d.u4) aVarC.j());
    }

    public final void b(ia iaVar) {
        int iA = iaVar.a();
        Boolean bool = iaVar.f9490c;
        if (bool != null) {
            this.f9468e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = iaVar.f9491d;
        if (bool2 != null) {
            this.f9467d.set(iA, bool2.booleanValue());
        }
        if (iaVar.f9492e != null) {
            Long l = this.f.get(Integer.valueOf(iA));
            long jLongValue = iaVar.f9492e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.f.put(Integer.valueOf(iA), Long.valueOf(jLongValue));
            }
        }
        if (iaVar.f != null) {
            List<Long> arrayList = this.g.get(Integer.valueOf(iA));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.g.put(Integer.valueOf(iA), arrayList);
            }
            if (iaVar.g()) {
                arrayList.clear();
            }
            if (c.d.b.a.e.d.h9.a() && this.h.f9757a.g.t(this.f9464a, r.c0) && iaVar.h()) {
                arrayList.clear();
            }
            if (!c.d.b.a.e.d.h9.a() || !this.h.f9757a.g.t(this.f9464a, r.c0)) {
                arrayList.add(Long.valueOf(iaVar.f.longValue() / 1000));
                return;
            }
            long jLongValue2 = iaVar.f.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    public ha(fa faVar, String str, ea eaVar) {
        this.h = faVar;
        this.f9464a = str;
        this.f9465b = true;
        this.f9467d = new BitSet();
        this.f9468e = new BitSet();
        this.f = new b.f.a();
        this.g = new b.f.a();
    }
}
