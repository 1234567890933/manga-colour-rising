package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y80 implements q92<Set<la0<v70>>> {
    public y80(s80 s80Var) {
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set setEmptySet = Collections.emptySet();
        Objects.requireNonNull(setEmptySet, "Cannot return null from a non-@Nullable @Provides method");
        return setEmptySet;
    }
}
