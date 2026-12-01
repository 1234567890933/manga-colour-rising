package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class fe0 extends x00 {
    public final he0 A;
    public final p21 B;
    public final Map<String, Boolean> C;
    public final List<hl2> D;
    public final Executor i;
    public final ke0 j;
    public final se0 k;
    public final jf0 l;
    public final pe0 m;
    public final ue0 n;
    public final m92<ji0> o;
    public final m92<hi0> p;
    public final m92<oi0> q;
    public final m92<fi0> r;
    public final m92<mi0> s;
    public eg0 t;
    public boolean u;
    public boolean v;
    public final gk w;
    public final ga2 x;
    public final tm y;
    public final Context z;

    public fe0(w00 w00Var, Executor executor, ke0 ke0Var, se0 se0Var, jf0 jf0Var, pe0 pe0Var, ue0 ue0Var, m92<ji0> m92Var, m92<hi0> m92Var2, m92<oi0> m92Var3, m92<fi0> m92Var4, m92<mi0> m92Var5, gk gkVar, ga2 ga2Var, tm tmVar, Context context, he0 he0Var, p21 p21Var, il2 il2Var) {
        super(w00Var);
        this.v = false;
        this.i = executor;
        this.j = ke0Var;
        this.k = se0Var;
        this.l = jf0Var;
        this.m = pe0Var;
        this.n = ue0Var;
        this.o = m92Var;
        this.p = m92Var2;
        this.q = m92Var3;
        this.r = m92Var4;
        this.s = m92Var5;
        this.w = gkVar;
        this.x = ga2Var;
        this.y = tmVar;
        this.z = context;
        this.A = he0Var;
        this.B = p21Var;
        this.C = new HashMap();
        this.D = new ArrayList();
    }

    public static boolean n(View view) {
        return view.isShown() && view.getGlobalVisibleRect(new Rect(), null);
    }

    @Override // c.d.b.a.e.a.x00
    public final void a() {
        this.i.execute(new Runnable(this) { // from class: c.d.b.a.e.a.yd0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final fe0 f8538b;

            {
                this.f8538b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                fe0 fe0Var = this.f8538b;
                Objects.requireNonNull(fe0Var);
                try {
                    int iR = fe0Var.j.r();
                    if (iR == 1) {
                        if (fe0Var.n.f7668a != null) {
                            fe0Var.c("Google", true);
                            fe0Var.n.f7668a.X2(fe0Var.o.a());
                            return;
                        }
                        return;
                    }
                    if (iR == 2) {
                        if (fe0Var.n.f7669b != null) {
                            fe0Var.c("Google", true);
                            fe0Var.n.f7669b.h1(fe0Var.p.a());
                            return;
                        }
                        return;
                    }
                    if (iR == 3) {
                        ue0 ue0Var = fe0Var.n;
                        if (ue0Var.f.getOrDefault(fe0Var.j.h(), null) != null) {
                            if (fe0Var.j.i() != null) {
                                fe0Var.c("Google", true);
                            }
                            ue0 ue0Var2 = fe0Var.n;
                            ue0Var2.f.getOrDefault(fe0Var.j.h(), null).V1(fe0Var.s.a());
                            return;
                        }
                        return;
                    }
                    if (iR == 6) {
                        if (fe0Var.n.f7670c != null) {
                            fe0Var.c("Google", true);
                            fe0Var.n.f7670c.A0(fe0Var.q.a());
                            return;
                        }
                        return;
                    }
                    if (iR != 7) {
                        b.v.c.n1("Wrong native template id!");
                        return;
                    }
                    ca caVar = fe0Var.n.f7672e;
                    if (caVar != null) {
                        caVar.I1(fe0Var.r.a());
                    }
                } catch (RemoteException e2) {
                    b.v.c.p1("RemoteException when notifyAdLoad is called", e2);
                }
            }
        });
        if (this.j.r() != 7) {
            Executor executor = this.i;
            final se0 se0Var = this.k;
            se0Var.getClass();
            executor.execute(new Runnable(se0Var) { // from class: c.d.b.a.e.a.zd0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final se0 f8733b;

                {
                    this.f8733b = se0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f8733b.q();
                }
            });
        }
        super.a();
    }

    @Override // c.d.b.a.e.a.x00
    public final synchronized void b() {
        this.i.execute(new Runnable(this) { // from class: c.d.b.a.e.a.ae0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final fe0 f3464b;

            {
                this.f3464b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                fe0 fe0Var = this.f3464b;
                fe0Var.k.A();
                ke0 ke0Var = fe0Var.j;
                synchronized (ke0Var) {
                    ir irVar = ke0Var.i;
                    if (irVar != null) {
                        irVar.destroy();
                        ke0Var.i = null;
                    }
                    ir irVar2 = ke0Var.j;
                    if (irVar2 != null) {
                        irVar2.destroy();
                        ke0Var.j = null;
                    }
                    ke0Var.k = null;
                    ke0Var.r.clear();
                    ke0Var.s.clear();
                    ke0Var.f5613b = null;
                    ke0Var.f5614c = null;
                    ke0Var.f5615d = null;
                    ke0Var.f5616e = null;
                    ke0Var.h = null;
                    ke0Var.l = null;
                    ke0Var.m = null;
                    ke0Var.o = null;
                    ke0Var.p = null;
                    ke0Var.q = null;
                }
            }
        });
        super.b();
    }

    public final void c(String str, boolean z) {
        String str2;
        c.d.b.a.c.a aVarF0;
        jg jgVar;
        kg kgVar;
        if (this.m.c()) {
            ir irVarJ = this.j.j();
            ir irVarI = this.j.i();
            if (irVarJ == null && irVarI == null) {
                return;
            }
            if (irVarJ != null) {
                str2 = null;
            } else {
                str2 = "javascript";
                irVarJ = irVarI;
            }
            String str3 = str2;
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            if (!uVar.v.h0(this.z)) {
                b.v.c.t1("Failed to initialize omid in InternalNativeAd");
                return;
            }
            tm tmVar = this.y;
            int i = tmVar.f7520c;
            int i2 = tmVar.f7521d;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i);
            sb.append(".");
            sb.append(i2);
            String string = sb.toString();
            o2<Boolean> o2Var = w2.S2;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                if (irVarI != null) {
                    jgVar = jg.VIDEO;
                    kgVar = kg.DEFINED_BY_JAVASCRIPT;
                } else {
                    jgVar = jg.NATIVE_DISPLAY;
                    kgVar = this.j.r() == 3 ? kg.UNSPECIFIED : kg.ONE_PIXEL;
                }
                aVarF0 = uVar.v.b0(string, irVarJ.c0(), "", "javascript", str3, str, kgVar, jgVar, this.f8273b.g0);
            } else {
                aVarF0 = uVar.v.f0(string, irVarJ.c0(), "", "javascript", str3, str);
            }
            if (aVarF0 == null) {
                b.v.c.t1("Failed to create omid session in InternalNativeAd");
                return;
            }
            ke0 ke0Var = this.j;
            synchronized (ke0Var) {
                ke0Var.k = aVarF0;
            }
            irVarJ.H(aVarF0);
            if (irVarI != null) {
                uVar.v.g0(aVarF0, irVarI.J());
                this.v = true;
            }
            if (z) {
                uVar.v.Z(aVarF0);
                if (((Boolean) ct2Var.f.a(w2.U2)).booleanValue()) {
                    irVarJ.c("onSdkLoaded", new b.f.a());
                }
            }
        }
    }

    public final void d(View view) {
        c.d.b.a.c.a aVarK = this.j.k();
        ir irVarJ = this.j.j();
        if (!this.m.c() || aVarK == null || irVarJ == null || view == null) {
            return;
        }
        c.d.b.a.a.v.u.B.v.g0(aVarK, view);
    }

    public final void e(final eg0 eg0Var) {
        Iterator<String> itKeys;
        View view;
        b82 b82Var;
        this.t = eg0Var;
        final jf0 jf0Var = this.l;
        jf0Var.g.execute(new Runnable(jf0Var, eg0Var) { // from class: c.d.b.a.e.a.gf0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final jf0 f4760b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final eg0 f4761c;

            {
                this.f4760b = jf0Var;
                this.f4761c = eg0Var;
            }

            /* JADX WARN: Code duplicated, block: B:82:0x016f  */
            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup;
                View view2;
                View view3;
                final ViewGroup viewGroup2;
                j5 j5VarA;
                Drawable drawable;
                ImageView.ScaleType scaleType;
                final jf0 jf0Var2 = this.f4760b;
                eg0 eg0Var2 = this.f4761c;
                int i = 0;
                if (!jf0Var2.f5391c.d() && !jf0Var2.f5391c.b()) {
                    viewGroup = null;
                    break;
                }
                String[] strArr = {"1098", "3011"};
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        viewGroup = null;
                        break;
                    }
                    View viewZ3 = eg0Var2.z3(strArr[i2]);
                    if (viewZ3 != null && (viewZ3 instanceof ViewGroup)) {
                        viewGroup = (ViewGroup) viewZ3;
                        break;
                    }
                    i2++;
                }
                Context context = eg0Var2.T1().getContext();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                ke0 ke0Var = jf0Var2.f5392d;
                synchronized (ke0Var) {
                    view2 = ke0Var.f5615d;
                }
                if (view2 != null) {
                    ke0 ke0Var2 = jf0Var2.f5392d;
                    synchronized (ke0Var2) {
                        view3 = ke0Var2.f5615d;
                    }
                    b5 b5Var = jf0Var2.i;
                    if (b5Var != null && viewGroup == null) {
                        jf0.c(layoutParams, b5Var.f);
                        view3.setLayoutParams(layoutParams);
                    }
                } else if (jf0Var2.f5392d.t() instanceof v4) {
                    v4 v4Var = (v4) jf0Var2.f5392d.t();
                    if (viewGroup == null) {
                        jf0.c(layoutParams, v4Var.i);
                    }
                    w4 w4Var = new w4(context, v4Var, layoutParams);
                    w4Var.setContentDescription((CharSequence) ct2.j.f.a(w2.O1));
                    view3 = w4Var;
                } else {
                    view3 = null;
                }
                if (view3 != null) {
                    if (view3.getParent() instanceof ViewGroup) {
                        ((ViewGroup) view3.getParent()).removeView(view3);
                    }
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                        viewGroup.addView(view3);
                    } else {
                        c.d.b.a.a.t.h hVar = new c.d.b.a.a.t.h(eg0Var2.T1().getContext());
                        hVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        hVar.addView(view3);
                        FrameLayout frameLayoutX = eg0Var2.X();
                        if (frameLayoutX != null) {
                            frameLayoutX.addView(hVar);
                        }
                    }
                    eg0Var2.J1(eg0Var2.p(), view3, true);
                }
                kq1<String> kq1Var = ff0.p;
                int size = kq1Var.size();
                while (true) {
                    if (i >= size) {
                        viewGroup2 = null;
                        break;
                    }
                    View viewZ4 = eg0Var2.z3(kq1Var.get(i));
                    i++;
                    if (viewZ4 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) viewZ4;
                        break;
                    }
                }
                jf0Var2.h.execute(new Runnable(jf0Var2, viewGroup2) { // from class: c.d.b.a.e.a.hf0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final jf0 f4975b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final ViewGroup f4976c;

                    {
                        this.f4975b = jf0Var2;
                        this.f4976c = viewGroup2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        c.d.b.a.a.v.b.v0 v0Var;
                        String strValueOf;
                        String str;
                        jf0 jf0Var3 = this.f4975b;
                        boolean z = this.f4976c != null;
                        if (jf0Var3.f5392d.f() != null) {
                            if (jf0Var3.f5392d.r() == 2 || jf0Var3.f5392d.r() == 1) {
                                v0Var = jf0Var3.f5389a;
                                String str2 = jf0Var3.f5390b.f;
                                strValueOf = String.valueOf(jf0Var3.f5392d.r());
                                str = str2;
                            } else {
                                if (jf0Var3.f5392d.r() != 6) {
                                    return;
                                }
                                jf0Var3.f5389a.m0(jf0Var3.f5390b.f, "2", z);
                                v0Var = jf0Var3.f5389a;
                                str = jf0Var3.f5390b.f;
                                strValueOf = "1";
                            }
                            v0Var.m0(str, strValueOf, z);
                        }
                    }
                });
                if (viewGroup2 == null) {
                    return;
                }
                if (jf0Var2.b(viewGroup2)) {
                    if (jf0Var2.f5392d.i() != null) {
                        jf0Var2.f5392d.i().P(new if0(eg0Var2, viewGroup2));
                        return;
                    }
                    return;
                }
                viewGroup2.removeAllViews();
                View viewT1 = eg0Var2.T1();
                Context context2 = viewT1 != null ? viewT1.getContext() : null;
                if (context2 == null || (j5VarA = jf0Var2.j.a()) == null) {
                    return;
                }
                try {
                    c.d.b.a.c.a aVarG = j5VarA.g();
                    if (aVarG == null || (drawable = (Drawable) c.d.b.a.c.b.J1(aVarG)) == null) {
                        return;
                    }
                    ImageView imageView = new ImageView(context2);
                    imageView.setImageDrawable(drawable);
                    c.d.b.a.c.a aVarU = eg0Var2.u();
                    if (aVarU == null) {
                        scaleType = ImageView.ScaleType.CENTER_INSIDE;
                    } else if (((Boolean) ct2.j.f.a(w2.H3)).booleanValue()) {
                        scaleType = (ImageView.ScaleType) c.d.b.a.c.b.J1(aVarU);
                    } else {
                        scaleType = ImageView.ScaleType.CENTER_INSIDE;
                    }
                    imageView.setScaleType(scaleType);
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    viewGroup2.addView(imageView);
                } catch (RemoteException unused) {
                    b.v.c.t1("Could not get main image drawable");
                }
            }
        });
        this.k.b(eg0Var.T1(), eg0Var.j(), eg0Var.k(), eg0Var, eg0Var);
        o2<Boolean> o2Var = w2.s1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && (b82Var = this.x.f4733b) != null) {
            b82Var.e(eg0Var.T1());
        }
        if (((Boolean) ct2Var.f.a(w2.Z0)).booleanValue()) {
            wf1 wf1Var = this.f8273b;
            if (wf1Var.f0 && (itKeys = wf1Var.e0.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    WeakReference<View> weakReference = this.t.h().get(next);
                    this.C.put(next, Boolean.FALSE);
                    if (weakReference != null && (view = weakReference.get()) != null) {
                        hl2 hl2Var = new hl2(this.z, view);
                        this.D.add(hl2Var);
                        hl2Var.n.add(new ee0(this, next));
                        hl2Var.e(3);
                    }
                }
            }
        }
        if (eg0Var.f() != null) {
            eg0Var.f().a(this.w);
        }
    }

    public final void f(eg0 eg0Var) {
        this.k.c(eg0Var.T1(), eg0Var.h());
        if (eg0Var.X() != null) {
            eg0Var.X().setClickable(false);
            eg0Var.X().removeAllViews();
        }
        if (eg0Var.f() != null) {
            hl2 hl2VarF = eg0Var.f();
            hl2VarF.n.remove(this.w);
        }
        this.t = null;
    }

    public final synchronized void g(Bundle bundle) {
        this.k.p(bundle);
    }

    public final synchronized boolean h(Bundle bundle) {
        if (this.u) {
            return true;
        }
        boolean zL = this.k.l(bundle);
        this.u = zL;
        return zL;
    }

    public final synchronized void i(Bundle bundle) {
        this.k.k(bundle);
    }

    public final synchronized void j(final eg0 eg0Var) {
        if (((Boolean) ct2.j.f.a(w2.Y0)).booleanValue()) {
            c.d.b.a.a.v.b.g1.i.post(new Runnable(this, eg0Var) { // from class: c.d.b.a.e.a.be0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final fe0 f3690b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final eg0 f3691c;

                {
                    this.f3690b = this;
                    this.f3691c = eg0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f3690b.e(this.f3691c);
                }
            });
        } else {
            e(eg0Var);
        }
    }

    public final synchronized void k(final eg0 eg0Var) {
        if (((Boolean) ct2.j.f.a(w2.Y0)).booleanValue()) {
            c.d.b.a.a.v.b.g1.i.post(new Runnable(this, eg0Var) { // from class: c.d.b.a.e.a.ce0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final fe0 f3872b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final eg0 f3873c;

                {
                    this.f3872b = this;
                    this.f3873c = eg0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f3872b.f(this.f3873c);
                }
            });
        } else {
            f(eg0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: all -> 0x006f, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:10:0x0015, B:13:0x001e, B:16:0x002d, B:17:0x0032, B:19:0x0040, B:21:0x0052, B:24:0x005b), top: B:34:0x0001, inners: #0 }] */
    public final synchronized void l(View view, View view2, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        jf0 jf0Var = this.l;
        eg0 eg0Var = this.t;
        Objects.requireNonNull(jf0Var);
        if (eg0Var == null || jf0Var.f5393e == null || eg0Var.X() == null || !jf0Var.f5391c.a()) {
            this.k.d(view, view2, map, map2, z);
            if (this.v) {
                if (((Boolean) ct2.j.f.a(w2.N1)).booleanValue() && this.j.i() != null) {
                    this.j.i().c("onSdkAdUserInteractionClick", new b.f.a());
                    return;
                }
            }
            return;
        }
        try {
            eg0Var.X().addView(jf0Var.f5393e.a());
        } catch (tr e2) {
            b.v.c.O0("web view can not be obtained", e2);
        }
        this.k.d(view, view2, map, map2, z);
        if (this.v) {
            if (((Boolean) ct2.j.f.a(w2.N1)).booleanValue()) {
                this.j.i().c("onSdkAdUserInteractionClick", new b.f.a());
                return;
            }
        }
        return;
        throw th;
    }

    public final synchronized void m(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (this.u) {
            return;
        }
        if (((Boolean) ct2.j.f.a(w2.Z0)).booleanValue() && this.f8273b.f0) {
            Iterator<String> it = this.C.keySet().iterator();
            while (it.hasNext()) {
                if (!this.C.get(it.next()).booleanValue()) {
                    return;
                }
            }
        }
        if (z) {
            this.l.a(this.t);
            this.k.i(view, map, map2);
            this.u = true;
            return;
        }
        if (((Boolean) ct2.j.f.a(w2.S1)).booleanValue() && map != null) {
            Iterator<Map.Entry<String, WeakReference<View>>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                View view2 = it2.next().getValue().get();
                if (view2 != null && n(view2)) {
                    this.l.a(this.t);
                    this.k.i(view, map, map2);
                    this.u = true;
                    return;
                }
            }
        }
    }
}
