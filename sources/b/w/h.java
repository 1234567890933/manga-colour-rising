package b.w;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Cloneable {
    public static final int[] v = {2, 1, 3, 4};
    public static final e w = new a();
    public static ThreadLocal<b.f.a<Animator, b>> x = new ThreadLocal<>();
    public ArrayList<p> l;
    public ArrayList<p> m;
    public c t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2157b = getClass().getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2158c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2159d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f2160e = null;
    public ArrayList<Integer> f = new ArrayList<>();
    public ArrayList<View> g = new ArrayList<>();
    public q h = new q();
    public q i = new q();
    public n j = null;
    public int[] k = v;
    public ArrayList<Animator> n = new ArrayList<>();
    public int o = 0;
    public boolean p = false;
    public boolean q = false;
    public ArrayList<d> r = null;
    public ArrayList<Animator> s = new ArrayList<>();
    public e u = w;

    public static class a extends e {
        @Override // b.w.e
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f2161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p f2163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c0 f2164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public h f2165e;

        public b(View view, String str, h hVar, c0 c0Var, p pVar) {
            this.f2161a = view;
            this.f2162b = str;
            this.f2163c = pVar;
            this.f2164d = c0Var;
            this.f2165e = hVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a(h hVar);

        void b(h hVar);

        void c(h hVar);

        void d(h hVar);

        void e(h hVar);
    }

    public static void c(q qVar, View view, p pVar) {
        qVar.f2184a.put(view, pVar);
        int id = view.getId();
        if (id >= 0) {
            if (qVar.f2185b.indexOfKey(id) >= 0) {
                qVar.f2185b.put(id, null);
            } else {
                qVar.f2185b.put(id, view);
            }
        }
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (qVar.f2187d.e(transitionName) >= 0) {
                qVar.f2187d.put(transitionName, null);
            } else {
                qVar.f2187d.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                b.f.e<View> eVar = qVar.f2186c;
                if (eVar.f1154b) {
                    eVar.d();
                }
                if (b.f.d.b(eVar.f1155c, eVar.f1157e, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    qVar.f2186c.g(itemIdAtPosition, view);
                    return;
                }
                View viewE = qVar.f2186c.e(itemIdAtPosition);
                if (viewE != null) {
                    viewE.setHasTransientState(false);
                    qVar.f2186c.g(itemIdAtPosition, null);
                }
            }
        }
    }

    public static b.f.a<Animator, b> o() {
        b.f.a<Animator, b> aVar = x.get();
        if (aVar != null) {
            return aVar;
        }
        b.f.a<Animator, b> aVar2 = new b.f.a<>();
        x.set(aVar2);
        return aVar2;
    }

    public static boolean t(p pVar, p pVar2, String str) {
        Object obj = pVar.f2181a.get(str);
        Object obj2 = pVar2.f2181a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    public void A(c cVar) {
        this.t = cVar;
    }

    public h B(TimeInterpolator timeInterpolator) {
        this.f2160e = timeInterpolator;
        return this;
    }

    public void C(e eVar) {
        if (eVar == null) {
            eVar = w;
        }
        this.u = eVar;
    }

    public void D(m mVar) {
    }

    public h E(long j) {
        this.f2158c = j;
        return this;
    }

    public void F() {
        if (this.o == 0) {
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((d) arrayList2.get(i)).a(this);
                }
            }
            this.q = false;
        }
        this.o++;
    }

    public String G(String str) {
        StringBuilder sbJ = c.a.a.a.a.j(str);
        sbJ.append(getClass().getSimpleName());
        sbJ.append("@");
        sbJ.append(Integer.toHexString(hashCode()));
        sbJ.append(": ");
        String string = sbJ.toString();
        if (this.f2159d != -1) {
            string = string + "dur(" + this.f2159d + ") ";
        }
        if (this.f2158c != -1) {
            string = string + "dly(" + this.f2158c + ") ";
        }
        if (this.f2160e != null) {
            string = string + "interp(" + this.f2160e + ") ";
        }
        if (this.f.size() <= 0 && this.g.size() <= 0) {
            return string;
        }
        String strD = c.a.a.a.a.d(string, "tgts(");
        if (this.f.size() > 0) {
            for (int i = 0; i < this.f.size(); i++) {
                if (i > 0) {
                    strD = c.a.a.a.a.d(strD, ", ");
                }
                StringBuilder sbJ2 = c.a.a.a.a.j(strD);
                sbJ2.append(this.f.get(i));
                strD = sbJ2.toString();
            }
        }
        if (this.g.size() > 0) {
            for (int i2 = 0; i2 < this.g.size(); i2++) {
                if (i2 > 0) {
                    strD = c.a.a.a.a.d(strD, ", ");
                }
                StringBuilder sbJ3 = c.a.a.a.a.j(strD);
                sbJ3.append(this.g.get(i2));
                strD = sbJ3.toString();
            }
        }
        return c.a.a.a.a.d(strD, ")");
    }

    public h a(d dVar) {
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(dVar);
        return this;
    }

    public h b(View view) {
        this.g.add(view);
        return this;
    }

    public abstract void d(p pVar);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            p pVar = new p(view);
            if (z) {
                g(pVar);
            } else {
                d(pVar);
            }
            pVar.f2183c.add(this);
            f(pVar);
            c(z ? this.h : this.i, view, pVar);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z);
            }
        }
    }

    public void f(p pVar) {
    }

    public abstract void g(p pVar);

    public void h(ViewGroup viewGroup, boolean z) {
        i(z);
        if (this.f.size() <= 0 && this.g.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(this.f.get(i).intValue());
            if (viewFindViewById != null) {
                p pVar = new p(viewFindViewById);
                if (z) {
                    g(pVar);
                } else {
                    d(pVar);
                }
                pVar.f2183c.add(this);
                f(pVar);
                c(z ? this.h : this.i, viewFindViewById, pVar);
            }
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            View view = this.g.get(i2);
            p pVar2 = new p(view);
            if (z) {
                g(pVar2);
            } else {
                d(pVar2);
            }
            pVar2.f2183c.add(this);
            f(pVar2);
            c(z ? this.h : this.i, view, pVar2);
        }
    }

    public void i(boolean z) {
        q qVar;
        if (z) {
            this.h.f2184a.clear();
            this.h.f2185b.clear();
            qVar = this.h;
        } else {
            this.i.f2184a.clear();
            this.i.f2185b.clear();
            qVar = this.i;
        }
        qVar.f2186c.b();
    }

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.s = new ArrayList<>();
            hVar.h = new q();
            hVar.i = new q();
            hVar.l = null;
            hVar.m = null;
            return hVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, p pVar, p pVar2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    public void l(ViewGroup viewGroup, q qVar, q qVar2, ArrayList<p> arrayList, ArrayList<p> arrayList2) {
        Animator animatorK;
        int i;
        View view;
        Animator animator;
        p pVar;
        Animator animator2;
        p pVar2;
        b.f.a<Animator, b> aVarO = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            p pVar3 = arrayList.get(i2);
            p pVar4 = arrayList2.get(i2);
            if (pVar3 != null && !pVar3.f2183c.contains(this)) {
                pVar3 = null;
            }
            if (pVar4 != null && !pVar4.f2183c.contains(this)) {
                pVar4 = null;
            }
            if (pVar3 == null && pVar4 == null) {
                i = size;
            } else if (!(pVar3 == null || pVar4 == null || r(pVar3, pVar4)) || (animatorK = k(viewGroup, pVar3, pVar4)) == null) {
                i = size;
            } else {
                if (pVar4 != null) {
                    View view2 = pVar4.f2182b;
                    String[] strArrP = p();
                    if (strArrP != null && strArrP.length > 0) {
                        pVar2 = new p(view2);
                        p pVar5 = qVar2.f2184a.get(view2);
                        if (pVar5 != null) {
                            int i3 = 0;
                            while (i3 < strArrP.length) {
                                pVar2.f2181a.put(strArrP[i3], pVar5.f2181a.get(strArrP[i3]));
                                i3++;
                                animatorK = animatorK;
                                size = size;
                                pVar5 = pVar5;
                            }
                        }
                        Animator animator3 = animatorK;
                        i = size;
                        int i4 = aVarO.f1180d;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= i4) {
                                animator2 = animator3;
                                break;
                            }
                            b bVar = aVarO.get(aVarO.h(i5));
                            if (bVar.f2163c != null && bVar.f2161a == view2 && bVar.f2162b.equals(this.f2157b) && bVar.f2163c.equals(pVar2)) {
                                animator2 = null;
                                break;
                            }
                            i5++;
                        }
                    } else {
                        i = size;
                        animator2 = animatorK;
                        pVar2 = null;
                    }
                    view = view2;
                    animator = animator2;
                    pVar = pVar2;
                } else {
                    i = size;
                    view = pVar3.f2182b;
                    animator = animatorK;
                    pVar = null;
                }
                if (animator != null) {
                    String str = this.f2157b;
                    y yVar = s.f2189a;
                    aVarO.put(animator, new b(view, str, this, new b0(viewGroup), pVar));
                    this.s.add(animator);
                }
            }
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator4 = this.s.get(sparseIntArray.keyAt(i6));
                animator4.setStartDelay(animator4.getStartDelay() + (((long) sparseIntArray.valueAt(i6)) - Long.MAX_VALUE));
            }
        }
    }

    public void m() {
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).e(this);
                }
            }
            for (int i3 = 0; i3 < this.h.f2186c.h(); i3++) {
                View viewI = this.h.f2186c.i(i3);
                if (viewI != null) {
                    AtomicInteger atomicInteger = b.i.j.p.f1567a;
                    viewI.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < this.i.f2186c.h(); i4++) {
                View viewI2 = this.i.f2186c.i(i4);
                if (viewI2 != null) {
                    AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                    viewI2.setHasTransientState(false);
                }
            }
            this.q = true;
        }
    }

    public p n(View view, boolean z) {
        n nVar = this.j;
        if (nVar != null) {
            return nVar.n(view, z);
        }
        ArrayList<p> arrayList = z ? this.l : this.m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            p pVar = arrayList.get(i2);
            if (pVar == null) {
                return null;
            }
            if (pVar.f2182b == view) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            return (z ? this.m : this.l).get(i);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    public p q(View view, boolean z) {
        n nVar = this.j;
        if (nVar != null) {
            return nVar.q(view, z);
        }
        return (z ? this.h : this.i).f2184a.getOrDefault(view, null);
    }

    public boolean r(p pVar, p pVar2) {
        if (pVar == null || pVar2 == null) {
            return false;
        }
        String[] strArrP = p();
        if (strArrP == null) {
            Iterator<String> it = pVar.f2181a.keySet().iterator();
            while (it.hasNext()) {
                if (t(pVar, pVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrP) {
            if (!t(pVar, pVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public boolean s(View view) {
        return (this.f.size() == 0 && this.g.size() == 0) || this.f.contains(Integer.valueOf(view.getId())) || this.g.contains(view);
    }

    public String toString() {
        return G("");
    }

    public void u(View view) {
        if (this.q) {
            return;
        }
        b.f.a<Animator, b> aVarO = o();
        int i = aVarO.f1180d;
        y yVar = s.f2189a;
        b0 b0Var = new b0(view);
        for (int i2 = i - 1; i2 >= 0; i2--) {
            b bVarL = aVarO.l(i2);
            if (bVarL.f2161a != null && b0Var.equals(bVarL.f2164d)) {
                aVarO.h(i2).pause();
            }
        }
        ArrayList<d> arrayList = this.r;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.r.clone();
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((d) arrayList2.get(i3)).c(this);
            }
        }
        this.p = true;
    }

    public h v(d dVar) {
        ArrayList<d> arrayList = this.r;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.r.size() == 0) {
            this.r = null;
        }
        return this;
    }

    public h w(View view) {
        this.g.remove(view);
        return this;
    }

    public void x(View view) {
        if (this.p) {
            if (!this.q) {
                b.f.a<Animator, b> aVarO = o();
                int i = aVarO.f1180d;
                y yVar = s.f2189a;
                b0 b0Var = new b0(view);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    b bVarL = aVarO.l(i2);
                    if (bVarL.f2161a != null && b0Var.equals(bVarL.f2164d)) {
                        aVarO.h(i2).resume();
                    }
                }
                ArrayList<d> arrayList = this.r;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.r.clone();
                    int size = arrayList2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((d) arrayList2.get(i3)).d(this);
                    }
                }
            }
            this.p = false;
        }
    }

    public void y() {
        F();
        b.f.a<Animator, b> aVarO = o();
        for (Animator animator : this.s) {
            if (aVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new i(this, aVarO));
                    long j = this.f2159d;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.f2158c;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f2160e;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j(this));
                    animator.start();
                }
            }
        }
        this.s.clear();
        m();
    }

    public h z(long j) {
        this.f2159d = j;
        return this;
    }
}
