package c.d.b.a.f.b;

import android.content.Context;
import android.content.Intent;
import c.d.b.a.f.b.v8;

/* JADX INFO: loaded from: classes.dex */
public final class r8<T extends Context & v8> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f9707a;

    public r8(T t) {
        this.f9707a = t;
    }

    public final boolean a(Intent intent) {
        if (intent == null) {
            b().f.a("onUnbind called with null intent");
            return true;
        }
        b().n.b("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    public final s3 b() {
        return w4.b(this.f9707a, null, null).l();
    }

    public final void c(Intent intent) {
        if (intent == null) {
            b().f.a("onRebind called with null intent");
        } else {
            b().n.b("onRebind called. action", intent.getAction());
        }
    }
}
