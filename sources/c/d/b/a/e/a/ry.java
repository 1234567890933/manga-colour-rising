package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ry extends x00 {
    public final ir i;
    public final int j;
    public final Context k;
    public final cy l;
    public final lc0 m;
    public boolean n;

    public ry(w00 w00Var, Context context, ir irVar, int i, cy cyVar, lc0 lc0Var) {
        super(w00Var);
        this.n = false;
        this.i = irVar;
        this.k = context;
        this.j = i;
        this.l = cyVar;
        this.m = lc0Var;
    }

    @Override // c.d.b.a.e.a.x00
    public final void b() {
        super.b();
        ir irVar = this.i;
        if (irVar != null) {
            irVar.destroy();
        }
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
    public final void c(Activity activity, an2 an2Var, boolean z) {
        Context context = activity;
        if (activity == null) {
            context = this.k;
        }
        o2<Boolean> o2Var = w2.n0;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
            if (c.d.b.a.a.v.b.g1.g(context)) {
                b.v.c.t1("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                an2Var.W(b.v.c.d1(11, null, null));
                if (((Boolean) ct2Var.f.a(w2.o0)).booleanValue()) {
                    new un1(context.getApplicationContext(), uVar.q.a()).a(this.f8272a.f4989b.f4770b.f8746b);
                    return;
                }
                return;
            }
        }
        if (this.n) {
            b.v.c.t1("App open interstitial ad is already visible.");
        }
        if (this.n) {
            return;
        }
        try {
            this.m.a(z, context);
            this.n = true;
        } catch (kc0 e2) {
            an2Var.W(b.v.c.m0(e2));
        }
    }
}
