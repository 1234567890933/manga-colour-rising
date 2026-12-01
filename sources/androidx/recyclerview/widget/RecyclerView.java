package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import b.r.b.b0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements b.i.j.f {
    public static final Interpolator A0;
    public static final int[] y0 = {R.attr.nestedScrollingEnabled};
    public static final Class<?>[] z0;
    public int A;
    public boolean B;
    public final AccessibilityManager C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public i H;
    public EdgeEffect I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public j M;
    public int N;
    public int O;
    public VelocityTracker P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public o V;
    public final int W;
    public final int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f206b;
    public float b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f207c;
    public float c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f208d;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b.r.b.a f209e;
    public final z e0;
    public b.r.b.b f;
    public b.r.b.m f0;
    public final b0 g;
    public b.r.b.m.b g0;
    public boolean h;
    public final x h0;
    public final Runnable i;
    public q i0;
    public final Rect j;
    public List<q> j0;
    public final Rect k;
    public boolean k0;
    public final RectF l;
    public boolean l0;
    public e m;
    public j.b m0;
    public m n;
    public boolean n0;
    public t o;
    public b.r.b.x o0;
    public final ArrayList<l> p;
    public h p0;
    public final ArrayList<p> q;
    public final int[] q0;
    public p r;
    public b.i.j.g r0;
    public boolean s;
    public final int[] s0;
    public boolean t;
    public final int[] t0;
    public boolean u;
    public final int[] u0;
    public boolean v;
    public final List<a0> v0;
    public int w;
    public Runnable w0;
    public boolean x;
    public final b0.b x0;
    public boolean y;
    public boolean z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.v || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.s) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.y) {
                recyclerView2.x = true;
            } else {
                recyclerView2.n();
            }
        }
    }

    public static abstract class a0 {
        public static final List<Object> s = Collections.emptyList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f212b;
        public int j;
        public RecyclerView r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f213c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f214d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f215e = -1;
        public int f = -1;
        public int g = -1;
        public a0 h = null;
        public a0 i = null;
        public List<Object> k = null;
        public List<Object> l = null;
        public int m = 0;
        public s n = null;
        public boolean o = false;
        public int p = 0;
        public int q = -1;

        public a0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f211a = view;
        }

        public void a(Object obj) {
            if (obj == null) {
                b(1024);
                return;
            }
            if ((1024 & this.j) == 0) {
                if (this.k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.k = arrayList;
                    this.l = Collections.unmodifiableList(arrayList);
                }
                this.k.add(obj);
            }
        }

        public void b(int i) {
            this.j = i | this.j;
        }

        public void c() {
            this.f214d = -1;
            this.g = -1;
        }

        public void d() {
            this.j &= -33;
        }

        public final int e() {
            RecyclerView recyclerView = this.r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.H(this);
        }

        public final int f() {
            int i = this.g;
            return i == -1 ? this.f213c : i;
        }

        public List<Object> g() {
            if ((this.j & 1024) != 0) {
                return s;
            }
            List<Object> list = this.k;
            return (list == null || list.size() == 0) ? s : this.l;
        }

        public boolean h(int i) {
            return (i & this.j) != 0;
        }

        public boolean i() {
            return (this.f211a.getParent() == null || this.f211a.getParent() == this.r) ? false : true;
        }

        public boolean j() {
            return (this.j & 1) != 0;
        }

        public boolean k() {
            return (this.j & 4) != 0;
        }

        public final boolean l() {
            if ((this.j & 16) == 0) {
                View view = this.f211a;
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                if (!view.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public boolean m() {
            return (this.j & 8) != 0;
        }

        public boolean n() {
            return this.n != null;
        }

        public boolean o() {
            return (this.j & 256) != 0;
        }

        public boolean p() {
            return (this.j & 2) != 0;
        }

        public void q(int i, boolean z) {
            if (this.f214d == -1) {
                this.f214d = this.f213c;
            }
            if (this.g == -1) {
                this.g = this.f213c;
            }
            if (z) {
                this.g += i;
            }
            this.f213c += i;
            if (this.f211a.getLayoutParams() != null) {
                ((n) this.f211a.getLayoutParams()).f241c = true;
            }
        }

        public void r() {
            this.j = 0;
            this.f213c = -1;
            this.f214d = -1;
            this.f215e = -1L;
            this.g = -1;
            this.m = 0;
            this.h = null;
            this.i = null;
            List<Object> list = this.k;
            if (list != null) {
                list.clear();
            }
            this.j &= -1025;
            this.p = 0;
            this.q = -1;
            RecyclerView.k(this);
        }

        public void s(int i, int i2) {
            this.j = (i & i2) | (this.j & (~i2));
        }

        public final void t(boolean z) {
            int i;
            int i2 = this.m;
            int i3 = z ? i2 - 1 : i2 + 1;
            this.m = i3;
            if (i3 < 0) {
                this.m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i3 == 1) {
                i = this.j | 16;
            } else if (!z || i3 != 0) {
                return;
            } else {
                i = this.j & (-17);
            }
            this.j = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f213c + " id=" + this.f215e + ", oldPos=" + this.f214d + ", pLpos:" + this.g);
            if (n()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (k()) {
                sb.append(" invalid");
            }
            if (!j()) {
                sb.append(" unbound");
            }
            boolean z = true;
            if ((this.j & 2) != 0) {
                sb.append(" update");
            }
            if (m()) {
                sb.append(" removed");
            }
            if (u()) {
                sb.append(" ignored");
            }
            if (o()) {
                sb.append(" tmpDetached");
            }
            if (!l()) {
                StringBuilder sbJ = c.a.a.a.a.j(" not recyclable(");
                sbJ.append(this.m);
                sbJ.append(")");
                sb.append(sbJ.toString());
            }
            if ((this.j & 512) == 0 && !k()) {
                z = false;
            }
            if (z) {
                sb.append(" undefined adapter position");
            }
            if (this.f211a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public boolean u() {
            return (this.j & 128) != 0;
        }

        public boolean v() {
            return (this.j & 32) != 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar = RecyclerView.this.M;
            if (jVar != null) {
                b.r.b.k kVar = (b.r.b.k) jVar;
                boolean z = !kVar.h.isEmpty();
                boolean z2 = !kVar.j.isEmpty();
                boolean z3 = !kVar.k.isEmpty();
                boolean z4 = !kVar.i.isEmpty();
                if (z || z2 || z4 || z3) {
                    for (a0 a0Var : kVar.h) {
                        View view = a0Var.f211a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        kVar.q.add(a0Var);
                        viewPropertyAnimatorAnimate.setDuration(kVar.f223d).alpha(0.0f).setListener(new b.r.b.f(kVar, a0Var, viewPropertyAnimatorAnimate, view)).start();
                    }
                    kVar.h.clear();
                    if (z2) {
                        ArrayList<b.r.b.k.b> arrayList = new ArrayList<>();
                        arrayList.addAll(kVar.j);
                        kVar.m.add(arrayList);
                        kVar.j.clear();
                        b.r.b.c cVar = new b.r.b.c(kVar, arrayList);
                        if (z) {
                            View view2 = arrayList.get(0).f1960a.f211a;
                            long j = kVar.f223d;
                            AtomicInteger atomicInteger = b.i.j.p.f1567a;
                            view2.postOnAnimationDelayed(cVar, j);
                        } else {
                            cVar.run();
                        }
                    }
                    if (z3) {
                        ArrayList<b.r.b.k.a> arrayList2 = new ArrayList<>();
                        arrayList2.addAll(kVar.k);
                        kVar.n.add(arrayList2);
                        kVar.k.clear();
                        b.r.b.d dVar = new b.r.b.d(kVar, arrayList2);
                        if (z) {
                            View view3 = arrayList2.get(0).f1955a.f211a;
                            long j2 = kVar.f223d;
                            AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                            view3.postOnAnimationDelayed(dVar, j2);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z4) {
                        ArrayList<a0> arrayList3 = new ArrayList<>();
                        arrayList3.addAll(kVar.i);
                        kVar.l.add(arrayList3);
                        kVar.i.clear();
                        b.r.b.e eVar = new b.r.b.e(kVar, arrayList3);
                        if (z || z2 || z3) {
                            long jMax = Math.max(z2 ? kVar.f224e : 0L, z3 ? kVar.f : 0L) + (z ? kVar.f223d : 0L);
                            View view4 = arrayList3.get(0).f211a;
                            AtomicInteger atomicInteger3 = b.i.j.p.f1567a;
                            view4.postOnAnimationDelayed(eVar, jMax);
                        } else {
                            eVar.run();
                        }
                    }
                }
            }
            RecyclerView.this.n0 = false;
        }
    }

    public static class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class d implements b0.b {
        public d() {
        }

        public void a(a0 a0Var, j.c cVar, j.c cVar2) {
            boolean zI;
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            Objects.requireNonNull(recyclerView);
            a0Var.t(false);
            b.r.b.y yVar = (b.r.b.y) recyclerView.M;
            Objects.requireNonNull(yVar);
            if (cVar == null || ((i = cVar.f225a) == (i2 = cVar2.f225a) && cVar.f226b == cVar2.f226b)) {
                b.r.b.k kVar = (b.r.b.k) yVar;
                kVar.n(a0Var);
                a0Var.f211a.setAlpha(0.0f);
                kVar.i.add(a0Var);
                zI = true;
            } else {
                zI = yVar.i(a0Var, i, cVar.f226b, i2, cVar2.f226b);
            }
            if (zI) {
                recyclerView.Z();
            }
        }

        public void b(a0 a0Var, j.c cVar, j.c cVar2) {
            boolean zI;
            RecyclerView.this.f207c.k(a0Var);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f(a0Var);
            a0Var.t(false);
            b.r.b.y yVar = (b.r.b.y) recyclerView.M;
            Objects.requireNonNull(yVar);
            int i = cVar.f225a;
            int i2 = cVar.f226b;
            View view = a0Var.f211a;
            int left = cVar2 == null ? view.getLeft() : cVar2.f225a;
            int top = cVar2 == null ? view.getTop() : cVar2.f226b;
            if (a0Var.m() || (i == left && i2 == top)) {
                b.r.b.k kVar = (b.r.b.k) yVar;
                kVar.n(a0Var);
                kVar.h.add(a0Var);
                zI = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                zI = yVar.i(a0Var, i, i2, left, top);
            }
            if (zI) {
                recyclerView.Z();
            }
        }
    }

    public static abstract class e<VH extends a0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f218a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f219b = false;

        public abstract int a();

        public long b(int i) {
            return -1L;
        }

        public abstract void c(VH vh, int i);

        public abstract VH d(ViewGroup viewGroup, int i);
    }

    public static class f extends Observable<g> {
        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i, int i2) {
            int size = ((Observable) this).mObservers.size();
            while (true) {
                size--;
                if (size < 0) {
                    return;
                } else {
                    ((g) ((Observable) this).mObservers.get(size)).b(i, i2, null);
                }
            }
        }
    }

    public static abstract class g {
        public void a() {
        }

        public void b(int i, int i2, Object obj) {
        }
    }

    public interface h {
        int a(int i, int i2);
    }

    public static class i {
        public EdgeEffect a(RecyclerView recyclerView) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f220a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f221b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f222c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f223d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f224e = 250;
        public long f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f225a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f226b;
        }

        public static int b(a0 a0Var) {
            int i = a0Var.j & 14;
            if (a0Var.k()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int i2 = a0Var.f214d;
            int iE = a0Var.e();
            return (i2 == -1 || iE == -1 || i2 == iE) ? i : i | 2048;
        }

        public abstract boolean a(a0 a0Var, a0 a0Var2, c cVar, c cVar2);

        public final void c(a0 a0Var) {
            b bVar = this.f220a;
            if (bVar != null) {
                k kVar = (k) bVar;
                Objects.requireNonNull(kVar);
                boolean z = true;
                a0Var.t(true);
                if (a0Var.h != null && a0Var.i == null) {
                    a0Var.h = null;
                }
                a0Var.i = null;
                if ((a0Var.j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                View view = a0Var.f211a;
                recyclerView.l0();
                b.r.b.b bVar2 = recyclerView.f;
                int iIndexOfChild = ((b.r.b.v) bVar2.f1917a).f1999a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    bVar2.l(view);
                } else if (bVar2.f1918b.d(iIndexOfChild)) {
                    bVar2.f1918b.f(iIndexOfChild);
                    bVar2.l(view);
                    ((b.r.b.v) bVar2.f1917a).c(iIndexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    a0 a0VarK = RecyclerView.K(view);
                    recyclerView.f207c.k(a0VarK);
                    recyclerView.f207c.h(a0VarK);
                }
                recyclerView.n0(!z);
                if (z || !a0Var.o()) {
                    return;
                }
                RecyclerView.this.removeDetachedView(a0Var.f211a, false);
            }
        }

        public final void d() {
            int size = this.f221b.size();
            for (int i = 0; i < size; i++) {
                this.f221b.get(i).a();
            }
            this.f221b.clear();
        }

        public abstract void e(a0 a0Var);

        public abstract void f();

        public abstract boolean g();

        public c h(a0 a0Var) {
            c cVar = new c();
            View view = a0Var.f211a;
            cVar.f225a = view.getLeft();
            cVar.f226b = view.getTop();
            view.getRight();
            view.getBottom();
            return cVar;
        }
    }

    public class k implements j.b {
        public k() {
        }
    }

    public static abstract class l {
        public void d(Canvas canvas, RecyclerView recyclerView, x xVar) {
        }

        public void e(Canvas canvas, RecyclerView recyclerView, x xVar) {
        }
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.r.b.b f228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b.r.b.a0.b f230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b.r.b.a0.b f231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b.r.b.a0 f232e;
        public b.r.b.a0 f;
        public w g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public int l;
        public boolean m;
        public int n;
        public int o;
        public int p;
        public int q;

        public class a implements b.r.b.a0.b {
            public a() {
            }

            @Override // b.r.b.a0.b
            public int a() {
                m mVar = m.this;
                return mVar.p - mVar.P();
            }

            @Override // b.r.b.a0.b
            public int b(View view) {
                return m.this.D(view) - ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).leftMargin;
            }

            @Override // b.r.b.a0.b
            public View c(int i) {
                return m.this.x(i);
            }

            @Override // b.r.b.a0.b
            public int d() {
                return m.this.O();
            }

            @Override // b.r.b.a0.b
            public int e(View view) {
                return m.this.G(view) + ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).rightMargin;
            }
        }

        public class b implements b.r.b.a0.b {
            public b() {
            }

            @Override // b.r.b.a0.b
            public int a() {
                m mVar = m.this;
                return mVar.q - mVar.N();
            }

            @Override // b.r.b.a0.b
            public int b(View view) {
                return m.this.H(view) - ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).topMargin;
            }

            @Override // b.r.b.a0.b
            public View c(int i) {
                return m.this.x(i);
            }

            @Override // b.r.b.a0.b
            public int d() {
                return m.this.Q();
            }

            @Override // b.r.b.a0.b
            public int e(View view) {
                return m.this.B(view) + ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f235a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f236b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f237c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f238d;
        }

        public m() {
            a aVar = new a();
            this.f230c = aVar;
            b bVar = new b();
            this.f231d = bVar;
            this.f232e = new b.r.b.a0(aVar);
            this.f = new b.r.b.a0(bVar);
            this.h = false;
            this.i = false;
            this.j = true;
            this.k = true;
        }

        public static d S(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.r.a.f1900a, i, i2);
            dVar.f235a = typedArrayObtainStyledAttributes.getInt(0, 1);
            dVar.f236b = typedArrayObtainStyledAttributes.getInt(10, 1);
            dVar.f237c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            dVar.f238d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean Y(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public static int h(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001c  */
        /* JADX WARN: Code duplicated, block: B:14:0x0020  */
        /* JADX WARN: Code duplicated, block: B:21:0x002f  */
        public static int z(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 == -1) {
                i4 = iMax;
            } else if (i4 != -2) {
                i2 = 0;
                i4 = 0;
            } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                i4 = iMax;
                i2 = Integer.MIN_VALUE;
            } else {
                i4 = iMax;
                i2 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public int A(s sVar, x xVar) {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null || recyclerView.m == null || !e()) {
                return 1;
            }
            return this.f229b.m.a();
        }

        public Parcelable A0() {
            return null;
        }

        public int B(View view) {
            return view.getBottom() + ((n) view.getLayoutParams()).f240b.bottom;
        }

        public void B0(int i) {
        }

        public void C(View view, Rect rect) {
            int[] iArr = RecyclerView.y0;
            n nVar = (n) view.getLayoutParams();
            Rect rect2 = nVar.f240b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006a A[PHI: r0
          0x006a: PHI (r0v6 int) = (r0v2 int), (r0v10 int) binds: [B:22:0x0059, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean C0(int i) {
            int iQ;
            int iO;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iQ = recyclerView.canScrollVertically(1) ? (this.q - Q()) - N() : 0;
                if (this.f229b.canScrollHorizontally(1)) {
                    iO = (this.p - O()) - P();
                    i3 = iO;
                    i2 = iQ;
                } else {
                    i2 = iQ;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iQ = recyclerView.canScrollVertically(-1) ? -((this.q - Q()) - N()) : 0;
                if (this.f229b.canScrollHorizontally(-1)) {
                    iO = -((this.p - O()) - P());
                    i3 = iO;
                    i2 = iQ;
                } else {
                    i2 = iQ;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f229b.k0(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public int D(View view) {
            return view.getLeft() - ((n) view.getLayoutParams()).f240b.left;
        }

        public boolean D0() {
            return false;
        }

        public int E(View view) {
            Rect rect = ((n) view.getLayoutParams()).f240b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void E0(s sVar) {
            for (int iY = y() - 1; iY >= 0; iY--) {
                if (!RecyclerView.K(x(iY)).u()) {
                    H0(iY, sVar);
                }
            }
        }

        public int F(View view) {
            Rect rect = ((n) view.getLayoutParams()).f240b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void F0(s sVar) {
            int size = sVar.f249a.size();
            for (int i = size - 1; i >= 0; i--) {
                View view = sVar.f249a.get(i).f211a;
                a0 a0VarK = RecyclerView.K(view);
                if (!a0VarK.u()) {
                    a0VarK.t(false);
                    if (a0VarK.o()) {
                        this.f229b.removeDetachedView(view, false);
                    }
                    j jVar = this.f229b.M;
                    if (jVar != null) {
                        jVar.e(a0VarK);
                    }
                    a0VarK.t(true);
                    a0 a0VarK2 = RecyclerView.K(view);
                    a0VarK2.n = null;
                    a0VarK2.o = false;
                    a0VarK2.d();
                    sVar.h(a0VarK2);
                }
            }
            sVar.f249a.clear();
            ArrayList<a0> arrayList = sVar.f250b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (size > 0) {
                this.f229b.invalidate();
            }
        }

        public int G(View view) {
            return view.getRight() + ((n) view.getLayoutParams()).f240b.right;
        }

        public void G0(View view, s sVar) {
            b.r.b.b bVar = this.f228a;
            int iIndexOfChild = ((b.r.b.v) bVar.f1917a).f1999a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (bVar.f1918b.f(iIndexOfChild)) {
                    bVar.l(view);
                }
                ((b.r.b.v) bVar.f1917a).c(iIndexOfChild);
            }
            sVar.g(view);
        }

        public int H(View view) {
            return view.getTop() - ((n) view.getLayoutParams()).f240b.top;
        }

        public void H0(int i, s sVar) {
            View viewX = x(i);
            I0(i);
            sVar.g(viewX);
        }

        public View I() {
            View focusedChild;
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f228a.f1919c.contains(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void I0(int i) {
            b.r.b.b bVar;
            int iF;
            View viewA;
            if (x(i) == null || (viewA = ((b.r.b.v) bVar.f1917a).a((iF = (bVar = this.f228a).f(i)))) == null) {
                return;
            }
            if (bVar.f1918b.f(iF)) {
                bVar.l(viewA);
            }
            ((b.r.b.v) bVar.f1917a).c(iF);
        }

        public int J() {
            RecyclerView recyclerView = this.f229b;
            e adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.a();
            }
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
        public boolean J0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            boolean z3;
            int[] iArr = new int[2];
            int iO = O();
            int iQ = Q();
            int iP = this.p - P();
            int iN = this.q - N();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iO;
            int iMin = Math.min(0, i);
            int i2 = top - iQ;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iP;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iN);
            if (K() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (z2) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild == null) {
                    z3 = false;
                } else {
                    int iO2 = O();
                    int iQ2 = Q();
                    int iP2 = this.p - P();
                    int iN2 = this.q - N();
                    Rect rect2 = this.f229b.j;
                    C(focusedChild, rect2);
                    if (rect2.left - i4 >= iP2 || rect2.right - i4 <= iO2 || rect2.top - i5 >= iN2 || rect2.bottom - i5 <= iQ2) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
                if (z3) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                    } else {
                        recyclerView.k0(i4, i5, null, Integer.MIN_VALUE, false);
                    }
                    return true;
                }
            } else if (i4 == 0 || i5 != 0) {
                if (z) {
                    recyclerView.scrollBy(i4, i5);
                } else {
                    recyclerView.k0(i4, i5, null, Integer.MIN_VALUE, false);
                }
                return true;
            }
            return false;
        }

        public int K() {
            RecyclerView recyclerView = this.f229b;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            return recyclerView.getLayoutDirection();
        }

        public void K0() {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int L() {
            RecyclerView recyclerView = this.f229b;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            return recyclerView.getMinimumHeight();
        }

        public int L0(int i, s sVar, x xVar) {
            return 0;
        }

        public int M() {
            RecyclerView recyclerView = this.f229b;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            return recyclerView.getMinimumWidth();
        }

        public void M0(int i) {
        }

        public int N() {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int N0(int i, s sVar, x xVar) {
            return 0;
        }

        public int O() {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void O0(RecyclerView recyclerView) {
            P0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public int P() {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public void P0(int i, int i2) {
            this.p = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.n = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.y0;
            }
            this.q = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.o = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.y0;
            }
        }

        public int Q() {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public void Q0(Rect rect, int i, int i2) {
            int iP = P() + O() + rect.width();
            int iN = N() + Q() + rect.height();
            this.f229b.setMeasuredDimension(h(i, iP, M()), h(i2, iN, L()));
        }

        public int R(View view) {
            return ((n) view.getLayoutParams()).a();
        }

        public void R0(int i, int i2) {
            int iY = y();
            if (iY == 0) {
                this.f229b.o(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MIN_VALUE;
            for (int i7 = 0; i7 < iY; i7++) {
                View viewX = x(i7);
                Rect rect = this.f229b.j;
                C(viewX, rect);
                int i8 = rect.left;
                if (i8 < i4) {
                    i4 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i5) {
                    i5 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i6) {
                    i6 = i11;
                }
            }
            this.f229b.j.set(i4, i5, i3, i6);
            Q0(this.f229b.j, i, i2);
        }

        public void S0(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f229b = null;
                this.f228a = null;
                height = 0;
                this.p = 0;
            } else {
                this.f229b = recyclerView;
                this.f228a = recyclerView.f;
                this.p = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.q = height;
            this.n = 1073741824;
            this.o = 1073741824;
        }

        public int T(s sVar, x xVar) {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null || recyclerView.m == null || !f()) {
                return 1;
            }
            return this.f229b.m.a();
        }

        public boolean T0(View view, int i, int i2, n nVar) {
            return (!view.isLayoutRequested() && this.j && Y(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) nVar).width) && Y(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public int U() {
            return 0;
        }

        public boolean U0() {
            return false;
        }

        public void V(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((n) view.getLayoutParams()).f240b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f229b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f229b.l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean V0(View view, int i, int i2, n nVar) {
            return (this.j && Y(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) nVar).width) && Y(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public boolean W() {
            return false;
        }

        public void W0(RecyclerView recyclerView, x xVar, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public boolean X() {
            return false;
        }

        public void X0(w wVar) {
            w wVar2 = this.g;
            if (wVar2 != null && wVar != wVar2 && wVar2.f260e) {
                wVar2.d();
            }
            this.g = wVar;
            RecyclerView recyclerView = this.f229b;
            Objects.requireNonNull(wVar);
            recyclerView.e0.c();
            if (wVar.h) {
                StringBuilder sbJ = c.a.a.a.a.j("An instance of ");
                sbJ.append(wVar.getClass().getSimpleName());
                sbJ.append(" was started more than once. Each instance of");
                sbJ.append(wVar.getClass().getSimpleName());
                sbJ.append(" is intended to only be used once. You should create a new instance for each use.");
                Log.w("RecyclerView", sbJ.toString());
            }
            wVar.f257b = recyclerView;
            wVar.f258c = this;
            int i = wVar.f256a;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.h0.f266a = i;
            wVar.f260e = true;
            wVar.f259d = true;
            wVar.f = recyclerView.n.t(i);
            wVar.f257b.e0.a();
            wVar.h = true;
        }

        public boolean Y0() {
            return false;
        }

        public boolean Z(View view, boolean z) {
            boolean z2 = this.f232e.b(view, 24579) && this.f.b(view, 24579);
            return z ? z2 : !z2;
        }

        public void a0(View view, int i, int i2, int i3, int i4) {
            n nVar = (n) view.getLayoutParams();
            Rect rect = nVar.f240b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) nVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) nVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) nVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        public void b(View view) {
            c(view, -1, false);
        }

        public void b0(int i) {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                int iE = recyclerView.f.e();
                for (int i2 = 0; i2 < iE; i2++) {
                    recyclerView.f.d(i2).offsetLeftAndRight(i);
                }
            }
        }

        public final void c(View view, int i, boolean z) {
            a0 a0VarK = RecyclerView.K(view);
            if (z || a0VarK.m()) {
                this.f229b.g.a(a0VarK);
            } else {
                this.f229b.g.f(a0VarK);
            }
            n nVar = (n) view.getLayoutParams();
            if (a0VarK.v() || a0VarK.n()) {
                if (a0VarK.n()) {
                    a0VarK.n.k(a0VarK);
                } else {
                    a0VarK.d();
                }
                this.f228a.b(view, i, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.f229b) {
                    int iJ = this.f228a.j(view);
                    if (i == -1) {
                        i = this.f228a.e();
                    }
                    if (iJ == -1) {
                        StringBuilder sbJ = c.a.a.a.a.j("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sbJ.append(this.f229b.indexOfChild(view));
                        throw new IllegalStateException(c.a.a.a.a.q(this.f229b, sbJ));
                    }
                    if (iJ != i) {
                        m mVar = this.f229b.n;
                        View viewX = mVar.x(iJ);
                        if (viewX == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iJ + mVar.f229b.toString());
                        }
                        mVar.x(iJ);
                        mVar.r(iJ);
                        n nVar2 = (n) viewX.getLayoutParams();
                        a0 a0VarK2 = RecyclerView.K(viewX);
                        if (a0VarK2.m()) {
                            mVar.f229b.g.a(a0VarK2);
                        } else {
                            mVar.f229b.g.f(a0VarK2);
                        }
                        mVar.f228a.b(viewX, i, nVar2, a0VarK2.m());
                    }
                } else {
                    this.f228a.a(view, i, false);
                    nVar.f241c = true;
                    w wVar = this.g;
                    if (wVar != null && wVar.f260e) {
                        Objects.requireNonNull(wVar.f257b);
                        a0 a0VarK3 = RecyclerView.K(view);
                        if ((a0VarK3 != null ? a0VarK3.f() : -1) == wVar.f256a) {
                            wVar.f = view;
                        }
                    }
                }
            }
            if (nVar.f242d) {
                a0VarK.f211a.invalidate();
                nVar.f242d = false;
            }
        }

        public void c0(int i) {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                int iE = recyclerView.f.e();
                for (int i2 = 0; i2 < iE; i2++) {
                    recyclerView.f.d(i2).offsetTopAndBottom(i);
                }
            }
        }

        public void d(String str) {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public void d0() {
        }

        public boolean e() {
            return false;
        }

        public boolean e0() {
            return false;
        }

        public boolean f() {
            return false;
        }

        public void f0() {
        }

        public boolean g(n nVar) {
            return nVar != null;
        }

        @Deprecated
        public void g0() {
        }

        public void h0(RecyclerView recyclerView, s sVar) {
            g0();
        }

        public void i(int i, int i2, x xVar, c cVar) {
        }

        public View i0(View view, int i, s sVar, x xVar) {
            return null;
        }

        public void j(int i, c cVar) {
        }

        public void j0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f229b;
            s sVar = recyclerView.f207c;
            x xVar = recyclerView.h0;
            k0(accessibilityEvent);
        }

        public int k(x xVar) {
            return 0;
        }

        public void k0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f229b.canScrollVertically(-1) && !this.f229b.canScrollHorizontally(-1) && !this.f229b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            e eVar = this.f229b.m;
            if (eVar != null) {
                accessibilityEvent.setItemCount(eVar.a());
            }
        }

        public int l(x xVar) {
            return 0;
        }

        public void l0(View view, b.i.j.b0.b bVar) {
            a0 a0VarK = RecyclerView.K(view);
            if (a0VarK == null || a0VarK.m() || this.f228a.k(a0VarK.f211a)) {
                return;
            }
            RecyclerView recyclerView = this.f229b;
            m0(recyclerView.f207c, recyclerView.h0, view, bVar);
        }

        public int m(x xVar) {
            return 0;
        }

        public void m0(s sVar, x xVar, View view, b.i.j.b0.b bVar) {
            bVar.j(b.i.j.b0.b.c.a(f() ? R(view) : 0, 1, e() ? R(view) : 0, 1, false, false));
        }

        public int n(x xVar) {
            return 0;
        }

        public View n0() {
            return null;
        }

        public int o(x xVar) {
            return 0;
        }

        public void o0(RecyclerView recyclerView, int i, int i2) {
        }

        public int p(x xVar) {
            return 0;
        }

        public void p0(RecyclerView recyclerView) {
        }

        public void q(s sVar) {
            int iY = y();
            while (true) {
                iY--;
                if (iY < 0) {
                    return;
                }
                View viewX = x(iY);
                a0 a0VarK = RecyclerView.K(viewX);
                if (!a0VarK.u()) {
                    if (!a0VarK.k() || a0VarK.m() || this.f229b.m.f219b) {
                        x(iY);
                        r(iY);
                        sVar.i(viewX);
                        this.f229b.g.f(a0VarK);
                    } else {
                        I0(iY);
                        sVar.h(a0VarK);
                    }
                }
            }
        }

        public void q0(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public final void r(int i) {
            this.f228a.c(i);
        }

        public void r0(RecyclerView recyclerView, int i, int i2) {
        }

        public View s(View view) {
            View viewC;
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null || (viewC = recyclerView.C(view)) == null || this.f228a.f1919c.contains(viewC)) {
                return null;
            }
            return viewC;
        }

        public void s0() {
        }

        public View t(int i) {
            int iY = y();
            for (int i2 = 0; i2 < iY; i2++) {
                View viewX = x(i2);
                a0 a0VarK = RecyclerView.K(viewX);
                if (a0VarK != null && a0VarK.f() == i && !a0VarK.u() && (this.f229b.h0.g || !a0VarK.m())) {
                    return viewX;
                }
            }
            return null;
        }

        public void t0(RecyclerView recyclerView, int i, int i2, Object obj) {
            s0();
        }

        public abstract n u();

        public void u0(s sVar, x xVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public n v(Context context, AttributeSet attributeSet) {
            return new n(context, attributeSet);
        }

        public void v0(x xVar) {
        }

        public n w(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof n) {
                return new n((n) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new n((ViewGroup.MarginLayoutParams) layoutParams) : new n(layoutParams);
        }

        public void w0(int i, int i2) {
            this.f229b.o(i, i2);
        }

        public View x(int i) {
            b.r.b.b bVar = this.f228a;
            if (bVar == null) {
                return null;
            }
            return ((b.r.b.v) bVar.f1917a).a(bVar.f(i));
        }

        @Deprecated
        public boolean x0(RecyclerView recyclerView) {
            w wVar = this.g;
            return (wVar != null && wVar.f260e) || recyclerView.O();
        }

        public int y() {
            b.r.b.b bVar = this.f228a;
            if (bVar != null) {
                return bVar.e();
            }
            return 0;
        }

        public boolean y0(RecyclerView recyclerView, View view, View view2) {
            return x0(recyclerView);
        }

        public void z0(Parcelable parcelable) {
        }
    }

    public static class n extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a0 f239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f242d;

        public n(int i, int i2) {
            super(i, i2);
            this.f240b = new Rect();
            this.f241c = true;
            this.f242d = false;
        }

        public n(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f240b = new Rect();
            this.f241c = true;
            this.f242d = false;
        }

        public n(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f240b = new Rect();
            this.f241c = true;
            this.f242d = false;
        }

        public n(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f240b = new Rect();
            this.f241c = true;
            this.f242d = false;
        }

        public n(n nVar) {
            super((ViewGroup.LayoutParams) nVar);
            this.f240b = new Rect();
            this.f241c = true;
            this.f242d = false;
        }

        public int a() {
            return this.f239a.f();
        }

        public boolean b() {
            return this.f239a.p();
        }

        public boolean c() {
            return this.f239a.m();
        }
    }

    public static abstract class o {
    }

    public interface p {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z);
    }

    public static abstract class q {
        public void a(RecyclerView recyclerView, int i) {
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SparseArray<a> f243a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f244b = 0;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<a0> f245a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f246b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f247c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f248d = 0;
        }

        public final a a(int i) {
            a aVar = this.f243a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f243a.put(i, aVar2);
            return aVar2;
        }

        public long b(long j, long j2) {
            if (j == 0) {
                return j2;
            }
            return (j2 / 4) + ((j / 4) * 3);
        }
    }

    public final class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<a0> f249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a0> f250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<a0> f251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<a0> f252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f253e;
        public int f;
        public r g;

        public s() {
            ArrayList<a0> arrayList = new ArrayList<>();
            this.f249a = arrayList;
            this.f250b = null;
            this.f251c = new ArrayList<>();
            this.f252d = Collections.unmodifiableList(arrayList);
            this.f253e = 2;
            this.f = 2;
        }

        public void a(a0 a0Var, boolean z) {
            RecyclerView.k(a0Var);
            View view = a0Var.f211a;
            b.r.b.x xVar = RecyclerView.this.o0;
            if (xVar != null) {
                b.r.b.x.a aVar = xVar.f2002e;
                b.i.j.p.p(view, aVar instanceof b.r.b.x.a ? aVar.f2004e.remove(view) : null);
            }
            if (z) {
                t tVar = RecyclerView.this.o;
                if (tVar != null) {
                    tVar.a(a0Var);
                }
                RecyclerView recyclerView = RecyclerView.this;
                e eVar = recyclerView.m;
                if (recyclerView.h0 != null) {
                    recyclerView.g.g(a0Var);
                }
            }
            a0Var.r = null;
            r rVarD = d();
            Objects.requireNonNull(rVarD);
            int i = a0Var.f;
            ArrayList<a0> arrayList = rVarD.a(i).f245a;
            if (rVarD.f243a.get(i).f246b <= arrayList.size()) {
                return;
            }
            a0Var.r();
            arrayList.add(a0Var);
        }

        public void b() {
            this.f249a.clear();
            e();
        }

        public int c(int i) {
            if (i >= 0 && i < RecyclerView.this.h0.b()) {
                RecyclerView recyclerView = RecyclerView.this;
                return !recyclerView.h0.g ? i : recyclerView.f209e.f(i, 0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("invalid position ");
            sb.append(i);
            sb.append(". State item count is ");
            sb.append(RecyclerView.this.h0.b());
            throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb));
        }

        public r d() {
            if (this.g == null) {
                this.g = new r();
            }
            return this.g;
        }

        public void e() {
            for (int size = this.f251c.size() - 1; size >= 0; size--) {
                f(size);
            }
            this.f251c.clear();
            int[] iArr = RecyclerView.y0;
            b.r.b.m.b bVar = RecyclerView.this.g0;
            int[] iArr2 = bVar.f1981c;
            if (iArr2 != null) {
                Arrays.fill(iArr2, -1);
            }
            bVar.f1982d = 0;
        }

        public void f(int i) {
            a(this.f251c.get(i), true);
            this.f251c.remove(i);
        }

        public void g(View view) {
            a0 a0VarK = RecyclerView.K(view);
            if (a0VarK.o()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (a0VarK.n()) {
                a0VarK.n.k(a0VarK);
            } else if (a0VarK.v()) {
                a0VarK.d();
            }
            h(a0VarK);
            if (RecyclerView.this.M == null || a0VarK.l()) {
                return;
            }
            RecyclerView.this.M.e(a0VarK);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
        public void h(a0 a0Var) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4 = false;
            if (a0Var.n() || a0Var.f211a.getParent() != null) {
                StringBuilder sbJ = c.a.a.a.a.j("Scrapped or attached views may not be recycled. isScrap:");
                sbJ.append(a0Var.n());
                sbJ.append(" isAttached:");
                sbJ.append(a0Var.f211a.getParent() != null);
                throw new IllegalArgumentException(c.a.a.a.a.q(RecyclerView.this, sbJ));
            }
            if (a0Var.o()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb.append(a0Var);
                throw new IllegalArgumentException(c.a.a.a.a.q(RecyclerView.this, sb));
            }
            if (a0Var.u()) {
                throw new IllegalArgumentException(c.a.a.a.a.q(RecyclerView.this, c.a.a.a.a.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            if ((a0Var.j & 16) == 0) {
                View view = a0Var.f211a;
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                if (view.hasTransientState()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            e eVar = RecyclerView.this.m;
            if (eVar != null && z) {
                Objects.requireNonNull(eVar);
            }
            if (a0Var.l()) {
                if (this.f <= 0 || a0Var.h(526)) {
                    z3 = false;
                } else {
                    int size = this.f251c.size();
                    if (size >= this.f && size > 0) {
                        f(0);
                        size--;
                    }
                    int[] iArr = RecyclerView.y0;
                    if (size > 0 && !RecyclerView.this.g0.c(a0Var.f213c)) {
                        do {
                            size--;
                            if (size < 0) {
                                break;
                            }
                        } while (RecyclerView.this.g0.c(this.f251c.get(size).f213c));
                        size++;
                    }
                    this.f251c.add(size, a0Var);
                    z3 = true;
                }
                if (!z3) {
                    a(a0Var, true);
                    z4 = true;
                }
                z2 = z4;
                z4 = z3;
            } else {
                z2 = false;
            }
            RecyclerView.this.g.g(a0Var);
            if (z4 || z2 || !z) {
                return;
            }
            a0Var.r = null;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0039  */
        /* JADX WARN: Code duplicated, block: B:24:0x003f  */
        /* JADX WARN: Code duplicated, block: B:31:0x0055  */
        public void i(View view) {
            ArrayList<a0> arrayList;
            boolean z;
            boolean z2;
            a0 a0VarK = RecyclerView.K(view);
            if (!a0VarK.h(12) && a0VarK.p()) {
                j jVar = RecyclerView.this.M;
                if (jVar != null) {
                    b.r.b.k kVar = (b.r.b.k) jVar;
                    if (a0VarK.g().isEmpty()) {
                        if (!kVar.g || a0VarK.k()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                if (z) {
                    if (!a0VarK.k()) {
                    }
                    a0VarK.n = this;
                    a0VarK.o = false;
                    arrayList = this.f249a;
                } else {
                    if (this.f250b == null) {
                        this.f250b = new ArrayList<>();
                    }
                    a0VarK.n = this;
                    a0VarK.o = true;
                    arrayList = this.f250b;
                }
            } else {
                if (!a0VarK.k() && !a0VarK.m() && !RecyclerView.this.m.f219b) {
                    throw new IllegalArgumentException(c.a.a.a.a.q(RecyclerView.this, c.a.a.a.a.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
                }
                a0VarK.n = this;
                a0VarK.o = false;
                arrayList = this.f249a;
            }
            arrayList.add(a0VarK);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:108:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:113:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:116:0x0202 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:117:0x0204  */
        /* JADX WARN: Code duplicated, block: B:119:0x020e  */
        /* JADX WARN: Code duplicated, block: B:120:0x021b  */
        /* JADX WARN: Code duplicated, block: B:122:0x0221  */
        /* JADX WARN: Code duplicated, block: B:125:0x0229  */
        /* JADX WARN: Code duplicated, block: B:130:0x0247  */
        /* JADX WARN: Code duplicated, block: B:218:0x040f  */
        /* JADX WARN: Code duplicated, block: B:224:0x0433  */
        /* JADX WARN: Code duplicated, block: B:226:0x0439  */
        /* JADX WARN: Code duplicated, block: B:228:0x043e  */
        /* JADX WARN: Code duplicated, block: B:229:0x0440  */
        /* JADX WARN: Code duplicated, block: B:231:0x0443  */
        /* JADX WARN: Code duplicated, block: B:233:0x0449  */
        /* JADX WARN: Code duplicated, block: B:235:0x0464  */
        /* JADX WARN: Code duplicated, block: B:237:0x0472  */
        /* JADX WARN: Code duplicated, block: B:241:0x047a  */
        /* JADX WARN: Code duplicated, block: B:243:0x047d  */
        /* JADX WARN: Code duplicated, block: B:246:0x048e  */
        /* JADX WARN: Code duplicated, block: B:249:0x04ab  */
        /* JADX WARN: Code duplicated, block: B:252:0x04be  */
        /* JADX WARN: Code duplicated, block: B:255:0x04e3  */
        /* JADX WARN: Code duplicated, block: B:258:0x04eb  */
        /* JADX WARN: Code duplicated, block: B:260:0x04ee  */
        /* JADX WARN: Code duplicated, block: B:262:0x04f9  */
        /* JADX WARN: Code duplicated, block: B:266:0x0503  */
        /* JADX WARN: Code duplicated, block: B:268:0x0509  */
        /* JADX WARN: Code duplicated, block: B:270:0x0512 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:274:0x051e  */
        /* JADX WARN: Code duplicated, block: B:277:0x0527  */
        /* JADX WARN: Code duplicated, block: B:281:0x0532  */
        /* JADX WARN: Code duplicated, block: B:282:0x0539  */
        /* JADX WARN: Code duplicated, block: B:284:0x0541  */
        /* JADX WARN: Code duplicated, block: B:286:0x054f  */
        /* JADX WARN: Code duplicated, block: B:289:0x0555 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:302:0x00c8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:308:0x0100 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:312:0x01b8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:314:0x01b5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x0085 A[EDGE_INSN: B:35:0x0085->B:36:0x0086 BREAK  A[LOOP:0: B:14:0x0027->B:20:0x0041]] */
        /* JADX WARN: Code duplicated, block: B:42:0x008f  */
        /* JADX WARN: Code duplicated, block: B:44:0x0098  */
        /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:69:0x0103  */
        /* JADX WARN: Code duplicated, block: B:71:0x0117  */
        /* JADX WARN: Code duplicated, block: B:73:0x011f  */
        /* JADX WARN: Code duplicated, block: B:75:0x0131 A[EDGE_INSN: B:75:0x0131->B:95:0x01b9 BREAK  A[LOOP:1: B:43:0x0096->B:55:0x00c5]] */
        /* JADX WARN: Code duplicated, block: B:76:0x0142  */
        /* JADX WARN: Code duplicated, block: B:78:0x015b  */
        /* JADX WARN: Code duplicated, block: B:80:0x0172  */
        /* JADX WARN: Code duplicated, block: B:82:0x0189  */
        /* JADX WARN: Code duplicated, block: B:84:0x0192  */
        /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:96:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:98:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:99:0x01c8  */
        /* JADX WARN: Instruction removed from duplicated block: B:78:0x015b, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:80:0x0172, please report this as an issue */
        public a0 j(int i, boolean z, long j) {
            a0 a0VarK;
            boolean z2;
            int iF;
            int i2;
            e eVar;
            List<Object> list;
            ViewGroup.LayoutParams layoutParams;
            AccessibilityManager accessibilityManager;
            boolean z3;
            boolean z4;
            boolean z5;
            View view;
            b.r.b.x xVar;
            b.r.b.x.a aVar;
            b.i.j.a aVarE;
            long j2;
            boolean z6;
            boolean z7;
            ViewGroup.LayoutParams layoutParams2;
            n nVar;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            int iF2;
            a0 a0VarRemove;
            int size;
            int i3;
            int size2;
            int i4;
            a0 a0Var;
            b.r.b.b bVar;
            int size3;
            int i5;
            View view2;
            b.r.b.b bVar2;
            int iIndexOfChild;
            int iJ;
            a0 a0VarK2;
            int i6;
            e eVar2;
            boolean z8;
            int size4;
            int iF3;
            if (i < 0 || i >= RecyclerView.this.h0.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Invalid item position ");
                sb.append(i);
                sb.append("(");
                sb.append(i);
                sb.append("). Item count:");
                sb.append(RecyclerView.this.h0.b());
                throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb));
            }
            boolean z9 = false;
            if (RecyclerView.this.h0.g) {
                ArrayList<a0> arrayList = this.f250b;
                if (arrayList != null && (size4 = arrayList.size()) != 0) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size4) {
                            RecyclerView recyclerView = RecyclerView.this;
                            if (recyclerView.m.f219b && (iF3 = recyclerView.f209e.f(i, 0)) > 0 && iF3 < RecyclerView.this.m.a()) {
                                long jB = RecyclerView.this.m.b(iF3);
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= size4) {
                                        a0VarK = null;
                                        break;
                                    }
                                    a0 a0Var2 = this.f250b.get(i8);
                                    if (!a0Var2.v() && a0Var2.f215e == jB) {
                                        a0Var2.b(32);
                                        a0VarK = a0Var2;
                                        break;
                                    }
                                    i8++;
                                }
                            } else {
                                a0VarK = null;
                                break;
                            }
                        } else {
                            a0VarK = this.f250b.get(i7);
                            if (!a0VarK.v() && a0VarK.f() == i) {
                                a0VarK.b(32);
                                break;
                            }
                            i7++;
                        }
                    }
                } else {
                    a0VarK = null;
                    break;
                }
                if (a0VarK != null) {
                    z2 = true;
                }
                if (a0VarK == null) {
                    size = this.f249a.size();
                    i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            if (z) {
                                bVar = RecyclerView.this.f;
                                size3 = bVar.f1919c.size();
                                i5 = 0;
                                while (true) {
                                    if (i5 < size3) {
                                        view2 = null;
                                        break;
                                    }
                                    view2 = bVar.f1919c.get(i5);
                                    Objects.requireNonNull((b.r.b.v) bVar.f1917a);
                                    a0VarK2 = RecyclerView.K(view2);
                                    if (a0VarK2.f() != i && !a0VarK2.k() && !a0VarK2.m()) {
                                        break;
                                    }
                                    i5++;
                                }
                                if (view2 != null) {
                                    size2 = this.f251c.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size2) {
                                            a0VarK = null;
                                            break;
                                        }
                                        a0Var = this.f251c.get(i4);
                                        if (!a0Var.k() || a0Var.f() != i || a0Var.i()) {
                                            i4++;
                                        } else if (!z) {
                                            this.f251c.remove(i4);
                                        }
                                    }
                                } else {
                                    a0VarK = RecyclerView.K(view2);
                                    bVar2 = RecyclerView.this.f;
                                    iIndexOfChild = ((b.r.b.v) bVar2.f1917a).f1999a.indexOfChild(view2);
                                    if (iIndexOfChild >= 0) {
                                        throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                                    }
                                    if (bVar2.f1918b.d(iIndexOfChild)) {
                                        throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                    }
                                    bVar2.f1918b.a(iIndexOfChild);
                                    bVar2.l(view2);
                                    iJ = RecyclerView.this.f.j(view2);
                                    if (iJ != -1) {
                                        RecyclerView.this.f.c(iJ);
                                        i(view2);
                                        a0VarK.b(8224);
                                        break;
                                    }
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("layout index should not be -1 after unhiding a view:");
                                    sb2.append(a0VarK);
                                    throw new IllegalStateException(c.a.a.a.a.q(RecyclerView.this, sb2));
                                }
                            } else {
                                size2 = this.f251c.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size2) {
                                        a0VarK = null;
                                        break;
                                    }
                                    a0Var = this.f251c.get(i4);
                                    if (!a0Var.k()) {
                                    }
                                    i4++;
                                }
                            }
                        } else {
                            a0Var = this.f249a.get(i3);
                            if (!a0Var.v() || a0Var.f() != i || a0Var.k() || (!RecyclerView.this.h0.g && a0Var.m())) {
                                i3++;
                            } else {
                                a0Var.b(32);
                            }
                        }
                        a0VarK = a0Var;
                        break;
                    }
                    if (a0VarK != null) {
                        if (a0VarK.m()) {
                            z8 = RecyclerView.this.h0.g;
                        } else {
                            i6 = a0VarK.f213c;
                            if (i6 >= 0 || i6 >= RecyclerView.this.m.a()) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Inconsistency detected. Invalid view holder adapter position");
                                sb3.append(a0VarK);
                                throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb3));
                            }
                            RecyclerView recyclerView2 = RecyclerView.this;
                            if (recyclerView2.h0.g) {
                                eVar2 = RecyclerView.this.m;
                                if (eVar2.f219b) {
                                }
                                z8 = true;
                            } else {
                                Objects.requireNonNull(recyclerView2.m);
                                if (a0VarK.f != 0) {
                                    z8 = false;
                                } else {
                                    eVar2 = RecyclerView.this.m;
                                    if (eVar2.f219b || a0VarK.f215e == eVar2.b(a0VarK.f213c)) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                }
                            }
                        }
                        if (z8) {
                            z2 = true;
                        } else {
                            if (!z) {
                                a0VarK.b(4);
                                if (a0VarK.n()) {
                                    RecyclerView.this.removeDetachedView(a0VarK.f211a, false);
                                    a0VarK.n.k(a0VarK);
                                } else if (a0VarK.v()) {
                                    a0VarK.d();
                                }
                                h(a0VarK);
                            }
                            a0VarK = null;
                        }
                    }
                }
                if (a0VarK == null) {
                    iF2 = RecyclerView.this.f209e.f(i, 0);
                    if (iF2 >= 0 || iF2 >= RecyclerView.this.m.a()) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Inconsistency detected. Invalid item position ");
                        sb4.append(i);
                        sb4.append("(offset:");
                        sb4.append(iF2);
                        sb4.append(").state:");
                        sb4.append(RecyclerView.this.h0.b());
                        throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb4));
                    }
                    Objects.requireNonNull(RecyclerView.this.m);
                    e eVar3 = RecyclerView.this.m;
                    if (eVar3.f219b) {
                        long jB2 = eVar3.b(iF2);
                        int size5 = this.f249a.size() - 1;
                        while (true) {
                            if (size5 < 0) {
                                int size6 = this.f251c.size() - 1;
                                while (true) {
                                    if (size6 >= 0) {
                                        a0VarK = this.f251c.get(size6);
                                        if (a0VarK.f215e == jB2 && !a0VarK.i()) {
                                            if (a0VarK.f == 0) {
                                                if (!z) {
                                                    this.f251c.remove(size6);
                                                    break;
                                                }
                                                break;
                                            }
                                            if (!z) {
                                                f(size6);
                                            }
                                        }
                                        size6--;
                                    }
                                    a0VarK = null;
                                    break;
                                }
                            }
                            a0 a0Var3 = this.f249a.get(size5);
                            if (a0Var3.f215e == jB2 && !a0Var3.v()) {
                                if (a0Var3.f == 0) {
                                    a0Var3.b(32);
                                    if (a0Var3.m() && !RecyclerView.this.h0.g) {
                                        a0Var3.s(2, 14);
                                    }
                                    a0VarK = a0Var3;
                                    break;
                                }
                                if (!z) {
                                    this.f249a.remove(size5);
                                    RecyclerView.this.removeDetachedView(a0Var3.f211a, false);
                                    a0 a0VarK3 = RecyclerView.K(a0Var3.f211a);
                                    a0VarK3.n = null;
                                    a0VarK3.o = false;
                                    a0VarK3.d();
                                    h(a0VarK3);
                                }
                            }
                            size5--;
                        }
                        if (a0VarK != null) {
                            a0VarK.f213c = iF2;
                            z2 = true;
                        }
                    }
                    if (a0VarK == null) {
                        r.a aVar2 = d().f243a.get(0);
                        if (aVar2 != null && !aVar2.f245a.isEmpty()) {
                            ArrayList<a0> arrayList2 = aVar2.f245a;
                            int size7 = arrayList2.size() - 1;
                            while (true) {
                                if (size7 < 0) {
                                    a0VarRemove = null;
                                    break;
                                }
                                if (!arrayList2.get(size7).i()) {
                                    a0VarRemove = arrayList2.remove(size7);
                                    break;
                                }
                                size7--;
                            }
                        } else {
                            a0VarRemove = null;
                            break;
                        }
                        if (a0VarRemove != null) {
                            a0VarRemove.r();
                            int[] iArr = RecyclerView.y0;
                        }
                        a0VarK = a0VarRemove;
                    }
                    if (a0VarK == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            long j3 = this.g.a(0).f247c;
                            if (!(j3 == 0 || j3 + nanoTime < j)) {
                                return null;
                            }
                        }
                        RecyclerView recyclerView3 = RecyclerView.this;
                        e eVar4 = recyclerView3.m;
                        Objects.requireNonNull(eVar4);
                        try {
                            int i9 = b.i.f.b.f1428a;
                            Trace.beginSection("RV CreateView");
                            a0 a0VarD = eVar4.d(recyclerView3, 0);
                            if (a0VarD.f211a.getParent() != null) {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                            a0VarD.f = 0;
                            Trace.endSection();
                            int[] iArr2 = RecyclerView.y0;
                            RecyclerView recyclerViewF = RecyclerView.F(a0VarD.f211a);
                            if (recyclerViewF != null) {
                                a0VarD.f212b = new WeakReference<>(recyclerViewF);
                            }
                            long nanoTime2 = RecyclerView.this.getNanoTime();
                            r rVar = this.g;
                            long j4 = nanoTime2 - nanoTime;
                            r.a aVarA = rVar.a(0);
                            aVarA.f247c = rVar.b(aVarA.f247c, j4);
                            a0VarK = a0VarD;
                        } catch (Throwable th) {
                            int i10 = b.i.f.b.f1428a;
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                if (z2 && !RecyclerView.this.h0.g && a0VarK.h(8192)) {
                    a0VarK.s(0, 8192);
                    if (RecyclerView.this.h0.j) {
                        j.b(a0VarK);
                        j jVar = RecyclerView.this.M;
                        a0VarK.g();
                        RecyclerView.this.c0(a0VarK, jVar.h(a0VarK));
                    }
                }
                if (RecyclerView.this.h0.g || !a0VarK.j()) {
                    if (a0VarK.j()) {
                        if ((a0VarK.j & 2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7 || a0VarK.k()) {
                            iF = RecyclerView.this.f209e.f(i, 0);
                            RecyclerView recyclerView4 = RecyclerView.this;
                            a0VarK.r = recyclerView4;
                            i2 = a0VarK.f;
                            long nanoTime3 = recyclerView4.getNanoTime();
                            if (j != Long.MAX_VALUE) {
                                j2 = this.g.a(i2).f248d;
                                if (j2 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                if (!z6) {
                                }
                            }
                            eVar = RecyclerView.this.m;
                            Objects.requireNonNull(eVar);
                            a0VarK.f213c = iF;
                            if (eVar.f219b) {
                                a0VarK.f215e = eVar.b(iF);
                            }
                            a0VarK.s(1, 519);
                            int i11 = b.i.f.b.f1428a;
                            Trace.beginSection("RV OnBindView");
                            a0VarK.g();
                            eVar.c(a0VarK, iF);
                            list = a0VarK.k;
                            if (list != null) {
                                list.clear();
                            }
                            a0VarK.j &= -1025;
                            layoutParams = a0VarK.f211a.getLayoutParams();
                            if (layoutParams instanceof n) {
                                ((n) layoutParams).f241c = true;
                            }
                            Trace.endSection();
                            long nanoTime4 = RecyclerView.this.getNanoTime();
                            r rVar2 = this.g;
                            long j5 = nanoTime4 - nanoTime3;
                            r.a aVarA2 = rVar2.a(a0VarK.f);
                            aVarA2.f248d = rVar2.b(aVarA2.f248d, j5);
                            accessibilityManager = RecyclerView.this.C;
                            if (accessibilityManager == null) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                view = a0VarK.f211a;
                                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                                if (view.getImportantForAccessibility() == 0) {
                                    view.setImportantForAccessibility(1);
                                }
                                xVar = RecyclerView.this.o0;
                                if (xVar != null) {
                                    aVar = xVar.f2002e;
                                    if (aVar instanceof b.r.b.x.a) {
                                        Objects.requireNonNull(aVar);
                                        aVarE = b.i.j.p.e(view);
                                        if (aVarE != null) {
                                            aVar.f2004e.put(view, aVarE);
                                        }
                                    }
                                    b.i.j.p.p(view, aVar);
                                }
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (RecyclerView.this.h0.g) {
                                a0VarK.g = i;
                            }
                            z5 = z4;
                        }
                    } else {
                        iF = RecyclerView.this.f209e.f(i, 0);
                        RecyclerView recyclerView5 = RecyclerView.this;
                        a0VarK.r = recyclerView5;
                        i2 = a0VarK.f;
                        long nanoTime5 = recyclerView5.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j2 = this.g.a(i2).f248d;
                            if (j2 != 0 || j2 + nanoTime5 < j) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!z6) {
                            }
                        }
                        eVar = RecyclerView.this.m;
                        Objects.requireNonNull(eVar);
                        a0VarK.f213c = iF;
                        if (eVar.f219b) {
                            a0VarK.f215e = eVar.b(iF);
                        }
                        a0VarK.s(1, 519);
                        int i12 = b.i.f.b.f1428a;
                        Trace.beginSection("RV OnBindView");
                        a0VarK.g();
                        eVar.c(a0VarK, iF);
                        list = a0VarK.k;
                        if (list != null) {
                            list.clear();
                        }
                        a0VarK.j &= -1025;
                        layoutParams = a0VarK.f211a.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f241c = true;
                        }
                        Trace.endSection();
                        long nanoTime6 = RecyclerView.this.getNanoTime();
                        r rVar3 = this.g;
                        long j6 = nanoTime6 - nanoTime5;
                        r.a aVarA3 = rVar3.a(a0VarK.f);
                        aVarA3.f248d = rVar3.b(aVarA3.f248d, j6);
                        accessibilityManager = RecyclerView.this.C;
                        if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            view = a0VarK.f211a;
                            AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            xVar = RecyclerView.this.o0;
                            if (xVar != null) {
                                aVar = xVar.f2002e;
                                if (aVar instanceof b.r.b.x.a) {
                                    Objects.requireNonNull(aVar);
                                    aVarE = b.i.j.p.e(view);
                                    if (aVarE != null && aVarE != aVar) {
                                        aVar.f2004e.put(view, aVarE);
                                    }
                                }
                                b.i.j.p.p(view, aVar);
                            }
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (RecyclerView.this.h0.g) {
                            a0VarK.g = i;
                        }
                        z5 = z4;
                    }
                    layoutParams2 = a0VarK.f211a.getLayoutParams();
                    if (layoutParams2 != null) {
                        if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                            nVar = (n) layoutParams2;
                        } else {
                            layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams2);
                        }
                        nVar.f239a = a0VarK;
                        if (z2 && z4) {
                            z9 = z5;
                        }
                        nVar.f242d = z9;
                        return a0VarK;
                    }
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                    nVar = (n) layoutParamsGenerateLayoutParams;
                    a0VarK.f211a.setLayoutParams(nVar);
                    nVar.f239a = a0VarK;
                    if (z2) {
                        z9 = z5;
                    }
                    nVar.f242d = z9;
                    return a0VarK;
                }
                a0VarK.g = i;
                z5 = true;
                z4 = false;
                layoutParams2 = a0VarK.f211a.getLayoutParams();
                if (layoutParams2 != null) {
                    if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams2);
                    } else {
                        nVar = (n) layoutParams2;
                    }
                    nVar.f239a = a0VarK;
                    if (z2) {
                        z9 = z5;
                    }
                    nVar.f242d = z9;
                    return a0VarK;
                }
                layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                nVar = (n) layoutParamsGenerateLayoutParams;
                a0VarK.f211a.setLayoutParams(nVar);
                nVar.f239a = a0VarK;
                if (z2) {
                    z9 = z5;
                }
                nVar.f242d = z9;
                return a0VarK;
            }
            a0VarK = null;
            z2 = false;
            if (a0VarK == null) {
                size = this.f249a.size();
                i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        a0Var = this.f249a.get(i3);
                        if (a0Var.v()) {
                        }
                        i3++;
                    } else {
                        if (z) {
                            size2 = this.f251c.size();
                            i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    a0VarK = null;
                                    break;
                                }
                                a0Var = this.f251c.get(i4);
                                if (!a0Var.k()) {
                                }
                                i4++;
                            }
                        } else {
                            bVar = RecyclerView.this.f;
                            size3 = bVar.f1919c.size();
                            i5 = 0;
                            while (true) {
                                if (i5 < size3) {
                                    view2 = null;
                                    break;
                                }
                                view2 = bVar.f1919c.get(i5);
                                Objects.requireNonNull((b.r.b.v) bVar.f1917a);
                                a0VarK2 = RecyclerView.K(view2);
                                if (a0VarK2.f() != i) {
                                }
                                i5++;
                            }
                            if (view2 != null) {
                                size2 = this.f251c.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size2) {
                                        a0VarK = null;
                                        break;
                                    }
                                    a0Var = this.f251c.get(i4);
                                    if (!a0Var.k()) {
                                    }
                                    i4++;
                                }
                            } else {
                                a0VarK = RecyclerView.K(view2);
                                bVar2 = RecyclerView.this.f;
                                iIndexOfChild = ((b.r.b.v) bVar2.f1917a).f1999a.indexOfChild(view2);
                                if (iIndexOfChild >= 0) {
                                    throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                                }
                                if (bVar2.f1918b.d(iIndexOfChild)) {
                                    throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                }
                                bVar2.f1918b.a(iIndexOfChild);
                                bVar2.l(view2);
                                iJ = RecyclerView.this.f.j(view2);
                                if (iJ != -1) {
                                    RecyclerView.this.f.c(iJ);
                                    i(view2);
                                    a0VarK.b(8224);
                                    break;
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("layout index should not be -1 after unhiding a view:");
                                sb5.append(a0VarK);
                                throw new IllegalStateException(c.a.a.a.a.q(RecyclerView.this, sb5));
                            }
                        }
                        if (a0VarK != null) {
                            if (a0VarK.m()) {
                                i6 = a0VarK.f213c;
                                if (i6 >= 0) {
                                }
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("Inconsistency detected. Invalid view holder adapter position");
                                sb6.append(a0VarK);
                                throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb6));
                            }
                            z8 = RecyclerView.this.h0.g;
                            if (z8) {
                                if (!z) {
                                    a0VarK.b(4);
                                    if (a0VarK.n()) {
                                        RecyclerView.this.removeDetachedView(a0VarK.f211a, false);
                                        a0VarK.n.k(a0VarK);
                                    } else if (a0VarK.v()) {
                                        a0VarK.d();
                                    }
                                    h(a0VarK);
                                }
                                a0VarK = null;
                            } else {
                                z2 = true;
                            }
                        }
                    }
                    a0VarK = a0Var;
                    if (a0VarK != null) {
                        if (a0VarK.m()) {
                            i6 = a0VarK.f213c;
                            if (i6 >= 0) {
                            }
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append("Inconsistency detected. Invalid view holder adapter position");
                            sb7.append(a0VarK);
                            throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb7));
                        }
                        z8 = RecyclerView.this.h0.g;
                        if (z8) {
                            if (!z) {
                                a0VarK.b(4);
                                if (a0VarK.n()) {
                                    RecyclerView.this.removeDetachedView(a0VarK.f211a, false);
                                    a0VarK.n.k(a0VarK);
                                } else if (a0VarK.v()) {
                                    a0VarK.d();
                                }
                                h(a0VarK);
                            }
                            a0VarK = null;
                        } else {
                            z2 = true;
                        }
                    }
                }
            }
            if (a0VarK == null) {
                iF2 = RecyclerView.this.f209e.f(i, 0);
                if (iF2 >= 0) {
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append("Inconsistency detected. Invalid item position ");
                sb8.append(i);
                sb8.append("(offset:");
                sb8.append(iF2);
                sb8.append(").state:");
                sb8.append(RecyclerView.this.h0.b());
                throw new IndexOutOfBoundsException(c.a.a.a.a.q(RecyclerView.this, sb8));
            }
            if (z2) {
                a0VarK.s(0, 8192);
                if (RecyclerView.this.h0.j) {
                    j.b(a0VarK);
                    j jVar2 = RecyclerView.this.M;
                    a0VarK.g();
                    RecyclerView.this.c0(a0VarK, jVar2.h(a0VarK));
                }
            }
            if (RecyclerView.this.h0.g) {
                if (a0VarK.j()) {
                    iF = RecyclerView.this.f209e.f(i, 0);
                    RecyclerView recyclerView6 = RecyclerView.this;
                    a0VarK.r = recyclerView6;
                    i2 = a0VarK.f;
                    long nanoTime7 = recyclerView6.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j2 = this.g.a(i2).f248d;
                        if (j2 != 0) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (!z6) {
                            z5 = true;
                            z4 = false;
                        }
                    }
                    eVar = RecyclerView.this.m;
                    Objects.requireNonNull(eVar);
                    a0VarK.f213c = iF;
                    if (eVar.f219b) {
                        a0VarK.f215e = eVar.b(iF);
                    }
                    a0VarK.s(1, 519);
                    int i13 = b.i.f.b.f1428a;
                    Trace.beginSection("RV OnBindView");
                    a0VarK.g();
                    eVar.c(a0VarK, iF);
                    list = a0VarK.k;
                    if (list != null) {
                        list.clear();
                    }
                    a0VarK.j &= -1025;
                    layoutParams = a0VarK.f211a.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).f241c = true;
                    }
                    Trace.endSection();
                    long nanoTime8 = RecyclerView.this.getNanoTime();
                    r rVar4 = this.g;
                    long j7 = nanoTime8 - nanoTime7;
                    r.a aVarA4 = rVar4.a(a0VarK.f);
                    aVarA4.f248d = rVar4.b(aVarA4.f248d, j7);
                    accessibilityManager = RecyclerView.this.C;
                    if (accessibilityManager == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        view = a0VarK.f211a;
                        AtomicInteger atomicInteger3 = b.i.j.p.f1567a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        xVar = RecyclerView.this.o0;
                        if (xVar != null) {
                            aVar = xVar.f2002e;
                            if (aVar instanceof b.r.b.x.a) {
                                Objects.requireNonNull(aVar);
                                aVarE = b.i.j.p.e(view);
                                if (aVarE != null) {
                                    aVar.f2004e.put(view, aVarE);
                                }
                            }
                            b.i.j.p.p(view, aVar);
                        }
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (RecyclerView.this.h0.g) {
                        a0VarK.g = i;
                    }
                    z5 = z4;
                } else {
                    if ((a0VarK.j & 2) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        iF = RecyclerView.this.f209e.f(i, 0);
                        RecyclerView recyclerView7 = RecyclerView.this;
                        a0VarK.r = recyclerView7;
                        i2 = a0VarK.f;
                        long nanoTime9 = recyclerView7.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j2 = this.g.a(i2).f248d;
                            if (j2 != 0) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (!z6) {
                                z5 = true;
                                z4 = false;
                            }
                        }
                        eVar = RecyclerView.this.m;
                        Objects.requireNonNull(eVar);
                        a0VarK.f213c = iF;
                        if (eVar.f219b) {
                            a0VarK.f215e = eVar.b(iF);
                        }
                        a0VarK.s(1, 519);
                        int i14 = b.i.f.b.f1428a;
                        Trace.beginSection("RV OnBindView");
                        a0VarK.g();
                        eVar.c(a0VarK, iF);
                        list = a0VarK.k;
                        if (list != null) {
                            list.clear();
                        }
                        a0VarK.j &= -1025;
                        layoutParams = a0VarK.f211a.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f241c = true;
                        }
                        Trace.endSection();
                        long nanoTime10 = RecyclerView.this.getNanoTime();
                        r rVar5 = this.g;
                        long j8 = nanoTime10 - nanoTime9;
                        r.a aVarA5 = rVar5.a(a0VarK.f);
                        aVarA5.f248d = rVar5.b(aVarA5.f248d, j8);
                        accessibilityManager = RecyclerView.this.C;
                        if (accessibilityManager == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            view = a0VarK.f211a;
                            AtomicInteger atomicInteger4 = b.i.j.p.f1567a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            xVar = RecyclerView.this.o0;
                            if (xVar != null) {
                                aVar = xVar.f2002e;
                                if (aVar instanceof b.r.b.x.a) {
                                    Objects.requireNonNull(aVar);
                                    aVarE = b.i.j.p.e(view);
                                    if (aVarE != null) {
                                        aVar.f2004e.put(view, aVarE);
                                    }
                                }
                                b.i.j.p.p(view, aVar);
                            }
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (RecyclerView.this.h0.g) {
                            a0VarK.g = i;
                        }
                        z5 = z4;
                    } else {
                        iF = RecyclerView.this.f209e.f(i, 0);
                        RecyclerView recyclerView8 = RecyclerView.this;
                        a0VarK.r = recyclerView8;
                        i2 = a0VarK.f;
                        long nanoTime11 = recyclerView8.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j2 = this.g.a(i2).f248d;
                            if (j2 != 0) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (!z6) {
                                z5 = true;
                                z4 = false;
                            }
                        }
                        eVar = RecyclerView.this.m;
                        Objects.requireNonNull(eVar);
                        a0VarK.f213c = iF;
                        if (eVar.f219b) {
                            a0VarK.f215e = eVar.b(iF);
                        }
                        a0VarK.s(1, 519);
                        int i15 = b.i.f.b.f1428a;
                        Trace.beginSection("RV OnBindView");
                        a0VarK.g();
                        eVar.c(a0VarK, iF);
                        list = a0VarK.k;
                        if (list != null) {
                            list.clear();
                        }
                        a0VarK.j &= -1025;
                        layoutParams = a0VarK.f211a.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f241c = true;
                        }
                        Trace.endSection();
                        long nanoTime12 = RecyclerView.this.getNanoTime();
                        r rVar6 = this.g;
                        long j9 = nanoTime12 - nanoTime11;
                        r.a aVarA6 = rVar6.a(a0VarK.f);
                        aVarA6.f248d = rVar6.b(aVarA6.f248d, j9);
                        accessibilityManager = RecyclerView.this.C;
                        if (accessibilityManager == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            view = a0VarK.f211a;
                            AtomicInteger atomicInteger5 = b.i.j.p.f1567a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            xVar = RecyclerView.this.o0;
                            if (xVar != null) {
                                aVar = xVar.f2002e;
                                if (aVar instanceof b.r.b.x.a) {
                                    Objects.requireNonNull(aVar);
                                    aVarE = b.i.j.p.e(view);
                                    if (aVarE != null) {
                                        aVar.f2004e.put(view, aVarE);
                                    }
                                }
                                b.i.j.p.p(view, aVar);
                            }
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (RecyclerView.this.h0.g) {
                            a0VarK.g = i;
                        }
                        z5 = z4;
                    }
                }
            } else if (a0VarK.j()) {
                iF = RecyclerView.this.f209e.f(i, 0);
                RecyclerView recyclerView9 = RecyclerView.this;
                a0VarK.r = recyclerView9;
                i2 = a0VarK.f;
                long nanoTime13 = recyclerView9.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j2 = this.g.a(i2).f248d;
                    if (j2 != 0) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (!z6) {
                        z5 = true;
                        z4 = false;
                    }
                }
                eVar = RecyclerView.this.m;
                Objects.requireNonNull(eVar);
                a0VarK.f213c = iF;
                if (eVar.f219b) {
                    a0VarK.f215e = eVar.b(iF);
                }
                a0VarK.s(1, 519);
                int i16 = b.i.f.b.f1428a;
                Trace.beginSection("RV OnBindView");
                a0VarK.g();
                eVar.c(a0VarK, iF);
                list = a0VarK.k;
                if (list != null) {
                    list.clear();
                }
                a0VarK.j &= -1025;
                layoutParams = a0VarK.f211a.getLayoutParams();
                if (layoutParams instanceof n) {
                    ((n) layoutParams).f241c = true;
                }
                Trace.endSection();
                long nanoTime14 = RecyclerView.this.getNanoTime();
                r rVar7 = this.g;
                long j10 = nanoTime14 - nanoTime13;
                r.a aVarA7 = rVar7.a(a0VarK.f);
                aVarA7.f248d = rVar7.b(aVarA7.f248d, j10);
                accessibilityManager = RecyclerView.this.C;
                if (accessibilityManager == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    view = a0VarK.f211a;
                    AtomicInteger atomicInteger6 = b.i.j.p.f1567a;
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    xVar = RecyclerView.this.o0;
                    if (xVar != null) {
                        aVar = xVar.f2002e;
                        if (aVar instanceof b.r.b.x.a) {
                            Objects.requireNonNull(aVar);
                            aVarE = b.i.j.p.e(view);
                            if (aVarE != null) {
                                aVar.f2004e.put(view, aVarE);
                            }
                        }
                        b.i.j.p.p(view, aVar);
                    }
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (RecyclerView.this.h0.g) {
                    a0VarK.g = i;
                }
                z5 = z4;
            } else {
                if ((a0VarK.j & 2) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    iF = RecyclerView.this.f209e.f(i, 0);
                    RecyclerView recyclerView10 = RecyclerView.this;
                    a0VarK.r = recyclerView10;
                    i2 = a0VarK.f;
                    long nanoTime15 = recyclerView10.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j2 = this.g.a(i2).f248d;
                        if (j2 != 0) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (!z6) {
                            z5 = true;
                            z4 = false;
                        }
                    }
                    eVar = RecyclerView.this.m;
                    Objects.requireNonNull(eVar);
                    a0VarK.f213c = iF;
                    if (eVar.f219b) {
                        a0VarK.f215e = eVar.b(iF);
                    }
                    a0VarK.s(1, 519);
                    int i17 = b.i.f.b.f1428a;
                    Trace.beginSection("RV OnBindView");
                    a0VarK.g();
                    eVar.c(a0VarK, iF);
                    list = a0VarK.k;
                    if (list != null) {
                        list.clear();
                    }
                    a0VarK.j &= -1025;
                    layoutParams = a0VarK.f211a.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).f241c = true;
                    }
                    Trace.endSection();
                    long nanoTime16 = RecyclerView.this.getNanoTime();
                    r rVar8 = this.g;
                    long j11 = nanoTime16 - nanoTime15;
                    r.a aVarA8 = rVar8.a(a0VarK.f);
                    aVarA8.f248d = rVar8.b(aVarA8.f248d, j11);
                    accessibilityManager = RecyclerView.this.C;
                    if (accessibilityManager == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        view = a0VarK.f211a;
                        AtomicInteger atomicInteger7 = b.i.j.p.f1567a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        xVar = RecyclerView.this.o0;
                        if (xVar != null) {
                            aVar = xVar.f2002e;
                            if (aVar instanceof b.r.b.x.a) {
                                Objects.requireNonNull(aVar);
                                aVarE = b.i.j.p.e(view);
                                if (aVarE != null) {
                                    aVar.f2004e.put(view, aVarE);
                                }
                            }
                            b.i.j.p.p(view, aVar);
                        }
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (RecyclerView.this.h0.g) {
                        a0VarK.g = i;
                    }
                    z5 = z4;
                } else {
                    iF = RecyclerView.this.f209e.f(i, 0);
                    RecyclerView recyclerView11 = RecyclerView.this;
                    a0VarK.r = recyclerView11;
                    i2 = a0VarK.f;
                    long nanoTime17 = recyclerView11.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j2 = this.g.a(i2).f248d;
                        if (j2 != 0) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (!z6) {
                            z5 = true;
                            z4 = false;
                        }
                    }
                    eVar = RecyclerView.this.m;
                    Objects.requireNonNull(eVar);
                    a0VarK.f213c = iF;
                    if (eVar.f219b) {
                        a0VarK.f215e = eVar.b(iF);
                    }
                    a0VarK.s(1, 519);
                    int i18 = b.i.f.b.f1428a;
                    Trace.beginSection("RV OnBindView");
                    a0VarK.g();
                    eVar.c(a0VarK, iF);
                    list = a0VarK.k;
                    if (list != null) {
                        list.clear();
                    }
                    a0VarK.j &= -1025;
                    layoutParams = a0VarK.f211a.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).f241c = true;
                    }
                    Trace.endSection();
                    long nanoTime18 = RecyclerView.this.getNanoTime();
                    r rVar9 = this.g;
                    long j12 = nanoTime18 - nanoTime17;
                    r.a aVarA9 = rVar9.a(a0VarK.f);
                    aVarA9.f248d = rVar9.b(aVarA9.f248d, j12);
                    accessibilityManager = RecyclerView.this.C;
                    if (accessibilityManager == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        view = a0VarK.f211a;
                        AtomicInteger atomicInteger8 = b.i.j.p.f1567a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        xVar = RecyclerView.this.o0;
                        if (xVar != null) {
                            aVar = xVar.f2002e;
                            if (aVar instanceof b.r.b.x.a) {
                                Objects.requireNonNull(aVar);
                                aVarE = b.i.j.p.e(view);
                                if (aVarE != null) {
                                    aVar.f2004e.put(view, aVarE);
                                }
                            }
                            b.i.j.p.p(view, aVar);
                        }
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (RecyclerView.this.h0.g) {
                        a0VarK.g = i;
                    }
                    z5 = z4;
                }
            }
            layoutParams2 = a0VarK.f211a.getLayoutParams();
            if (layoutParams2 != null) {
                if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams2);
                } else {
                    nVar = (n) layoutParams2;
                }
                nVar.f239a = a0VarK;
                if (z2) {
                    z9 = z5;
                }
                nVar.f242d = z9;
                return a0VarK;
            }
            layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
            nVar = (n) layoutParamsGenerateLayoutParams;
            a0VarK.f211a.setLayoutParams(nVar);
            nVar.f239a = a0VarK;
            if (z2) {
                z9 = z5;
            }
            nVar.f242d = z9;
            return a0VarK;
        }

        public void k(a0 a0Var) {
            (a0Var.o ? this.f250b : this.f249a).remove(a0Var);
            a0Var.n = null;
            a0Var.o = false;
            a0Var.d();
        }

        public void l() {
            m mVar = RecyclerView.this.n;
            this.f = this.f253e + (mVar != null ? mVar.l : 0);
            for (int size = this.f251c.size() - 1; size >= 0 && this.f251c.size() > this.f; size--) {
                f(size);
            }
        }
    }

    public interface t {
        void a(a0 a0Var);
    }

    public class u extends g {
        public u() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void a() {
            RecyclerView.this.i(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.h0.f = true;
            recyclerView.b0(true);
            if (RecyclerView.this.f209e.g()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void b(int i, int i2, Object obj) {
            RecyclerView.this.i(null);
            b.r.b.a aVar = RecyclerView.this.f209e;
            Objects.requireNonNull(aVar);
            boolean z = false;
            if (i2 >= 1) {
                aVar.f1902b.add(aVar.h(4, i, i2, obj));
                aVar.f |= 4;
                if (aVar.f1902b.size() == 1) {
                    z = true;
                }
            }
            if (z) {
                int[] iArr = RecyclerView.y0;
                RecyclerView recyclerView = RecyclerView.this;
                if (!recyclerView.t || !recyclerView.s) {
                    recyclerView.B = true;
                    recyclerView.requestLayout();
                } else {
                    Runnable runnable = recyclerView.i;
                    AtomicInteger atomicInteger = b.i.j.p.f1567a;
                    recyclerView.postOnAnimation(runnable);
                }
            }
        }
    }

    public static class v extends b.k.a.a {
        public static final Parcelable.Creator<v> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Parcelable f255d;

        public static class a implements Parcelable.ClassLoaderCreator<v> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new v(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new v[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public v createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new v(parcel, classLoader);
            }
        }

        public v(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f255d = parcel.readParcelable(classLoader == null ? m.class.getClassLoader() : classLoader);
        }

        public v(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // b.k.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1614b, i);
            parcel.writeParcelable(this.f255d, 0);
        }
    }

    public static abstract class w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m f258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f260e;
        public View f;
        public boolean h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f256a = -1;
        public final a g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f261a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f262b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f264d = -1;
            public boolean f = false;
            public int g = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f263c = Integer.MIN_VALUE;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Interpolator f265e = null;

            public a(int i, int i2) {
                this.f261a = i;
                this.f262b = i2;
            }

            public void a(RecyclerView recyclerView) {
                int i = this.f264d;
                if (i >= 0) {
                    this.f264d = -1;
                    recyclerView.P(i);
                    this.f = false;
                    return;
                }
                if (!this.f) {
                    this.g = 0;
                    return;
                }
                Interpolator interpolator = this.f265e;
                if (interpolator != null && this.f263c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i2 = this.f263c;
                if (i2 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.e0.b(this.f261a, this.f262b, i2, interpolator);
                int i3 = this.g + 1;
                this.g = i3;
                if (i3 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f = false;
            }

            public void b(int i, int i2, int i3, Interpolator interpolator) {
                this.f261a = i;
                this.f262b = i2;
                this.f263c = i3;
                this.f265e = interpolator;
                this.f = true;
            }
        }

        public interface b {
            PointF a(int i);
        }

        public PointF a(int i) {
            Object obj = this.f258c;
            if (obj instanceof b) {
                return ((b) obj).a(i);
            }
            StringBuilder sbJ = c.a.a.a.a.j("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            sbJ.append(b.class.getCanonicalName());
            Log.w("RecyclerView", sbJ.toString());
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
        public void b(int i, int i2) {
            PointF pointFA;
            RecyclerView recyclerView = this.f257b;
            if (this.f256a == -1 || recyclerView == null) {
                d();
            }
            if (this.f259d && this.f == null && this.f258c != null && (pointFA = a(this.f256a)) != null) {
                float f = pointFA.x;
                if (f != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.h0((int) Math.signum(f), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f259d = false;
            View view = this.f;
            if (view != null) {
                Objects.requireNonNull(this.f257b);
                a0 a0VarK = RecyclerView.K(view);
                if ((a0VarK != null ? a0VarK.f() : -1) == this.f256a) {
                    c(this.f, recyclerView.h0, this.g);
                    this.g.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.f260e) {
                x xVar = recyclerView.h0;
                a aVar = this.g;
                b.r.b.o oVar = (b.r.b.o) this;
                if (oVar.f257b.n.y() == 0) {
                    oVar.d();
                } else {
                    int i3 = oVar.o;
                    int i4 = i3 - i;
                    if (i3 * i4 <= 0) {
                        i4 = 0;
                    }
                    oVar.o = i4;
                    int i5 = oVar.p;
                    int i6 = i5 - i2;
                    if (i5 * i6 <= 0) {
                        i6 = 0;
                    }
                    oVar.p = i6;
                    if (i4 == 0 && i6 == 0) {
                        PointF pointFA2 = oVar.a(oVar.f256a);
                        if (pointFA2 != null) {
                            float f2 = pointFA2.x;
                            if (f2 == 0.0f && pointFA2.y == 0.0f) {
                                aVar.f264d = oVar.f256a;
                                oVar.d();
                            } else {
                                float f3 = pointFA2.y;
                                float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                                float f4 = pointFA2.x / fSqrt;
                                pointFA2.x = f4;
                                float f5 = pointFA2.y / fSqrt;
                                pointFA2.y = f5;
                                oVar.k = pointFA2;
                                oVar.o = (int) (f4 * 10000.0f);
                                oVar.p = (int) (f5 * 10000.0f);
                                aVar.b((int) (oVar.o * 1.2f), (int) (oVar.p * 1.2f), (int) (oVar.g(10000) * 1.2f), oVar.i);
                            }
                        } else {
                            aVar.f264d = oVar.f256a;
                            oVar.d();
                        }
                    }
                }
                a aVar2 = this.g;
                boolean z = aVar2.f264d >= 0;
                aVar2.a(recyclerView);
                if (z && this.f260e) {
                    this.f259d = true;
                    recyclerView.e0.a();
                }
            }
        }

        public abstract void c(View view, x xVar, a aVar);

        public final void d() {
            if (this.f260e) {
                this.f260e = false;
                b.r.b.o oVar = (b.r.b.o) this;
                oVar.p = 0;
                oVar.o = 0;
                oVar.k = null;
                this.f257b.h0.f266a = -1;
                this.f = null;
                this.f256a = -1;
                this.f259d = false;
                m mVar = this.f258c;
                if (mVar.g == this) {
                    mVar.g = null;
                }
                this.f258c = null;
                this.f257b = null;
            }
        }
    }

    public static class x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f266a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f267b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f268c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f269d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f270e = 0;
        public boolean f = false;
        public boolean g = false;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = false;
        public int l;
        public long m;
        public int n;

        public void a(int i) {
            if ((this.f269d & i) != 0) {
                return;
            }
            StringBuilder sbJ = c.a.a.a.a.j("Layout state should be one of ");
            sbJ.append(Integer.toBinaryString(i));
            sbJ.append(" but it is ");
            sbJ.append(Integer.toBinaryString(this.f269d));
            throw new IllegalStateException(sbJ.toString());
        }

        public int b() {
            return this.g ? this.f267b - this.f268c : this.f270e;
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("State{mTargetPosition=");
            sbJ.append(this.f266a);
            sbJ.append(", mData=");
            sbJ.append((Object) null);
            sbJ.append(", mItemCount=");
            sbJ.append(this.f270e);
            sbJ.append(", mIsMeasuring=");
            sbJ.append(this.i);
            sbJ.append(", mPreviousLayoutItemCount=");
            sbJ.append(this.f267b);
            sbJ.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sbJ.append(this.f268c);
            sbJ.append(", mStructureChanged=");
            sbJ.append(this.f);
            sbJ.append(", mInPreLayout=");
            sbJ.append(this.g);
            sbJ.append(", mRunSimpleAnimations=");
            sbJ.append(this.j);
            sbJ.append(", mRunPredictiveAnimations=");
            sbJ.append(this.k);
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    public static abstract class y {
    }

    public class z implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public OverScroller f273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Interpolator f274e;
        public boolean f;
        public boolean g;

        public z() {
            Interpolator interpolator = RecyclerView.A0;
            this.f274e = interpolator;
            this.f = false;
            this.g = false;
            this.f273d = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public void a() {
            if (this.f) {
                this.g = true;
                return;
            }
            RecyclerView.this.removeCallbacks(this);
            RecyclerView recyclerView = RecyclerView.this;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            recyclerView.postOnAnimation(this);
        }

        public void b(int i, int i2, int i3, Interpolator interpolator) {
            int iRound;
            if (i3 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i);
                int iAbs2 = Math.abs(i2);
                boolean z = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0);
                int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                RecyclerView recyclerView = RecyclerView.this;
                int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
                int i4 = width / 2;
                float f = width;
                float f2 = i4;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
                }
                i3 = Math.min(iRound, 2000);
            }
            int i5 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.A0;
            }
            if (this.f274e != interpolator) {
                this.f274e = interpolator;
                this.f273d = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f272c = 0;
            this.f271b = 0;
            RecyclerView.this.setScrollState(2);
            this.f273d.startScroll(0, 0, i, i2, i5);
            a();
        }

        public void c() {
            RecyclerView.this.removeCallbacks(this);
            this.f273d.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.n == null) {
                c();
                return;
            }
            this.g = false;
            this.f = true;
            recyclerView.n();
            OverScroller overScroller = this.f273d;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.f271b;
                int i5 = currY - this.f272c;
                this.f271b = currX;
                this.f272c = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.u0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.t(i4, i5, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.u0;
                    i4 -= iArr2[0];
                    i5 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m(i4, i5);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.m != null) {
                    int[] iArr3 = recyclerView3.u0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.h0(i4, i5, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.u0;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i4 -= i2;
                    i5 -= i;
                    w wVar = recyclerView4.n.g;
                    if (wVar != null && !wVar.f259d && wVar.f260e) {
                        int iB = recyclerView4.h0.b();
                        if (iB == 0) {
                            wVar.d();
                        } else {
                            if (wVar.f256a >= iB) {
                                wVar.f256a = iB - 1;
                            }
                            wVar.b(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.p.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.u0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.u(i2, i, i4, i5, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.u0;
                int i6 = i4 - iArr6[0];
                int i7 = i5 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.v(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i6 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i7 != 0));
                RecyclerView recyclerView7 = RecyclerView.this;
                w wVar2 = recyclerView7.n.g;
                if ((wVar2 != null && wVar2.f259d) || !z) {
                    a();
                    RecyclerView recyclerView8 = RecyclerView.this;
                    b.r.b.m mVar = recyclerView8.f0;
                    if (mVar != null) {
                        mVar.a(recyclerView8, i2, i);
                    }
                } else {
                    if (recyclerView7.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i6 < 0) {
                            i3 = -currVelocity;
                        } else {
                            i3 = i6 > 0 ? currVelocity : 0;
                        }
                        if (i7 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i7 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView recyclerView9 = RecyclerView.this;
                        Objects.requireNonNull(recyclerView9);
                        if (i3 < 0) {
                            recyclerView9.x();
                            if (recyclerView9.I.isFinished()) {
                                recyclerView9.I.onAbsorb(-i3);
                            }
                        } else if (i3 > 0) {
                            recyclerView9.y();
                            if (recyclerView9.K.isFinished()) {
                                recyclerView9.K.onAbsorb(i3);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView9.z();
                            if (recyclerView9.J.isFinished()) {
                                recyclerView9.J.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView9.w();
                            if (recyclerView9.L.isFinished()) {
                                recyclerView9.L.onAbsorb(currVelocity);
                            }
                        }
                        if (i3 != 0 || currVelocity != 0) {
                            AtomicInteger atomicInteger = b.i.j.p.f1567a;
                            recyclerView9.postInvalidateOnAnimation();
                        }
                    }
                    int[] iArr7 = RecyclerView.y0;
                    b.r.b.m.b bVar = RecyclerView.this.g0;
                    int[] iArr8 = bVar.f1981c;
                    if (iArr8 != null) {
                        Arrays.fill(iArr8, -1);
                    }
                    bVar.f1982d = 0;
                }
            }
            w wVar3 = RecyclerView.this.n.g;
            if (wVar3 != null && wVar3.f259d) {
                wVar3.b(0, 0);
            }
            this.f = false;
            if (!this.g) {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.o0(1);
            } else {
                RecyclerView.this.removeCallbacks(this);
                RecyclerView recyclerView10 = RecyclerView.this;
                AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                recyclerView10.postOnAnimation(this);
            }
        }
    }

    static {
        Class<?> cls = Integer.TYPE;
        z0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        A0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:56:0x0248 A[Catch: ClassCastException -> 0x02b6, IllegalAccessException -> 0x02d5, InstantiationException -> 0x02f4, InvocationTargetException -> 0x0311, ClassNotFoundException -> 0x032e, TryCatch #4 {ClassCastException -> 0x02b6, ClassNotFoundException -> 0x032e, IllegalAccessException -> 0x02d5, InstantiationException -> 0x02f4, InvocationTargetException -> 0x0311, blocks: (B:54:0x0242, B:56:0x0248, B:58:0x0255, B:60:0x0261, B:65:0x0286, B:64:0x0280, B:67:0x0295, B:68:0x02b5, B:57:0x0251), top: B:93:0x0242 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0251 A[Catch: ClassCastException -> 0x02b6, IllegalAccessException -> 0x02d5, InstantiationException -> 0x02f4, InvocationTargetException -> 0x0311, ClassNotFoundException -> 0x032e, TryCatch #4 {ClassCastException -> 0x02b6, ClassNotFoundException -> 0x032e, IllegalAccessException -> 0x02d5, InstantiationException -> 0x02f4, InvocationTargetException -> 0x0311, blocks: (B:54:0x0242, B:56:0x0248, B:58:0x0255, B:60:0x0261, B:65:0x0286, B:64:0x0280, B:67:0x0295, B:68:0x02b5, B:57:0x0251), top: B:93:0x0242 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        ?? r8;
        StringBuilder sb;
        String str;
        ClassLoader classLoader;
        Class<? extends U> clsAsSubclass;
        Constructor constructor;
        super(context, attributeSet, i2);
        int i3 = Build.VERSION.SDK_INT;
        this.f206b = new u();
        this.f207c = new s();
        this.g = new b0();
        this.i = new a();
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        this.p = new ArrayList<>();
        this.q = new ArrayList<>();
        this.w = 0;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        this.H = new i();
        this.M = new b.r.b.k();
        this.N = 0;
        this.O = -1;
        this.b0 = Float.MIN_VALUE;
        this.c0 = Float.MIN_VALUE;
        this.d0 = true;
        this.e0 = new z();
        this.g0 = new b.r.b.m.b();
        this.h0 = new x();
        this.k0 = false;
        this.l0 = false;
        this.m0 = new k();
        this.n0 = false;
        char c2 = 2;
        this.q0 = new int[2];
        this.s0 = new int[2];
        this.t0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new ArrayList();
        this.w0 = new b();
        this.x0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.U = viewConfiguration.getScaledTouchSlop();
        Method method = b.i.j.v.f1583a;
        this.b0 = i3 >= 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : b.i.j.v.a(viewConfiguration, context);
        this.c0 = i3 >= 26 ? viewConfiguration.getScaledVerticalScrollFactor() : b.i.j.v.a(viewConfiguration, context);
        this.W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.M.f220a = this.m0;
        this.f209e = new b.r.b.a(new b.r.b.w(this));
        this.f = new b.r.b.b(new b.r.b.v(this));
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        if ((i3 >= 26 ? getImportantForAutofill() : 0) == 0 && i3 >= 26) {
            setImportantForAutofill(8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new b.r.b.x(this));
        int[] iArr = b.r.a.f1900a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        if (i3 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.u = z2;
        int i4 = 4;
        if (z2) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(c.a.a.a.a.q(this, c.a.a.a.a.j("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            new b.r.b.l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(tech.maryandrew.mangacolorizer.R.dimen.fastscroll_margin));
            i4 = 4;
            c2 = 2;
            r8 = 1;
        } else {
            r8 = 1;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                try {
                    try {
                        if (strTrim.charAt(0) == '.') {
                            sb = new StringBuilder();
                            sb.append(context.getPackageName());
                        } else {
                            if (!strTrim.contains(".")) {
                                sb = new StringBuilder();
                                sb.append(RecyclerView.class.getPackage().getName());
                                sb.append('.');
                            }
                            str = strTrim;
                            if (isInEditMode()) {
                                classLoader = getClass().getClassLoader();
                            } else {
                                classLoader = context.getClassLoader();
                            }
                            clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(m.class);
                            Object[] objArr = null;
                            Constructor constructor2 = clsAsSubclass.getConstructor(z0);
                            Object[] objArr2 = new Object[i4];
                            objArr2[0] = context;
                            objArr2[r8] = attributeSet;
                            objArr2[c2] = Integer.valueOf(i2);
                            objArr2[3] = 0;
                            objArr = objArr2;
                            constructor = constructor2;
                            constructor.setAccessible(r8);
                            setLayoutManager((m) constructor.newInstance(objArr));
                        }
                        Constructor constructor3 = clsAsSubclass.getConstructor(z0);
                        Object[] objArr3 = new Object[i4];
                        objArr3[0] = context;
                        objArr3[r8] = attributeSet;
                        objArr3[c2] = Integer.valueOf(i2);
                        objArr3[3] = 0;
                        objArr = objArr3;
                        constructor = constructor3;
                    } catch (NoSuchMethodException e2) {
                        try {
                            constructor = clsAsSubclass.getConstructor(new Class[0]);
                        } catch (NoSuchMethodException e3) {
                            e3.initCause(e2);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e3);
                        }
                    }
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(m.class);
                    Object[] objArr4 = null;
                    constructor.setAccessible(r8);
                    setLayoutManager((m) constructor.newInstance(objArr4));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e4);
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e6);
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e7);
                } catch (InvocationTargetException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e8);
                }
                sb.append(strTrim);
                strTrim = sb.toString();
                str = strTrim;
            }
        }
        int[] iArr2 = y0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i2, 0);
        if (i3 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i2, 0);
        }
        boolean z3 = typedArrayObtainStyledAttributes2.getBoolean(0, r8);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z3);
    }

    public static RecyclerView F(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewF = F(viewGroup.getChildAt(i2));
            if (recyclerViewF != null) {
                return recyclerViewF;
            }
        }
        return null;
    }

    public static a0 K(View view) {
        if (view == null) {
            return null;
        }
        return ((n) view.getLayoutParams()).f239a;
    }

    private b.i.j.g getScrollingChildHelper() {
        if (this.r0 == null) {
            this.r0 = new b.i.j.g(this);
        }
        return this.r0;
    }

    public static void k(a0 a0Var) {
        WeakReference<RecyclerView> weakReference = a0Var.f212b;
        if (weakReference == null) {
            return;
        }
        Object parent = weakReference.get();
        while (true) {
            View view = (View) parent;
            while (true) {
                if (view == null) {
                    a0Var.f212b = null;
                    return;
                } else {
                    if (view == a0Var.f211a) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    } else {
                        view = null;
                    }
                }
            }
        }
    }

    public String A() {
        StringBuilder sbJ = c.a.a.a.a.j(" ");
        sbJ.append(super.toString());
        sbJ.append(", adapter:");
        sbJ.append(this.m);
        sbJ.append(", layout:");
        sbJ.append(this.n);
        sbJ.append(", context:");
        sbJ.append(getContext());
        return sbJ.toString();
    }

    public final void B(x xVar) {
        if (getScrollState() != 2) {
            Objects.requireNonNull(xVar);
            return;
        }
        OverScroller overScroller = this.e0.f273d;
        overScroller.getFinalX();
        overScroller.getCurrX();
        Objects.requireNonNull(xVar);
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View C(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.q.size();
        for (int i2 = 0; i2 < size; i2++) {
            p pVar = this.q.get(i2);
            if (pVar.a(this, motionEvent) && action != 3) {
                this.r = pVar;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        int iE = this.f.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < iE; i4++) {
            a0 a0VarK = K(this.f.d(i4));
            if (!a0VarK.u()) {
                int iF = a0VarK.f();
                if (iF < i2) {
                    i2 = iF;
                }
                if (iF > i3) {
                    i3 = iF;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public a0 G(int i2) {
        a0 a0Var = null;
        if (this.D) {
            return null;
        }
        int iH = this.f.h();
        for (int i3 = 0; i3 < iH; i3++) {
            a0 a0VarK = K(this.f.g(i3));
            if (a0VarK != null && !a0VarK.m() && H(a0VarK) == i2) {
                if (!this.f.k(a0VarK.f211a)) {
                    return a0VarK;
                }
                a0Var = a0VarK;
            }
        }
        return a0Var;
    }

    public int H(a0 a0Var) {
        if (!a0Var.h(524) && a0Var.j()) {
            b.r.b.a aVar = this.f209e;
            int i2 = a0Var.f213c;
            int size = aVar.f1902b.size();
            for (int i3 = 0; i3 < size; i3++) {
                b.r.b.a.b bVar = aVar.f1902b.get(i3);
                int i4 = bVar.f1906a;
                if (i4 != 1) {
                    if (i4 == 2) {
                        int i5 = bVar.f1907b;
                        if (i5 <= i2) {
                            int i6 = bVar.f1909d;
                            if (i5 + i6 <= i2) {
                                i2 -= i6;
                            }
                        } else {
                            continue;
                        }
                    } else if (i4 == 8) {
                        int i7 = bVar.f1907b;
                        if (i7 == i2) {
                            i2 = bVar.f1909d;
                        } else {
                            if (i7 < i2) {
                                i2--;
                            }
                            if (bVar.f1909d <= i2) {
                                i2++;
                            }
                        }
                    }
                } else if (bVar.f1907b <= i2) {
                    i2 += bVar.f1909d;
                }
            }
            return i2;
        }
        return -1;
    }

    public long I(a0 a0Var) {
        return this.m.f219b ? a0Var.f215e : a0Var.f213c;
    }

    public a0 J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public Rect L(View view) {
        n nVar = (n) view.getLayoutParams();
        if (!nVar.f241c) {
            return nVar.f240b;
        }
        if (this.h0.g && (nVar.b() || nVar.f239a.k())) {
            return nVar.f240b;
        }
        Rect rect = nVar.f240b;
        rect.set(0, 0, 0, 0);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.j.set(0, 0, 0, 0);
            l lVar = this.p.get(i2);
            Rect rect2 = this.j;
            Objects.requireNonNull(lVar);
            ((n) view.getLayoutParams()).a();
            rect2.set(0, 0, 0, 0);
            int i3 = rect.left;
            Rect rect3 = this.j;
            rect.left = i3 + rect3.left;
            rect.top += rect3.top;
            rect.right += rect3.right;
            rect.bottom += rect3.bottom;
        }
        nVar.f241c = false;
        return rect;
    }

    public boolean M() {
        return !this.v || this.D || this.f209e.g();
    }

    public void N() {
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    public boolean O() {
        return this.F > 0;
    }

    public void P(int i2) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.M0(i2);
        awakenScrollBars();
    }

    public void Q() {
        int iH = this.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            ((n) this.f.g(i2).getLayoutParams()).f241c = true;
        }
        s sVar = this.f207c;
        int size = sVar.f251c.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar = (n) sVar.f251c.get(i3).f211a.getLayoutParams();
            if (nVar != null) {
                nVar.f241c = true;
            }
        }
    }

    public void R(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int iH = this.f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            a0 a0VarK = K(this.f.g(i5));
            if (a0VarK != null && !a0VarK.u()) {
                int i6 = a0VarK.f213c;
                if (i6 >= i4) {
                    a0VarK.q(-i3, z2);
                } else if (i6 >= i2) {
                    a0VarK.b(8);
                    a0VarK.q(-i3, z2);
                    a0VarK.f213c = i2 - 1;
                }
                this.h0.f = true;
            }
        }
        s sVar = this.f207c;
        int size = sVar.f251c.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            a0 a0Var = sVar.f251c.get(size);
            if (a0Var != null) {
                int i7 = a0Var.f213c;
                if (i7 >= i4) {
                    a0Var.q(-i3, z2);
                } else if (i7 >= i2) {
                    a0Var.b(8);
                    sVar.f(size);
                }
            }
        }
    }

    public void S() {
    }

    public void T() {
    }

    public void U() {
        this.F++;
    }

    public void V(boolean z2) {
        int i2;
        int i3 = this.F - 1;
        this.F = i3;
        if (i3 < 1) {
            this.F = 0;
            if (z2) {
                int i4 = this.A;
                this.A = 0;
                if (i4 != 0) {
                    AccessibilityManager accessibilityManager = this.C;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(2048);
                        accessibilityEventObtain.setContentChangeTypes(i4);
                        sendAccessibilityEventUnchecked(accessibilityEventObtain);
                    }
                }
                for (int size = this.v0.size() - 1; size >= 0; size--) {
                    a0 a0Var = this.v0.get(size);
                    if (a0Var.f211a.getParent() == this && !a0Var.u() && (i2 = a0Var.q) != -1) {
                        View view = a0Var.f211a;
                        AtomicInteger atomicInteger = b.i.j.p.f1567a;
                        view.setImportantForAccessibility(i2);
                        a0Var.q = -1;
                    }
                }
                this.v0.clear();
            }
        }
    }

    public final void W(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.O) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.O = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.S = x2;
            this.Q = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.T = y2;
            this.R = y2;
        }
    }

    public void X() {
    }

    public void Y() {
    }

    public void Z() {
        if (this.n0 || !this.s) {
            return;
        }
        Runnable runnable = this.w0;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        postOnAnimation(runnable);
        this.n0 = true;
    }

    public final void a0() {
        boolean z2;
        boolean z3 = false;
        if (this.D) {
            b.r.b.a aVar = this.f209e;
            aVar.l(aVar.f1902b);
            aVar.l(aVar.f1903c);
            aVar.f = 0;
            if (this.E) {
                this.n.p0(this);
            }
        }
        if (this.M != null && this.n.Y0()) {
            this.f209e.j();
        } else {
            this.f209e.c();
        }
        boolean z4 = this.k0 || this.l0;
        x xVar = this.h0;
        boolean z5 = this.v && this.M != null && ((z2 = this.D) || z4 || this.n.h) && (!z2 || this.m.f219b);
        xVar.j = z5;
        if (z5 && z4 && !this.D) {
            if (this.M != null && this.n.Y0()) {
                z3 = true;
            }
        }
        xVar.k = z3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        m mVar = this.n;
        if (mVar == null || !mVar.e0()) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public void b0(boolean z2) {
        this.E = z2 | this.E;
        this.D = true;
        int iH = this.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            a0 a0VarK = K(this.f.g(i2));
            if (a0VarK != null && !a0VarK.u()) {
                a0VarK.b(6);
            }
        }
        Q();
        s sVar = this.f207c;
        int size = sVar.f251c.size();
        for (int i3 = 0; i3 < size; i3++) {
            a0 a0Var = sVar.f251c.get(i3);
            if (a0Var != null) {
                a0Var.b(6);
                a0Var.a(null);
            }
        }
        e eVar = RecyclerView.this.m;
        if (eVar == null || !eVar.f219b) {
            sVar.e();
        }
    }

    public void c0(a0 a0Var, j.c cVar) {
        a0Var.s(0, 8192);
        if (this.h0.h && a0Var.p() && !a0Var.m() && !a0Var.u()) {
            this.g.f1923b.g(I(a0Var), a0Var);
        }
        this.g.c(a0Var, cVar);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof n) && this.n.g((n) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        m mVar = this.n;
        if (mVar != null && mVar.e()) {
            return this.n.k(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        m mVar = this.n;
        if (mVar != null && mVar.e()) {
            return this.n.l(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        m mVar = this.n;
        if (mVar != null && mVar.e()) {
            return this.n.m(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        m mVar = this.n;
        if (mVar != null && mVar.f()) {
            return this.n.n(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        m mVar = this.n;
        if (mVar != null && mVar.f()) {
            return this.n.o(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        m mVar = this.n;
        if (mVar != null && mVar.f()) {
            return this.n.p(this.h0);
        }
        return 0;
    }

    public void d0() {
        j jVar = this.M;
        if (jVar != null) {
            jVar.f();
        }
        m mVar = this.n;
        if (mVar != null) {
            mVar.E0(this.f207c);
            this.n.F0(this.f207c);
        }
        this.f207c.b();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().e(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z2;
        float paddingRight;
        float paddingBottom;
        super.draw(canvas);
        int size = this.p.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.p.get(i2).e(canvas, this, this.h0);
        }
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.I;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.J;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.K;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.h) {
                paddingRight = getPaddingRight() + (-getWidth());
                paddingBottom = getPaddingBottom() + (-getHeight());
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(iSave4);
        }
        if ((z2 || this.M == null || this.p.size() <= 0 || !this.M.g()) ? z2 : true) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void e0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof n) {
            n nVar = (n) layoutParams;
            if (!nVar.f241c) {
                Rect rect = nVar.f240b;
                Rect rect2 = this.j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.j);
            offsetRectIntoDescendantCoords(view, this.j);
        }
        this.n.J0(this, view, this.j, !this.v, view2 == null);
    }

    public final void f(a0 a0Var) {
        View view = a0Var.f211a;
        boolean z2 = view.getParent() == this;
        this.f207c.k(J(view));
        if (a0Var.o()) {
            this.f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        b.r.b.b bVar = this.f;
        if (!z2) {
            bVar.a(view, -1, true);
            return;
        }
        int iIndexOfChild = ((b.r.b.v) bVar.f1917a).f1999a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            bVar.f1918b.h(iIndexOfChild);
            bVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void f0() {
        VelocityTracker velocityTracker = this.P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        o0(0);
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x019b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewI0;
        int i3;
        byte b2;
        boolean z2;
        View viewN0 = this.n.n0();
        if (viewN0 != null) {
            return viewN0;
        }
        boolean z3 = true;
        boolean z4 = (this.m == null || this.n == null || O() || this.y) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z4 && (i2 == 2 || i2 == 1)) {
            if (this.n.f()) {
                if (focusFinder.findNextFocus(this, view, i2 == 2 ? 130 : 33) == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!z2 && this.n.e()) {
                z2 = focusFinder.findNextFocus(this, view, (this.n.K() == 1) ^ (i2 == 2) ? 66 : 17) == null;
            }
            if (z2) {
                n();
                if (C(view) == null) {
                    return null;
                }
                l0();
                this.n.i0(view, i2, this.f207c, this.h0);
                n0(false);
            }
            viewI0 = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z4) {
                n();
                if (C(view) == null) {
                    return null;
                }
                l0();
                viewI0 = this.n.i0(view, i2, this.f207c, this.h0);
                n0(false);
            } else {
                viewI0 = viewFindNextFocus;
            }
        }
        if (viewI0 != null && !viewI0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i2);
            }
            e0(viewI0, null);
            return view;
        }
        if (viewI0 == null || viewI0 == this) {
            z3 = false;
        } else if (C(viewI0) == null) {
            z3 = false;
        } else if (view != null && C(view) != null) {
            this.j.set(0, 0, view.getWidth(), view.getHeight());
            this.k.set(0, 0, viewI0.getWidth(), viewI0.getHeight());
            offsetDescendantRectToMyCoords(view, this.j);
            offsetDescendantRectToMyCoords(viewI0, this.k);
            int i4 = this.n.K() == 1 ? -1 : 1;
            Rect rect = this.j;
            int i5 = rect.left;
            Rect rect2 = this.k;
            int i6 = rect2.left;
            if ((i5 < i6 || rect.right <= i6) && rect.right < rect2.right) {
                i3 = 1;
            } else {
                int i7 = rect.right;
                int i8 = rect2.right;
                i3 = ((i7 > i8 || i5 >= i8) && i5 > i6) ? -1 : 0;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                b2 = 1;
            } else {
                int i11 = rect.bottom;
                int i12 = rect2.bottom;
                b2 = ((i11 > i12 || i9 >= i12) && i9 > i10) ? (byte) -1 : (byte) 0;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 17) {
                        if (i2 != 33) {
                            if (i2 != 66) {
                                if (i2 != 130) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("Invalid direction: ");
                                    sb.append(i2);
                                    throw new IllegalArgumentException(c.a.a.a.a.q(this, sb));
                                }
                                if (b2 <= 0) {
                                    z3 = false;
                                }
                            } else if (i3 <= 0) {
                                z3 = false;
                            }
                        } else if (b2 >= 0) {
                            z3 = false;
                        }
                    } else if (i3 >= 0) {
                        z3 = false;
                    }
                } else if (b2 <= 0 && (b2 != 0 || i3 * i4 < 0)) {
                    z3 = false;
                }
            } else if (b2 >= 0 && (b2 != 0 || i3 * i4 > 0)) {
                z3 = false;
            }
        }
        return z3 ? viewI0 : super.focusSearch(view, i2);
    }

    public void g(l lVar) {
        m mVar = this.n;
        if (mVar != null) {
            mVar.d("Cannot add item decoration during a scroll  or layout");
        }
        if (this.p.isEmpty()) {
            setWillNotDraw(false);
        }
        this.p.add(lVar);
        Q();
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:39:0x010e A[DONT_INVERT, PHI: r4
      0x010e: PHI (r4v12 boolean) = (r4v10 boolean), (r4v13 boolean) binds: [B:36:0x00f5, B:38:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0110  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    public boolean g0(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        EdgeEffect edgeEffect;
        float width;
        float height;
        n();
        if (this.m != null) {
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
            h0(i2, i3, iArr);
            int[] iArr2 = this.u0;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i9;
            i5 = i8;
            i6 = i2 - i8;
            i7 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.p.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.u0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        u(i5, i4, i6, i7, this.s0, 0, iArr3);
        int[] iArr4 = this.u0;
        int i10 = i6 - iArr4[0];
        int i11 = i7 - iArr4[1];
        boolean z3 = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.S;
        int[] iArr5 = this.s0;
        this.S = i12 - iArr5[0];
        this.T -= iArr5[1];
        int[] iArr6 = this.t0;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null) {
                if (!((motionEvent.getSource() & 8194) == 8194)) {
                    float x2 = motionEvent.getX();
                    float f2 = i10;
                    float y2 = motionEvent.getY();
                    float f3 = i11;
                    if (f2 < 0.0f) {
                        x();
                        edgeEffect = this.I;
                        width = (-f2) / getWidth();
                        height = 1.0f - (y2 / getHeight());
                    } else {
                        if (f2 > 0.0f) {
                            y();
                            edgeEffect = this.K;
                            width = f2 / getWidth();
                            height = y2 / getHeight();
                        } else {
                            z2 = false;
                        }
                        if (f3 < 0.0f) {
                            z();
                            this.J.onPull((-f3) / getHeight(), x2 / getWidth());
                        } else if (f3 > 0.0f) {
                            w();
                            this.L.onPull(f3 / getHeight(), 1.0f - (x2 / getWidth()));
                        } else if (z2 || f2 != 0.0f || f3 != 0.0f) {
                            AtomicInteger atomicInteger = b.i.j.p.f1567a;
                            postInvalidateOnAnimation();
                        }
                        z2 = true;
                        if (z2) {
                            AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                            postInvalidateOnAnimation();
                        } else {
                            AtomicInteger atomicInteger3 = b.i.j.p.f1567a;
                            postInvalidateOnAnimation();
                        }
                    }
                    edgeEffect.onPull(width, height);
                    z2 = true;
                    if (f3 < 0.0f) {
                        z();
                        this.J.onPull((-f3) / getHeight(), x2 / getWidth());
                    } else if (f3 > 0.0f) {
                        w();
                        this.L.onPull(f3 / getHeight(), 1.0f - (x2 / getWidth()));
                    } else if (z2) {
                        AtomicInteger atomicInteger4 = b.i.j.p.f1567a;
                        postInvalidateOnAnimation();
                    } else {
                        AtomicInteger atomicInteger5 = b.i.j.p.f1567a;
                        postInvalidateOnAnimation();
                    }
                    z2 = true;
                    if (z2) {
                        AtomicInteger atomicInteger6 = b.i.j.p.f1567a;
                        postInvalidateOnAnimation();
                    } else {
                        AtomicInteger atomicInteger7 = b.i.j.p.f1567a;
                        postInvalidateOnAnimation();
                    }
                }
            }
            m(i2, i3);
        }
        if (i5 != 0 || i4 != 0) {
            v(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z3 && i5 == 0 && i4 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        m mVar = this.n;
        if (mVar != null) {
            return mVar.u();
        }
        throw new IllegalStateException(c.a.a.a.a.q(this, c.a.a.a.a.j("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        m mVar = this.n;
        if (mVar != null) {
            return mVar.v(getContext(), attributeSet);
        }
        throw new IllegalStateException(c.a.a.a.a.q(this, c.a.a.a.a.j("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        m mVar = this.n;
        if (mVar != null) {
            return mVar.w(layoutParams);
        }
        throw new IllegalStateException(c.a.a.a.a.q(this, c.a.a.a.a.j("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public e getAdapter() {
        return this.m;
    }

    @Override // android.view.View
    public int getBaseline() {
        m mVar = this.n;
        if (mVar == null) {
            return super.getBaseline();
        }
        Objects.requireNonNull(mVar);
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        h hVar = this.p0;
        return hVar == null ? super.getChildDrawingOrder(i2, i3) : hVar.a(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.h;
    }

    public b.r.b.x getCompatAccessibilityDelegate() {
        return this.o0;
    }

    public i getEdgeEffectFactory() {
        return this.H;
    }

    public j getItemAnimator() {
        return this.M;
    }

    public int getItemDecorationCount() {
        return this.p.size();
    }

    public m getLayoutManager() {
        return this.n;
    }

    public int getMaxFlingVelocity() {
        return this.a0;
    }

    public int getMinFlingVelocity() {
        return this.W;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public o getOnFlingListener() {
        return this.V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.d0;
    }

    public r getRecycledViewPool() {
        return this.f207c.d();
    }

    public int getScrollState() {
        return this.N;
    }

    public void h(q qVar) {
        if (this.j0 == null) {
            this.j0 = new ArrayList();
        }
        this.j0.add(qVar);
    }

    public void h0(int i2, int i3, int[] iArr) {
        a0 a0Var;
        l0();
        U();
        int i4 = b.i.f.b.f1428a;
        Trace.beginSection("RV Scroll");
        B(this.h0);
        int iL0 = i2 != 0 ? this.n.L0(i2, this.f207c, this.h0) : 0;
        int iN0 = i3 != 0 ? this.n.N0(i3, this.f207c, this.h0) : 0;
        Trace.endSection();
        int iE = this.f.e();
        for (int i5 = 0; i5 < iE; i5++) {
            View viewD = this.f.d(i5);
            a0 a0VarJ = J(viewD);
            if (a0VarJ != null && (a0Var = a0VarJ.i) != null) {
                View view = a0Var.f211a;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        V(true);
        n0(false);
        if (iArr != null) {
            iArr[0] = iL0;
            iArr[1] = iN0;
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().h(0);
    }

    public void i(String str) {
        if (O()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(c.a.a.a.a.q(this, c.a.a.a.a.j("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.G > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(c.a.a.a.a.q(this, c.a.a.a.a.j(""))));
        }
    }

    public void i0(int i2) {
        if (this.y) {
            return;
        }
        p0();
        m mVar = this.n;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            mVar.M0(i2);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.y;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f1559d;
    }

    public final void j() {
        f0();
        setScrollState(0);
    }

    public boolean j0(a0 a0Var, int i2) {
        if (O()) {
            a0Var.q = i2;
            this.v0.add(a0Var);
            return false;
        }
        View view = a0Var.f211a;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        view.setImportantForAccessibility(i2);
        return true;
    }

    public void k0(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        m mVar = this.n;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        if (!mVar.e()) {
            i2 = 0;
        }
        if (!this.n.f()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (!(i4 == Integer.MIN_VALUE || i4 > 0)) {
            scrollBy(i2, i3);
            return;
        }
        if (z2) {
            int i5 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i5 |= 2;
            }
            m0(i5, 1);
        }
        this.e0.b(i2, i3, i4, interpolator);
    }

    public void l() {
        int iH = this.f.h();
        for (int i2 = 0; i2 < iH; i2++) {
            a0 a0VarK = K(this.f.g(i2));
            if (!a0VarK.u()) {
                a0VarK.c();
            }
        }
        s sVar = this.f207c;
        int size = sVar.f251c.size();
        for (int i3 = 0; i3 < size; i3++) {
            sVar.f251c.get(i3).c();
        }
        int size2 = sVar.f249a.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sVar.f249a.get(i4).c();
        }
        ArrayList<a0> arrayList = sVar.f250b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                sVar.f250b.get(i5).c();
            }
        }
    }

    public void l0() {
        int i2 = this.w + 1;
        this.w = i2;
        if (i2 != 1 || this.y) {
            return;
        }
        this.x = false;
    }

    public void m(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.I.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            postInvalidateOnAnimation();
        }
    }

    public boolean m0(int i2, int i3) {
        return getScrollingChildHelper().i(i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public void n() {
        if (!this.v || this.D) {
            int i2 = b.i.f.b.f1428a;
            Trace.beginSection("RV FullInvalidate");
            q();
            Trace.endSection();
            return;
        }
        if (this.f209e.g()) {
            b.r.b.a aVar = this.f209e;
            int i3 = aVar.f;
            boolean z2 = false;
            if (!((i3 & 4) != 0)) {
                if (aVar.g()) {
                    return;
                }
                int i4 = b.i.f.b.f1428a;
                Trace.beginSection("RV FullInvalidate");
                q();
            } else if (!((i3 & 11) != 0)) {
                int i5 = b.i.f.b.f1428a;
                Trace.beginSection("RV PartialInvalidate");
                l0();
                U();
                this.f209e.j();
                if (!this.x) {
                    int iE = this.f.e();
                    for (int i6 = 0; i6 < iE; i6++) {
                        a0 a0VarK = K(this.f.d(i6));
                        if (a0VarK != null && !a0VarK.u() && a0VarK.p()) {
                            z2 = true;
                            break;
                        }
                    }
                    if (z2) {
                        q();
                    } else {
                        this.f209e.b();
                    }
                }
                n0(true);
                V(true);
            } else {
                if (aVar.g()) {
                    return;
                }
                int i7 = b.i.f.b.f1428a;
                Trace.beginSection("RV FullInvalidate");
                q();
            }
            Trace.endSection();
        }
    }

    public void n0(boolean z2) {
        if (this.w < 1) {
            this.w = 1;
        }
        if (!z2 && !this.y) {
            this.x = false;
        }
        if (this.w == 1) {
            if (z2 && this.x && !this.y && this.n != null && this.m != null) {
                q();
            }
            if (!this.y) {
                this.x = false;
            }
        }
        this.w--;
    }

    public void o(int i2, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        setMeasuredDimension(m.h(i2, paddingRight, getMinimumWidth()), m.h(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void o0(int i2) {
        getScrollingChildHelper().j(i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F = 0;
        this.s = true;
        this.v = this.v && !isLayoutRequested();
        m mVar = this.n;
        if (mVar != null) {
            mVar.i = true;
            mVar.f0();
        }
        this.n0 = false;
        ThreadLocal<b.r.b.m> threadLocal = b.r.b.m.f;
        b.r.b.m mVar2 = threadLocal.get();
        this.f0 = mVar2;
        if (mVar2 == null) {
            this.f0 = new b.r.b.m();
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            Display display = getDisplay();
            float f2 = 60.0f;
            if (!isInEditMode() && display != null) {
                float refreshRate = display.getRefreshRate();
                if (refreshRate >= 30.0f) {
                    f2 = refreshRate;
                }
            }
            b.r.b.m mVar3 = this.f0;
            mVar3.f1977d = (long) (1.0E9f / f2);
            threadLocal.set(mVar3);
        }
        this.f0.f1975b.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.M;
        if (jVar != null) {
            jVar.f();
        }
        p0();
        this.s = false;
        m mVar = this.n;
        if (mVar != null) {
            s sVar = this.f207c;
            mVar.i = false;
            mVar.h0(this, sVar);
        }
        this.v0.clear();
        removeCallbacks(this.w0);
        Objects.requireNonNull(this.g);
        while (b0.a.f1924d.b() != null) {
        }
        b.r.b.m mVar2 = this.f0;
        if (mVar2 != null) {
            mVar2.f1975b.remove(this);
            this.f0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.p.get(i2).d(canvas, this, this.h0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.n != null && !this.y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.n.f() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.n.e() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.n.f()) {
                    f2 = -axisValue2;
                } else if (this.n.e()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f2 = 0.0f;
                axisValue = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                g0((int) (axisValue * this.b0), (int) (f2 * this.c0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.y) {
            return false;
        }
        this.r = null;
        if (D(motionEvent)) {
            j();
            return true;
        }
        m mVar = this.n;
        if (mVar == null) {
            return false;
        }
        boolean zE = mVar.e();
        boolean zF = this.n.f();
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        this.P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.z) {
                this.z = false;
            }
            this.O = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.S = x2;
            this.Q = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.T = y2;
            this.R = y2;
            if (this.N == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                o0(1);
            }
            int[] iArr = this.t0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zE;
            if (zF) {
                i2 = (zE ? 1 : 0) | 2;
            }
            m0(i2, 0);
        } else if (actionMasked == 1) {
            this.P.clear();
            o0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
            if (iFindPointerIndex < 0) {
                StringBuilder sbJ = c.a.a.a.a.j("Error processing scroll; pointer index for id ");
                sbJ.append(this.O);
                sbJ.append(" not found. Did any MotionEvents get skipped?");
                Log.e("RecyclerView", sbJ.toString());
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.N != 1) {
                int i3 = x3 - this.Q;
                int i4 = y3 - this.R;
                if (!zE || Math.abs(i3) <= this.U) {
                    z2 = false;
                } else {
                    this.S = x3;
                    z2 = true;
                }
                if (zF && Math.abs(i4) > this.U) {
                    this.T = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5) {
            this.O = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.S = x4;
            this.Q = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.T = y4;
            this.R = y4;
        } else if (actionMasked == 6) {
            W(motionEvent);
        }
        return this.N == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6 = b.i.f.b.f1428a;
        Trace.beginSection("RV OnLayout");
        q();
        Trace.endSection();
        this.v = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        m mVar = this.n;
        if (mVar == null) {
            o(i2, i3);
            return;
        }
        boolean z2 = false;
        if (mVar.W()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.n.w0(i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            if (z2 || this.m == null) {
                return;
            }
            if (this.h0.f269d == 1) {
                r();
            }
            this.n.P0(i2, i3);
            this.h0.i = true;
            s();
            this.n.R0(i2, i3);
            if (this.n.U0()) {
                this.n.P0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.h0.i = true;
                s();
                this.n.R0(i2, i3);
                return;
            }
            return;
        }
        if (this.t) {
            this.n.w0(i2, i3);
            return;
        }
        if (this.B) {
            l0();
            U();
            a0();
            V(true);
            x xVar = this.h0;
            if (xVar.k) {
                xVar.g = true;
            } else {
                this.f209e.c();
                this.h0.g = false;
            }
            this.B = false;
            n0(false);
        } else if (this.h0.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        e eVar = this.m;
        if (eVar != null) {
            this.h0.f270e = eVar.a();
        } else {
            this.h0.f270e = 0;
        }
        l0();
        this.n.w0(i2, i3);
        n0(false);
        this.h0.g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (O()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof v)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        v vVar = (v) parcelable;
        this.f208d = vVar;
        super.onRestoreInstanceState(vVar.f1614b);
        m mVar = this.n;
        if (mVar == null || (parcelable2 = this.f208d.f255d) == null) {
            return;
        }
        mVar.z0(parcelable2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        v vVar = new v(super.onSaveInstanceState());
        v vVar2 = this.f208d;
        if (vVar2 != null) {
            vVar.f255d = vVar2.f255d;
        } else {
            m mVar = this.n;
            vVar.f255d = mVar != null ? mVar.A0() : null;
        }
        return vVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        N();
    }

    /* JADX WARN: Code duplicated, block: B:154:0x025b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0283  */
    /* JADX WARN: Code duplicated, block: B:236:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:245:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:246:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5 A[PHI: r8
      0x00f5: PHI (r8v20 int) = (r8v16 int), (r8v24 int) binds: [B:50:0x00e0, B:55:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v8, types: [b.r.b.u, b.r.b.z] */
    /* JADX WARN: Type inference failed for: r9v4, types: [androidx.recyclerview.widget.RecyclerView$m] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zD;
        ?? r2;
        ?? r5;
        int i2;
        MotionEvent motionEvent2;
        ?? r6;
        RecyclerView recyclerView;
        ?? r21;
        boolean z2;
        ?? r7;
        boolean z3;
        boolean z4;
        int iR;
        boolean z5;
        b.r.b.s sVarE;
        PointF pointFA;
        boolean z6;
        int i3 = 0;
        if (this.y || this.z) {
            return false;
        }
        p pVar = this.r;
        boolean z7 = true;
        if (pVar == null) {
            zD = motionEvent.getAction() == 0 ? false : D(motionEvent);
        } else {
            pVar.b(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.r = null;
            }
            zD = true;
        }
        if (zD) {
            j();
            return true;
        }
        m mVar = this.n;
        if (mVar == null) {
            return false;
        }
        boolean zE = mVar.e();
        boolean zF = this.n.f();
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.t0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.t0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
                    if (iFindPointerIndex < 0) {
                        StringBuilder sbJ = c.a.a.a.a.j("Error processing scroll; pointer index for id ");
                        sbJ.append(this.O);
                        sbJ.append(" not found. Did any MotionEvents get skipped?");
                        Log.e("RecyclerView", sbJ.toString());
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    int iMax = this.S - x2;
                    int iMax2 = this.T - y2;
                    if (this.N != 1) {
                        if (zE) {
                            int i4 = this.U;
                            iMax = iMax > 0 ? Math.max(0, iMax - i4) : Math.min(0, iMax + i4);
                            if (iMax != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        } else {
                            z6 = false;
                        }
                        if (zF) {
                            int i5 = this.U;
                            iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i5) : Math.min(0, iMax2 + i5);
                            if (iMax2 != 0) {
                                z6 = true;
                            }
                        }
                        if (z6) {
                            setScrollState(1);
                        }
                    }
                    if (this.N == 1) {
                        int[] iArr3 = this.u0;
                        iArr3[0] = 0;
                        iArr3[1] = 0;
                        if (getScrollingChildHelper().c(zE ? iMax : 0, zF ? iMax2 : 0, iArr3, this.s0, 0)) {
                            int[] iArr4 = this.u0;
                            iMax -= iArr4[0];
                            iMax2 -= iArr4[1];
                            int[] iArr5 = this.t0;
                            int i6 = iArr5[0];
                            int[] iArr6 = this.s0;
                            iArr5[0] = i6 + iArr6[0];
                            iArr5[1] = iArr5[1] + iArr6[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        int[] iArr7 = this.s0;
                        this.S = x2 - iArr7[0];
                        this.T = y2 - iArr7[1];
                        if (g0(zE ? iMax : 0, zF ? iMax2 : 0, motionEvent)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        b.r.b.m mVar2 = this.f0;
                        if (mVar2 != null && (iMax != 0 || iMax2 != 0)) {
                            mVar2.a(this, iMax, iMax2);
                        }
                    }
                } else if (actionMasked == 3) {
                    j();
                } else if (actionMasked == 5) {
                    this.O = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.S = x3;
                    this.Q = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.T = y3;
                    this.R = y3;
                } else if (actionMasked == 6) {
                    W(motionEvent);
                }
                r6 = this;
            } else {
                this.P.addMovement(motionEventObtain);
                this.P.computeCurrentVelocity(1000, this.a0);
                float f2 = zE ? -this.P.getXVelocity(this.O) : 0.0f;
                float f3 = zF ? -this.P.getYVelocity(this.O) : 0.0f;
                if (f2 == 0.0f && f3 == 0.0f) {
                    r7 = this;
                    motionEventObtain = motionEventObtain;
                } else {
                    int i7 = (int) f2;
                    int i8 = (int) f3;
                    m mVar3 = this.n;
                    if (mVar3 == null) {
                        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    } else {
                        if (!this.y) {
                            boolean zE2 = mVar3.e();
                            boolean zF2 = this.n.f();
                            if (!zE2 || Math.abs(i7) < this.W) {
                                i7 = 0;
                            }
                            if (!zF2 || Math.abs(i8) < this.W) {
                                i8 = 0;
                            }
                            if (i7 != 0 || i8 != 0) {
                                float f4 = i7;
                                float f5 = i8;
                                if (dispatchNestedPreFling(f4, f5)) {
                                    recyclerView = this;
                                    motionEventObtain = motionEventObtain;
                                } else {
                                    if (!zE2 && !zF2) {
                                        z7 = false;
                                    }
                                    dispatchNestedFling(f4, f5, z7);
                                    o oVar = this.V;
                                    if (oVar != null) {
                                        b.r.b.z zVar = (b.r.b.z) oVar;
                                        ?? layoutManager = zVar.f2005a.getLayoutManager();
                                        if (layoutManager == 0 || zVar.f2005a.getAdapter() == null) {
                                            r21 = zE2;
                                            z2 = zF2;
                                            motionEventObtain = motionEventObtain;
                                        } else {
                                            int minFlingVelocity = zVar.f2005a.getMinFlingVelocity();
                                            if (Math.abs(i8) > minFlingVelocity || Math.abs(i7) > minFlingVelocity) {
                                                boolean z8 = layoutManager instanceof w.b;
                                                if (z8) {
                                                    ?? r8 = (b.r.b.u) zVar;
                                                    b.r.b.t tVar = z8 ? new b.r.b.t(r8, r8.f2005a.getContext()) : null;
                                                    if (tVar == null) {
                                                        z3 = zE2;
                                                        z2 = zF2;
                                                        motionEventObtain = motionEventObtain;
                                                    } else {
                                                        int iJ = layoutManager.J();
                                                        if (iJ != 0) {
                                                            if (layoutManager.f()) {
                                                                sVarE = r8.f(layoutManager);
                                                            } else {
                                                                sVarE = layoutManager.e() ? r8.e(layoutManager) : null;
                                                            }
                                                            if (sVarE == null) {
                                                                z4 = zE2;
                                                                z2 = zF2;
                                                                motionEventObtain = motionEventObtain;
                                                            } else {
                                                                int i9 = Integer.MIN_VALUE;
                                                                int i10 = Integer.MAX_VALUE;
                                                                int iY = layoutManager.y();
                                                                z4 = zE2;
                                                                View view = null;
                                                                int i11 = 0;
                                                                motionEventObtain = motionEventObtain;
                                                                View view2 = null;
                                                                while (i11 < iY) {
                                                                    int i12 = iY;
                                                                    View viewX = layoutManager.x(i11);
                                                                    boolean z9 = zF2;
                                                                    if (viewX != null) {
                                                                        int iC = r8.c(viewX, sVarE);
                                                                        if (iC <= 0 && iC > i9) {
                                                                            i9 = iC;
                                                                            view = viewX;
                                                                        }
                                                                        if (iC >= 0 && iC < i10) {
                                                                            i10 = iC;
                                                                            view2 = viewX;
                                                                        }
                                                                    }
                                                                    i11++;
                                                                    iY = i12;
                                                                    zF2 = z9;
                                                                }
                                                                z2 = zF2;
                                                                boolean z10 = !layoutManager.e() ? i8 <= 0 : i7 <= 0;
                                                                if (z10 && view2 != null) {
                                                                    iR = layoutManager.R(view2);
                                                                    z5 = z4;
                                                                } else if (z10 || view == null) {
                                                                    if (z10) {
                                                                        view2 = view;
                                                                    }
                                                                    if (view2 != null) {
                                                                        iR = layoutManager.R(view2) + ((z8 && (pointFA = ((w.b) layoutManager).a(layoutManager.J() + (-1))) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z10 ? -1 : 1);
                                                                        z5 = z4;
                                                                        if (iR < 0 || iR >= iJ) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    iR = layoutManager.R(view);
                                                                    z5 = z4;
                                                                }
                                                            }
                                                            iR = -1;
                                                            z5 = z4;
                                                        } else {
                                                            z4 = zE2;
                                                            z2 = zF2;
                                                            motionEventObtain = motionEventObtain;
                                                            iR = -1;
                                                            z5 = z4;
                                                        }
                                                        if (iR == -1) {
                                                            i3 = 0;
                                                        } else {
                                                            tVar.f256a = iR;
                                                            layoutManager.X0(tVar);
                                                            i3 = 1;
                                                        }
                                                    }
                                                } else {
                                                    z3 = zE2;
                                                    z2 = zF2;
                                                    motionEventObtain = motionEventObtain;
                                                }
                                                if (i3 != 0) {
                                                    z3 = z5;
                                                    i3 = 1;
                                                }
                                            } else {
                                                z3 = zE2;
                                                z2 = zF2;
                                                motionEventObtain = motionEventObtain;
                                            }
                                            z3 = z5;
                                            z3 = z5;
                                            i3 = 0;
                                            r21 = z3;
                                        }
                                        if (i3 != 0) {
                                            z3 = z5;
                                            r21 = z3;
                                            i3 = 1;
                                            r7 = this;
                                        }
                                    } else {
                                        r21 = zE2;
                                        z2 = zF2;
                                        motionEventObtain = motionEventObtain;
                                    }
                                    if (z7) {
                                        ?? r9 = this;
                                        r9.m0(z2 ? r21 | 2 : r21, 1);
                                        int i13 = r9.a0;
                                        int iMax3 = Math.max(-i13, Math.min(i7, i13));
                                        int i14 = r9.a0;
                                        int iMax4 = Math.max(-i14, Math.min(i8, i14));
                                        z zVar2 = r9.e0;
                                        RecyclerView.this.setScrollState(2);
                                        zVar2.f272c = 0;
                                        zVar2.f271b = 0;
                                        Interpolator interpolator = zVar2.f274e;
                                        Interpolator interpolator2 = A0;
                                        if (interpolator != interpolator2) {
                                            zVar2.f274e = interpolator2;
                                            zVar2.f273d = new OverScroller(RecyclerView.this.getContext(), interpolator2);
                                        }
                                        zVar2.f273d.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                        zVar2.a();
                                        i3 = 1;
                                        r7 = r9;
                                    } else {
                                        recyclerView = this;
                                    }
                                }
                                i3 = 0;
                                r7 = recyclerView;
                            }
                        }
                        if (i3 == 0) {
                            i3 = 0;
                            r7 = r7;
                        }
                        f0();
                        i2 = 1;
                        r5 = r7;
                    }
                    r7 = this;
                    motionEventObtain = motionEventObtain;
                    if (i3 == 0) {
                        i3 = 0;
                        r7 = r7;
                    }
                    f0();
                    i2 = 1;
                    r5 = r7;
                }
                r7.setScrollState(i3);
                f0();
                i2 = 1;
                r5 = r7;
            }
            if (i2 == 0) {
                motionEvent2 = motionEventObtain;
                r5.P.addMovement(motionEvent2);
            } else {
                motionEvent2 = motionEventObtain;
            }
            motionEvent2.recycle();
            return true;
        }
        ?? r10 = this;
        r10.O = motionEvent.getPointerId(0);
        int x4 = (int) (motionEvent.getX() + 0.5f);
        r10.S = x4;
        r10.Q = x4;
        int y4 = (int) (motionEvent.getY() + 0.5f);
        r10.T = y4;
        r10.R = y4;
        if (zF) {
            r2 = zE;
            r2 = (zE ? 1 : 0) | 2;
        }
        r2 = zE;
        i3 = 0;
        r10.m0(r2, 0);
        r6 = r10;
        i2 = i3;
        r5 = r6;
        if (i2 == 0) {
            motionEvent2 = motionEventObtain;
            r5.P.addMovement(motionEvent2);
        } else {
            motionEvent2 = motionEventObtain;
        }
        motionEvent2.recycle();
        return true;
    }

    public void p(View view) {
        a0 a0VarK = K(view);
        T();
        e eVar = this.m;
        if (eVar == null || a0VarK == null) {
            return;
        }
        Objects.requireNonNull(eVar);
    }

    public void p0() {
        w wVar;
        setScrollState(0);
        this.e0.c();
        m mVar = this.n;
        if (mVar == null || (wVar = mVar.g) == null) {
            return;
        }
        wVar.d();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0224  */
    /* JADX WARN: Code duplicated, block: B:103:0x0233  */
    /* JADX WARN: Code duplicated, block: B:104:0x0239  */
    /* JADX WARN: Code duplicated, block: B:106:0x023d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0247  */
    /* JADX WARN: Code duplicated, block: B:110:0x024b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0279  */
    /* JADX WARN: Code duplicated, block: B:117:0x0282  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:144:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:146:0x0302  */
    /* JADX WARN: Code duplicated, block: B:164:0x033f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0342  */
    /* JADX WARN: Code duplicated, block: B:172:0x0358  */
    /* JADX WARN: Code duplicated, block: B:174:0x0360  */
    /* JADX WARN: Code duplicated, block: B:176:0x0367  */
    /* JADX WARN: Code duplicated, block: B:179:0x036f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0376  */
    /* JADX WARN: Code duplicated, block: B:185:0x0381 A[LOOP:3: B:178:0x036d->B:185:0x0381, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x038c  */
    /* JADX WARN: Code duplicated, block: B:195:0x039e A[EDGE_INSN: B:195:0x039e->B:196:0x039f BREAK  A[LOOP:4: B:187:0x0388->B:231:?]] */
    /* JADX WARN: Code duplicated, block: B:197:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:199:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:213:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x025a A[EDGE_INSN: B:217:0x025a->B:112:0x025a BREAK  A[LOOP:2: B:74:0x01ab->B:111:0x0255], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x039e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x0206  */
    /* JADX WARN: Code duplicated, block: B:95:0x020d  */
    public void q() {
        int i2;
        x xVar;
        ArrayList<a0> arrayList;
        m mVar;
        int i3;
        int[] iArr;
        long j2;
        a0 a0VarK;
        View view;
        int i4;
        int iB;
        int i5;
        int iMin;
        a0 a0VarG;
        a0 a0VarG2;
        int i6;
        View viewFindViewById;
        boolean z2;
        a0 a0Var;
        int iE;
        b0 b0Var;
        b0.b bVar;
        int i7;
        a0 a0VarH;
        b0.a aVarJ;
        int i8;
        j.c cVar;
        j.c cVar2;
        j.c cVar3;
        j.c cVar4;
        d dVar;
        boolean z3;
        j jVar;
        b.r.b.y yVar;
        int i9;
        int i10;
        boolean zI;
        a0 a0VarK2;
        j.c cVar5;
        a0 a0VarF;
        String str;
        if (this.m == null) {
            str = "No adapter attached; skipping layout";
        } else {
            if (this.n != null) {
                x xVar2 = this.h0;
                xVar2.i = false;
                boolean z4 = true;
                if (xVar2.f269d != 1) {
                    b.r.b.a aVar = this.f209e;
                    if (!((aVar.f1903c.isEmpty() || aVar.f1902b.isEmpty()) ? false : true) && this.n.p == getWidth() && this.n.q == getHeight()) {
                        this.n.O0(this);
                    }
                    i2 = 4;
                    this.h0.a(4);
                    l0();
                    U();
                    xVar = this.h0;
                    xVar.f269d = 1;
                    if (xVar.j) {
                        iE = this.f.e() - 1;
                        while (iE >= 0) {
                            a0VarK2 = K(this.f.d(iE));
                            if (a0VarK2.u()) {
                                long jI = I(a0VarK2);
                                Objects.requireNonNull(this.M);
                                cVar5 = new j.c();
                                View view2 = a0VarK2.f211a;
                                cVar5.f225a = view2.getLeft();
                                cVar5.f226b = view2.getTop();
                                view2.getRight();
                                view2.getBottom();
                                a0VarF = this.g.f1923b.f(jI, null);
                                if (a0VarF != null || a0VarF.u()) {
                                    this.g.b(a0VarK2, cVar5);
                                } else {
                                    boolean zD = this.g.d(a0VarF);
                                    boolean zD2 = this.g.d(a0VarK2);
                                    if (zD && a0VarF == a0VarK2) {
                                        this.g.b(a0VarK2, cVar5);
                                    } else {
                                        j.c cVarE = this.g.e(a0VarF, i2);
                                        this.g.b(a0VarK2, cVar5);
                                        j.c cVarE2 = this.g.e(a0VarK2, 8);
                                        if (cVarE == null) {
                                            int iE2 = this.f.e();
                                            for (int i11 = 0; i11 < iE2; i11++) {
                                                a0 a0VarK3 = K(this.f.d(i11));
                                                if (a0VarK3 != a0VarK2 && I(a0VarK3) == jI) {
                                                    e eVar = this.m;
                                                    if (eVar == null || !eVar.f219b) {
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                                        sb.append(a0VarK3);
                                                        sb.append(" \n View Holder 2:");
                                                        sb.append(a0VarK2);
                                                        throw new IllegalStateException(c.a.a.a.a.q(this, sb));
                                                    }
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                                    sb2.append(a0VarK3);
                                                    sb2.append(" \n View Holder 2:");
                                                    sb2.append(a0VarK2);
                                                    throw new IllegalStateException(c.a.a.a.a.q(this, sb2));
                                                }
                                            }
                                            Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + a0VarF + " cannot be found but it is necessary for " + a0VarK2 + A());
                                        } else {
                                            a0VarF.t(false);
                                            if (zD) {
                                                f(a0VarF);
                                            }
                                            if (a0VarF != a0VarK2) {
                                                if (zD2) {
                                                    f(a0VarK2);
                                                }
                                                a0VarF.h = a0VarK2;
                                                f(a0VarF);
                                                this.f207c.k(a0VarF);
                                                a0VarK2.t(false);
                                                a0VarK2.i = a0VarF;
                                            }
                                            if (this.M.a(a0VarF, a0VarK2, cVarE, cVarE2)) {
                                                Z();
                                            }
                                        }
                                    }
                                }
                            }
                            iE--;
                            i2 = 4;
                        }
                        b0Var = this.g;
                        bVar = this.x0;
                        i7 = b0Var.f1922a.f1180d;
                        while (true) {
                            i7--;
                            if (i7 >= 0) {
                                break;
                            }
                            a0VarH = b0Var.f1922a.h(i7);
                            aVarJ = b0Var.f1922a.j(i7);
                            i8 = aVarJ.f1925a;
                            if ((i8 & 3) != 3) {
                                if ((i8 & 1) != 0) {
                                    cVar = aVarJ.f1926b;
                                    if (cVar == null) {
                                        RecyclerView recyclerView = RecyclerView.this;
                                        recyclerView.n.G0(a0VarH.f211a, recyclerView.f207c);
                                    } else {
                                        cVar2 = aVarJ.f1927c;
                                    }
                                } else if ((i8 & 14) != 14) {
                                    ((d) bVar).a(a0VarH, aVarJ.f1926b, aVarJ.f1927c);
                                } else if ((i8 & 12) == 12) {
                                    cVar3 = aVarJ.f1926b;
                                    cVar4 = aVarJ.f1927c;
                                    dVar = (d) bVar;
                                    Objects.requireNonNull(dVar);
                                    a0VarH.t(false);
                                    RecyclerView recyclerView2 = RecyclerView.this;
                                    z3 = recyclerView2.D;
                                    jVar = recyclerView2.M;
                                    if (z3) {
                                        yVar = (b.r.b.y) jVar;
                                        Objects.requireNonNull(yVar);
                                        i9 = cVar3.f225a;
                                        i10 = cVar4.f225a;
                                        if (i9 == i10 || cVar3.f226b != cVar4.f226b) {
                                            zI = yVar.i(a0VarH, i9, cVar3.f226b, i10, cVar4.f226b);
                                        } else {
                                            yVar.c(a0VarH);
                                            zI = false;
                                        }
                                        if (zI) {
                                            RecyclerView.this.Z();
                                        }
                                    } else if (jVar.a(a0VarH, a0VarH, cVar3, cVar4)) {
                                        RecyclerView.this.Z();
                                    }
                                } else if ((i8 & 4) != 0) {
                                    cVar = aVarJ.f1926b;
                                    cVar2 = null;
                                } else if ((i8 & 8) != 0) {
                                    ((d) bVar).a(a0VarH, aVarJ.f1926b, aVarJ.f1927c);
                                }
                                ((d) bVar).b(a0VarH, cVar, cVar2);
                            } else {
                                RecyclerView recyclerView3 = RecyclerView.this;
                                recyclerView3.n.G0(a0VarH.f211a, recyclerView3.f207c);
                            }
                            b0.a.b(aVarJ);
                        }
                    }
                    this.n.F0(this.f207c);
                    x xVar3 = this.h0;
                    xVar3.f267b = xVar3.f270e;
                    this.D = false;
                    this.E = false;
                    xVar3.j = false;
                    xVar3.k = false;
                    this.n.h = false;
                    arrayList = this.f207c.f250b;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    mVar = this.n;
                    if (mVar.m) {
                        mVar.l = 0;
                        mVar.m = false;
                        this.f207c.l();
                    }
                    this.n.v0(this.h0);
                    V(true);
                    n0(false);
                    b0 b0Var2 = this.g;
                    b0Var2.f1922a.clear();
                    b0Var2.f1923b.b();
                    int[] iArr2 = this.q0;
                    i3 = iArr2[0];
                    int i12 = iArr2[1];
                    E(iArr2);
                    iArr = this.q0;
                    if (iArr[0] == i3 && iArr[1] == i12) {
                        z4 = false;
                    }
                    if (z4) {
                        v(0, 0);
                    }
                    if (this.d0 && this.m != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                        if (!isFocused()) {
                            j2 = this.h0.m;
                            if (j2 == -1) {
                                a0VarK = null;
                            } else {
                                a0VarK = null;
                            }
                            if (a0VarK != null) {
                                if (this.f.e() <= 0) {
                                    view = null;
                                    break;
                                }
                                x xVar4 = this.h0;
                                int i13 = xVar4.l;
                                if (i13 != -1) {
                                }
                                iB = xVar4.b();
                                i5 = i4;
                                while (true) {
                                    if (i5 < iB) {
                                        a0VarG2 = G(i5);
                                        if (a0VarG2 != null) {
                                            if (a0VarG2.f211a.hasFocusable()) {
                                                view = a0VarG2.f211a;
                                            } else {
                                                i5++;
                                            }
                                        }
                                    }
                                    iMin = Math.min(iB, i4);
                                    while (true) {
                                        iMin--;
                                        if (iMin < 0) {
                                        }
                                        view = null;
                                    }
                                }
                            } else {
                                if (this.f.e() <= 0) {
                                    view = null;
                                    break;
                                }
                                x xVar5 = this.h0;
                                int i14 = xVar5.l;
                                if (i14 != -1) {
                                }
                                iB = xVar5.b();
                                i5 = i4;
                                while (true) {
                                    if (i5 < iB) {
                                        a0VarG2 = G(i5);
                                        if (a0VarG2 != null) {
                                            if (a0VarG2.f211a.hasFocusable()) {
                                                view = a0VarG2.f211a;
                                            } else {
                                                i5++;
                                            }
                                        }
                                    }
                                    iMin = Math.min(iB, i4);
                                    while (true) {
                                        iMin--;
                                        if (iMin < 0) {
                                        }
                                        view = null;
                                    }
                                }
                            }
                            if (view != null) {
                                i6 = this.h0.n;
                                if (i6 != -1) {
                                    view = viewFindViewById;
                                }
                                view.requestFocus();
                            }
                        } else if (this.f.k(getFocusedChild())) {
                            j2 = this.h0.m;
                            if (j2 == -1 && (z2 = this.m.f219b)) {
                                if (z2) {
                                    int iH = this.f.h();
                                    a0 a0Var2 = null;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 >= iH) {
                                            a0Var = a0Var2;
                                        } else {
                                            a0VarK = K(this.f.g(i15));
                                            if (a0VarK != null && !a0VarK.m() && a0VarK.f215e == j2) {
                                                if (!this.f.k(a0VarK.f211a)) {
                                                    break;
                                                } else {
                                                    a0Var2 = a0VarK;
                                                }
                                            }
                                            i15++;
                                        }
                                    }
                                } else {
                                    a0Var = null;
                                }
                                a0VarK = a0Var;
                                break;
                            } else {
                                a0VarK = null;
                            }
                            if (a0VarK != null || this.f.k(a0VarK.f211a) || !a0VarK.f211a.hasFocusable()) {
                                if (this.f.e() <= 0) {
                                    view = null;
                                    break;
                                }
                                x xVar6 = this.h0;
                                int i16 = xVar6.l;
                                i4 = i16 != -1 ? i16 : 0;
                                iB = xVar6.b();
                                i5 = i4;
                                while (true) {
                                    if (i5 < iB) {
                                        a0VarG2 = G(i5);
                                        if (a0VarG2 != null) {
                                            if (a0VarG2.f211a.hasFocusable()) {
                                                view = a0VarG2.f211a;
                                            } else {
                                                i5++;
                                            }
                                        }
                                    }
                                    iMin = Math.min(iB, i4);
                                    while (true) {
                                        iMin--;
                                        if (iMin < 0 && (a0VarG = G(iMin)) != null) {
                                            if (a0VarG.f211a.hasFocusable()) {
                                                view = a0VarG.f211a;
                                                break;
                                            }
                                        } else {
                                            view = null;
                                            break;
                                        }
                                    }
                                }
                            } else {
                                view = a0VarK.f211a;
                            }
                            if (view != null) {
                                i6 = this.h0.n;
                                if (i6 != -1 && (viewFindViewById = view.findViewById(i6)) != null && viewFindViewById.isFocusable()) {
                                    view = viewFindViewById;
                                }
                                view.requestFocus();
                            }
                        }
                    }
                    x xVar7 = this.h0;
                    xVar7.m = -1L;
                    xVar7.l = -1;
                    xVar7.n = -1;
                    return;
                }
                r();
                this.n.O0(this);
                s();
                i2 = 4;
                this.h0.a(4);
                l0();
                U();
                xVar = this.h0;
                xVar.f269d = 1;
                if (xVar.j) {
                    iE = this.f.e() - 1;
                    while (iE >= 0) {
                        a0VarK2 = K(this.f.d(iE));
                        if (a0VarK2.u()) {
                            long jI2 = I(a0VarK2);
                            Objects.requireNonNull(this.M);
                            cVar5 = new j.c();
                            View view3 = a0VarK2.f211a;
                            cVar5.f225a = view3.getLeft();
                            cVar5.f226b = view3.getTop();
                            view3.getRight();
                            view3.getBottom();
                            a0VarF = this.g.f1923b.f(jI2, null);
                            if (a0VarF != null) {
                                this.g.b(a0VarK2, cVar5);
                            } else {
                                this.g.b(a0VarK2, cVar5);
                            }
                        }
                        iE--;
                        i2 = 4;
                    }
                    b0Var = this.g;
                    bVar = this.x0;
                    i7 = b0Var.f1922a.f1180d;
                    while (true) {
                        i7--;
                        if (i7 >= 0) {
                            break;
                            break;
                        }
                        a0VarH = b0Var.f1922a.h(i7);
                        aVarJ = b0Var.f1922a.j(i7);
                        i8 = aVarJ.f1925a;
                        if ((i8 & 3) != 3) {
                            if ((i8 & 1) != 0) {
                                cVar = aVarJ.f1926b;
                                if (cVar == null) {
                                    RecyclerView recyclerView4 = RecyclerView.this;
                                    recyclerView4.n.G0(a0VarH.f211a, recyclerView4.f207c);
                                } else {
                                    cVar2 = aVarJ.f1927c;
                                }
                            } else if ((i8 & 14) != 14) {
                                ((d) bVar).a(a0VarH, aVarJ.f1926b, aVarJ.f1927c);
                            } else if ((i8 & 12) == 12) {
                                cVar3 = aVarJ.f1926b;
                                cVar4 = aVarJ.f1927c;
                                dVar = (d) bVar;
                                Objects.requireNonNull(dVar);
                                a0VarH.t(false);
                                RecyclerView recyclerView5 = RecyclerView.this;
                                z3 = recyclerView5.D;
                                jVar = recyclerView5.M;
                                if (z3) {
                                    yVar = (b.r.b.y) jVar;
                                    Objects.requireNonNull(yVar);
                                    i9 = cVar3.f225a;
                                    i10 = cVar4.f225a;
                                    if (i9 == i10) {
                                        zI = yVar.i(a0VarH, i9, cVar3.f226b, i10, cVar4.f226b);
                                    } else {
                                        zI = yVar.i(a0VarH, i9, cVar3.f226b, i10, cVar4.f226b);
                                    }
                                    if (zI) {
                                        RecyclerView.this.Z();
                                    }
                                } else if (jVar.a(a0VarH, a0VarH, cVar3, cVar4)) {
                                    RecyclerView.this.Z();
                                }
                            } else if ((i8 & 4) != 0) {
                                cVar = aVarJ.f1926b;
                                cVar2 = null;
                            } else if ((i8 & 8) != 0) {
                                ((d) bVar).a(a0VarH, aVarJ.f1926b, aVarJ.f1927c);
                            }
                            ((d) bVar).b(a0VarH, cVar, cVar2);
                        } else {
                            RecyclerView recyclerView6 = RecyclerView.this;
                            recyclerView6.n.G0(a0VarH.f211a, recyclerView6.f207c);
                        }
                        b0.a.b(aVarJ);
                    }
                }
                this.n.F0(this.f207c);
                x xVar8 = this.h0;
                xVar8.f267b = xVar8.f270e;
                this.D = false;
                this.E = false;
                xVar8.j = false;
                xVar8.k = false;
                this.n.h = false;
                arrayList = this.f207c.f250b;
                if (arrayList != null) {
                    arrayList.clear();
                }
                mVar = this.n;
                if (mVar.m) {
                    mVar.l = 0;
                    mVar.m = false;
                    this.f207c.l();
                }
                this.n.v0(this.h0);
                V(true);
                n0(false);
                b0 b0Var3 = this.g;
                b0Var3.f1922a.clear();
                b0Var3.f1923b.b();
                int[] iArr3 = this.q0;
                i3 = iArr3[0];
                int i17 = iArr3[1];
                E(iArr3);
                iArr = this.q0;
                if (iArr[0] == i3) {
                    z4 = false;
                }
                if (z4) {
                    v(0, 0);
                }
                if (this.d0) {
                    if (!isFocused()) {
                        j2 = this.h0.m;
                        if (j2 == -1) {
                            a0VarK = null;
                        } else {
                            a0VarK = null;
                        }
                        if (a0VarK != null) {
                            if (this.f.e() <= 0) {
                                view = null;
                                break;
                            }
                            x xVar9 = this.h0;
                            int i18 = xVar9.l;
                            if (i18 != -1) {
                            }
                            iB = xVar9.b();
                            i5 = i4;
                            while (true) {
                                if (i5 < iB) {
                                    a0VarG2 = G(i5);
                                    if (a0VarG2 != null) {
                                        if (a0VarG2.f211a.hasFocusable()) {
                                            view = a0VarG2.f211a;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i4);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                    }
                                    view = null;
                                }
                            }
                        } else {
                            if (this.f.e() <= 0) {
                                view = null;
                                break;
                            }
                            x xVar10 = this.h0;
                            int i19 = xVar10.l;
                            if (i19 != -1) {
                            }
                            iB = xVar10.b();
                            i5 = i4;
                            while (true) {
                                if (i5 < iB) {
                                    a0VarG2 = G(i5);
                                    if (a0VarG2 != null) {
                                        if (a0VarG2.f211a.hasFocusable()) {
                                            view = a0VarG2.f211a;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i4);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                    }
                                    view = null;
                                }
                            }
                        }
                        if (view != null) {
                            i6 = this.h0.n;
                            if (i6 != -1) {
                                view = viewFindViewById;
                            }
                            view.requestFocus();
                        }
                    } else if (this.f.k(getFocusedChild())) {
                        j2 = this.h0.m;
                        if (j2 == -1) {
                            a0VarK = null;
                        } else {
                            a0VarK = null;
                        }
                        if (a0VarK != null) {
                            if (this.f.e() <= 0) {
                                view = null;
                                break;
                            }
                            x xVar11 = this.h0;
                            int i110 = xVar11.l;
                            if (i110 != -1) {
                            }
                            iB = xVar11.b();
                            i5 = i4;
                            while (true) {
                                if (i5 < iB) {
                                    a0VarG2 = G(i5);
                                    if (a0VarG2 != null) {
                                        if (a0VarG2.f211a.hasFocusable()) {
                                            view = a0VarG2.f211a;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i4);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                    }
                                    view = null;
                                }
                            }
                        } else {
                            if (this.f.e() <= 0) {
                                view = null;
                                break;
                            }
                            x xVar12 = this.h0;
                            int i111 = xVar12.l;
                            if (i111 != -1) {
                            }
                            iB = xVar12.b();
                            i5 = i4;
                            while (true) {
                                if (i5 < iB) {
                                    a0VarG2 = G(i5);
                                    if (a0VarG2 != null) {
                                        if (a0VarG2.f211a.hasFocusable()) {
                                            view = a0VarG2.f211a;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i4);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                    }
                                    view = null;
                                }
                            }
                        }
                        if (view != null) {
                            i6 = this.h0.n;
                            if (i6 != -1) {
                                view = viewFindViewById;
                            }
                            view.requestFocus();
                        }
                    }
                }
                x xVar13 = this.h0;
                xVar13.m = -1L;
                xVar13.l = -1;
                xVar13.n = -1;
                return;
            }
            str = "No layout manager attached; skipping layout";
        }
        Log.e("RecyclerView", str);
    }

    public final void r() {
        int id;
        View viewC;
        this.h0.a(1);
        B(this.h0);
        this.h0.i = false;
        l0();
        b0 b0Var = this.g;
        b0Var.f1922a.clear();
        b0Var.f1923b.b();
        U();
        a0();
        View focusedChild = (this.d0 && hasFocus() && this.m != null) ? getFocusedChild() : null;
        a0 a0VarJ = (focusedChild == null || (viewC = C(focusedChild)) == null) ? null : J(viewC);
        if (a0VarJ == null) {
            x xVar = this.h0;
            xVar.m = -1L;
            xVar.l = -1;
            xVar.n = -1;
        } else {
            x xVar2 = this.h0;
            xVar2.m = this.m.f219b ? a0VarJ.f215e : -1L;
            xVar2.l = this.D ? -1 : a0VarJ.m() ? a0VarJ.f214d : a0VarJ.e();
            x xVar3 = this.h0;
            View focusedChild2 = a0VarJ.f211a;
            loop3: while (true) {
                id = focusedChild2.getId();
                while (true) {
                    if (focusedChild2.isFocused() || !(focusedChild2 instanceof ViewGroup) || !focusedChild2.hasFocus()) {
                        break loop3;
                    }
                    focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                    if (focusedChild2.getId() != -1) {
                    }
                }
            }
            xVar3.n = id;
        }
        x xVar4 = this.h0;
        xVar4.h = xVar4.j && this.l0;
        this.l0 = false;
        this.k0 = false;
        xVar4.g = xVar4.k;
        xVar4.f270e = this.m.a();
        E(this.q0);
        if (this.h0.j) {
            int iE = this.f.e();
            for (int i2 = 0; i2 < iE; i2++) {
                a0 a0VarK = K(this.f.d(i2));
                if (!a0VarK.u() && (!a0VarK.k() || this.m.f219b)) {
                    j jVar = this.M;
                    j.b(a0VarK);
                    a0VarK.g();
                    this.g.c(a0VarK, jVar.h(a0VarK));
                    if (this.h0.h && a0VarK.p() && !a0VarK.m() && !a0VarK.u() && !a0VarK.k()) {
                        this.g.f1923b.g(I(a0VarK), a0VarK);
                    }
                }
            }
        }
        if (this.h0.k) {
            int iH = this.f.h();
            for (int i3 = 0; i3 < iH; i3++) {
                a0 a0VarK2 = K(this.f.g(i3));
                if (!a0VarK2.u() && a0VarK2.f214d == -1) {
                    a0VarK2.f214d = a0VarK2.f213c;
                }
            }
            x xVar5 = this.h0;
            boolean z2 = xVar5.f;
            xVar5.f = false;
            this.n.u0(this.f207c, xVar5);
            this.h0.f = z2;
            for (int i4 = 0; i4 < this.f.e(); i4++) {
                a0 a0VarK3 = K(this.f.d(i4));
                if (!a0VarK3.u()) {
                    b0.a orDefault = this.g.f1922a.getOrDefault(a0VarK3, null);
                    if (!((orDefault == null || (orDefault.f1925a & 4) == 0) ? false : true)) {
                        j.b(a0VarK3);
                        boolean zH = a0VarK3.h(8192);
                        j jVar2 = this.M;
                        a0VarK3.g();
                        j.c cVarH = jVar2.h(a0VarK3);
                        if (zH) {
                            c0(a0VarK3, cVarH);
                        } else {
                            b0 b0Var2 = this.g;
                            b0.a orDefault2 = b0Var2.f1922a.getOrDefault(a0VarK3, null);
                            if (orDefault2 == null) {
                                orDefault2 = b0.a.a();
                                b0Var2.f1922a.put(a0VarK3, orDefault2);
                            }
                            orDefault2.f1925a |= 2;
                            orDefault2.f1926b = cVarH;
                        }
                    }
                }
            }
        }
        l();
        V(true);
        n0(false);
        this.h0.f269d = 2;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z2) {
        a0 a0VarK = K(view);
        if (a0VarK != null) {
            if (a0VarK.o()) {
                a0VarK.j &= -257;
            } else if (!a0VarK.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(a0VarK);
                throw new IllegalArgumentException(c.a.a.a.a.q(this, sb));
            }
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.n.y0(this, view, view2) && view2 != null) {
            e0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.n.J0(this, view, rect, z2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.q.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.q.get(i2).c(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.w != 0 || this.y) {
            this.x = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        l0();
        U();
        this.h0.a(6);
        this.f209e.c();
        this.h0.f270e = this.m.a();
        x xVar = this.h0;
        xVar.f268c = 0;
        xVar.g = false;
        this.n.u0(this.f207c, xVar);
        x xVar2 = this.h0;
        xVar2.f = false;
        this.f208d = null;
        xVar2.j = xVar2.j && this.M != null;
        xVar2.f269d = 4;
        V(true);
        n0(false);
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        m mVar = this.n;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        boolean zE = mVar.e();
        boolean zF = this.n.f();
        if (zE || zF) {
            if (!zE) {
                i2 = 0;
            }
            if (!zF) {
                i3 = 0;
            }
            g0(i2, i3, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i2 = 0;
        if (O()) {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.A |= contentChangeTypes != 0 ? contentChangeTypes : 0;
            i2 = 1;
        }
        if (i2 != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(b.r.b.x xVar) {
        this.o0 = xVar;
        b.i.j.p.p(this, xVar);
    }

    public void setAdapter(e eVar) {
        setLayoutFrozen(false);
        e eVar2 = this.m;
        if (eVar2 != null) {
            eVar2.f218a.unregisterObserver(this.f206b);
            Objects.requireNonNull(this.m);
        }
        d0();
        b.r.b.a aVar = this.f209e;
        aVar.l(aVar.f1902b);
        aVar.l(aVar.f1903c);
        aVar.f = 0;
        e eVar3 = this.m;
        this.m = eVar;
        if (eVar != null) {
            eVar.f218a.registerObserver(this.f206b);
        }
        m mVar = this.n;
        if (mVar != null) {
            mVar.d0();
        }
        s sVar = this.f207c;
        e eVar4 = this.m;
        sVar.b();
        r rVarD = sVar.d();
        Objects.requireNonNull(rVarD);
        if (eVar3 != null) {
            rVarD.f244b--;
        }
        if (rVarD.f244b == 0) {
            for (int i2 = 0; i2 < rVarD.f243a.size(); i2++) {
                rVarD.f243a.valueAt(i2).f245a.clear();
            }
        }
        if (eVar4 != null) {
            rVarD.f244b++;
        }
        this.h0.f = true;
        b0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(h hVar) {
        if (hVar == this.p0) {
            return;
        }
        this.p0 = hVar;
        setChildrenDrawingOrderEnabled(hVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.h) {
            N();
        }
        this.h = z2;
        super.setClipToPadding(z2);
        if (this.v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(i iVar) {
        Objects.requireNonNull(iVar);
        this.H = iVar;
        N();
    }

    public void setHasFixedSize(boolean z2) {
        this.t = z2;
    }

    public void setItemAnimator(j jVar) {
        j jVar2 = this.M;
        if (jVar2 != null) {
            jVar2.f();
            this.M.f220a = null;
        }
        this.M = jVar;
        if (jVar != null) {
            jVar.f220a = this.m0;
        }
    }

    public void setItemViewCacheSize(int i2) {
        s sVar = this.f207c;
        sVar.f253e = i2;
        sVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(m mVar) {
        if (mVar == this.n) {
            return;
        }
        p0();
        if (this.n != null) {
            j jVar = this.M;
            if (jVar != null) {
                jVar.f();
            }
            this.n.E0(this.f207c);
            this.n.F0(this.f207c);
            this.f207c.b();
            if (this.s) {
                m mVar2 = this.n;
                s sVar = this.f207c;
                mVar2.i = false;
                mVar2.h0(this, sVar);
            }
            this.n.S0(null);
            this.n = null;
        } else {
            this.f207c.b();
        }
        b.r.b.b bVar = this.f;
        b.r.b.b.a aVar = bVar.f1918b;
        aVar.f1920a = 0L;
        b.r.b.b.a aVar2 = aVar.f1921b;
        if (aVar2 != null) {
            aVar2.g();
        }
        int size = bVar.f1919c.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b.r.b.b.InterfaceC0041b interfaceC0041b = bVar.f1917a;
            View view = bVar.f1919c.get(size);
            b.r.b.v vVar = (b.r.b.v) interfaceC0041b;
            Objects.requireNonNull(vVar);
            a0 a0VarK = K(view);
            if (a0VarK != null) {
                vVar.f1999a.j0(a0VarK, a0VarK.p);
                a0VarK.p = 0;
            }
            bVar.f1919c.remove(size);
        }
        b.r.b.v vVar2 = (b.r.b.v) bVar.f1917a;
        int iB = vVar2.b();
        for (int i2 = 0; i2 < iB; i2++) {
            View viewA = vVar2.a(i2);
            vVar2.f1999a.p(viewA);
            viewA.clearAnimation();
        }
        vVar2.f1999a.removeAllViews();
        this.n = mVar;
        if (mVar != null) {
            if (mVar.f229b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("LayoutManager ");
                sb.append(mVar);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(c.a.a.a.a.q(mVar.f229b, sb));
            }
            mVar.S0(this);
            if (this.s) {
                m mVar3 = this.n;
                mVar3.i = true;
                mVar3.f0();
            }
        }
        this.f207c.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        b.i.j.g scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f1559d) {
            View view = scrollingChildHelper.f1558c;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            view.stopNestedScroll();
        }
        scrollingChildHelper.f1559d = z2;
    }

    public void setOnFlingListener(o oVar) {
        this.V = oVar;
    }

    @Deprecated
    public void setOnScrollListener(q qVar) {
        this.i0 = qVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.d0 = z2;
    }

    public void setRecycledViewPool(r rVar) {
        s sVar = this.f207c;
        r rVar2 = sVar.g;
        if (rVar2 != null) {
            rVar2.f244b--;
        }
        sVar.g = rVar;
        if (rVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        sVar.g.f244b++;
    }

    public void setRecyclerListener(t tVar) {
        this.o = tVar;
    }

    public void setScrollState(int i2) {
        w wVar;
        if (i2 == this.N) {
            return;
        }
        this.N = i2;
        if (i2 != 2) {
            this.e0.c();
            m mVar = this.n;
            if (mVar != null && (wVar = mVar.g) != null) {
                wVar.d();
            }
        }
        m mVar2 = this.n;
        if (mVar2 != null) {
            mVar2.B0(i2);
        }
        X();
        q qVar = this.i0;
        if (qVar != null) {
            qVar.a(this, i2);
        }
        List<q> list = this.j0;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                this.j0.get(size).a(this, i2);
            }
        }
    }

    public void setScrollingTouchSlop(int i2) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i2 != 1) {
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.U = scaledTouchSlop;
    }

    public void setViewCacheExtension(y yVar) {
        Objects.requireNonNull(this.f207c);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().i(i2, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().j(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        if (z2 != this.y) {
            i("Do not suppressLayout in layout or scroll");
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.y = true;
                this.z = true;
                p0();
                return;
            }
            this.y = false;
            if (this.x && this.n != null && this.m != null) {
                requestLayout();
            }
            this.x = false;
        }
    }

    public boolean t(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().c(i2, i3, iArr, null, i4);
    }

    public final void u(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().f(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public void v(int i2, int i3) {
        this.G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        Y();
        q qVar = this.i0;
        if (qVar != null) {
            qVar.b(this, i2, i3);
        }
        List<q> list = this.j0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.j0.get(size).b(this, i2, i3);
            }
        }
        this.G--;
    }

    public void w() {
        int measuredWidth;
        int measuredHeight;
        if (this.L != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this);
        this.L = edgeEffectA;
        if (this.h) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }

    public void x() {
        int measuredHeight;
        int measuredWidth;
        if (this.I != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this);
        this.I = edgeEffectA;
        if (this.h) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    public void y() {
        int measuredHeight;
        int measuredWidth;
        if (this.K != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this);
        this.K = edgeEffectA;
        if (this.h) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    public void z() {
        int measuredWidth;
        int measuredHeight;
        if (this.J != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this);
        this.J = edgeEffectA;
        if (this.h) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }
}
