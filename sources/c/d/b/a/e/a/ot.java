package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ot implements q92<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final et f6544a;

    public ot(et etVar) {
        this.f6544a = etVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        et etVar = this.f6544a;
        Objects.requireNonNull(etVar);
        String strB = c.d.b.a.a.v.u.B.f3184c.B(etVar.f4406b, etVar.f4405a.f7519b);
        Objects.requireNonNull(strB, "Cannot return null from a non-@Nullable @Provides method");
        return strB;
    }
}
