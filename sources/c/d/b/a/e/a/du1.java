package c.d.b.a.e.a;

import c.d.b.a.e.a.b62;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class du1<KeyProtoT extends b62> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<KeyProtoT> f4194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, cu1<?, KeyProtoT>> f4195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f4196c;

    @SafeVarargs
    public du1(Class<KeyProtoT> cls, cu1<?, KeyProtoT>... cu1VarArr) {
        this.f4194a = cls;
        HashMap map = new HashMap();
        for (int i = 0; i <= 0; i++) {
            cu1<?, KeyProtoT> cu1Var = cu1VarArr[i];
            if (map.containsKey(cu1Var.f3982a)) {
                String strValueOf = String.valueOf(cu1Var.f3982a.getCanonicalName());
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "KeyTypeManager constructed with duplicate factories for primitive ".concat(strValueOf) : new String("KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map.put(cu1Var.f3982a, cu1Var);
        }
        this.f4196c = cu1VarArr[0].f3982a;
        this.f4195b = Collections.unmodifiableMap(map);
    }

    public abstract String a();

    public abstract f02 b();

    public abstract KeyProtoT c(x32 x32Var);

    public abstract void d(KeyProtoT keyprotot);

    public final <P> P e(KeyProtoT keyprotot, Class<P> cls) {
        cu1<?, KeyProtoT> cu1Var = this.f4195b.get(cls);
        if (cu1Var != null) {
            return (P) cu1Var.a(keyprotot);
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalArgumentException(c.a.a.a.a.g(new StringBuilder(String.valueOf(canonicalName).length() + 41), "Requested primitive class ", canonicalName, " not supported."));
    }

    public final Set<Class<?>> f() {
        return this.f4195b.keySet();
    }

    public bu1<?, KeyProtoT> g() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }
}
