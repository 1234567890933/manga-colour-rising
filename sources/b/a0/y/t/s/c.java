package b.a0.y.t.s;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c<V> extends a<V> {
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
    public boolean k(V v) {
        if (v == null) {
            v = (V) a.h;
        }
        if (!a.g.b(this, null, v)) {
            return false;
        }
        a.c(this);
        return true;
    }

    public boolean l(Throwable th) {
        Objects.requireNonNull(th);
        if (!a.g.b(this, null, new a.d(th))) {
            return false;
        }
        a.c(this);
        return true;
    }

    public boolean m(c.d.c.a.a.a<? extends V> aVar) {
        a.d dVar;
        Objects.requireNonNull(aVar);
        Object obj = this.f665b;
        if (obj == null) {
            a aVar2 = (a) aVar;
            if (aVar2.isDone()) {
                if (!a.g.b(this, null, a.g(aVar))) {
                    return false;
                }
                a.c(this);
            } else {
                a.g gVar = new a.g(this, aVar);
                if (a.g.b(this, null, gVar)) {
                    try {
                        aVar2.b(gVar, b.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            dVar = new a.d(th);
                        } catch (Throwable unused) {
                            dVar = a.d.f672b;
                        }
                        a.g.b(this, gVar, dVar);
                    }
                } else {
                    obj = this.f665b;
                }
            }
            return true;
        }
        if (!(obj instanceof a.c)) {
            return false;
        }
        ((a) aVar).cancel(((a.c) obj).f670a);
        return false;
    }
}
