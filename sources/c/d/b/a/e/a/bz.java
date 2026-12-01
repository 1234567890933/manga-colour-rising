package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class bz extends yy {
    public final Context i;
    public final View j;
    public final ir k;
    public final xf1 l;
    public final v00 m;
    public final ue0 n;
    public final qa0 o;
    public final m92<o11> p;
    public final Executor q;
    public hs2 r;

    public bz(w00 w00Var, Context context, xf1 xf1Var, View view, ir irVar, v00 v00Var, ue0 ue0Var, qa0 qa0Var, m92<o11> m92Var, Executor executor) {
        super(w00Var);
        this.i = context;
        this.j = view;
        this.k = irVar;
        this.l = xf1Var;
        this.m = v00Var;
        this.n = ue0Var;
        this.o = qa0Var;
        this.p = m92Var;
        this.q = executor;
    }

    @Override // c.d.b.a.e.a.x00
    public final void a() {
        this.q.execute(new Runnable(this) { // from class: c.d.b.a.e.a.az

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final bz f3608b;

            {
                this.f3608b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                bz bzVar = this.f3608b;
                o6 o6Var = bzVar.n.f7671d;
                if (o6Var == null) {
                    return;
                }
                try {
                    o6Var.v2(bzVar.p.a(), new c.d.b.a.c.b(bzVar.i));
                } catch (RemoteException e2) {
                    b.v.c.p1("RemoteException when notifyAdLoad is called", e2);
                }
            }
        });
        super.a();
    }

    @Override // c.d.b.a.e.a.yy
    public final View c() {
        return this.j;
    }

    @Override // c.d.b.a.e.a.yy
    public final void d(ViewGroup viewGroup, hs2 hs2Var) {
        ir irVar;
        if (viewGroup == null || (irVar = this.k) == null) {
            return;
        }
        irVar.a0(ws.a(hs2Var));
        viewGroup.setMinimumHeight(hs2Var.f5075d);
        viewGroup.setMinimumWidth(hs2Var.g);
        this.r = hs2Var;
    }

    @Override // c.d.b.a.e.a.yy
    public final a1 e() {
        try {
            return this.m.zza();
        } catch (qg1 unused) {
            return null;
        }
    }

    @Override // c.d.b.a.e.a.yy
    public final xf1 f() {
        hs2 hs2Var = this.r;
        if (hs2Var != null) {
            return b.v.c.T0(hs2Var);
        }
        wf1 wf1Var = this.f8273b;
        if (wf1Var.W) {
            for (String str : wf1Var.f8143a) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            return new xf1(this.j.getWidth(), this.j.getHeight(), false);
        }
        return this.f8273b.q.get(0);
    }

    @Override // c.d.b.a.e.a.yy
    public final xf1 g() {
        return this.l;
    }

    @Override // c.d.b.a.e.a.yy
    public final int h() {
        o2<Boolean> o2Var = w2.u4;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && this.f8273b.b0) {
            if (!((Boolean) ct2Var.f.a(w2.v4)).booleanValue()) {
                return 0;
            }
        }
        return this.f8272a.f4989b.f4770b.f8747c;
    }

    @Override // c.d.b.a.e.a.yy
    public final void i() {
        this.o.zza();
    }
}
