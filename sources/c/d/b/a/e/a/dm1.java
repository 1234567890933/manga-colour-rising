package c.d.b.a.e.a;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Handler;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dm1 {

    @SuppressLint({"StaticFieldLeak"})
    public static final dm1 f = new dm1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BroadcastReceiver f4142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public im1 f4145e;

    public static void a(dm1 dm1Var, boolean z) {
        if (dm1Var.f4144d != z) {
            dm1Var.f4144d = z;
            if (dm1Var.f4143c) {
                dm1Var.b();
                if (dm1Var.f4145e != null) {
                    if (!dm1Var.f4144d) {
                        cn1.g.b();
                        return;
                    }
                    Objects.requireNonNull(cn1.g);
                    Handler handler = cn1.i;
                    if (handler != null) {
                        handler.removeCallbacks(cn1.k);
                        cn1.i = null;
                    }
                }
            }
        }
    }

    public final void b() {
        boolean z = this.f4144d;
        Iterator<ql1> it = bm1.f3751c.a().iterator();
        while (it.hasNext()) {
            pm1 pm1Var = it.next().f6910d;
            if (pm1Var.f6708a.get() != null) {
                hm1.a(pm1Var.c(), "setState", true != z ? "foregrounded" : "backgrounded");
            }
        }
    }
}
