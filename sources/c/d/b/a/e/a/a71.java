package c.d.b.a.e.a;

import android.content.pm.PackageInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a71 implements q92<x61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<mg1> f3425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<PackageInfo> f3426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<c.d.b.a.a.v.b.v0> f3427c;

    public a71(w92<dt1> w92Var, w92<mg1> w92Var2, w92<PackageInfo> w92Var3, w92<c.d.b.a.a.v.b.v0> w92Var4) {
        this.f3425a = w92Var2;
        this.f3426b = w92Var3;
        this.f3427c = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new x61(dt1Var, ((i40) this.f3425a).b(), this.f3426b.a(), ((jh1) this.f3427c).a());
    }
}
