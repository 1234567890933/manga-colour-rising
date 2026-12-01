package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class nn2 extends dn<wn2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ un2 f6311c;

    public nn2(un2 un2Var) {
        this.f6311c = un2Var;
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
    @Override // c.d.b.a.e.a.dn, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        un2.a(this.f6311c);
        return this.f4147b.cancel(z);
    }
}
