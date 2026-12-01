package c.d.b.a.a.z.a;

import c.d.b.a.e.a.q92;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class w implements q92<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3244a;

    public w(u uVar) {
        this.f3244a = uVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        String lowerCase = this.f3244a.f3242a.toLowerCase(Locale.ROOT);
        Objects.requireNonNull(lowerCase, "Cannot return null from a non-@Nullable @Provides method");
        return lowerCase;
    }
}
