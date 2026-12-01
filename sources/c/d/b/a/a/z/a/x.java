package c.d.b.a.a.z.a;

import c.d.b.a.e.a.q92;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x implements q92<Set<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3245a;

    public x(u uVar) {
        this.f3245a = uVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        u uVar = this.f3245a;
        Objects.requireNonNull(uVar);
        HashSet hashSet = new HashSet();
        hashSet.add(uVar.f3242a.toLowerCase(Locale.ROOT));
        return hashSet;
    }
}
