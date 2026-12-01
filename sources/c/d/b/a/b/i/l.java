package c.d.b.a.b.i;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends u<Boolean> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f3328e;
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b bVar, int i, Bundle bundle) {
        super(bVar, Boolean.TRUE);
        this.f = bVar;
        this.f3327d = i;
        this.f3328e = bundle;
    }

    @Override // c.d.b.a.b.i.u
    public final void a() {
    }

    @Override // c.d.b.a.b.i.u
    public final /* synthetic */ void b(Boolean bool) {
        c.d.b.a.b.b bVar;
        if (this.f3327d != 0) {
            this.f.o(1, null);
            Bundle bundle = this.f3328e;
            bVar = new c.d.b.a.b.b(this.f3327d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null);
        } else {
            if (d()) {
                return;
            }
            this.f.o(1, null);
            bVar = new c.d.b.a.b.b(8, null);
        }
        e(bVar);
    }

    public abstract boolean d();

    public abstract void e(c.d.b.a.b.b bVar);
}
