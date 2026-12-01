package c.d.b.a.e.a;

import c.d.b.a.e.a.x00;
import java.util.LinkedList;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class ni1<AdT extends x00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nh1 f6271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public mi1 f6272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public jt1<zh1<AdT>> f6273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public ct1<zh1<AdT>> f6274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rh1 f6275e;
    public final uc1<AdT> f;

    @GuardedBy("this")
    public int i = 1;
    public final us1<zh1<AdT>> h = new ji1(this);
    public final LinkedList<mi1> g = new LinkedList<>();

    public ni1(rh1 rh1Var, nh1 nh1Var, uc1<AdT> uc1Var) {
        this.f6275e = rh1Var;
        this.f6271a = nh1Var;
        this.f = uc1Var;
        nh1Var.f6265a = new ii1(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(mi1 mi1Var) {
        ct1<zh1<AdT>> ct1Var = this.f6274d;
        boolean z = false;
        if (!(ct1Var == null || ct1Var.isDone())) {
            if (mi1Var != null) {
                this.g.add(mi1Var);
                return;
            }
            return;
        }
        if (mi1Var == null && this.g.isEmpty()) {
            return;
        }
        if (mi1Var == null) {
            mi1Var = this.g.remove();
        }
        if (mi1Var.a() != null) {
            rh1 rh1Var = this.f6275e;
            ai1 ai1VarA = mi1Var.a();
            sh1 sh1Var = (sh1) rh1Var;
            synchronized (sh1Var) {
                qh1 qh1Var = sh1Var.f7289a.get(ai1VarA);
                if (qh1Var == null || qh1Var.b() < sh1Var.f7290b.g) {
                    z = true;
                }
            }
            if (z) {
                this.f6272b = mi1Var.b();
                this.f6273c = new jt1<>();
                uc1<AdT> uc1Var = this.f;
                vc1 vc1Var = (vc1) this.f6272b;
                ct1<zh1<AdT>> ct1VarA = uc1Var.f7661a.a(vc1Var.f7891b, vc1Var.f7890a);
                this.f6274d = ct1VarA;
                hu0.w(ct1VarA, this.h, mi1Var.zza());
                return;
            }
        }
        a(null);
    }
}
