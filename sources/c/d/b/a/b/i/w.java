package c.d.b.a.b.i;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class w implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f3342b;

    public w(b bVar, int i) {
        this.f3342b = bVar;
        this.f3341a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b bVar = this.f3342b;
        if (iBinder == null) {
            b.l(bVar, 16);
            return;
        }
        synchronized (bVar.g) {
            b bVar2 = this.f3342b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            bVar2.h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h)) ? new n(iBinder) : (h) iInterfaceQueryLocalInterface;
        }
        b bVar3 = this.f3342b;
        int i = this.f3341a;
        Handler handler = bVar3.f3293e;
        handler.sendMessage(handler.obtainMessage(7, i, -1, new y(bVar3, 0)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b bVar;
        synchronized (this.f3342b.g) {
            bVar = this.f3342b;
            bVar.h = null;
        }
        Handler handler = bVar.f3293e;
        handler.sendMessage(handler.obtainMessage(6, this.f3341a, 1));
    }
}
