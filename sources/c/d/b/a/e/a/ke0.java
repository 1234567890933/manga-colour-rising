package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ke0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a1 f5613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f5 f5614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f5615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<?> f5616e;
    public m1 g;
    public Bundle h;
    public ir i;
    public ir j;
    public c.d.b.a.c.a k;
    public View l;
    public c.d.b.a.c.a m;
    public double n;
    public l5 o;
    public l5 p;
    public String q;
    public float t;
    public String u;
    public final b.f.h<String, y4> r = new b.f.h<>();
    public final b.f.h<String, String> s = new b.f.h<>();
    public List<m1> f = Collections.emptyList();

    public static ke0 l(md mdVar) {
        try {
            return m(o(mdVar.p(), mdVar), mdVar.u(), (View) n(mdVar.n()), mdVar.c(), mdVar.d(), mdVar.g(), mdVar.r(), mdVar.i(), (View) n(mdVar.l()), mdVar.z(), mdVar.k(), mdVar.m(), mdVar.j(), mdVar.f(), mdVar.h(), mdVar.v());
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to get native ad assets from unified ad mapper", e2);
            return null;
        }
    }

    public static ke0 m(a1 a1Var, f5 f5Var, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, c.d.b.a.c.a aVar, String str4, String str5, double d2, l5 l5Var, String str6, float f) {
        ke0 ke0Var = new ke0();
        ke0Var.f5612a = 6;
        ke0Var.f5613b = a1Var;
        ke0Var.f5614c = f5Var;
        ke0Var.f5615d = view;
        ke0Var.p("headline", str);
        ke0Var.f5616e = list;
        ke0Var.p("body", str2);
        ke0Var.h = bundle;
        ke0Var.p("call_to_action", str3);
        ke0Var.l = view2;
        ke0Var.m = aVar;
        ke0Var.p("store", str4);
        ke0Var.p("price", str5);
        ke0Var.n = d2;
        ke0Var.o = l5Var;
        ke0Var.p("advertiser", str6);
        synchronized (ke0Var) {
            ke0Var.t = f;
        }
        return ke0Var;
    }

    public static <T> T n(c.d.b.a.c.a aVar) {
        if (aVar == null) {
            return null;
        }
        return (T) c.d.b.a.c.b.J1(aVar);
    }

    public static je0 o(a1 a1Var, md mdVar) {
        if (a1Var == null) {
            return null;
        }
        return new je0(a1Var, mdVar);
    }

    public final synchronized List<m1> a() {
        return this.f;
    }

    public final synchronized m1 b() {
        return this.g;
    }

    public final synchronized String c() {
        return q("body");
    }

    public final synchronized Bundle d() {
        if (this.h == null) {
            this.h = new Bundle();
        }
        return this.h;
    }

    public final synchronized String e() {
        return q("call_to_action");
    }

    public final synchronized View f() {
        return this.l;
    }

    public final synchronized c.d.b.a.c.a g() {
        return this.m;
    }

    public final synchronized String h() {
        return this.q;
    }

    public final synchronized ir i() {
        return this.i;
    }

    public final synchronized ir j() {
        return this.j;
    }

    public final synchronized c.d.b.a.c.a k() {
        return this.k;
    }

    public final synchronized void p(String str, String str2) {
        try {
            if (str2 == null) {
                this.s.remove(str);
            } else {
                this.s.put(str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String q(String str) {
        return this.s.getOrDefault(str, null);
    }

    public final synchronized int r() {
        return this.f5612a;
    }

    public final synchronized a1 s() {
        return this.f5613b;
    }

    public final synchronized f5 t() {
        return this.f5614c;
    }

    public final synchronized String u() {
        return q("headline");
    }

    public final synchronized List<?> v() {
        return this.f5616e;
    }

    public final l5 w() {
        List<?> list = this.f5616e;
        if (list != null && list.size() != 0) {
            Object obj = this.f5616e.get(0);
            if (obj instanceof IBinder) {
                return y4.D3((IBinder) obj);
            }
        }
        return null;
    }
}
