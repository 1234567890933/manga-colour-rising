package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m71 implements q92<k71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Bundle> f5996a;

    public m71(w92<dt1> w92Var, w92<Bundle> w92Var2) {
        this.f5996a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new k71(dt1Var, ((f40) this.f5996a).f4480a.f4032c);
    }
}
