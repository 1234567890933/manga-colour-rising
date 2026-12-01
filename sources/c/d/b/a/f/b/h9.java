package c.d.b.a.f.b;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y8 f9463a;

    public h9(y8 y8Var) {
        this.f9463a = y8Var;
    }

    public final void a() {
        this.f9463a.b();
        if (this.f9463a.g().u(this.f9463a.f9757a.n.a())) {
            this.f9463a.g().r.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f9463a.l().n.a("Detected application was in foreground");
                c(this.f9463a.f9757a.n.a(), false);
            }
        }
    }

    public final void b(long j, boolean z) {
        this.f9463a.b();
        this.f9463a.x();
        if (this.f9463a.g().u(j)) {
            this.f9463a.g().r.a(true);
        }
        this.f9463a.g().u.b(j);
        if (this.f9463a.g().r.b()) {
            c(j, z);
        }
    }

    public final void c(long j, boolean z) {
        this.f9463a.b();
        if (this.f9463a.f9757a.d()) {
            this.f9463a.g().u.b(j);
            this.f9463a.l().n.b("Session started, time", Long.valueOf(this.f9463a.f9757a.n.c()));
            Long lValueOf = Long.valueOf(j / 1000);
            this.f9463a.i().K("auto", "_sid", lValueOf, j);
            this.f9463a.g().r.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (this.f9463a.f9757a.g.j(r.k0) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.f9463a.i().E("auto", "_s", j, bundle);
            if (c.d.b.a.e.d.c9.a() && this.f9463a.f9757a.g.j(r.p0)) {
                String strA = this.f9463a.g().z.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                this.f9463a.i().E("auto", "_ssr", j, bundle2);
            }
        }
    }
}
