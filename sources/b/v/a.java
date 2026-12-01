package b.v;

import android.content.Context;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f2117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f2118e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2121c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Class<? extends b<?>>> f2120b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, Object> f2119a = new HashMap();

    public a(Context context) {
        this.f2121c = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:23:0x0066, B:24:0x006b, B:25:0x006c, B:29:0x0077, B:30:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:40:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x003a A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:38:0x0022, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:38:0x0022, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:23:0x0066, B:24:0x006b, B:25:0x006c, B:29:0x0077, B:30:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:40:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:23:0x0066, B:24:0x006b, B:25:0x006c, B:29:0x0077, B:30:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:40:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: all -> 0x008c, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:23:0x0066, B:24:0x006b, B:25:0x006c, B:29:0x0077, B:30:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:40:0x0009, outer: #0, inners: #1 }] */
    public <T> T a(Class<? extends b<?>> cls, Set<Class<?>> set) {
        T t;
        List<Class<? extends b<?>>> listA;
        synchronized (f2118e) {
            if (c.H()) {
                try {
                    Trace.beginSection(cls.getSimpleName());
                    if (!set.contains(cls)) {
                        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                    }
                    if (this.f2119a.containsKey(cls)) {
                        t = (T) this.f2119a.get(cls);
                    } else {
                        set.add(cls);
                        try {
                            b<?> bVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            listA = bVarNewInstance.a();
                            if (!listA.isEmpty()) {
                                for (Class<? extends b<?>> cls2 : listA) {
                                    if (!this.f2119a.containsKey(cls2)) {
                                        a(cls2, set);
                                    }
                                }
                            }
                            t = (T) bVarNewInstance.b(this.f2121c);
                            set.remove(cls);
                            this.f2119a.put(cls, t);
                        } catch (Throwable th) {
                            throw new d(th);
                        }
                    }
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } else {
                if (!set.contains(cls)) {
                    throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                }
                if (this.f2119a.containsKey(cls)) {
                    set.add(cls);
                    b<?> bVarNewInstance2 = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    listA = bVarNewInstance2.a();
                    if (!listA.isEmpty()) {
                        while (r2.hasNext()) {
                            if (!this.f2119a.containsKey(cls2)) {
                                a(cls2, set);
                            }
                        }
                    }
                    t = (T) bVarNewInstance2.b(this.f2121c);
                    set.remove(cls);
                    this.f2119a.put(cls, t);
                } else {
                    t = (T) this.f2119a.get(cls);
                }
                Trace.endSection();
            }
            throw th;
        }
        return t;
    }
}
