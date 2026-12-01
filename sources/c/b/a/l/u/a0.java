package c.b.a.l.u;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements c.b.a.l.t.d.a<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.l.v.n.a f2397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f2398c;

    public a0(b0 b0Var, c.b.a.l.v.n.a aVar) {
        this.f2398c = b0Var;
        this.f2397b = aVar;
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
    @Override // c.b.a.l.t.d.a
    public void c(Exception exc) {
        b0 b0Var = this.f2398c;
        c.b.a.l.v.n.a<?> aVar = this.f2397b;
        c.b.a.l.v.n.a<?> aVar2 = b0Var.g;
        if (aVar2 != null && aVar2 == aVar) {
            b0 b0Var2 = this.f2398c;
            c.b.a.l.v.n.a aVar3 = this.f2397b;
            g.a aVar4 = b0Var2.f2401c;
            c.b.a.l.m mVar = b0Var2.h;
            c.b.a.l.t.d<Data> dVar = aVar3.f2618c;
            aVar4.f(mVar, exc, dVar, dVar.e());
        }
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
    @Override // c.b.a.l.t.d.a
    public void d(Object obj) {
        b0 b0Var = this.f2398c;
        c.b.a.l.v.n.a<?> aVar = this.f2397b;
        c.b.a.l.v.n.a<?> aVar2 = b0Var.g;
        if (aVar2 != null && aVar2 == aVar) {
            b0 b0Var2 = this.f2398c;
            c.b.a.l.v.n.a aVar3 = this.f2397b;
            k kVar = b0Var2.f2400b.p;
            if (obj != null && kVar.c(aVar3.f2618c.e())) {
                b0Var2.f = obj;
                b0Var2.f2401c.d();
            } else {
                g.a aVar4 = b0Var2.f2401c;
                c.b.a.l.m mVar = aVar3.f2616a;
                c.b.a.l.t.d<Data> dVar = aVar3.f2618c;
                aVar4.g(mVar, obj, dVar, dVar.e(), b0Var2.h);
            }
        }
    }
}
