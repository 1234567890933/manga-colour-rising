package c.d.b.a.e.a;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ff0 extends o5 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, eg0 {
    public static final kq1<String> p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4538c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f4540e;
    public FrameLayout f;
    public final dt1 g;
    public View h;

    @GuardedBy("this")
    public fe0 j;
    public hl2 k;
    public j5 m;
    public boolean n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public Map<String, WeakReference<View>> f4539d = new HashMap();
    public c.d.b.a.c.a l = null;
    public boolean o = false;
    public final int i = 210402000;

    static {
        fq1<Object> fq1Var = kq1.f5701c;
        Object[] objArr = {"2011", "1009", "3010"};
        wh1.h0(objArr, 3);
        p = kq1.t(objArr, 3);
    }

    public ff0(FrameLayout frameLayout, FrameLayout frameLayout2, int i) {
        String str;
        this.f4540e = frameLayout;
        this.f = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.f4538c = str;
        ln lnVar = c.d.b.a.a.v.u.B.A;
        ln.a(frameLayout, this);
        ln.b(frameLayout, this);
        this.g = zm.f8795e;
        this.k = new hl2(this.f4540e.getContext(), this.f4540e);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    @Override // c.d.b.a.e.a.p5
    public final void A3(c.d.b.a.c.a aVar) {
        onTouch(this.f4540e, (MotionEvent) c.d.b.a.c.b.J1(aVar));
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized void J1(String str, View view, boolean z) {
        if (this.o) {
            return;
        }
        if (view == null) {
            this.f4539d.remove(str);
            return;
        }
        this.f4539d.put(str, new WeakReference<>(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            if (b.v.c.x0(this.i)) {
                view.setOnTouchListener(this);
            }
            view.setClickable(true);
            view.setOnClickListener(this);
        }
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void M(c.d.b.a.c.a aVar) {
        fe0 fe0Var = this.j;
        View view = (View) c.d.b.a.c.b.J1(aVar);
        synchronized (fe0Var) {
            fe0Var.k.j(view);
        }
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void Q2(c.d.b.a.c.a aVar) {
        if (this.o) {
            return;
        }
        this.l = aVar;
    }

    @Override // c.d.b.a.e.a.eg0
    public final /* bridge */ /* synthetic */ View T1() {
        return this.f4540e;
    }

    @Override // c.d.b.a.e.a.eg0
    public final FrameLayout X() {
        return this.f;
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void c() {
        if (this.o) {
            return;
        }
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            fe0Var.k(this);
            this.j = null;
        }
        this.f4539d.clear();
        this.f4540e.removeAllViews();
        this.f.removeAllViews();
        this.f4539d = null;
        this.f4540e = null;
        this.f = null;
        this.h = null;
        this.k = null;
        this.o = true;
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void c2(c.d.b.a.c.a aVar) {
        if (this.o) {
            return;
        }
        Object objJ1 = c.d.b.a.c.b.J1(aVar);
        if (!(objJ1 instanceof fe0)) {
            b.v.c.t1("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            fe0Var.k(this);
        }
        synchronized (this) {
            this.g.execute(new Runnable(this) { // from class: c.d.b.a.e.a.ef0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ff0 f4318b;

                {
                    this.f4318b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ff0 ff0Var = this.f4318b;
                    if (ff0Var.h == null) {
                        View view = new View(ff0Var.f4540e.getContext());
                        ff0Var.h = view;
                        view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                    }
                    if (ff0Var.f4540e != ff0Var.h.getParent()) {
                        ff0Var.f4540e.addView(ff0Var.h);
                    }
                }
            });
            fe0 fe0Var2 = (fe0) objJ1;
            this.j = fe0Var2;
            fe0Var2.j(this);
            this.j.d(this.f4540e);
            fe0 fe0Var3 = this.j;
            FrameLayout frameLayout = this.f;
            c.d.b.a.c.a aVarK = fe0Var3.j.k();
            if (fe0Var3.m.c() && aVarK != null && frameLayout != null) {
                c.d.b.a.a.v.u.B.v.e0(aVarK, frameLayout);
            }
            if (this.n) {
                he0 he0Var = this.j.A;
                j5 j5Var = this.m;
                synchronized (he0Var) {
                    he0Var.f4971a = j5Var;
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.eg0
    public final hl2 f() {
        return this.k;
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void f0(c.d.b.a.c.a aVar, int i) {
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized Map<String, WeakReference<View>> h() {
        return this.f4539d;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized Map<String, WeakReference<View>> j() {
        return this.f4539d;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized Map<String, WeakReference<View>> k() {
        return null;
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void l3(j5 j5Var) {
        if (this.o) {
            return;
        }
        this.n = true;
        this.m = j5Var;
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            he0 he0Var = fe0Var.A;
            synchronized (he0Var) {
                he0Var.f4971a = j5Var;
            }
        }
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized JSONObject n() {
        JSONObject jSONObjectE;
        fe0 fe0Var = this.j;
        if (fe0Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.f4540e;
        Map<String, WeakReference<View>> mapH = h();
        Map<String, WeakReference<View>> mapJ = j();
        synchronized (fe0Var) {
            jSONObjectE = fe0Var.k.e(frameLayout, mapH, mapJ);
        }
        return jSONObjectE;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            synchronized (fe0Var) {
                fe0Var.k.n();
            }
            this.j.l(view, this.f4540e, h(), j(), false);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            fe0Var.m(this.f4540e, h(), j(), fe0.n(this.f4540e));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            fe0Var.m(this.f4540e, h(), j(), fe0.n(this.f4540e));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        fe0 fe0Var = this.j;
        if (fe0Var != null) {
            FrameLayout frameLayout = this.f4540e;
            synchronized (fe0Var) {
                fe0Var.k.a(view, motionEvent, frameLayout);
            }
        }
        return false;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized String p() {
        return this.f4538c;
    }

    @Override // c.d.b.a.e.a.eg0
    public final c.d.b.a.c.a u() {
        return this.l;
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized c.d.b.a.c.a w(String str) {
        return new c.d.b.a.c.b(z3(str));
    }

    @Override // c.d.b.a.e.a.p5
    public final synchronized void w2(String str, c.d.b.a.c.a aVar) {
        J1(str, (View) c.d.b.a.c.b.J1(aVar), true);
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized View z3(String str) {
        if (this.o) {
            return null;
        }
        WeakReference<View> weakReference = this.f4539d.get(str);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
