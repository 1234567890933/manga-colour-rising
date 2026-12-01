package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes.dex */
public final class i71 implements q92<h71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ApplicationInfo> f5131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<PackageInfo> f5132b;

    public i71(w92<ApplicationInfo> w92Var, w92<PackageInfo> w92Var2) {
        this.f5131a = w92Var;
        this.f5132b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new h71(((iq0) this.f5131a).a(), this.f5132b.a());
    }
}
