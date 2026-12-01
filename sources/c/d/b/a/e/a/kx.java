package c.d.b.a.e.a;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kx implements gl2, l50, c.d.b.a.a.v.a.r, k50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fx f5737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gx f5738c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mc<JSONObject, JSONObject> f5740e;
    public final Executor f;
    public final c.d.b.a.b.k.b g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<ir> f5739d = new HashSet();
    public final AtomicBoolean h = new AtomicBoolean(false);

    @GuardedBy("this")
    public final jx i = new jx();
    public boolean j = false;
    public WeakReference<?> k = new WeakReference<>(this);

    public kx(jc jcVar, gx gxVar, Executor executor, fx fxVar, c.d.b.a.b.k.b bVar) {
        this.f5737b = fxVar;
        vb<JSONObject> vbVar = wb.f8120b;
        jcVar.a();
        this.f5740e = new mc<>(jcVar.f5364b, vbVar, vbVar);
        this.f5738c = gxVar;
        this.f = executor;
        this.g = bVar;
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void R2() {
        this.i.f5499b = false;
        a();
    }

    @Override // c.d.b.a.e.a.gl2
    public final synchronized void Y(fl2 fl2Var) {
        jx jxVar = this.i;
        jxVar.f5498a = fl2Var.j;
        jxVar.f5502e = fl2Var;
        a();
    }

    public final synchronized void a() {
        if (this.k.get() == null) {
            synchronized (this) {
                b();
                this.j = true;
            }
            return;
        }
        if (this.j || !this.h.get()) {
            return;
        }
        try {
            this.i.f5500c = this.g.c();
            final JSONObject jSONObjectA = this.f5738c.b(this.i);
            for (final ir irVar : this.f5739d) {
                this.f.execute(new Runnable(irVar, jSONObjectA) { // from class: c.d.b.a.e.a.ix

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ir f5279b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final JSONObject f5280c;

                    {
                        this.f5279b = irVar;
                        this.f5280c = jSONObjectA;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5279b.t("AFMA_updateActiveView", this.f5280c);
                    }
                });
            }
            mc<JSONObject, JSONObject> mcVar = this.f5740e;
            ct1<ob> ct1Var = mcVar.f6018a;
            kc kcVar = new kc(mcVar, jSONObjectA);
            dt1 dt1Var = zm.f;
            ct1 ct1VarS = hu0.s(ct1Var, kcVar, dt1Var);
            ((ur1) ct1VarS).d(new vs1(ct1VarS, new bn()), dt1Var);
            return;
        } catch (Exception e2) {
            b.v.c.O0("Failed to call ActiveViewJS", e2);
            return;
        }
        throw th;
    }

    public final void b() {
        Iterator<ir> it = this.f5739d.iterator();
        while (true) {
            final String str = "/untrackActiveViewUnit";
            final String str2 = "/updateActiveView";
            if (!it.hasNext()) {
                fx fxVar = this.f5737b;
                jc jcVar = fxVar.f4656b;
                final f8<Object> f8Var = fxVar.f4659e;
                ct1<ob> ct1Var = jcVar.f5364b;
                tp1 tp1Var = new tp1(str2, f8Var) { // from class: c.d.b.a.e.a.ic

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final String f5156a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final f8 f5157b;

                    {
                        this.f5156a = str2;
                        this.f5157b = f8Var;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj) {
                        ob obVar = (ob) obj;
                        obVar.x0(this.f5156a, this.f5157b);
                        return obVar;
                    }
                };
                dt1 dt1Var = zm.f;
                jcVar.f5364b = hu0.t(ct1Var, tp1Var, dt1Var);
                jc jcVar2 = fxVar.f4656b;
                final f8<Object> f8Var2 = fxVar.f;
                jcVar2.f5364b = hu0.t(jcVar2.f5364b, new tp1(str, f8Var2) { // from class: c.d.b.a.e.a.ic

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final String f5156a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final f8 f5157b;

                    {
                        this.f5156a = str;
                        this.f5157b = f8Var2;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj) {
                        ob obVar = (ob) obj;
                        obVar.x0(this.f5156a, this.f5157b);
                        return obVar;
                    }
                }, dt1Var);
                return;
            }
            ir next = it.next();
            fx fxVar2 = this.f5737b;
            next.A0("/updateActiveView", fxVar2.f4659e);
            next.A0("/untrackActiveViewUnit", fxVar2.f);
        }
    }

    @Override // c.d.b.a.a.v.a.r
    public final void f3(int i) {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void h0() {
    }

    @Override // c.d.b.a.e.a.k50
    public final synchronized void i() {
        if (this.h.compareAndSet(false, true)) {
            this.f5737b.a(this);
            a();
        }
    }

    @Override // c.d.b.a.e.a.l50
    public final synchronized void k(Context context) {
        this.i.f5499b = false;
        a();
    }

    @Override // c.d.b.a.e.a.l50
    public final synchronized void n(Context context) {
        this.i.f5501d = "u";
        a();
        b();
        this.j = true;
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void n3() {
        this.i.f5499b = true;
        a();
    }

    @Override // c.d.b.a.a.v.a.r
    public final void p2() {
    }

    @Override // c.d.b.a.e.a.l50
    public final synchronized void s(Context context) {
        this.i.f5499b = true;
        a();
    }
}
