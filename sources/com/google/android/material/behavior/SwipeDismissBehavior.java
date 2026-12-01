package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.i.j.p;
import b.k.b.e;
import c.d.b.b.z.m;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f10687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10689d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10690e = 0.5f;
    public float f = 0.0f;
    public float g = 0.5f;
    public final e.c h = new a();

    public class a extends e.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10692b = -1;

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001e  */
        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        @Override // b.k.b.e.c
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            AtomicInteger atomicInteger = p.f1567a;
            boolean z = view.getLayoutDirection() == 1;
            int i3 = SwipeDismissBehavior.this.f10689d;
            if (i3 == 0) {
                if (z) {
                    width = this.f10691a - view.getWidth();
                    width2 = this.f10691a;
                } else {
                    width = this.f10691a;
                    width2 = view.getWidth() + width;
                }
            } else if (i3 != 1) {
                width = this.f10691a - view.getWidth();
                width2 = view.getWidth() + this.f10691a;
            } else if (z) {
                width = this.f10691a;
                width2 = view.getWidth() + width;
            } else {
                width = this.f10691a - view.getWidth();
                width2 = this.f10691a;
            }
            return Math.min(Math.max(width, i), width2);
        }

        @Override // b.k.b.e.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // b.k.b.e.c
        public int c(View view) {
            return view.getWidth();
        }

        @Override // b.k.b.e.c
        public void e(View view, int i) {
            this.f10692b = i;
            this.f10691a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // b.k.b.e.c
        public void f(int i) {
            b bVar = SwipeDismissBehavior.this.f10687b;
            if (bVar != null) {
                m mVar = (m) bVar;
                Objects.requireNonNull(mVar);
                if (i == 0) {
                    c.d.b.b.z.p.b().f(mVar.f10326a.n);
                } else if (i == 1 || i == 2) {
                    c.d.b.b.z.p.b().e(mVar.f10326a.n);
                }
            }
        }

        @Override // b.k.b.e.c
        public void g(View view, int i, int i2, int i3, int i4) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.f) + this.f10691a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.g) + this.f10691a;
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.C(0.0f, 1.0f - ((f - width) / (width2 - width)), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x002c  */
        /* JADX WARN: Code duplicated, block: B:18:0x002e  */
        @Override // b.k.b.e.c
        public void h(View view, float f, float f2) {
            boolean z;
            int i;
            b bVar;
            this.f10692b = -1;
            int width = view.getWidth();
            boolean z2 = true;
            if (f != 0.0f) {
                AtomicInteger atomicInteger = p.f1567a;
                boolean z3 = view.getLayoutDirection() == 1;
                int i2 = SwipeDismissBehavior.this.f10689d;
                if (i2 != 2 && (i2 != 0 ? i2 != 1 || (!z3 ? f < 0.0f : f > 0.0f) : !z3 ? f > 0.0f : f < 0.0f)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                if (Math.abs(view.getLeft() - this.f10691a) >= Math.round(view.getWidth() * SwipeDismissBehavior.this.f10690e)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                int left = view.getLeft();
                int i3 = this.f10691a;
                i = left < i3 ? i3 - width : i3 + width;
            } else {
                i = this.f10691a;
                z2 = false;
            }
            if (SwipeDismissBehavior.this.f10686a.t(i, view.getTop())) {
                c cVar = new c(view, z2);
                AtomicInteger atomicInteger2 = p.f1567a;
                view.postOnAnimation(cVar);
            } else {
                if (!z2 || (bVar = SwipeDismissBehavior.this.f10687b) == null) {
                    return;
                }
                ((m) bVar).a(view);
            }
        }

        @Override // b.k.b.e.c
        public boolean i(View view, int i) {
            int i2 = this.f10692b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.B(view);
        }
    }

    public interface b {
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f10694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10695c;

        public c(View view, boolean z) {
            this.f10694b = view;
            this.f10695c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            e eVar = SwipeDismissBehavior.this.f10686a;
            if (eVar != null && eVar.i(true)) {
                View view = this.f10694b;
                AtomicInteger atomicInteger = p.f1567a;
                view.postOnAnimation(this);
            } else {
                if (!this.f10695c || (bVar = SwipeDismissBehavior.this.f10687b) == null) {
                    return;
                }
                ((m) bVar).a(this.f10694b);
            }
        }
    }

    public static float C(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        e eVar = this.f10686a;
        if (eVar == null) {
            return false;
        }
        eVar.n(motionEvent);
        return true;
    }

    public boolean B(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zQ = this.f10688c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zQ = coordinatorLayout.q(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f10688c = zQ;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f10688c = false;
        }
        if (!zQ) {
            return false;
        }
        if (this.f10686a == null) {
            this.f10686a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.h);
        }
        return this.f10686a.u(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        AtomicInteger atomicInteger = p.f1567a;
        if (v.getImportantForAccessibility() == 0) {
            v.setImportantForAccessibility(1);
            p.m(1048576, v);
            p.j(v, 0);
            if (B(v)) {
                p.n(v, b.i.j.b0.b.a.j, null, new c.d.b.b.f.a(this));
            }
        }
        return false;
    }
}
