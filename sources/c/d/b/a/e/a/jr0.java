package c.d.b.a.e.a;

import android.os.Binder;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class jr0 implements c.d.b.a.b.i.b.a, c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dn<InputStream> f5471a = new dn<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5472b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5473c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5474d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xh f5475e;
    public lh f;

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
        b.v.c.h1("Cannot connect to remote service, fallback to local instance.");
    }

    public void b(c.d.b.a.b.b bVar) {
        b.v.c.h1("Disconnected from remote ad request service.");
        this.f5471a.b(new xr0(1));
    }

    public final void d() {
        synchronized (this.f5472b) {
            this.f5474d = true;
            if (this.f.i() || this.f.j()) {
                this.f.c();
            }
            Binder.flushPendingCommands();
        }
    }
}
