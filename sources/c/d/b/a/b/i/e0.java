package c.d.b.a.b.i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<ServiceConnection, ServiceConnection> f3310a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3311b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f3313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f3314e;
    public ComponentName f;
    public final /* synthetic */ g0 g;

    public e0(g0 g0Var, d0 d0Var) {
        this.g = g0Var;
        this.f3314e = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    public final void a(String str) {
        Intent intent;
        boolean zD;
        Bundle bundleCall;
        this.f3311b = 3;
        g0 g0Var = this.g;
        c.d.b.a.b.j.a aVar = g0Var.f;
        Context context = g0Var.f3318d;
        d0 d0Var = this.f3314e;
        Intent component = null;
        if (d0Var.f3304a != null) {
            if (d0Var.f3307d) {
                Bundle bundle = new Bundle();
                bundle.putString("serviceActionBundleKey", d0Var.f3304a);
                try {
                    bundleCall = context.getContentResolver().call(d0.f3303e, "serviceIntentCall", (String) null, bundle);
                } catch (IllegalArgumentException e2) {
                    String strValueOf = String.valueOf(e2);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
                    sb.append("Dynamic intent resolution failed: ");
                    sb.append(strValueOf);
                    Log.w("ConnectionStatusConfig", sb.toString());
                    bundleCall = null;
                }
                component = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
                if (component == null) {
                    String strValueOf2 = String.valueOf(d0Var.f3304a);
                    Log.w("ConnectionStatusConfig", strValueOf2.length() != 0 ? "Dynamic lookup for intent failed for action: ".concat(strValueOf2) : new String("Dynamic lookup for intent failed for action: "));
                }
            }
            if (component == null) {
                intent = new Intent(d0Var.f3304a).setPackage(d0Var.f3305b);
            }
            zD = aVar.d(context, str, intent, this, this.f3314e.f3306c, true);
            this.f3312c = zD;
            if (zD) {
                Message messageObtainMessage = this.g.f3319e.obtainMessage(1, this.f3314e);
                g0 g0Var2 = this.g;
                g0Var2.f3319e.sendMessageDelayed(messageObtainMessage, g0Var2.h);
            } else {
                this.f3311b = 2;
                try {
                    g0 g0Var3 = this.g;
                    g0Var3.f.c(g0Var3.f3318d, this);
                } catch (IllegalArgumentException unused) {
                    return;
                }
            }
        }
        component = new Intent().setComponent(null);
        intent = component;
        zD = aVar.d(context, str, intent, this, this.f3314e.f3306c, true);
        this.f3312c = zD;
        if (zD) {
            Message messageObtainMessage2 = this.g.f3319e.obtainMessage(1, this.f3314e);
            g0 g0Var4 = this.g;
            g0Var4.f3319e.sendMessageDelayed(messageObtainMessage2, g0Var4.h);
        } else {
            this.f3311b = 2;
            g0 g0Var5 = this.g;
            g0Var5.f.c(g0Var5.f3318d, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f3317c) {
            this.g.f3319e.removeMessages(1, this.f3314e);
            this.f3313d = iBinder;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.f3310a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceConnected(componentName, iBinder);
            }
            this.f3311b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f3317c) {
            this.g.f3319e.removeMessages(1, this.f3314e);
            this.f3313d = null;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.f3310a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected(componentName);
            }
            this.f3311b = 2;
        }
    }
}
