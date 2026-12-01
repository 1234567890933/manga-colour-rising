package b.m.b;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class c extends y0 {

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f1657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ y0.d f1658c;

        public a(List list, y0.d dVar) {
            this.f1657b = list;
            this.f1658c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1657b.contains(this.f1658c)) {
                this.f1657b.remove(this.f1658c);
                c cVar = c.this;
                y0.d dVar = this.f1658c;
                Objects.requireNonNull(cVar);
                dVar.f1842a.d(dVar.f1844c.F);
            }
        }
    }

    public static class b extends C0037c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t f1662e;

        public b(y0.d dVar, b.i.f.a aVar, boolean z) {
            super(dVar, aVar);
            this.f1661d = false;
            this.f1660c = z;
        }

        public t c(Context context) {
            if (this.f1661d) {
                return this.f1662e;
            }
            y0.d dVar = this.f1663a;
            t tVarC = b.i.b.e.C(context, dVar.f1844c, dVar.f1842a == y0.d.c.VISIBLE, this.f1660c);
            this.f1662e = tVarC;
            this.f1661d = true;
            return tVarC;
        }
    }

    /* JADX INFO: renamed from: b.m.b.c$c, reason: collision with other inner class name */
    public static class C0037c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y0.d f1663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.i.f.a f1664b;

        public C0037c(y0.d dVar, b.i.f.a aVar) {
            this.f1663a = dVar;
            this.f1664b = aVar;
        }

        public void a() {
            y0.d dVar = this.f1663a;
            if (dVar.f1846e.remove(this.f1664b) && dVar.f1846e.isEmpty()) {
                dVar.b();
            }
        }

        public boolean b() {
            y0.d.c cVar;
            y0.d.c cVarG = y0.d.c.g(this.f1663a.f1844c.F);
            y0.d.c cVar2 = this.f1663a.f1842a;
            return cVarG == cVar2 || !(cVarG == (cVar = y0.d.c.VISIBLE) || cVar2 == cVar);
        }
    }

    public static class d extends C0037c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f1665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f1667e;

        public d(y0.d dVar, b.i.f.a aVar, boolean z, boolean z2) {
            Object objZ;
            Object objX;
            super(dVar, aVar);
            if (dVar.f1842a == y0.d.c.VISIBLE) {
                if (z) {
                    objX = dVar.f1844c.x();
                } else {
                    dVar.f1844c.m();
                    objX = null;
                }
                this.f1665c = objX;
                if (z) {
                    m.b bVar = dVar.f1844c.I;
                } else {
                    m.b bVar2 = dVar.f1844c.I;
                }
            } else {
                if (z) {
                    objZ = dVar.f1844c.z();
                } else {
                    dVar.f1844c.p();
                    objZ = null;
                }
                this.f1665c = objZ;
            }
            this.f1666d = true;
            if (z2) {
                if (z) {
                    this.f1667e = dVar.f1844c.B();
                    return;
                }
                dVar.f1844c.A();
            }
            this.f1667e = null;
        }

        public final t0 c(Object obj) {
            if (obj == null) {
                return null;
            }
            t0 t0Var = r0.f1786b;
            if (obj instanceof Transition) {
                return t0Var;
            }
            t0 t0Var2 = r0.f1787c;
            if (t0Var2 != null && t0Var2.e(obj)) {
                return t0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f1663a.f1844c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.m.b.y0
    public void b(List<y0.d> list, boolean z) {
        y0.d.c cVar;
        Boolean bool;
        ArrayList arrayList;
        HashMap map;
        String str;
        boolean z2;
        boolean z3;
        String str2;
        y0.d dVar;
        View view;
        y0.d.c cVar2;
        View view2;
        ArrayList<View> arrayList2;
        y0.d.c cVar3;
        Boolean bool2;
        y0.d dVar2;
        ArrayList arrayList3;
        View view3;
        HashMap map2;
        Rect rect;
        t0 t0Var;
        y0.d dVar3;
        ArrayList<String> arrayList4;
        ArrayList<String> arrayList5;
        ArrayList<String> arrayList6;
        ArrayList<String> arrayList7;
        View view4;
        StringBuilder sb;
        String str3;
        t tVarC;
        Iterator it;
        ArrayList arrayList8;
        boolean z4 = z;
        y0.d.c cVar4 = y0.d.c.GONE;
        Boolean bool3 = Boolean.TRUE;
        y0.d.c cVar5 = y0.d.c.VISIBLE;
        y0.d dVar4 = null;
        y0.d dVar5 = null;
        for (y0.d dVar6 : list) {
            y0.d.c cVarG = y0.d.c.g(dVar6.f1844c.F);
            int iOrdinal = dVar6.f1842a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 || iOrdinal == 3) {
                    }
                } else if (cVarG != cVar5) {
                    dVar5 = dVar6;
                }
            }
            if (cVarG == cVar5 && dVar4 == null) {
                dVar4 = dVar6;
            }
        }
        ArrayList arrayList9 = new ArrayList();
        ArrayList<d> arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList(list);
        Iterator<y0.d> it2 = list.iterator();
        while (it2.hasNext()) {
            y0.d next = it2.next();
            b.i.f.a aVar = new b.i.f.a();
            next.d();
            next.f1846e.add(aVar);
            arrayList9.add(new b(next, aVar, z4));
            b.i.f.a aVar2 = new b.i.f.a();
            next.d();
            next.f1846e.add(aVar2);
            arrayList10.add(new d(next, aVar2, z4, !z4 ? next != dVar5 : next != dVar4));
            next.f1845d.add(new a(arrayList11, next));
        }
        Boolean bool4 = Boolean.FALSE;
        HashMap map3 = new HashMap();
        Iterator it3 = arrayList10.iterator();
        t0 t0Var2 = null;
        while (it3.hasNext()) {
            d dVar7 = (d) it3.next();
            if (dVar7.b()) {
                it = it3;
                arrayList8 = arrayList9;
            } else {
                t0 t0VarC = dVar7.c(dVar7.f1665c);
                it = it3;
                t0 t0VarC2 = dVar7.c(dVar7.f1667e);
                arrayList8 = arrayList9;
                if (t0VarC != null && t0VarC2 != null && t0VarC != t0VarC2) {
                    StringBuilder sbJ = c.a.a.a.a.j("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sbJ.append(dVar7.f1663a.f1844c);
                    sbJ.append(" returned Transition ");
                    sbJ.append(dVar7.f1665c);
                    sbJ.append(" which uses a different Transition  type than its shared element transition ");
                    sbJ.append(dVar7.f1667e);
                    throw new IllegalArgumentException(sbJ.toString());
                }
                if (t0VarC == null) {
                    t0VarC = t0VarC2;
                }
                if (t0Var2 == null) {
                    t0Var2 = t0VarC;
                } else if (t0VarC != null && t0Var2 != t0VarC) {
                    StringBuilder sbJ2 = c.a.a.a.a.j("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sbJ2.append(dVar7.f1663a.f1844c);
                    sbJ2.append(" returned Transition ");
                    sbJ2.append(dVar7.f1665c);
                    sbJ2.append(" which uses a different Transition  type than other Fragments.");
                    throw new IllegalArgumentException(sbJ2.toString());
                }
            }
            it3 = it;
            arrayList9 = arrayList8;
        }
        ArrayList<b> arrayList12 = arrayList9;
        if (t0Var2 == null) {
            for (d dVar8 : arrayList10) {
                map3.put(dVar8.f1663a, bool4);
                dVar8.a();
            }
            z2 = false;
            z3 = true;
            cVar = cVar4;
            bool = bool3;
            str = "FragmentManager";
            arrayList = arrayList11;
            map = map3;
        } else {
            View view5 = new View(this.f1833a.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList13 = new ArrayList<>();
            String str4 = "FragmentManager";
            ArrayList<View> arrayList14 = new ArrayList<>();
            y0.d.c cVar6 = cVar5;
            b.f.a aVar3 = new b.f.a();
            Iterator it4 = arrayList10.iterator();
            Rect rect3 = rect2;
            Object obj = null;
            View view6 = null;
            boolean z5 = false;
            View view7 = view5;
            HashMap map4 = map3;
            y0.d dVar9 = dVar4;
            y0.d dVar10 = dVar5;
            while (it4.hasNext()) {
                Boolean bool5 = bool4;
                Object obj2 = ((d) it4.next()).f1667e;
                if (!(obj2 != null) || dVar9 == null || dVar10 == null) {
                    arrayList2 = arrayList13;
                    cVar3 = cVar4;
                    bool2 = bool3;
                    dVar2 = dVar5;
                    arrayList3 = arrayList11;
                    view3 = view7;
                    map2 = map4;
                    rect = rect3;
                    t0Var = t0Var2;
                    dVar3 = dVar4;
                } else {
                    Object objY = t0Var2.y(t0Var2.g(obj2));
                    m.b bVar = dVar10.f1844c.I;
                    if (bVar == null || (arrayList4 = bVar.i) == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    t0 t0Var3 = t0Var2;
                    m.b bVar2 = dVar9.f1844c.I;
                    if (bVar2 == null || (arrayList5 = bVar2.i) == null) {
                        arrayList5 = new ArrayList<>();
                    }
                    m.b bVar3 = dVar9.f1844c.I;
                    if (bVar3 == null || (arrayList6 = bVar3.j) == null) {
                        arrayList6 = new ArrayList<>();
                    }
                    cVar3 = cVar4;
                    arrayList3 = arrayList11;
                    int i = 0;
                    while (i < arrayList6.size()) {
                        int iIndexOf = arrayList4.indexOf(arrayList6.get(i));
                        ArrayList<String> arrayList15 = arrayList6;
                        if (iIndexOf != -1) {
                            arrayList4.set(iIndexOf, arrayList5.get(i));
                        }
                        i++;
                        arrayList6 = arrayList15;
                    }
                    m.b bVar4 = dVar10.f1844c.I;
                    if (bVar4 == null || (arrayList7 = bVar4.j) == null) {
                        arrayList7 = new ArrayList<>();
                    }
                    ArrayList<String> arrayList16 = arrayList7;
                    if (z4) {
                        dVar9.f1844c.n();
                        dVar10.f1844c.q();
                    } else {
                        dVar9.f1844c.q();
                        dVar10.f1844c.n();
                    }
                    int i2 = 0;
                    for (int size = arrayList4.size(); i2 < size; size = size) {
                        aVar3.put(arrayList4.get(i2), arrayList16.get(i2));
                        i2++;
                    }
                    b.f.a<String, View> aVar4 = new b.f.a<>();
                    k(aVar4, dVar9.f1844c.F);
                    b.f.g.k(aVar4, arrayList4);
                    b.f.g.k(aVar3, aVar4.keySet());
                    b.f.a<String, View> aVar5 = new b.f.a<>();
                    k(aVar5, dVar10.f1844c.F);
                    b.f.g.k(aVar5, arrayList16);
                    b.f.g.k(aVar5, aVar3.values());
                    r0.m(aVar3, aVar5);
                    l(aVar4, aVar3.keySet());
                    l(aVar5, aVar3.values());
                    if (aVar3.isEmpty()) {
                        arrayList13.clear();
                        arrayList14.clear();
                        obj = null;
                        arrayList2 = arrayList13;
                        bool2 = bool3;
                        dVar3 = dVar4;
                        dVar2 = dVar5;
                        view3 = view7;
                        map2 = map4;
                        t0Var = t0Var3;
                        rect = rect3;
                    } else {
                        r0.c(dVar10.f1844c, dVar9.f1844c, z4, aVar4, true);
                        arrayList2 = arrayList13;
                        rect = rect3;
                        ArrayList<String> arrayList17 = arrayList4;
                        Boolean bool6 = bool3;
                        View view8 = view7;
                        y0.d dVar11 = dVar5;
                        y0.d dVar12 = dVar5;
                        t0Var = t0Var3;
                        y0.d dVar13 = dVar4;
                        y0.d dVar14 = dVar4;
                        HashMap map5 = map4;
                        b.i.j.n.a(this.f1833a, new h(this, dVar11, dVar13, z, aVar5));
                        Iterator it5 = ((b.f.g.e) aVar4.values()).iterator();
                        while (true) {
                            b.f.g.a aVar6 = (b.f.g.a) it5;
                            if (!aVar6.hasNext()) {
                                break;
                            } else {
                                j(arrayList2, (View) aVar6.next());
                            }
                        }
                        if (!arrayList17.isEmpty()) {
                            View view9 = (View) aVar4.get(arrayList17.get(0));
                            t0Var.t(objY, view9);
                            view6 = view9;
                        }
                        Iterator it6 = ((b.f.g.e) aVar5.values()).iterator();
                        while (true) {
                            b.f.g.a aVar7 = (b.f.g.a) it6;
                            if (!aVar7.hasNext()) {
                                break;
                            } else {
                                j(arrayList14, (View) aVar7.next());
                            }
                        }
                        if (!arrayList16.isEmpty() && (view4 = (View) aVar5.get(arrayList16.get(0))) != null) {
                            b.i.j.n.a(this.f1833a, new i(this, t0Var, view4, rect));
                            z5 = true;
                        }
                        view3 = view8;
                        t0Var.w(objY, view3, arrayList2);
                        t0Var.r(objY, null, null, null, null, objY, arrayList14);
                        bool2 = bool6;
                        dVar3 = dVar14;
                        map2 = map5;
                        map2.put(dVar3, bool2);
                        dVar2 = dVar12;
                        map2.put(dVar2, bool2);
                        dVar9 = dVar3;
                        dVar10 = dVar2;
                        obj = objY;
                    }
                }
                view7 = view3;
                dVar4 = dVar3;
                arrayList13 = arrayList2;
                map4 = map2;
                rect3 = rect;
                t0Var2 = t0Var;
                arrayList11 = arrayList3;
                aVar3 = aVar3;
                arrayList10 = arrayList10;
                z4 = z;
                dVar5 = dVar2;
                bool3 = bool2;
                cVar4 = cVar3;
                bool4 = bool5;
            }
            ArrayList<View> arrayList18 = arrayList13;
            t0 t0Var4 = t0Var2;
            Boolean bool7 = bool4;
            cVar = cVar4;
            bool = bool3;
            b.f.a aVar8 = aVar3;
            ArrayList<d> arrayList19 = arrayList10;
            arrayList = arrayList11;
            View view10 = view7;
            map = map4;
            Rect rect4 = rect3;
            ArrayList arrayList20 = new ArrayList();
            Iterator it7 = arrayList19.iterator();
            Object objM = null;
            Object objM2 = null;
            while (it7.hasNext()) {
                d dVar15 = (d) it7.next();
                if (dVar15.b()) {
                    map.put(dVar15.f1663a, bool7);
                    dVar15.a();
                    it7 = it7;
                    objM = objM;
                } else {
                    Iterator it8 = it7;
                    Object obj3 = objM;
                    Boolean bool8 = bool7;
                    Object objG = t0Var4.g(dVar15.f1665c);
                    Object obj4 = objM2;
                    y0.d dVar16 = dVar15.f1663a;
                    boolean z6 = obj != null && (dVar16 == dVar9 || dVar16 == dVar10);
                    if (objG == null) {
                        if (!z6) {
                            map.put(dVar16, bool8);
                            dVar15.a();
                        }
                        view = view10;
                        dVar = dVar10;
                        bool7 = bool8;
                        cVar2 = cVar6;
                        view2 = view6;
                        objM = obj3;
                        objM2 = obj4;
                    } else {
                        bool7 = bool8;
                        ArrayList<View> arrayList21 = new ArrayList<>();
                        dVar = dVar10;
                        j(arrayList21, dVar16.f1844c.F);
                        if (z6) {
                            if (dVar16 == dVar9) {
                                arrayList21.removeAll(arrayList18);
                            } else {
                                arrayList21.removeAll(arrayList14);
                            }
                        }
                        if (arrayList21.isEmpty()) {
                            t0Var4.a(objG, view10);
                            view = view10;
                        } else {
                            t0Var4.b(objG, arrayList21);
                            t0Var4.r(objG, objG, arrayList21, null, null, null, null);
                            view = view10;
                            y0.d.c cVar7 = cVar;
                            if (dVar16.f1842a == cVar7) {
                                arrayList.remove(dVar16);
                                t0Var4.q(objG, dVar16.f1844c.F, arrayList21);
                                cVar = cVar7;
                                b.i.j.n.a(this.f1833a, new j(this, arrayList21));
                            } else {
                                cVar = cVar7;
                            }
                        }
                        cVar2 = cVar6;
                        if (dVar16.f1842a == cVar2) {
                            arrayList20.addAll(arrayList21);
                            if (z5) {
                                t0Var4.s(objG, rect4);
                            }
                            view2 = view6;
                        } else {
                            view2 = view6;
                            t0Var4.t(objG, view2);
                        }
                        map.put(dVar16, bool);
                        if (dVar15.f1666d) {
                            objM2 = t0Var4.m(obj4, objG, null);
                            objM = obj3;
                        } else {
                            objM2 = obj4;
                            objM = t0Var4.m(obj3, objG, null);
                        }
                    }
                    view6 = view2;
                    cVar6 = cVar2;
                    view10 = view;
                    it7 = it8;
                    dVar10 = dVar;
                }
            }
            y0.d dVar17 = dVar10;
            Object objL = t0Var4.l(objM2, objM, obj);
            for (d dVar18 : arrayList19) {
                if (!dVar18.b()) {
                    Object obj5 = dVar18.f1665c;
                    y0.d dVar19 = dVar18.f1663a;
                    y0.d dVar20 = dVar17;
                    boolean z7 = obj != null && (dVar19 == dVar9 || dVar19 == dVar20);
                    if (obj5 != null || z7) {
                        ViewGroup viewGroup = this.f1833a;
                        AtomicInteger atomicInteger = b.i.j.p.f1567a;
                        if (viewGroup.isLaidOut()) {
                            str2 = str4;
                            t0Var4.u(dVar18.f1663a.f1844c, objL, dVar18.f1664b, new k(this, dVar18));
                            dVar9 = dVar9;
                        } else {
                            if (c0.N(2)) {
                                StringBuilder sbJ3 = c.a.a.a.a.j("SpecialEffectsController: Container ");
                                sbJ3.append(this.f1833a);
                                sbJ3.append(" has not been laid out. Completing operation ");
                                sbJ3.append(dVar19);
                                str2 = str4;
                                Log.v(str2, sbJ3.toString());
                            } else {
                                str2 = str4;
                            }
                            dVar18.a();
                        }
                    } else {
                        str2 = str4;
                    }
                    str4 = str2;
                    dVar17 = dVar20;
                }
            }
            str = str4;
            ViewGroup viewGroup2 = this.f1833a;
            AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
            if (viewGroup2.isLaidOut()) {
                r0.o(arrayList20, 4);
                ArrayList<String> arrayListN = t0Var4.n(arrayList14);
                t0Var4.c(this.f1833a, objL);
                t0Var4.v(this.f1833a, arrayList18, arrayList14, arrayListN, aVar8);
                z2 = false;
                r0.o(arrayList20, 0);
                t0Var4.x(obj, arrayList18, arrayList14);
            } else {
                z2 = false;
            }
            z3 = true;
        }
        boolean zContainsValue = map.containsValue(bool);
        ViewGroup viewGroup3 = this.f1833a;
        Context context = viewGroup3.getContext();
        ArrayList<b> arrayList22 = new ArrayList();
        boolean z8 = z2;
        for (b bVar5 : arrayList12) {
            if (!bVar5.b() && (tVarC = bVar5.c(context)) != null) {
                Animator animator = tVarC.f1809b;
                if (animator == null) {
                    arrayList22.add(bVar5);
                } else {
                    y0.d dVar21 = bVar5.f1663a;
                    m mVar = dVar21.f1844c;
                    if (!bool.equals(map.get(dVar21))) {
                        y0.d.c cVar8 = cVar;
                        boolean z9 = dVar21.f1842a == cVar8 ? z3 : z2;
                        ArrayList arrayList23 = arrayList;
                        if (z9) {
                            arrayList23.remove(dVar21);
                        }
                        View view11 = mVar.F;
                        viewGroup3.startViewTransition(view11);
                        animator.addListener(new b.m.b.d(this, viewGroup3, view11, z9, dVar21, bVar5));
                        animator.setTarget(view11);
                        animator.start();
                        bVar5.f1664b.b(new e(this, animator));
                        z2 = false;
                        z8 = z3;
                        map = map;
                        cVar = cVar8;
                        arrayList = arrayList23;
                        bool = bool;
                    } else if (c0.N(2)) {
                        Log.v(str, "Ignoring Animator set on " + mVar + " as this Fragment was involved in a Transition.");
                    }
                }
            }
            bVar5.a();
        }
        ArrayList<y0.d> arrayList24 = arrayList;
        for (b bVar6 : arrayList22) {
            y0.d dVar22 = bVar6.f1663a;
            m mVar2 = dVar22.f1844c;
            if (zContainsValue) {
                if (c0.N(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(mVar2);
                    str3 = " as Animations cannot run alongside Transitions.";
                    sb.append(str3);
                    Log.v(str, sb.toString());
                }
                bVar6.a();
            } else if (z8) {
                if (c0.N(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(mVar2);
                    str3 = " as Animations cannot run alongside Animators.";
                    sb.append(str3);
                    Log.v(str, sb.toString());
                }
                bVar6.a();
            } else {
                View view12 = mVar2.F;
                t tVarC2 = bVar6.c(context);
                Objects.requireNonNull(tVarC2);
                Animation animation = tVarC2.f1808a;
                Objects.requireNonNull(animation);
                if (dVar22.f1842a != y0.d.c.REMOVED) {
                    view12.startAnimation(animation);
                    bVar6.a();
                } else {
                    viewGroup3.startViewTransition(view12);
                    u uVar = new u(animation, viewGroup3, view12);
                    uVar.setAnimationListener(new f(this, viewGroup3, view12, bVar6));
                    view12.startAnimation(uVar);
                }
                bVar6.f1664b.b(new g(this, view12, viewGroup3, bVar6));
            }
        }
        for (y0.d dVar23 : arrayList24) {
            dVar23.f1842a.d(dVar23.f1844c.F);
        }
        arrayList24.clear();
    }

    public void j(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        if (!arrayList.contains(view)) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (view.getTransitionName() != null) {
                arrayList.add(view);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                j(arrayList, childAt);
            }
        }
    }

    public void k(Map<String, View> map, View view) {
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    k(map, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(b.f.a<String, View> aVar, Collection<String> collection) {
        Iterator it = ((b.f.g.b) aVar.entrySet()).iterator();
        while (true) {
            b.f.g.d dVar = (b.f.g.d) it;
            if (!dVar.hasNext()) {
                return;
            }
            dVar.next();
            View view = (View) dVar.getValue();
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (!collection.contains(view.getTransitionName())) {
                dVar.remove();
            }
        }
    }
}
