package b.w;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f2169a = new b.w.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadLocal<WeakReference<b.f.a<ViewGroup, ArrayList<h>>>> f2170b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ArrayList<ViewGroup> f2171c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f2172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ViewGroup f2173c;

        /* JADX INFO: renamed from: b.w.l$a$a, reason: collision with other inner class name */
        public class C0050a extends k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b.f.a f2174a;

            public C0050a(b.f.a aVar) {
                this.f2174a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // b.w.h.d
            public void e(h hVar) {
                ((ArrayList) this.f2174a.get(a.this.f2173c)).remove(hVar);
                hVar.v(this);
            }
        }

        public a(h hVar, ViewGroup viewGroup) {
            this.f2172b = hVar;
            this.f2173c = viewGroup;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x021a  */
        /* JADX WARN: Code duplicated, block: B:105:0x0228  */
        /* JADX WARN: Code duplicated, block: B:109:0x0247  */
        /* JADX WARN: Code duplicated, block: B:139:0x01f4 A[EDGE_INSN: B:139:0x01f4->B:93:0x01f4 BREAK  A[LOOP:1: B:19:0x009a->B:92:0x01ea], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x005c  */
        /* JADX WARN: Code duplicated, block: B:177:0x0212 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x0066 A[LOOP:0: B:15:0x0060->B:17:0x0066, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:180:0x0233 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x009f  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:30:0x00af  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:47:0x0104  */
        /* JADX WARN: Code duplicated, block: B:50:0x0112  */
        /* JADX WARN: Code duplicated, block: B:52:0x011e  */
        /* JADX WARN: Code duplicated, block: B:65:0x0166  */
        /* JADX WARN: Code duplicated, block: B:67:0x0170  */
        /* JADX WARN: Code duplicated, block: B:80:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:83:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:96:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:98:0x0207  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ArrayList arrayList;
            int i;
            h hVar;
            q qVar;
            q qVar2;
            b.f.a aVar;
            b.f.a aVar2;
            int i2;
            int[] iArr;
            int i3;
            int i4;
            b.f.a<Animator, h.b> aVarO;
            int i5;
            Animator animatorH;
            h.b orDefault;
            p pVar;
            p pVar2;
            int i6;
            q qVar3;
            int i7;
            View view;
            p pVar3;
            b.f.a<String, View> aVar3;
            int i8;
            int i9;
            View viewL;
            View view2;
            SparseArray<View> sparseArray;
            int size;
            int i10;
            View viewValueAt;
            View view3;
            b.f.e<View> eVar;
            int iH;
            int i11;
            View viewI;
            q qVar4;
            Iterator it;
            this.f2173c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2173c.removeOnAttachStateChangeListener(this);
            int i12 = 1;
            if (!l.f2171c.remove(this.f2173c)) {
                return true;
            }
            b.f.a<ViewGroup, ArrayList<h>> aVarB = l.b();
            ArrayList<h> arrayList2 = aVarB.get(this.f2173c);
            boolean z = false;
            if (arrayList2 != null) {
                arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
                arrayList2.add(this.f2172b);
                this.f2172b.a(new C0050a(aVarB));
                i = 0;
                this.f2172b.h(this.f2173c, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).x(this.f2173c);
                    }
                }
                hVar = this.f2172b;
                ViewGroup viewGroup = this.f2173c;
                Objects.requireNonNull(hVar);
                hVar.l = new ArrayList<>();
                hVar.m = new ArrayList<>();
                qVar = hVar.h;
                qVar2 = hVar.i;
                aVar = new b.f.a(qVar.f2184a);
                aVar2 = new b.f.a(qVar2.f2184a);
                i2 = 0;
                while (true) {
                    iArr = hVar.k;
                    if (i2 < iArr.length) {
                        break;
                    }
                    i6 = iArr[i2];
                    if (i6 != i12) {
                        qVar3 = qVar;
                        i7 = aVar.f1180d;
                        while (true) {
                            i7--;
                            if (i7 >= 0) {
                                view = (View) aVar.h(i7);
                                if (view == null && hVar.s(view) && (pVar3 = (p) aVar2.remove(view)) != null && hVar.s(pVar3.f2182b)) {
                                    hVar.l.add((p) aVar.j(i7));
                                    hVar.m.add(pVar3);
                                }
                            }
                        }
                    } else if (i6 != 2) {
                        qVar3 = qVar;
                        aVar3 = qVar3.f2187d;
                        b.f.a<String, View> aVar4 = qVar2.f2187d;
                        i8 = aVar3.f1180d;
                        for (i9 = 0; i9 < i8; i9++) {
                            viewL = aVar3.l(i9);
                            if (viewL == null && hVar.s(viewL) && (view2 = aVar4.get(aVar3.h(i9))) != null && hVar.s(view2)) {
                                p pVar4 = (p) aVar.getOrDefault(viewL, null);
                                p pVar5 = (p) aVar2.getOrDefault(view2, null);
                                if (pVar4 != null && pVar5 != null) {
                                    hVar.l.add(pVar4);
                                    hVar.m.add(pVar5);
                                    aVar.remove(viewL);
                                    aVar2.remove(view2);
                                }
                            }
                        }
                    } else if (i6 != 3) {
                        if (i6 == 4) {
                            eVar = qVar.f2186c;
                            b.f.e<View> eVar2 = qVar2.f2186c;
                            iH = eVar.h();
                            i11 = i;
                            while (i11 < iH) {
                                viewI = eVar.i(i11);
                                if (viewI == null && hVar.s(viewI)) {
                                    if (eVar.f1154b) {
                                        eVar.d();
                                    }
                                    qVar4 = qVar;
                                    View viewE = eVar2.e(eVar.f1155c[i11]);
                                    if (viewE != null && hVar.s(viewE)) {
                                        p pVar6 = (p) aVar.getOrDefault(viewI, z);
                                        p pVar7 = (p) aVar2.getOrDefault(viewE, z);
                                        if (pVar6 != null && pVar7 != null) {
                                            hVar.l.add(pVar6);
                                            hVar.m.add(pVar7);
                                            aVar.remove(viewI);
                                            aVar2.remove(viewE);
                                        }
                                    }
                                } else {
                                    qVar4 = qVar;
                                }
                                i11++;
                                qVar = qVar4;
                                z = false;
                            }
                        }
                        qVar3 = qVar;
                    } else {
                        qVar3 = qVar;
                        sparseArray = qVar3.f2185b;
                        SparseArray<View> sparseArray2 = qVar2.f2185b;
                        size = sparseArray.size();
                        for (i10 = 0; i10 < size; i10++) {
                            viewValueAt = sparseArray.valueAt(i10);
                            if (viewValueAt == null && hVar.s(viewValueAt) && (view3 = sparseArray2.get(sparseArray.keyAt(i10))) != null && hVar.s(view3)) {
                                p pVar8 = (p) aVar.getOrDefault(viewValueAt, null);
                                p pVar9 = (p) aVar2.getOrDefault(view3, null);
                                if (pVar8 != null && pVar9 != null) {
                                    hVar.l.add(pVar8);
                                    hVar.m.add(pVar9);
                                    aVar.remove(viewValueAt);
                                    aVar2.remove(view3);
                                }
                            }
                        }
                    }
                    i2++;
                    qVar = qVar3;
                    i12 = 1;
                    z = false;
                    i = 0;
                }
                for (i3 = 0; i3 < aVar.f1180d; i3++) {
                    pVar2 = (p) aVar.l(i3);
                    if (hVar.s(pVar2.f2182b)) {
                        hVar.l.add(pVar2);
                        hVar.m.add(null);
                    }
                }
                for (i4 = 0; i4 < aVar2.f1180d; i4++) {
                    pVar = (p) aVar2.l(i4);
                    if (hVar.s(pVar.f2182b)) {
                        hVar.m.add(pVar);
                        hVar.l.add(null);
                    }
                }
                aVarO = h.o();
                int i13 = aVarO.f1180d;
                y yVar = s.f2189a;
                b0 b0Var = new b0(viewGroup);
                for (i5 = i13 - 1; i5 >= 0; i5--) {
                    animatorH = aVarO.h(i5);
                    if (animatorH == null && (orDefault = aVarO.getOrDefault(animatorH, null)) != null && orDefault.f2161a != null && b0Var.equals(orDefault.f2164d)) {
                        p pVar10 = orDefault.f2163c;
                        View view4 = orDefault.f2161a;
                        p pVarQ = hVar.q(view4, true);
                        p pVarN = hVar.n(view4, true);
                        if (pVarQ == null && pVarN == null) {
                            pVarN = hVar.i.f2184a.get(view4);
                        }
                        if (!(pVarQ == null && pVarN == null) && orDefault.f2165e.r(pVar10, pVarN)) {
                            if (animatorH.isRunning() || animatorH.isStarted()) {
                                animatorH.cancel();
                            } else {
                                aVarO.remove(animatorH);
                            }
                        }
                    }
                }
                hVar.l(viewGroup, hVar.h, hVar.i, hVar.l, hVar.m);
                hVar.y();
                return true;
            }
            arrayList2 = new ArrayList<>();
            aVarB.put(this.f2173c, arrayList2);
            arrayList2.add(this.f2172b);
            this.f2172b.a(new C0050a(aVarB));
            i = 0;
            this.f2172b.h(this.f2173c, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((h) it.next()).x(this.f2173c);
                }
            }
            hVar = this.f2172b;
            ViewGroup viewGroup2 = this.f2173c;
            Objects.requireNonNull(hVar);
            hVar.l = new ArrayList<>();
            hVar.m = new ArrayList<>();
            qVar = hVar.h;
            qVar2 = hVar.i;
            aVar = new b.f.a(qVar.f2184a);
            aVar2 = new b.f.a(qVar2.f2184a);
            i2 = 0;
            while (true) {
                iArr = hVar.k;
                if (i2 < iArr.length) {
                    break;
                    break;
                }
                i6 = iArr[i2];
                if (i6 != i12) {
                    qVar3 = qVar;
                    i7 = aVar.f1180d;
                    while (true) {
                        i7--;
                        if (i7 >= 0) {
                            view = (View) aVar.h(i7);
                            if (view == null) {
                            }
                        }
                    }
                } else if (i6 != 2) {
                    qVar3 = qVar;
                    aVar3 = qVar3.f2187d;
                    b.f.a<String, View> aVar5 = qVar2.f2187d;
                    i8 = aVar3.f1180d;
                    while (i9 < i8) {
                        viewL = aVar3.l(i9);
                        if (viewL == null) {
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        eVar = qVar.f2186c;
                        b.f.e<View> eVar3 = qVar2.f2186c;
                        iH = eVar.h();
                        i11 = i;
                        while (i11 < iH) {
                            viewI = eVar.i(i11);
                            if (viewI == null) {
                                qVar4 = qVar;
                            } else {
                                qVar4 = qVar;
                            }
                            i11++;
                            qVar = qVar4;
                            z = false;
                        }
                    }
                    qVar3 = qVar;
                } else {
                    qVar3 = qVar;
                    sparseArray = qVar3.f2185b;
                    SparseArray<View> sparseArray3 = qVar2.f2185b;
                    size = sparseArray.size();
                    while (i10 < size) {
                        viewValueAt = sparseArray.valueAt(i10);
                        if (viewValueAt == null) {
                        }
                    }
                }
                i2++;
                qVar = qVar3;
                i12 = 1;
                z = false;
                i = 0;
            }
            while (i3 < aVar.f1180d) {
                pVar2 = (p) aVar.l(i3);
                if (hVar.s(pVar2.f2182b)) {
                    hVar.l.add(pVar2);
                    hVar.m.add(null);
                }
            }
            while (i4 < aVar2.f1180d) {
                pVar = (p) aVar2.l(i4);
                if (hVar.s(pVar.f2182b)) {
                    hVar.m.add(pVar);
                    hVar.l.add(null);
                }
            }
            aVarO = h.o();
            int i14 = aVarO.f1180d;
            y yVar2 = s.f2189a;
            b0 b0Var2 = new b0(viewGroup2);
            while (i5 >= 0) {
                animatorH = aVarO.h(i5);
                if (animatorH == null) {
                }
            }
            hVar.l(viewGroup2, hVar.h, hVar.i, hVar.l, hVar.m);
            hVar.y();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f2173c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2173c.removeOnAttachStateChangeListener(this);
            l.f2171c.remove(this.f2173c);
            ArrayList<h> arrayList = l.b().get(this.f2173c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<h> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().x(this.f2173c);
                }
            }
            this.f2172b.i(true);
        }
    }

    public static void a(ViewGroup viewGroup, h hVar) {
        if (f2171c.contains(viewGroup)) {
            return;
        }
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        if (viewGroup.isLaidOut()) {
            f2171c.add(viewGroup);
            if (hVar == null) {
                hVar = f2169a;
            }
            h hVarClone = hVar.clone();
            ArrayList<h> orDefault = b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<h> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().u(viewGroup);
                }
            }
            if (hVarClone != null) {
                hVarClone.h(viewGroup, true);
            }
            if (((g) viewGroup.getTag(R.id.transition_current_scene)) != null) {
                throw null;
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (hVarClone != null) {
                a aVar = new a(hVarClone, viewGroup);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    public static b.f.a<ViewGroup, ArrayList<h>> b() {
        b.f.a<ViewGroup, ArrayList<h>> aVar;
        WeakReference<b.f.a<ViewGroup, ArrayList<h>>> weakReference = f2170b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        b.f.a<ViewGroup, ArrayList<h>> aVar2 = new b.f.a<>();
        f2170b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
