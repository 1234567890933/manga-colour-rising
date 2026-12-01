package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o52 extends q52 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?> f6416c = Collections.unmodifiableList(Collections.emptyList()).getClass();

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
    public static <L> List<L> d(Object obj, long j, int i) {
        Object obj2;
        List<L> listH;
        List<L> list = (List) q72.q(obj, j);
        if (list.isEmpty()) {
            if (list instanceof n52) {
                listH = new m52(i);
            } else {
                listH = ((list instanceof i62) && (list instanceof f52)) ? ((f52) list).h(i) : new ArrayList<>(i);
            }
            q72.f6830e.s(obj, j, listH);
            return listH;
        }
        if (f6416c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            obj2 = arrayList;
        } else {
            if (!(list instanceof k72)) {
                if (!(list instanceof i62) || !(list instanceof f52)) {
                    return list;
                }
                f52 f52Var = (f52) list;
                if (f52Var.zza()) {
                    return list;
                }
                f52 f52VarH = f52Var.h(list.size() + i);
                q72.f6830e.s(obj, j, f52VarH);
                return f52VarH;
            }
            m52 m52Var = new m52(list.size() + i);
            m52Var.addAll(m52Var.size(), (k72) list);
            obj2 = m52Var;
        }
        q72.f6830e.s(obj, j, obj2);
        return (List<L>) obj2;
    }

    @Override // c.d.b.a.e.a.q52
    public final <L> List<L> a(Object obj, long j) {
        return d(obj, j, 10);
    }

    @Override // c.d.b.a.e.a.q52
    public final void b(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) q72.q(obj, j);
        if (list instanceof n52) {
            objUnmodifiableList = ((n52) list).i();
        } else {
            if (f6416c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof i62) && (list instanceof f52)) {
                f52 f52Var = (f52) list;
                if (f52Var.zza()) {
                    f52Var.a();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        q72.f6830e.s(obj, j, objUnmodifiableList);
    }

    @Override // c.d.b.a.e.a.q52
    public final <E> void c(Object obj, Object obj2, long j) {
        List list = (List) q72.q(obj2, j);
        List listD = d(obj, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        q72.f6830e.s(obj, j, list);
    }
}
