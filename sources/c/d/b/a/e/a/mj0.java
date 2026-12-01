package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class mj0 extends x00 {
    public final Context i;
    public final WeakReference<ir> j;
    public final lc0 k;
    public final ca0 l;
    public final d50 m;
    public final k60 n;
    public final r10 o;
    public final aj p;
    public final un1 q;
    public boolean r;

    public mj0(w00 w00Var, Context context, ir irVar, lc0 lc0Var, ca0 ca0Var, d50 d50Var, k60 k60Var, r10 r10Var, wf1 wf1Var, un1 un1Var) {
        super(w00Var);
        this.r = false;
        this.i = context;
        this.k = lc0Var;
        this.j = new WeakReference<>(irVar);
        this.l = ca0Var;
        this.m = d50Var;
        this.n = k60Var;
        this.o = r10Var;
        this.q = un1Var;
        wi wiVar = wf1Var.l;
        this.p = new mj(wiVar != null ? wiVar.f8161b : "", wiVar != null ? wiVar.f8162c : 1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean c(boolean z, Activity activity) {
        Context context;
        o2<Boolean> o2Var = w2.n0;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            if (c.d.b.a.a.v.b.g1.g(this.i)) {
                b.v.c.t1("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.m.K0(z40.f8689a);
                if (((Boolean) ct2Var.f.a(w2.o0)).booleanValue()) {
                    this.q.a(this.f8272a.f4989b.f4770b.f8746b);
                }
                return false;
            }
        }
        if (this.r) {
            b.v.c.t1("The rewarded ad have been showed.");
            this.m.K0(new x40(b.v.c.d1(10, null, null)));
            return false;
        }
        this.r = true;
        this.l.K0(aa0.f3440a);
        if (activity == null) {
            context = activity;
            context = this.i;
        }
        try {
            context = activity;
            this.k.a(z, context);
            this.l.K0(ba0.f3663a);
            return true;
        } catch (kc0 e2) {
            this.m.K0(new y40(e2));
            return false;
        }
    }

    public final void finalize() throws Throwable {
        try {
            final ir irVar = this.j.get();
            if (((Boolean) ct2.j.f.a(w2.g4)).booleanValue()) {
                if (!this.r && irVar != null) {
                    zm.f8795e.execute(new Runnable(irVar) { // from class: c.d.b.a.e.a.lj0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ir f5866b;

                        {
                            this.f5866b = irVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5866b.destroy();
                        }
                    });
                }
            } else if (irVar != null) {
                irVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}
