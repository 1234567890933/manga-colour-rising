package c.d.b.a.e.d;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class x2<T> implements Serializable {
    public static <T> x2<T> a(T t) {
        Objects.requireNonNull(t);
        return new y2(t);
    }

    public abstract boolean b();

    public abstract T c();
}
