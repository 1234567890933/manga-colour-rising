package b.b.c;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import b.b.i.f0;
import b.i.j.w;
import b.i.j.x;
import b.i.j.y;
import b.i.j.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class t extends b.b.c.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f770e;
    public ActionBarContextView f;
    public View g;
    public boolean h;
    public d i;
    public b.b.h.a j;
    public b.b.h.a.InterfaceC0013a k;
    public boolean l;
    public ArrayList<b.b.c.a.b> m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public b.b.h.g t;
    public boolean u;
    public boolean v;
    public final x w;
    public final x x;
    public final z y;
    public static final Interpolator z = new AccelerateInterpolator();
    public static final Interpolator A = new DecelerateInterpolator();

    public class a extends y {
        public a() {
        }

        @Override // b.i.j.x
        public void b(View view) {
            View view2;
            t tVar = t.this;
            if (tVar.p && (view2 = tVar.g) != null) {
                view2.setTranslationY(0.0f);
                t.this.f769d.setTranslationY(0.0f);
            }
            t.this.f769d.setVisibility(8);
            t.this.f769d.setTransitioning(false);
            t tVar2 = t.this;
            tVar2.t = null;
            b.b.h.a.InterfaceC0013a interfaceC0013a = tVar2.k;
            if (interfaceC0013a != null) {
                interfaceC0013a.b(tVar2.j);
                tVar2.j = null;
                tVar2.k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = t.this.f768c;
            if (actionBarOverlayLayout != null) {
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                actionBarOverlayLayout.requestApplyInsets();
            }
        }
    }

    public class b extends y {
        public b() {
        }

        @Override // b.i.j.x
        public void b(View view) {
            t tVar = t.this;
            tVar.t = null;
            tVar.f769d.requestLayout();
        }
    }

    public class c implements z {
        public c() {
        }
    }

    public class d extends b.b.h.a implements b.b.h.i.g.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b.b.h.i.g f775e;
        public b.b.h.a.InterfaceC0013a f;
        public WeakReference<View> g;

        public d(Context context, b.b.h.a.InterfaceC0013a interfaceC0013a) {
            this.f774d = context;
            this.f = interfaceC0013a;
            b.b.h.i.g gVar = new b.b.h.i.g(context);
            gVar.l = 1;
            this.f775e = gVar;
            gVar.f878e = this;
        }

        @Override // b.b.h.i.g.a
        public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
            b.b.h.a.InterfaceC0013a interfaceC0013a = this.f;
            if (interfaceC0013a != null) {
                return interfaceC0013a.c(this, menuItem);
            }
            return false;
        }

        @Override // b.b.h.i.g.a
        public void b(b.b.h.i.g gVar) {
            if (this.f == null) {
                return;
            }
            i();
            b.b.i.c cVar = t.this.f.f915e;
            if (cVar != null) {
                cVar.g();
            }
        }

        @Override // b.b.h.a
        public void c() {
            t tVar = t.this;
            if (tVar.i != this) {
                return;
            }
            if (!tVar.q) {
                this.f.b(this);
            } else {
                tVar.j = this;
                tVar.k = this.f;
            }
            this.f = null;
            t.this.d(false);
            ActionBarContextView actionBarContextView = t.this.f;
            if (actionBarContextView.l == null) {
                actionBarContextView.h();
            }
            t.this.f770e.k().sendAccessibilityEvent(32);
            t tVar2 = t.this;
            tVar2.f768c.setHideOnContentScrollEnabled(tVar2.v);
            t.this.i = null;
        }

        @Override // b.b.h.a
        public View d() {
            WeakReference<View> weakReference = this.g;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // b.b.h.a
        public Menu e() {
            return this.f775e;
        }

        @Override // b.b.h.a
        public MenuInflater f() {
            return new b.b.h.f(this.f774d);
        }

        @Override // b.b.h.a
        public CharSequence g() {
            return t.this.f.getSubtitle();
        }

        @Override // b.b.h.a
        public CharSequence h() {
            return t.this.f.getTitle();
        }

        @Override // b.b.h.a
        public void i() {
            if (t.this.i != this) {
                return;
            }
            this.f775e.A();
            try {
                this.f.a(this, this.f775e);
            } finally {
                this.f775e.z();
            }
        }

        @Override // b.b.h.a
        public boolean j() {
            return t.this.f.t;
        }

        @Override // b.b.h.a
        public void k(View view) {
            t.this.f.setCustomView(view);
            this.g = new WeakReference<>(view);
        }

        @Override // b.b.h.a
        public void l(int i) {
            t.this.f.setSubtitle(t.this.f766a.getResources().getString(i));
        }

        @Override // b.b.h.a
        public void m(CharSequence charSequence) {
            t.this.f.setSubtitle(charSequence);
        }

        @Override // b.b.h.a
        public void n(int i) {
            t.this.f.setTitle(t.this.f766a.getResources().getString(i));
        }

        @Override // b.b.h.a
        public void o(CharSequence charSequence) {
            t.this.f.setTitle(charSequence);
        }

        @Override // b.b.h.a
        public void p(boolean z) {
            this.f803c = z;
            t.this.f.setTitleOptional(z);
        }
    }

    public t(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.o = 0;
        this.p = true;
        this.s = true;
        this.w = new a();
        this.x = new b();
        this.y = new c();
        View decorView = activity.getWindow().getDecorView();
        e(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public t(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.o = 0;
        this.p = true;
        this.s = true;
        this.w = new a();
        this.x = new b();
        this.y = new c();
        e(dialog.getWindow().getDecorView());
    }

    @Override // b.b.c.a
    public void a(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        int size = this.m.size();
        for (int i = 0; i < size; i++) {
            this.m.get(i).a(z2);
        }
    }

    @Override // b.b.c.a
    public Context b() {
        if (this.f767b == null) {
            TypedValue typedValue = new TypedValue();
            this.f766a.getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f767b = new ContextThemeWrapper(this.f766a, i);
            } else {
                this.f767b = this.f766a;
            }
        }
        return this.f767b;
    }

    @Override // b.b.c.a
    public void c(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        int iO = this.f770e.o();
        this.h = true;
        this.f770e.n((i & 4) | (iO & (-5)));
    }

    public void d(boolean z2) {
        w wVarR;
        w wVarE;
        if (z2) {
            if (!this.r) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f768c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                g(false);
            }
        } else if (this.r) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f768c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            g(false);
        }
        ActionBarContainer actionBarContainer = this.f769d;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        if (!actionBarContainer.isLaidOut()) {
            if (z2) {
                this.f770e.i(4);
                this.f.setVisibility(0);
                return;
            } else {
                this.f770e.i(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            wVarE = this.f770e.r(4, 100L);
            wVarR = this.f.e(0, 200L);
        } else {
            wVarR = this.f770e.r(0, 200L);
            wVarE = this.f.e(8, 100L);
        }
        b.b.h.g gVar = new b.b.h.g();
        gVar.f830a.add(wVarE);
        View view = wVarE.f1584a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = wVarR.f1584a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        gVar.f830a.add(wVarR);
        gVar.b();
    }

    public final void e(View view) {
        f0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(tech.maryandrew.mangacolorizer.R.id.decor_content_parent);
        this.f768c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(tech.maryandrew.mangacolorizer.R.id.action_bar);
        if (callbackFindViewById instanceof f0) {
            wrapper = (f0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                StringBuilder sbJ = c.a.a.a.a.j("Can't make a decor toolbar out of ");
                sbJ.append(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null");
                throw new IllegalStateException(sbJ.toString());
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f770e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(tech.maryandrew.mangacolorizer.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(tech.maryandrew.mangacolorizer.R.id.action_bar_container);
        this.f769d = actionBarContainer;
        f0 f0Var = this.f770e;
        if (f0Var == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(t.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f766a = f0Var.getContext();
        boolean z2 = (this.f770e.o() & 4) != 0;
        if (z2) {
            this.h = true;
        }
        Context context = this.f766a;
        this.f770e.l((context.getApplicationInfo().targetSdkVersion < 14) || z2);
        f(context.getResources().getBoolean(tech.maryandrew.mangacolorizer.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f766a.obtainStyledAttributes(null, b.b.b.f701a, tech.maryandrew.mangacolorizer.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f768c;
            if (!actionBarOverlayLayout2.i) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f769d;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void f(boolean z2) {
        this.n = z2;
        if (z2) {
            this.f769d.setTabContainer(null);
            this.f770e.j(null);
        } else {
            this.f770e.j(null);
            this.f769d.setTabContainer(null);
        }
        boolean z3 = this.f770e.q() == 2;
        this.f770e.u(!this.n && z3);
        this.f768c.setHasNonEmbeddedTabs(!this.n && z3);
    }

    public final void g(boolean z2) {
        View view;
        View view2;
        View view3;
        if (!(this.r || !this.q)) {
            if (this.s) {
                this.s = false;
                b.b.h.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                if (this.o != 0 || (!this.u && !z2)) {
                    this.w.b(null);
                    return;
                }
                this.f769d.setAlpha(1.0f);
                this.f769d.setTransitioning(true);
                b.b.h.g gVar2 = new b.b.h.g();
                float f = -this.f769d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.f769d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                w wVarB = b.i.j.p.b(this.f769d);
                wVarB.g(f);
                wVarB.f(this.y);
                if (!gVar2.f834e) {
                    gVar2.f830a.add(wVarB);
                }
                if (this.p && (view = this.g) != null) {
                    w wVarB2 = b.i.j.p.b(view);
                    wVarB2.g(f);
                    if (!gVar2.f834e) {
                        gVar2.f830a.add(wVarB2);
                    }
                }
                Interpolator interpolator = z;
                boolean z3 = gVar2.f834e;
                if (!z3) {
                    gVar2.f832c = interpolator;
                }
                if (!z3) {
                    gVar2.f831b = 250L;
                }
                x xVar = this.w;
                if (!z3) {
                    gVar2.f833d = xVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.s) {
            return;
        }
        this.s = true;
        b.b.h.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.f769d.setVisibility(0);
        if (this.o == 0 && (this.u || z2)) {
            this.f769d.setTranslationY(0.0f);
            float f2 = -this.f769d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.f769d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.f769d.setTranslationY(f2);
            b.b.h.g gVar4 = new b.b.h.g();
            w wVarB3 = b.i.j.p.b(this.f769d);
            wVarB3.g(0.0f);
            wVarB3.f(this.y);
            if (!gVar4.f834e) {
                gVar4.f830a.add(wVarB3);
            }
            if (this.p && (view3 = this.g) != null) {
                view3.setTranslationY(f2);
                w wVarB4 = b.i.j.p.b(this.g);
                wVarB4.g(0.0f);
                if (!gVar4.f834e) {
                    gVar4.f830a.add(wVarB4);
                }
            }
            Interpolator interpolator2 = A;
            boolean z4 = gVar4.f834e;
            if (!z4) {
                gVar4.f832c = interpolator2;
            }
            if (!z4) {
                gVar4.f831b = 250L;
            }
            x xVar2 = this.x;
            if (!z4) {
                gVar4.f833d = xVar2;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.f769d.setAlpha(1.0f);
            this.f769d.setTranslationY(0.0f);
            if (this.p && (view2 = this.g) != null) {
                view2.setTranslationY(0.0f);
            }
            this.x.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f768c;
        if (actionBarOverlayLayout != null) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }
}
