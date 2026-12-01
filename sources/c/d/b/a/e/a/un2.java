package c.d.b.a.e.a;

import android.content.Context;
import android.os.Binder;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class un2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("lock")
    public in2 f7749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f7750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f7751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7752d = new Object();

    public un2(Context context) {
        this.f7751c = context;
    }

    public static /* synthetic */ void a(un2 un2Var) {
        synchronized (un2Var.f7752d) {
            in2 in2Var = un2Var.f7749a;
            if (in2Var == null) {
                return;
            }
            in2Var.c();
            un2Var.f7749a = null;
            Binder.flushPendingCommands();
        }
    }
}
