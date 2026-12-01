package b.w;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import b.m.b.t0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class d extends t0 {

    public class a extends h.c {
        public a(d dVar, Rect rect) {
        }
    }

    public class b implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2151b;

        public b(d dVar, View view, ArrayList arrayList) {
            this.f2150a = view;
            this.f2151b = arrayList;
        }

        @Override // b.w.h.d
        public void a(h hVar) {
        }

        @Override // b.w.h.d
        public void b(h hVar) {
        }

        @Override // b.w.h.d
        public void c(h hVar) {
        }

        @Override // b.w.h.d
        public void d(h hVar) {
        }

        @Override // b.w.h.d
        public void e(h hVar) {
            hVar.v(this);
            this.f2150a.setVisibility(8);
            int size = this.f2151b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f2151b.get(i)).setVisibility(0);
            }
        }
    }

    public class c extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f2152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f2154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f2156e;
        public final /* synthetic */ ArrayList f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f2152a = obj;
            this.f2153b = arrayList;
            this.f2154c = obj2;
            this.f2155d = arrayList2;
            this.f2156e = obj3;
            this.f = arrayList3;
        }

        @Override // b.w.k, b.w.h.d
        public void a(h hVar) {
            Object obj = this.f2152a;
            if (obj != null) {
                d.this.p(obj, this.f2153b, null);
            }
            Object obj2 = this.f2154c;
            if (obj2 != null) {
                d.this.p(obj2, this.f2155d, null);
            }
            Object obj3 = this.f2156e;
            if (obj3 != null) {
                d.this.p(obj3, this.f, null);
            }
        }

        @Override // b.w.h.d
        public void e(h hVar) {
            hVar.v(this);
        }
    }

    /* JADX INFO: renamed from: b.w.d$d, reason: collision with other inner class name */
    public class C0049d extends h.c {
        public C0049d(d dVar, Rect rect) {
        }
    }

    public static boolean z(h hVar) {
        return (t0.k(hVar.f) && t0.k(null) && t0.k(null)) ? false : true;
    }

    @Override // b.m.b.t0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((h) obj).b(view);
        }
    }

    @Override // b.m.b.t0
    public void b(Object obj, ArrayList<View> arrayList) {
        h hVar = (h) obj;
        if (hVar == null) {
            return;
        }
        int i = 0;
        if (hVar instanceof n) {
            n nVar = (n) hVar;
            int size = nVar.y.size();
            while (i < size) {
                b(nVar.I(i), arrayList);
                i++;
            }
            return;
        }
        if (z(hVar) || !t0.k(hVar.g)) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            hVar.b(arrayList.get(i));
            i++;
        }
    }

    @Override // b.m.b.t0
    public void c(ViewGroup viewGroup, Object obj) {
        l.a(viewGroup, (h) obj);
    }

    @Override // b.m.b.t0
    public boolean e(Object obj) {
        return obj instanceof h;
    }

    @Override // b.m.b.t0
    public Object g(Object obj) {
        if (obj != null) {
            return ((h) obj).clone();
        }
        return null;
    }

    @Override // b.m.b.t0
    public Object l(Object obj, Object obj2, Object obj3) {
        h hVar = (h) obj;
        h hVar2 = (h) obj2;
        h hVar3 = (h) obj3;
        if (hVar != null && hVar2 != null) {
            n nVar = new n();
            nVar.H(hVar);
            nVar.H(hVar2);
            nVar.L(1);
            hVar = nVar;
        } else if (hVar == null) {
            hVar = hVar2 != null ? hVar2 : null;
        }
        if (hVar3 == null) {
            return hVar;
        }
        n nVar2 = new n();
        if (hVar != null) {
            nVar2.H(hVar);
        }
        nVar2.H(hVar3);
        return nVar2;
    }

    @Override // b.m.b.t0
    public Object m(Object obj, Object obj2, Object obj3) {
        n nVar = new n();
        if (obj != null) {
            nVar.H((h) obj);
        }
        if (obj2 != null) {
            nVar.H((h) obj2);
        }
        if (obj3 != null) {
            nVar.H((h) obj3);
        }
        return nVar;
    }

    @Override // b.m.b.t0
    public void o(Object obj, View view) {
        if (obj != null) {
            ((h) obj).w(view);
        }
    }

    @Override // b.m.b.t0
    public void p(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        h hVar = (h) obj;
        int i = 0;
        if (hVar instanceof n) {
            n nVar = (n) hVar;
            int size = nVar.y.size();
            while (i < size) {
                p(nVar.I(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (z(hVar)) {
            return;
        }
        ArrayList<View> arrayList3 = hVar.g;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size2) {
            hVar.b(arrayList2.get(i));
            i++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                hVar.w(arrayList.get(size3));
            }
        }
    }

    @Override // b.m.b.t0
    public void q(Object obj, View view, ArrayList<View> arrayList) {
        ((h) obj).a(new b(this, view, arrayList));
    }

    @Override // b.m.b.t0
    public void r(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((h) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // b.m.b.t0
    public void s(Object obj, Rect rect) {
        if (obj != null) {
            ((h) obj).A(new C0049d(this, rect));
        }
    }

    @Override // b.m.b.t0
    public void t(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            j(view, rect);
            ((h) obj).A(new a(this, rect));
        }
    }

    @Override // b.m.b.t0
    public void w(Object obj, View view, ArrayList<View> arrayList) {
        n nVar = (n) obj;
        ArrayList<View> arrayList2 = nVar.g;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            t0.d(arrayList2, arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(nVar, arrayList);
    }

    @Override // b.m.b.t0
    public void x(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        n nVar = (n) obj;
        if (nVar != null) {
            nVar.g.clear();
            nVar.g.addAll(arrayList2);
            p(nVar, arrayList, arrayList2);
        }
    }

    @Override // b.m.b.t0
    public Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        n nVar = new n();
        nVar.H((h) obj);
        return nVar;
    }
}
