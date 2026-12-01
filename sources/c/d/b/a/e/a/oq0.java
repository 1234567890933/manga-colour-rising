package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class oq0 implements q92<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6532a;

    public oq0(w92<Context> w92Var) {
        this.f6532a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String a() {
        String packageName = ((kh1) this.f6532a).b().getPackageName();
        Objects.requireNonNull(packageName, "Cannot return null from a non-@Nullable @Provides method");
        return packageName;
    }
}
