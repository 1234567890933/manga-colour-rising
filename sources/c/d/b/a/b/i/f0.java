package c.d.b.a.b.i;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Handler.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f3316b;

    public /* synthetic */ f0(g0 g0Var) {
        this.f3316b = g0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f3316b.f3317c) {
                d0 d0Var = (d0) message.obj;
                e0 e0Var = this.f3316b.f3317c.get(d0Var);
                if (e0Var != null && e0Var.f3310a.isEmpty()) {
                    if (e0Var.f3312c) {
                        e0Var.g.f3319e.removeMessages(1, e0Var.f3314e);
                        g0 g0Var = e0Var.g;
                        g0Var.f.c(g0Var.f3318d, e0Var);
                        e0Var.f3312c = false;
                        e0Var.f3311b = 2;
                    }
                    this.f3316b.f3317c.remove(d0Var);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.f3316b.f3317c) {
            d0 d0Var2 = (d0) message.obj;
            e0 e0Var2 = this.f3316b.f3317c.get(d0Var2);
            if (e0Var2 != null && e0Var2.f3311b == 3) {
                String strValueOf = String.valueOf(d0Var2);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentName = e0Var2.f;
                if (componentName == null) {
                    Objects.requireNonNull(d0Var2);
                    componentName = null;
                }
                if (componentName == null) {
                    String str = d0Var2.f3305b;
                    Objects.requireNonNull(str, "null reference");
                    componentName = new ComponentName(str, "unknown");
                }
                e0Var2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }
}
