package c.d.b.a.e.a;

import c.d.b.a.e.a.o42;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p42<T extends o42<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p42 f6606d = new p42(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b72<T, Object> f6607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6609c;

    public p42() {
        this.f6607a = new u62(16);
    }

    public p42(boolean z) {
        u62 u62Var = new u62(0);
        this.f6607a = u62Var;
        if (!this.f6608b) {
            u62Var.a();
            this.f6608b = true;
        }
        if (this.f6608b) {
            return;
        }
        u62Var.a();
        this.f6608b = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    public static final void b(T t, Object obj) {
        boolean z;
        t.a();
        Charset charset = h52.f4926a;
        Objects.requireNonNull(obj);
        w72 w72Var = w72.f8100c;
        x72 x72Var = x72.INT;
        switch (r0.f8103b) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof x32) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof z42)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            case MESSAGE:
                if (obj instanceof b62) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.a().f8103b, obj.getClass().getName()));
        }
    }

    public final void a(T t, Object obj) {
        if (!t.b()) {
            b(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                b(t, arrayList.get(i));
            }
            obj = arrayList;
        }
        this.f6607a.put(t, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object clone() {
        p42 p42Var = new p42();
        for (int i = 0; i < this.f6607a.b(); i++) {
            Map.Entry<K, Object> entryC = this.f6607a.c(i);
            p42Var.a((o42) entryC.getKey(), entryC.getValue());
        }
        b72<T, Object> b72Var = this.f6607a;
        for (Map.Entry entry : b72Var.f3653d.isEmpty() ? x62.f8314b : b72Var.f3653d.entrySet()) {
            p42Var.a((o42) entry.getKey(), entry.getValue());
        }
        p42Var.f6609c = this.f6609c;
        return p42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p42) {
            return this.f6607a.equals(((p42) obj).f6607a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6607a.hashCode();
    }
}
