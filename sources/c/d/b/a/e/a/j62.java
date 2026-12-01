package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class j62 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j62 f5332c = new j62();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentMap<Class<?>, r62<?>> f5334b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s62 f5333a = new u52();

    public final <T> r62<T> a(Class<T> cls) {
        g62 g62Var;
        q52 q52Var;
        f72<?, ?> f72Var;
        x52 x52Var;
        x52 x52Var2;
        l42<?> l42Var;
        g62 g62Var2;
        f72<?, ?> f72Var2;
        q52 q52Var2;
        f62 f62Var;
        Class<?> cls2;
        Charset charset = h52.f4926a;
        Objects.requireNonNull(cls, "messageType");
        r62<T> r62VarE = (r62) this.f5334b.get(cls);
        if (r62VarE == null) {
            u52 u52Var = (u52) this.f5333a;
            Objects.requireNonNull(u52Var);
            Class<?> cls3 = t62.f7418a;
            if (!x42.class.isAssignableFrom(cls) && (cls2 = t62.f7418a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
            z52 z52VarB = u52Var.f7631a.b(cls);
            boolean zZza = z52VarB.zza();
            boolean zIsAssignableFrom = x42.class.isAssignableFrom(cls);
            if (zZza) {
                if (zIsAssignableFrom) {
                    f72<?, ?> f72Var3 = t62.f7421d;
                    l42<?> l42Var2 = n42.f6198a;
                    f62Var = new f62(f72Var3, n42.f6198a, z52VarB.a());
                } else {
                    f72<?, ?> f72Var4 = t62.f7419b;
                    l42<?> l42Var3 = n42.f6199b;
                    if (l42Var3 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    f62Var = new f62(f72Var4, l42Var3, z52VarB.a());
                }
                r62VarE = f62Var;
            } else {
                l42<?> l42Var4 = null;
                if (zIsAssignableFrom) {
                    if (z52VarB.b() == 1) {
                        g62Var = h62.f4931b;
                        q52Var = q52.f6818b;
                        f72Var = t62.f7421d;
                        l42<?> l42Var5 = n42.f6198a;
                        l42Var4 = n42.f6198a;
                    } else {
                        g62Var = h62.f4931b;
                        q52Var = q52.f6818b;
                        f72Var = t62.f7421d;
                    }
                    x52Var = y52.f8504b;
                } else {
                    if (z52VarB.b() == 1) {
                        g62 g62Var3 = h62.f4930a;
                        q52 q52Var3 = q52.f6817a;
                        f72<?, ?> f72Var5 = t62.f7419b;
                        l42<?> l42Var6 = n42.f6199b;
                        if (l42Var6 == null) {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                        x52Var2 = y52.f8503a;
                        l42Var = l42Var6;
                        g62Var2 = g62Var3;
                        f72Var2 = f72Var5;
                        q52Var2 = q52Var3;
                    } else {
                        g62Var = h62.f4930a;
                        q52Var = q52.f6817a;
                        f72Var = t62.f7420c;
                        x52Var = y52.f8503a;
                    }
                    r62VarE = e62.E(z52VarB, g62Var2, q52Var2, f72Var2, l42Var, x52Var2);
                }
                x52Var2 = x52Var;
                l42Var = l42Var4;
                q52Var2 = q52Var;
                f72Var2 = f72Var;
                g62Var2 = g62Var;
                r62VarE = e62.E(z52VarB, g62Var2, q52Var2, f72Var2, l42Var, x52Var2);
            }
            r62<T> r62Var = (r62) this.f5334b.putIfAbsent(cls, r62VarE);
            if (r62Var != null) {
                return r62Var;
            }
        }
        return r62VarE;
    }
}
