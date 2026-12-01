package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class mq0 implements q92<String> {
    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        String strValueOf = String.valueOf(ct2.j.h.nextInt() & Integer.MAX_VALUE);
        Objects.requireNonNull(strValueOf, "Cannot return null from a non-@Nullable @Provides method");
        return strValueOf;
    }
}
