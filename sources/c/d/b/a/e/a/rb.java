package c.d.b.a.e.a;

import android.content.Context;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7048a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7049b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lockClient")
    public zb f7050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lockService")
    public zb f7051d;

    public final zb a(Context context, tm tmVar) {
        zb zbVar;
        synchronized (this.f7049b) {
            if (this.f7051d == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                this.f7051d = new zb(context, tmVar, o4.f6408a.d());
            }
            zbVar = this.f7051d;
        }
        return zbVar;
    }

    public final zb b(Context context, tm tmVar) {
        zb zbVar;
        synchronized (this.f7048a) {
            if (this.f7050c == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                this.f7050c = new zb(context, tmVar, (String) ct2.j.f.a(w2.f8074a));
            }
            zbVar = this.f7050c;
        }
        return zbVar;
    }
}
