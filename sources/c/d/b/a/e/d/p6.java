package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class p6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p6 f9106c = new p6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentMap<Class<?>, s6<?>> f9108b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r6 f9107a = new r5();

    public final <T> s6<T> a(Class<T> cls) {
        k6 k6Var;
        o5 o5Var;
        f7<?, ?> f7Var;
        j4<?> j4Var;
        x5 x5Var;
        s6<T> s6VarM;
        i6 i6Var;
        Class<?> cls2;
        Charset charset = w4.f9221a;
        Objects.requireNonNull(cls, "messageType");
        s6<T> s6Var = (s6) this.f9108b.get(cls);
        if (s6Var != null) {
            return s6Var;
        }
        r5 r5Var = (r5) this.f9107a;
        Objects.requireNonNull(r5Var);
        Class<?> cls3 = u6.f9199a;
        if (!u4.class.isAssignableFrom(cls) && (cls2 = u6.f9199a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        c6 c6VarA = r5Var.f9143a.a(cls);
        boolean zA = c6VarA.a();
        boolean zIsAssignableFrom = u4.class.isAssignableFrom(cls);
        if (zA) {
            if (zIsAssignableFrom) {
                f7<?, ?> f7Var2 = u6.f9202d;
                j4<?> j4Var2 = k4.f9035a;
                i6Var = new i6(f7Var2, k4.f9035a, c6VarA.b());
            } else {
                f7<?, ?> f7Var3 = u6.f9200b;
                j4<?> j4Var3 = k4.f9036b;
                if (j4Var3 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                i6Var = new i6(f7Var3, j4Var3, c6VarA.b());
            }
            s6VarM = i6Var;
        } else {
            if (zIsAssignableFrom) {
                if (c6VarA.zza() == 1) {
                    k6Var = m6.f9065b;
                    o5Var = o5.f9094b;
                    f7Var = u6.f9202d;
                    j4<?> j4Var4 = k4.f9035a;
                    j4Var = k4.f9035a;
                } else {
                    k6Var = m6.f9065b;
                    o5Var = o5.f9094b;
                    f7Var = u6.f9202d;
                    j4Var = null;
                }
                x5Var = z5.f9260b;
            } else {
                if (c6VarA.zza() == 1) {
                    k6 k6Var2 = m6.f9064a;
                    o5Var = o5.f9093a;
                    f7Var = u6.f9200b;
                    j4Var = k4.f9036b;
                    if (j4Var == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    x5Var = z5.f9259a;
                    k6Var = k6Var2;
                } else {
                    k6Var = m6.f9064a;
                    o5Var = o5.f9093a;
                    f7Var = u6.f9201c;
                    j4Var = null;
                    x5Var = z5.f9259a;
                }
            }
            s6VarM = g6.m(c6VarA, k6Var, o5Var, f7Var, j4Var, x5Var);
        }
        s6<T> s6Var2 = (s6) this.f9108b.putIfAbsent(cls, s6VarM);
        return s6Var2 != null ? s6Var2 : s6VarM;
    }

    public final <T> s6<T> b(T t) {
        return a(t.getClass());
    }
}
