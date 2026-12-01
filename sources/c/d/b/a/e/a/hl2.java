package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class hl2 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    public static final long q = ((Long) ct2.j.f.a(w2.L0)).longValue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Application f5033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowManager f5034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PowerManager f5035e;
    public final KeyguardManager f;
    public BroadcastReceiver g;
    public WeakReference<ViewTreeObserver> h;
    public final WeakReference<View> i;
    public tl2 j;
    public final c.d.b.a.a.v.b.l0 k = new c.d.b.a.a.v.b.l0(q);
    public boolean l = false;
    public int m = -1;
    public final HashSet<gl2> n = new HashSet<>();
    public final DisplayMetrics o;
    public final Rect p;

    public hl2(Context context, View view) {
        Context applicationContext = context.getApplicationContext();
        this.f5032b = applicationContext;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f5034d = windowManager;
        this.f5035e = (PowerManager) applicationContext.getSystemService("power");
        this.f = (KeyguardManager) context.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            Application application = (Application) applicationContext;
            this.f5033c = application;
            this.j = new tl2(application, this);
        }
        this.o = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.p = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference<View> weakReference = this.i;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            h(view2);
        }
        this.i = new WeakReference<>(view);
        if (view != null) {
            if (c.d.b.a.a.v.u.B.f3186e.g(view)) {
                g(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    public final void a(gl2 gl2Var) {
        this.n.add(gl2Var);
        e(3);
    }

    public final Rect b(Rect rect) {
        return new Rect(f(rect.left), f(rect.top), f(rect.right), f(rect.bottom));
    }

    public final void c() {
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.dl2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hl2 f4140b;

            {
                this.f4140b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f4140b.e(3);
            }
        });
    }

    public final void d(Activity activity, int i) {
        Window window;
        if (this.i == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = this.i.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.m = i;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.List] */
    public final void e(int i) {
        WeakReference<View> weakReference;
        View view;
        boolean z;
        boolean z2;
        ?? EmptyList;
        boolean z3;
        if (this.n.size() == 0 || (weakReference = this.i) == null) {
            return;
        }
        View view2 = weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            boolean globalVisibleRect = view2.getGlobalVisibleRect(rect2);
            boolean localVisibleRect = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
            } catch (Exception e2) {
                b.v.c.p1("Failure getting view location.", e2);
            }
            int i2 = iArr[0];
            rect.left = i2;
            rect.top = iArr[1];
            rect.right = view2.getWidth() + i2;
            rect.bottom = view2.getHeight() + rect.top;
            view = view2;
            z = globalVisibleRect;
            z2 = localVisibleRect;
        } else {
            view = null;
            z = false;
            z2 = false;
        }
        if (!((Boolean) ct2.j.f.a(w2.O0)).booleanValue() || view == null) {
            EmptyList = Collections.emptyList();
        } else {
            try {
                EmptyList = new ArrayList();
                for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                    View view3 = (View) parent;
                    Rect rect5 = new Rect();
                    if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                        EmptyList.add(b(rect5));
                    }
                }
            } catch (Exception e3) {
                am amVar = c.d.b.a.a.v.u.B.g;
                ih.c(amVar.f3527e, amVar.f).a(e3, "PositionWatcher.getParentScrollViewRects");
                EmptyList = Collections.emptyList();
            }
        }
        ?? r22 = EmptyList;
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i3 = this.m;
        if (i3 != -1) {
            windowVisibility = i3;
        }
        if (view2 != null) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            if (c.d.b.a.a.v.b.g1.q(view, this.f5035e, this.f) && z && z2 && windowVisibility == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (i == 1 && !this.k.a() && z3 == this.l) {
            return;
        }
        if (z3 || this.l || i != 1) {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            uVar.j.c();
            this.f5035e.isScreenOn();
            boolean z4 = view != null && uVar.f3186e.g(view);
            int windowVisibility2 = view != null ? view.getWindowVisibility() : 8;
            Rect rectB = b(this.p);
            Rect rectB2 = b(rect);
            Rect rectB3 = b(rect2);
            Rect rectB4 = b(rect3);
            Rect rectB5 = b(rect4);
            float f = this.o.density;
            fl2 fl2Var = new fl2(z4, windowVisibility2, rectB, rectB2, rectB3, z, rectB4, z2, rectB5, z3, r22);
            Iterator<gl2> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().Y(fl2Var);
            }
            this.l = z3;
        }
    }

    public final int f(int i) {
        return (int) (i / this.o.density);
    }

    public final void g(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.h = new WeakReference<>(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.g == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            el2 el2Var = new el2(this);
            this.g = el2Var;
            c.d.b.a.a.v.b.q0 q0Var = c.d.b.a.a.v.u.B.y;
            Context context = this.f5032b;
            synchronized (q0Var) {
                if (q0Var.f3111d) {
                    q0Var.f3109b.put(el2Var, intentFilter);
                } else {
                    context.registerReceiver(el2Var, intentFilter);
                }
            }
        }
        Application application = this.f5033c;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.j);
            } catch (Exception e2) {
                b.v.c.p1("Error registering activity lifecycle callbacks.", e2);
            }
        }
    }

    public final void h(View view) {
        try {
            WeakReference<ViewTreeObserver> weakReference = this.h;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.h = null;
            }
        } catch (Exception e2) {
            b.v.c.p1("Error while unregistering listeners from the last ViewTreeObserver.", e2);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e3) {
            b.v.c.p1("Error while unregistering listeners from the ViewTreeObserver.", e3);
        }
        BroadcastReceiver broadcastReceiver = this.g;
        if (broadcastReceiver != null) {
            try {
                c.d.b.a.a.v.u.B.y.b(this.f5032b, broadcastReceiver);
            } catch (IllegalStateException e4) {
                b.v.c.p1("Failed trying to unregister the receiver", e4);
            } catch (Exception e5) {
                am amVar = c.d.b.a.a.v.u.B.g;
                ih.c(amVar.f3527e, amVar.f).a(e5, "ActiveViewUnit.stopScreenStatusMonitoring");
            }
            this.g = null;
        }
        Application application = this.f5033c;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.j);
            } catch (Exception e6) {
                b.v.c.p1("Error registering activity lifecycle callbacks.", e6);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        d(activity, 0);
        e(3);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        e(3);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        d(activity, 4);
        e(3);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        d(activity, 0);
        e(3);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        e(3);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        d(activity, 0);
        e(3);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        e(3);
        c();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        e(2);
        c();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        e(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.m = -1;
        g(view);
        e(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.m = -1;
        e(3);
        c();
        h(view);
    }
}
