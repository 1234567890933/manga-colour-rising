package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ya implements f8<ob> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ha f8516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.b.a.a.v.b.m0 f8517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nb f8518c;

    public ya(nb nbVar, ha haVar, c.d.b.a.a.v.b.m0 m0Var) {
        this.f8518c = nbVar;
        this.f8516a = haVar;
        this.f8517b = m0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, c.d.b.a.e.a.f8] */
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
    @Override // c.d.b.a.e.a.f8
    public final void a(ob obVar, Map map) {
        synchronized (this.f8518c.f6222a) {
            try {
                b.v.c.s1("JS Engine is requesting an update");
                if (this.f8518c.g == 0) {
                    b.v.c.s1("Starting reload.");
                    nb nbVar = this.f8518c;
                    nbVar.g = 2;
                    nbVar.a(null);
                }
                this.f8516a.x0("/requestReload", this.f8517b.f3091a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
