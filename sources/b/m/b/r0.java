package b.m.b;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1785a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0 f1786b = new s0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0 f1787c;

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m f1788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b.m.b.a f1790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public m f1791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1792e;
        public b.m.b.a f;
    }

    static {
        t0 t0Var;
        try {
            t0Var = (t0) Class.forName("b.w.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            t0Var = null;
        }
        f1787c = t0Var;
    }

    public static void a(ArrayList<View> arrayList, b.f.a<String, View> aVar, Collection<String> collection) {
        for (int i = aVar.f1180d - 1; i >= 0; i--) {
            View viewL = aVar.l(i);
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (collection.contains(viewL.getTransitionName())) {
                arrayList.add(viewL);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0057  */
    /* JADX WARN: Code duplicated, block: B:59:0x0075  */
    /* JADX WARN: Code duplicated, block: B:60:0x0077  */
    /* JADX WARN: Code duplicated, block: B:62:0x007d  */
    /* JADX WARN: Code duplicated, block: B:63:0x007f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0089  */
    public static void b(b.m.b.a aVar, k0.a aVar2, SparseArray<b> sparseArray, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean z4;
        View view;
        boolean z5;
        m mVar = aVar2.f1738b;
        if (mVar == null || (i = mVar.x) == 0) {
            return;
        }
        int i2 = z ? f1785a[aVar2.f1737a] : aVar2.f1737a;
        boolean z6 = true;
        boolean z7 = false;
        if (i2 == 1) {
            if (z2 || mVar.l || mVar.z) {
                z3 = false;
            } else {
                z3 = true;
            }
            z4 = false;
        } else if (i2 == 3) {
            boolean z8 = mVar.l;
            if (z2 ? !z8 || mVar.z : z8 || (view = mVar.F) == null || view.getVisibility() != 0 || mVar.K < 0.0f) {
                z5 = false;
            } else {
                z5 = true;
            }
            z4 = z5;
            z3 = false;
            z7 = true;
            z6 = false;
        } else if (i2 == 4) {
            if (!z2 ? !(!mVar.l || mVar.z) : mVar.J && mVar.l && mVar.z) {
                z5 = false;
            } else {
                z5 = true;
            }
            z4 = z5;
            z3 = false;
            z7 = true;
            z6 = false;
        } else if (i2 == 5) {
            if (!z2) {
                z3 = mVar.z;
            } else if (mVar.J && !mVar.z && mVar.l) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = false;
        } else if (i2 == 6) {
            boolean z9 = mVar.l;
            if (z2) {
                z5 = false;
            } else {
                z5 = false;
            }
            z4 = z5;
            z3 = false;
            z7 = true;
            z6 = false;
        } else if (i2 != 7) {
            z3 = false;
            z6 = false;
            z4 = false;
        } else {
            if (z2) {
                z3 = true;
                z4 = false;
            }
            z3 = false;
            z4 = false;
        }
        b bVar = sparseArray.get(i);
        if (z3) {
            if (bVar == null) {
                b bVar2 = new b();
                sparseArray.put(i, bVar2);
                bVar = bVar2;
            }
            bVar.f1788a = mVar;
            bVar.f1789b = z;
            bVar.f1790c = aVar;
        }
        if (!z2 && z6) {
            if (bVar != null && bVar.f1791d == mVar) {
                bVar.f1791d = null;
            }
            if (!aVar.o) {
                c0 c0Var = aVar.p;
                c0Var.f1670c.j(c0Var.h(mVar));
                c0Var.T(mVar, c0Var.p);
            }
        }
        if (z4 && (bVar == null || bVar.f1791d == null)) {
            if (bVar == null) {
                b bVar3 = new b();
                sparseArray.put(i, bVar3);
                bVar = bVar3;
            }
            bVar.f1791d = mVar;
            bVar.f1792e = z;
            bVar.f = aVar;
        }
        if (z2 || !z7 || bVar == null || bVar.f1788a != mVar) {
            return;
        }
        bVar.f1788a = null;
    }

    public static void c(m mVar, m mVar2, boolean z, b.f.a<String, View> aVar, boolean z2) {
        if (z) {
            mVar2.n();
        } else {
            mVar.n();
        }
    }

    public static boolean d(t0 t0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!t0Var.e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static b.f.a<String, View> e(t0 t0Var, b.f.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        m mVar = bVar.f1788a;
        View view = mVar.F;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        b.f.a<String, View> aVar2 = new b.f.a<>();
        t0Var.i(aVar2, view);
        b.m.b.a aVar3 = bVar.f1790c;
        if (bVar.f1789b) {
            mVar.q();
            arrayList = aVar3.m;
        } else {
            mVar.n();
            arrayList = aVar3.n;
        }
        if (arrayList != null) {
            b.f.g.k(aVar2, arrayList);
            b.f.g.k(aVar2, aVar.values());
        }
        m(aVar, aVar2);
        return aVar2;
    }

    public static b.f.a<String, View> f(t0 t0Var, b.f.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        m mVar = bVar.f1791d;
        b.f.a<String, View> aVar2 = new b.f.a<>();
        t0Var.i(aVar2, mVar.n0());
        b.m.b.a aVar3 = bVar.f;
        if (bVar.f1792e) {
            mVar.n();
            arrayList = aVar3.n;
        } else {
            mVar.q();
            arrayList = aVar3.m;
        }
        if (arrayList != null) {
            b.f.g.k(aVar2, arrayList);
        }
        b.f.g.k(aVar, aVar2.keySet());
        return aVar2;
    }

    public static t0 g(m mVar, m mVar2) {
        ArrayList arrayList = new ArrayList();
        if (mVar != null) {
            mVar.p();
            Object objZ = mVar.z();
            if (objZ != null) {
                arrayList.add(objZ);
            }
            Object objB = mVar.B();
            if (objB != null) {
                arrayList.add(objB);
            }
        }
        if (mVar2 != null) {
            mVar2.m();
            Object objX = mVar2.x();
            if (objX != null) {
                arrayList.add(objX);
            }
            mVar2.A();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        t0 t0Var = f1786b;
        if (d(t0Var, arrayList)) {
            return t0Var;
        }
        t0 t0Var2 = f1787c;
        if (t0Var2 == null || !d(t0Var2, arrayList)) {
            throw new IllegalArgumentException("Invalid Transition types");
        }
        return t0Var2;
    }

    public static ArrayList<View> h(t0 t0Var, Object obj, m mVar, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = mVar.F;
        if (view2 != null) {
            t0Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        t0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static Object i(t0 t0Var, m mVar, boolean z) {
        Object objX = null;
        if (mVar == null) {
            return null;
        }
        if (z) {
            objX = mVar.x();
        } else {
            mVar.m();
        }
        return t0Var.g(objX);
    }

    public static Object j(t0 t0Var, m mVar, boolean z) {
        Object objZ = null;
        if (mVar == null) {
            return null;
        }
        if (z) {
            objZ = mVar.z();
        } else {
            mVar.p();
        }
        return t0Var.g(objZ);
    }

    public static View k(b.f.a<String, View> aVar, b bVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        b.m.b.a aVar2 = bVar.f1790c;
        if (obj == null || aVar == null || (arrayList = aVar2.m) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z ? aVar2.m : aVar2.n).get(0));
    }

    public static Object l(t0 t0Var, m mVar, m mVar2, boolean z) {
        Object objB;
        if (z) {
            objB = mVar2.B();
        } else {
            mVar.A();
            objB = null;
        }
        return t0Var.y(t0Var.g(objB));
    }

    public static void m(b.f.a<String, String> aVar, b.f.a<String, View> aVar2) {
        int i = aVar.f1180d;
        while (true) {
            i--;
            if (i < 0) {
                return;
            }
            if (!aVar2.containsKey(aVar.l(i))) {
                aVar.j(i);
            }
        }
    }

    public static void n(t0 t0Var, Object obj, Object obj2, b.f.a<String, View> aVar, boolean z, b.m.b.a aVar2) {
        ArrayList<String> arrayList = aVar2.m;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get((z ? aVar2.n : aVar2.m).get(0));
        t0Var.t(obj, view);
        if (obj2 != null) {
            t0Var.t(obj2, view);
        }
    }

    public static void o(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0373  */
    /* JADX WARN: Code duplicated, block: B:140:0x037d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0383  */
    /* JADX WARN: Code duplicated, block: B:145:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:163:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void p(Context context, v vVar, ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, a aVar) {
        int i3;
        SparseArray sparseArray;
        ViewGroup viewGroup;
        ArrayList<View> arrayList3;
        ArrayList<View> arrayList4;
        Object obj;
        m mVar;
        ArrayList<View> arrayListH;
        Object objM;
        Object obj2;
        Object obj3;
        b.f.a aVar2;
        boolean z2;
        m mVar2;
        m mVar3;
        Rect rect;
        m mVar4;
        Object obj4;
        ArrayList<View> arrayListH2;
        ArrayList<View> arrayListH3;
        Object objM2;
        Object obj5;
        View view;
        Rect rect2;
        ArrayList<String> arrayList5;
        ArrayList<String> arrayList6;
        ArrayList<b.m.b.a> arrayList7 = arrayList;
        ArrayList<Boolean> arrayList8 = arrayList2;
        int i4 = i2;
        boolean z3 = z;
        SparseArray sparseArray2 = new SparseArray();
        int i5 = i;
        while (true) {
            i3 = 0;
            if (i5 >= i4) {
                break;
            }
            b.m.b.a aVar3 = arrayList7.get(i5);
            if (!arrayList8.get(i5).booleanValue()) {
                int size = aVar3.f1732a.size();
                for (int i6 = 0; i6 < size; i6++) {
                    b(aVar3, aVar3.f1732a.get(i6), sparseArray2, false, z3);
                }
            } else if (aVar3.p.r.f()) {
                for (int size2 = aVar3.f1732a.size() - 1; size2 >= 0; size2--) {
                    b(aVar3, aVar3.f1732a.get(size2), sparseArray2, true, z3);
                }
            }
            i5++;
        }
        if (sparseArray2.size() != 0) {
            View view2 = new View(context);
            int size3 = sparseArray2.size();
            int i7 = 0;
            while (i7 < size3) {
                int iKeyAt = sparseArray2.keyAt(i7);
                b.f.a aVar4 = new b.f.a();
                int i8 = i4 - 1;
                while (i8 >= i) {
                    b.m.b.a aVar5 = arrayList7.get(i8);
                    if (aVar5.k(iKeyAt)) {
                        boolean zBooleanValue = arrayList8.get(i8).booleanValue();
                        ArrayList<String> arrayList9 = aVar5.m;
                        if (arrayList9 != null) {
                            int size4 = arrayList9.size();
                            if (zBooleanValue) {
                                arrayList5 = aVar5.m;
                                arrayList6 = aVar5.n;
                            } else {
                                ArrayList<String> arrayList10 = aVar5.m;
                                arrayList5 = aVar5.n;
                                arrayList6 = arrayList10;
                            }
                            while (i3 < size4) {
                                String str = arrayList6.get(i3);
                                String str2 = arrayList5.get(i3);
                                String str3 = (String) aVar4.remove(str2);
                                if (str3 != null) {
                                    aVar4.put(str, str3);
                                } else {
                                    aVar4.put(str, str2);
                                }
                                i3++;
                            }
                        }
                    }
                    i8--;
                    arrayList7 = arrayList;
                    arrayList8 = arrayList2;
                    i3 = 0;
                }
                b bVar = (b) sparseArray2.valueAt(i7);
                if (!vVar.f() || (viewGroup = (ViewGroup) vVar.e(iKeyAt)) == null) {
                    sparseArray = sparseArray2;
                    i7 = i7;
                    size3 = size3;
                } else {
                    if (z3) {
                        m mVar5 = bVar.f1788a;
                        m mVar6 = bVar.f1791d;
                        t0 t0VarG = g(mVar6, mVar5);
                        if (t0VarG == null) {
                            sparseArray = sparseArray2;
                            i7 = i7;
                            size3 = size3;
                        } else {
                            boolean z4 = bVar.f1789b;
                            boolean z5 = bVar.f1792e;
                            ArrayList<View> arrayList11 = new ArrayList<>();
                            ArrayList<View> arrayList12 = new ArrayList<>();
                            Object objI = i(t0VarG, mVar5, z4);
                            Object objJ = j(t0VarG, mVar6, z5);
                            m mVar7 = bVar.f1788a;
                            sparseArray = sparseArray2;
                            m mVar8 = bVar.f1791d;
                            if (mVar7 != null) {
                                mVar7.n0().setVisibility(0);
                            }
                            if (mVar7 == null || mVar8 == null) {
                                mVar4 = mVar5;
                                size3 = size3;
                            } else {
                                boolean z6 = bVar.f1789b;
                                Object objL = aVar4.isEmpty() ? null : l(t0VarG, mVar7, mVar8, z6);
                                b.f.a<String, View> aVarF = f(t0VarG, aVar4, objL, bVar);
                                mVar4 = mVar5;
                                b.f.a<String, View> aVarE = e(t0VarG, aVar4, objL, bVar);
                                if (aVar4.isEmpty()) {
                                    if (aVarF != null) {
                                        aVarF.clear();
                                    }
                                    if (aVarE != null) {
                                        aVarE.clear();
                                    }
                                    obj5 = null;
                                } else {
                                    a(arrayList12, aVarF, aVar4.keySet());
                                    a(arrayList11, aVarE, aVar4.values());
                                    obj5 = objL;
                                }
                                if (objI != null || objJ != null || obj5 != null) {
                                    aVar4 = aVar4;
                                    c(mVar7, mVar8, z6, aVarF, true);
                                    if (obj5 != null) {
                                        arrayList11.add(view2);
                                        t0VarG.w(obj5, view2, arrayList12);
                                        n(t0VarG, obj5, objJ, aVarF, bVar.f1792e, bVar.f);
                                        Rect rect3 = new Rect();
                                        View viewK = k(aVarE, bVar, objI, z6);
                                        if (viewK != null) {
                                            t0VarG.s(objI, rect3);
                                        }
                                        view = viewK;
                                        rect2 = rect3;
                                    } else {
                                        view = null;
                                        rect2 = null;
                                    }
                                    b.i.j.n.a(viewGroup, new p0(mVar7, mVar8, z6, aVarE, view, t0VarG, rect2));
                                    obj4 = obj5;
                                }
                                if (objI == null || obj4 != null || objJ != null) {
                                    arrayListH2 = h(t0VarG, objJ, mVar6, arrayList12, view2);
                                    arrayListH3 = h(t0VarG, objI, mVar4, arrayList11, view2);
                                    o(arrayListH3, 4);
                                    objM2 = t0VarG.m(objJ, objI, obj4);
                                    if (mVar6 != null && arrayListH2 != null && (arrayListH2.size() > 0 || arrayList12.size() > 0)) {
                                        b.i.f.a aVar6 = new b.i.f.a();
                                        c0.d dVar = (c0.d) aVar;
                                        dVar.b(mVar6, aVar6);
                                        t0VarG.u(mVar6, objM2, aVar6, new l0(dVar, mVar6, aVar6));
                                    }
                                    if (objM2 != null) {
                                        if (mVar6 != null && objJ != null && mVar6.l && mVar6.z && mVar6.J) {
                                            mVar6.t0(true);
                                            t0VarG.q(objJ, mVar6.F, arrayListH2);
                                            b.i.j.n.a(mVar6.E, new m0(arrayListH2));
                                        }
                                        ArrayList<String> arrayListN = t0VarG.n(arrayList11);
                                        t0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj4, arrayList11);
                                        t0VarG.c(viewGroup, objM2);
                                        t0VarG.v(viewGroup, arrayList12, arrayList11, arrayListN, aVar4);
                                        o(arrayListH3, 0);
                                        t0VarG.x(obj4, arrayList12, arrayList11);
                                    }
                                }
                            }
                            obj4 = null;
                            if (objI == null) {
                                arrayListH2 = h(t0VarG, objJ, mVar6, arrayList12, view2);
                                arrayListH3 = h(t0VarG, objI, mVar4, arrayList11, view2);
                                o(arrayListH3, 4);
                                objM2 = t0VarG.m(objJ, objI, obj4);
                                if (mVar6 != null) {
                                    b.i.f.a aVar7 = new b.i.f.a();
                                    c0.d dVar2 = (c0.d) aVar;
                                    dVar2.b(mVar6, aVar7);
                                    t0VarG.u(mVar6, objM2, aVar7, new l0(dVar2, mVar6, aVar7));
                                }
                                if (objM2 != null) {
                                    if (mVar6 != null) {
                                        mVar6.t0(true);
                                        t0VarG.q(objJ, mVar6.F, arrayListH2);
                                        b.i.j.n.a(mVar6.E, new m0(arrayListH2));
                                    }
                                    ArrayList<String> arrayListN2 = t0VarG.n(arrayList11);
                                    t0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj4, arrayList11);
                                    t0VarG.c(viewGroup, objM2);
                                    t0VarG.v(viewGroup, arrayList12, arrayList11, arrayListN2, aVar4);
                                    o(arrayListH3, 0);
                                    t0VarG.x(obj4, arrayList12, arrayList11);
                                }
                            } else {
                                arrayListH2 = h(t0VarG, objJ, mVar6, arrayList12, view2);
                                arrayListH3 = h(t0VarG, objI, mVar4, arrayList11, view2);
                                o(arrayListH3, 4);
                                objM2 = t0VarG.m(objJ, objI, obj4);
                                if (mVar6 != null) {
                                    b.i.f.a aVar8 = new b.i.f.a();
                                    c0.d dVar3 = (c0.d) aVar;
                                    dVar3.b(mVar6, aVar8);
                                    t0VarG.u(mVar6, objM2, aVar8, new l0(dVar3, mVar6, aVar8));
                                }
                                if (objM2 != null) {
                                    if (mVar6 != null) {
                                        mVar6.t0(true);
                                        t0VarG.q(objJ, mVar6.F, arrayListH2);
                                        b.i.j.n.a(mVar6.E, new m0(arrayListH2));
                                    }
                                    ArrayList<String> arrayListN3 = t0VarG.n(arrayList11);
                                    t0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj4, arrayList11);
                                    t0VarG.c(viewGroup, objM2);
                                    t0VarG.v(viewGroup, arrayList12, arrayList11, arrayListN3, aVar4);
                                    o(arrayListH3, 0);
                                    t0VarG.x(obj4, arrayList12, arrayList11);
                                }
                            }
                        }
                    } else {
                        sparseArray = sparseArray2;
                        b.f.a aVar9 = aVar4;
                        i7 = i7;
                        size3 = size3;
                        m mVar9 = bVar.f1788a;
                        m mVar10 = bVar.f1791d;
                        t0 t0VarG2 = g(mVar10, mVar9);
                        if (t0VarG2 != null) {
                            boolean z7 = bVar.f1789b;
                            boolean z8 = bVar.f1792e;
                            Object objI2 = i(t0VarG2, mVar9, z7);
                            Object objJ2 = j(t0VarG2, mVar10, z8);
                            ArrayList<View> arrayList13 = new ArrayList<>();
                            ArrayList<View> arrayList14 = new ArrayList<>();
                            m mVar11 = bVar.f1788a;
                            m mVar12 = bVar.f1791d;
                            if (mVar11 != null && mVar12 != null) {
                                boolean z9 = bVar.f1789b;
                                Object objL2 = aVar9.isEmpty() ? null : l(t0VarG2, mVar11, mVar12, z9);
                                b.f.a<String, View> aVarF2 = f(t0VarG2, aVar9, objL2, bVar);
                                if (aVar9.isEmpty()) {
                                    obj2 = null;
                                } else {
                                    arrayList13.addAll(aVarF2.values());
                                    obj2 = objL2;
                                }
                                if (objI2 == null && objJ2 == null && obj2 == null) {
                                    aVar9 = aVar9;
                                } else {
                                    mVar9 = mVar9;
                                    c(mVar11, mVar12, z9, aVarF2, true);
                                    if (obj2 != null) {
                                        rect = new Rect();
                                        t0VarG2.w(obj2, view2, arrayList13);
                                        obj3 = obj2;
                                        aVar2 = aVar9;
                                        z2 = z9;
                                        mVar2 = mVar12;
                                        mVar3 = mVar11;
                                        arrayList4 = arrayList14;
                                        n(t0VarG2, obj3, objJ2, aVarF2, bVar.f1792e, bVar.f);
                                        if (objI2 != null) {
                                            t0VarG2.s(objI2, rect);
                                        }
                                    } else {
                                        obj3 = obj2;
                                        aVar2 = aVar9;
                                        z2 = z9;
                                        mVar2 = mVar12;
                                        mVar3 = mVar11;
                                        arrayList4 = arrayList14;
                                        rect = null;
                                    }
                                    aVar9 = aVar2;
                                    arrayList3 = arrayList13;
                                    mVar10 = mVar10;
                                    b.i.j.n.a(viewGroup, new q0(t0VarG2, aVar2, obj3, bVar, arrayList4, view2, mVar3, mVar2, z2, arrayList3, objI2, rect));
                                    obj = obj3;
                                }
                                if (objI2 == null || obj != null || objJ2 != null) {
                                    ArrayList<View> arrayList15 = arrayList3;
                                    mVar = mVar10;
                                    arrayListH = h(t0VarG2, objJ2, mVar, arrayList15, view2);
                                    if (arrayListH != null || arrayListH.isEmpty()) {
                                        objJ2 = null;
                                    }
                                    t0VarG2.a(objI2, view2);
                                    objM = t0VarG2.m(objJ2, objI2, obj);
                                    if (mVar != null && arrayListH != null && (arrayListH.size() > 0 || arrayList15.size() > 0)) {
                                        b.i.f.a aVar10 = new b.i.f.a();
                                        c0.d dVar4 = (c0.d) aVar;
                                        dVar4.b(mVar, aVar10);
                                        t0VarG2.u(mVar, objM, aVar10, new n0(dVar4, mVar, aVar10));
                                    }
                                    if (objM != null) {
                                        ArrayList<View> arrayList16 = new ArrayList<>();
                                        t0VarG2.r(objM, objI2, arrayList16, objJ2, arrayListH, obj, arrayList4);
                                        b.i.j.n.a(viewGroup, new o0(objI2, t0VarG2, view2, mVar9, arrayList4, arrayList16, arrayListH, objJ2));
                                        ArrayList<View> arrayList17 = arrayList4;
                                        b.f.a aVar11 = aVar9;
                                        b.i.j.n.a(viewGroup, new u0(t0VarG2, arrayList17, aVar11));
                                        t0VarG2.c(viewGroup, objM);
                                        b.i.j.n.a(viewGroup, new v0(t0VarG2, arrayList17, aVar11));
                                    }
                                }
                            }
                            arrayList4 = arrayList14;
                            arrayList3 = arrayList13;
                            obj = null;
                            if (objI2 == null) {
                                ArrayList<View> arrayList18 = arrayList3;
                                mVar = mVar10;
                                arrayListH = h(t0VarG2, objJ2, mVar, arrayList18, view2);
                                if (arrayListH != null) {
                                    objJ2 = null;
                                } else {
                                    objJ2 = null;
                                }
                                t0VarG2.a(objI2, view2);
                                objM = t0VarG2.m(objJ2, objI2, obj);
                                if (mVar != null) {
                                    b.i.f.a aVar12 = new b.i.f.a();
                                    c0.d dVar5 = (c0.d) aVar;
                                    dVar5.b(mVar, aVar12);
                                    t0VarG2.u(mVar, objM, aVar12, new n0(dVar5, mVar, aVar12));
                                }
                                if (objM != null) {
                                    ArrayList<View> arrayList19 = new ArrayList<>();
                                    t0VarG2.r(objM, objI2, arrayList19, objJ2, arrayListH, obj, arrayList4);
                                    b.i.j.n.a(viewGroup, new o0(objI2, t0VarG2, view2, mVar9, arrayList4, arrayList19, arrayListH, objJ2));
                                    ArrayList<View> arrayList110 = arrayList4;
                                    b.f.a aVar13 = aVar9;
                                    b.i.j.n.a(viewGroup, new u0(t0VarG2, arrayList110, aVar13));
                                    t0VarG2.c(viewGroup, objM);
                                    b.i.j.n.a(viewGroup, new v0(t0VarG2, arrayList110, aVar13));
                                }
                            } else {
                                ArrayList<View> arrayList111 = arrayList3;
                                mVar = mVar10;
                                arrayListH = h(t0VarG2, objJ2, mVar, arrayList111, view2);
                                if (arrayListH != null) {
                                    objJ2 = null;
                                } else {
                                    objJ2 = null;
                                }
                                t0VarG2.a(objI2, view2);
                                objM = t0VarG2.m(objJ2, objI2, obj);
                                if (mVar != null) {
                                    b.i.f.a aVar14 = new b.i.f.a();
                                    c0.d dVar6 = (c0.d) aVar;
                                    dVar6.b(mVar, aVar14);
                                    t0VarG2.u(mVar, objM, aVar14, new n0(dVar6, mVar, aVar14));
                                }
                                if (objM != null) {
                                    ArrayList<View> arrayList112 = new ArrayList<>();
                                    t0VarG2.r(objM, objI2, arrayList112, objJ2, arrayListH, obj, arrayList4);
                                    b.i.j.n.a(viewGroup, new o0(objI2, t0VarG2, view2, mVar9, arrayList4, arrayList112, arrayListH, objJ2));
                                    ArrayList<View> arrayList113 = arrayList4;
                                    b.f.a aVar15 = aVar9;
                                    b.i.j.n.a(viewGroup, new u0(t0VarG2, arrayList113, aVar15));
                                    t0VarG2.c(viewGroup, objM);
                                    b.i.j.n.a(viewGroup, new v0(t0VarG2, arrayList113, aVar15));
                                }
                            }
                        }
                    }
                    i7 = i7;
                    size3 = size3;
                }
                i7++;
                arrayList7 = arrayList;
                arrayList8 = arrayList2;
                i4 = i2;
                z3 = z;
                size3 = size3;
                sparseArray2 = sparseArray;
                i3 = 0;
            }
        }
    }
}
