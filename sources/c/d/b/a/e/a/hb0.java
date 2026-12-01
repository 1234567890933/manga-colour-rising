package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class hb0 extends x00 {
    public final Context i;
    public final WeakReference<ir> j;
    public final ca0 k;
    public final lc0 l;
    public final r10 m;
    public final un1 n;
    public final d50 o;
    public boolean p;

    public hb0(w00 w00Var, Context context, @Nullable ir irVar, ca0 ca0Var, lc0 lc0Var, r10 r10Var, un1 un1Var, d50 d50Var) {
        super(w00Var);
        this.p = false;
        this.i = context;
        this.j = new WeakReference<>(irVar);
        this.k = ca0Var;
        this.l = lc0Var;
        this.m = r10Var;
        this.n = un1Var;
        this.o = d50Var;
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
    public final boolean c(boolean z, @Nullable Activity activity) {
        Context context;
        o2<Boolean> o2Var = w2.n0;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            if (c.d.b.a.a.v.b.g1.g(this.i)) {
                b.v.c.t1("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.o.K0(z40.f8689a);
                if (!((Boolean) ct2Var.f.a(w2.o0)).booleanValue()) {
                    return false;
                }
                this.n.a(this.f8272a.f4989b.f4770b.f8746b);
                return false;
            }
        }
        if (this.p) {
            return false;
        }
        this.k.K0(aa0.f3440a);
        if (activity == null) {
            context = activity;
            context = this.i;
        }
        try {
            context = activity;
            this.l.a(z, context);
            this.k.K0(ba0.f3663a);
            this.p = true;
            return true;
        } catch (kc0 e2) {
            this.o.K0(new y40(e2));
            return false;
        }
    }

    public final void finalize() throws Throwable {
        try {
            final ir irVar = this.j.get();
            if (((Boolean) ct2.j.f.a(w2.g4)).booleanValue()) {
                if (!this.p && irVar != null) {
                    zm.f8795e.execute(new Runnable(irVar) { // from class: c.d.b.a.e.a.gb0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ir f4735b;

                        {
                            this.f4735b = irVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f4735b.destroy();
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
