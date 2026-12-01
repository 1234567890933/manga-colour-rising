package b.m.b;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<d> f1834b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<d> f1835c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1836d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1837e = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f1838b;

        public a(c cVar) {
            this.f1838b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f1834b.contains(this.f1838b)) {
                c cVar = this.f1838b;
                cVar.f1842a.d(cVar.f1844c.F);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f1840b;

        public b(c cVar) {
            this.f1840b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.this.f1834b.remove(this.f1840b);
            y0.this.f1835c.remove(this.f1840b);
        }
    }

    public static class c extends d {
        public final i0 h;

        public c(d.c cVar, d.b bVar, i0 i0Var, b.i.f.a aVar) {
            super(cVar, bVar, i0Var.f1723c, aVar);
            this.h = i0Var;
        }

        @Override // b.m.b.y0.d
        public void b() {
            super.b();
            this.h.k();
        }

        @Override // b.m.b.y0.d
        public void d() {
            if (this.f1843b == d.b.ADDING) {
                m mVar = this.h.f1723c;
                View viewFindFocus = mVar.F.findFocus();
                if (viewFindFocus != null) {
                    mVar.f().o = viewFindFocus;
                    if (c0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + mVar);
                    }
                }
                View viewN0 = this.f1844c.n0();
                if (viewN0.getParent() == null) {
                    this.h.b();
                    viewN0.setAlpha(0.0f);
                }
                if (viewN0.getAlpha() == 0.0f && viewN0.getVisibility() == 0) {
                    viewN0.setVisibility(4);
                }
                m.b bVar = mVar.I;
                viewN0.setAlpha(bVar == null ? 1.0f : bVar.n);
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f1842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f1843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m f1844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Runnable> f1845d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final HashSet<b.i.f.a> f1846e = new HashSet<>();
        public boolean f = false;
        public boolean g = false;

        public class a implements b.i.f.a.InterfaceC0026a {
            public a() {
            }

            @Override // b.i.f.a.InterfaceC0026a
            public void a() {
                d.this.a();
            }
        }

        public enum b {
            NONE,
            ADDING,
            REMOVING
        }

        public enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static c f(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException(c.a.a.a.a.r("Unknown visibility ", i));
            }

            public static c g(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : f(view.getVisibility());
            }

            public void d(View view) {
                int i;
                int iOrdinal = ordinal();
                if (iOrdinal == 0) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (c0.N(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (iOrdinal == 1) {
                    if (c0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    i = 0;
                } else if (iOrdinal == 2) {
                    if (c0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    i = 8;
                } else {
                    if (iOrdinal != 3) {
                        return;
                    }
                    if (c0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                    }
                    i = 4;
                }
                view.setVisibility(i);
            }
        }

        public d(c cVar, b bVar, m mVar, b.i.f.a aVar) {
            this.f1842a = cVar;
            this.f1843b = bVar;
            this.f1844c = mVar;
            aVar.b(new a());
        }

        public final void a() {
            if (this.f) {
                return;
            }
            this.f = true;
            if (this.f1846e.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(this.f1846e).iterator();
            while (it.hasNext()) {
                ((b.i.f.a) it.next()).a();
            }
        }

        public void b() {
            if (this.g) {
                return;
            }
            if (c0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            Iterator<Runnable> it = this.f1845d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final void c(c cVar, b bVar) {
            b bVar2;
            c cVar2 = c.REMOVED;
            int iOrdinal = bVar.ordinal();
            if (iOrdinal == 0) {
                if (this.f1842a != cVar2) {
                    if (c0.N(2)) {
                        StringBuilder sbJ = c.a.a.a.a.j("SpecialEffectsController: For fragment ");
                        sbJ.append(this.f1844c);
                        sbJ.append(" mFinalState = ");
                        sbJ.append(this.f1842a);
                        sbJ.append(" -> ");
                        sbJ.append(cVar);
                        sbJ.append(". ");
                        Log.v("FragmentManager", sbJ.toString());
                    }
                    this.f1842a = cVar;
                    return;
                }
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                if (c0.N(2)) {
                    StringBuilder sbJ2 = c.a.a.a.a.j("SpecialEffectsController: For fragment ");
                    sbJ2.append(this.f1844c);
                    sbJ2.append(" mFinalState = ");
                    sbJ2.append(this.f1842a);
                    sbJ2.append(" -> REMOVED. mLifecycleImpact  = ");
                    sbJ2.append(this.f1843b);
                    sbJ2.append(" to REMOVING.");
                    Log.v("FragmentManager", sbJ2.toString());
                }
                this.f1842a = cVar2;
                bVar2 = b.REMOVING;
            } else {
                if (this.f1842a != cVar2) {
                    return;
                }
                if (c0.N(2)) {
                    StringBuilder sbJ3 = c.a.a.a.a.j("SpecialEffectsController: For fragment ");
                    sbJ3.append(this.f1844c);
                    sbJ3.append(" mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ");
                    sbJ3.append(this.f1843b);
                    sbJ3.append(" to ADDING.");
                    Log.v("FragmentManager", sbJ3.toString());
                }
                this.f1842a = c.VISIBLE;
                bVar2 = b.ADDING;
            }
            this.f1843b = bVar2;
        }

        public void d() {
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f1842a + "} {mLifecycleImpact = " + this.f1843b + "} {mFragment = " + this.f1844c + "}";
        }
    }

    public y0(ViewGroup viewGroup) {
        this.f1833a = viewGroup;
    }

    public static y0 f(ViewGroup viewGroup, c0 c0Var) {
        return g(viewGroup, c0Var.L());
    }

    public static y0 g(ViewGroup viewGroup, z0 z0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof y0) {
            return (y0) tag;
        }
        Objects.requireNonNull((c0.f) z0Var);
        b.m.b.c cVar = new b.m.b.c(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, cVar);
        return cVar;
    }

    public final void a(d.c cVar, d.b bVar, i0 i0Var) {
        synchronized (this.f1834b) {
            b.i.f.a aVar = new b.i.f.a();
            d dVarD = d(i0Var.f1723c);
            if (dVarD != null) {
                dVarD.c(cVar, bVar);
                return;
            }
            c cVar2 = new c(cVar, bVar, i0Var, aVar);
            this.f1834b.add(cVar2);
            cVar2.f1845d.add(new a(cVar2));
            cVar2.f1845d.add(new b(cVar2));
        }
    }

    public abstract void b(List<d> list, boolean z);

    public void c() {
        if (this.f1837e) {
            return;
        }
        ViewGroup viewGroup = this.f1833a;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f1836d = false;
            return;
        }
        synchronized (this.f1834b) {
            if (!this.f1834b.isEmpty()) {
                ArrayList<d> arrayList = new ArrayList(this.f1835c);
                this.f1835c.clear();
                for (d dVar : arrayList) {
                    if (c0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar);
                    }
                    dVar.a();
                    if (!dVar.g) {
                        this.f1835c.add(dVar);
                    }
                }
                i();
                ArrayList arrayList2 = new ArrayList(this.f1834b);
                this.f1834b.clear();
                this.f1835c.addAll(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).d();
                }
                b(arrayList2, this.f1836d);
                this.f1836d = false;
            }
        }
    }

    public final d d(m mVar) {
        for (d dVar : this.f1834b) {
            if (dVar.f1844c.equals(mVar) && !dVar.f) {
                return dVar;
            }
        }
        return null;
    }

    public void e() {
        ViewGroup viewGroup = this.f1833a;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1834b) {
            i();
            Iterator<d> it = this.f1834b.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            for (d dVar : new ArrayList(this.f1835c)) {
                if (c0.N(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    sb.append(zIsAttachedToWindow ? "" : "Container " + this.f1833a + " is not attached to window. ");
                    sb.append("Cancelling running operation ");
                    sb.append(dVar);
                    Log.v("FragmentManager", sb.toString());
                }
                dVar.a();
            }
            for (d dVar2 : new ArrayList(this.f1834b)) {
                if (c0.N(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    sb2.append(zIsAttachedToWindow ? "" : "Container " + this.f1833a + " is not attached to window. ");
                    sb2.append("Cancelling pending operation ");
                    sb2.append(dVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                dVar2.a();
            }
        }
    }

    public void h() {
        synchronized (this.f1834b) {
            i();
            this.f1837e = false;
            for (int size = this.f1834b.size() - 1; size >= 0; size--) {
                d dVar = this.f1834b.get(size);
                d.c cVarG = d.c.g(dVar.f1844c.F);
                d.c cVar = dVar.f1842a;
                d.c cVar2 = d.c.VISIBLE;
                if (cVar == cVar2 && cVarG != cVar2) {
                    this.f1837e = dVar.f1844c.E();
                    break;
                }
            }
        }
    }

    public final void i() {
        for (d dVar : this.f1834b) {
            if (dVar.f1843b == d.b.ADDING) {
                dVar.c(d.c.f(dVar.f1844c.n0().getVisibility()), d.b.NONE);
            }
        }
    }
}
