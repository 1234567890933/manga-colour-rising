package c.d.b.a.e.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wm0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f8189a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xm0 f8190b;

    public wm0(xm0 xm0Var) {
        this.f8190b = xm0Var;
    }

    public final wm0 a(zf1 zf1Var) {
        this.f8189a.put("gqi", zf1Var.f8746b);
        return this;
    }

    public final void b() {
        this.f8190b.f8396b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.vm0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final wm0 f7973b;

            {
                this.f7973b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                wm0 wm0Var = this.f7973b;
                wm0Var.f8190b.f8395a.a(wm0Var.f8189a);
            }
        });
    }
}
