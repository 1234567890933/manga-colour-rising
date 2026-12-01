package c.d.b.a.e.a;

import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class rq0 implements q92<String> {
    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        String string = UUID.randomUUID().toString();
        Objects.requireNonNull(string, "Cannot return null from a non-@Nullable @Provides method");
        return string;
    }
}
