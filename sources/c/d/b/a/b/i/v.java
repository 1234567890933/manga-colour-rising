package c.d.b.a.b.i;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class v extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f3339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3340c;

    public v(b bVar, int i) {
        this.f3339b = bVar;
        this.f3340c = i;
    }

    public final void h0(int i, IBinder iBinder, Bundle bundle) {
        b.v.c.h(this.f3339b, "onPostInitComplete can be called only once per call to getRemoteService");
        b bVar = this.f3339b;
        int i2 = this.f3340c;
        Handler handler = bVar.f3293e;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new x(bVar, i, iBinder, bundle)));
        this.f3339b = null;
    }
}
