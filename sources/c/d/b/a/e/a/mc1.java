package c.d.b.a.e.a;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class mc1 implements d31<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f6024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f6025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m21 f6026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q21 f6027e;
    public final ViewGroup f;
    public o3 g;
    public final e70 h;

    @GuardedBy("this")
    public final lg1 i;

    @GuardedBy("this")
    public ct1<yy> j;

    public mc1(Context context, Executor executor, hs2 hs2Var, ct ctVar, m21 m21Var, q21 q21Var, lg1 lg1Var) {
        this.f6023a = context;
        this.f6024b = executor;
        this.f6025c = ctVar;
        this.f6026d = m21Var;
        this.f6027e = q21Var;
        this.i = lg1Var;
        this.h = ctVar.i();
        this.f = new FrameLayout(context);
        lg1Var.f5846b = hs2Var;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean a() {
        ct1<yy> ct1Var = this.j;
        return (ct1Var == null || ct1Var.isDone()) ? false : true;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean b(ds2 ds2Var, String str, b31 b31Var, c31<? super yy> c31Var) {
        mu muVarL;
        vy vyVar;
        if (str == null) {
            b.v.c.n1("Ad unit ID should not be null for banner ad.");
            this.f6024b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.ic1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final mc1 f5158b;

                {
                    this.f5158b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f5158b.f6026d.Q(b.v.c.d1(6, null, null));
                }
            });
            return false;
        }
        if (a()) {
            return false;
        }
        o2<Boolean> o2Var = w2.g5;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && ds2Var.g) {
            this.f6025c.z().b(true);
        }
        lg1 lg1Var = this.i;
        lg1Var.f5847c = str;
        lg1Var.f5845a = ds2Var;
        mg1 mg1VarA = lg1Var.a();
        if (k4.f5545b.d().booleanValue() && this.i.f5846b.l) {
            m21 m21Var = this.f6026d;
            if (m21Var != null) {
                m21Var.Q(b.v.c.d1(7, null, null));
            }
            return false;
        }
        if (((Boolean) ct2Var.f.a(w2.F4)).booleanValue()) {
            muVarL = this.f6025c.l();
            c40 c40Var = new c40();
            c40Var.f3838a = this.f6023a;
            c40Var.f3839b = mg1VarA;
            muVarL.f6144b = new d40(c40Var);
            r80 r80Var = new r80();
            r80Var.g(this.f6026d, this.f6024b);
            r80Var.d(this.f6026d, this.f6024b);
            muVarL.f6143a = new s80(r80Var);
            muVarL.f6145c = new v01(this.g);
            muVarL.f = new uc0(ue0.h, null);
            muVarL.f6146d = new q00(this.h);
            vyVar = new vy(this.f);
        } else {
            muVarL = this.f6025c.l();
            c40 c40Var2 = new c40();
            c40Var2.f3838a = this.f6023a;
            c40Var2.f3839b = mg1VarA;
            muVarL.f6144b = new d40(c40Var2);
            r80 r80Var2 = new r80();
            r80Var2.g(this.f6026d, this.f6024b);
            r80Var2.e(this.f6026d, this.f6024b);
            r80Var2.e(this.f6027e, this.f6024b);
            r80Var2.f7030e.add(new la0<>(this.f6026d, this.f6024b));
            r80Var2.a(this.f6026d, this.f6024b);
            r80Var2.b(this.f6026d, this.f6024b);
            r80Var2.c(this.f6026d, this.f6024b);
            r80Var2.d(this.f6026d, this.f6024b);
            r80Var2.f(this.f6026d, this.f6024b);
            muVarL.f6143a = new s80(r80Var2);
            muVarL.f6145c = new v01(this.g);
            muVarL.f = new uc0(ue0.h, null);
            muVarL.f6146d = new q00(this.h);
            vyVar = new vy(this.f);
        }
        muVarL.f6147e = vyVar;
        vz vzVarE = muVarL.d();
        b20<yy> b20VarB = vzVarE.b();
        ct1<yy> ct1VarC = b20VarB.c(b20VarB.b());
        this.j = ct1VarC;
        lc1 lc1Var = new lc1(this, c31Var, vzVarE);
        Executor executor = this.f6024b;
        ((ij1) ct1VarC).f5206d.d(new vs1(ct1VarC, lc1Var), executor);
        return true;
    }

    public final boolean c() {
        Object parent = this.f.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return c.d.b.a.a.v.b.g1.q(view, powerManager, keyguardManager);
    }
}
