package b.a0.y.q.f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import b.a0.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> extends d<T> {
    public static final String h = m.e("BrdcstRcvrCnstrntTrckr");
    public final BroadcastReceiver g;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.g(context, intent);
            }
        }
    }

    public c(Context context, b.a0.y.t.t.a aVar) {
        super(context, aVar);
        this.g = new a();
    }

    @Override // b.a0.y.q.f.d
    public void d() {
        m.c().a(h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f540b.registerReceiver(this.g, f());
    }

    @Override // b.a0.y.q.f.d
    public void e() {
        m.c().a(h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f540b.unregisterReceiver(this.g);
    }

    public abstract IntentFilter f();

    public abstract void g(Context context, Intent intent);
}
