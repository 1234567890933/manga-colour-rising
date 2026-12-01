package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class kn0 {
    public static final <T> Set<la0<T>> a(T t, Executor executor) {
        return i4.f5120a.d().booleanValue() ? Collections.singleton(new la0(t, executor)) : Collections.emptySet();
    }
}
