package c.d.b.a.e.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public final class nq0 implements q92<PackageInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ApplicationInfo> f6328b;

    public nq0(w92<Context> w92Var, w92<ApplicationInfo> w92Var2) {
        this.f6327a = w92Var;
        this.f6328b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        try {
            return c.d.b.a.b.l.b.a(this.f6327a.a()).b(((iq0) this.f6328b).a().packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
