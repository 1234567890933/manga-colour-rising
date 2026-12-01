package c.d.b.a.e.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p52 extends q52 {
    @Override // c.d.b.a.e.a.q52
    public final <L> List<L> a(Object obj, long j) {
        f52 f52Var = (f52) q72.q(obj, j);
        if (f52Var.zza()) {
            return f52Var;
        }
        int size = f52Var.size();
        f52 f52VarH = f52Var.h(size == 0 ? 10 : size + size);
        q72.f6830e.s(obj, j, f52VarH);
        return f52VarH;
    }

    @Override // c.d.b.a.e.a.q52
    public final void b(Object obj, long j) {
        ((f52) q72.q(obj, j)).a();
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
    @Override // c.d.b.a.e.a.q52
    public final <E> void c(Object obj, Object obj2, long j) {
        f52 f52VarH = (f52) q72.q(obj, j);
        f52 f52Var = (f52) q72.q(obj2, j);
        int size = f52VarH.size();
        int size2 = f52Var.size();
        if (size > 0 && size2 > 0) {
            if (!f52VarH.zza()) {
                f52VarH = f52VarH.h(size2 + size);
            }
            f52VarH.addAll(f52Var);
        }
        if (size > 0) {
            f52Var = f52VarH;
        }
        q72.f6830e.s(obj, j, f52Var);
    }
}
