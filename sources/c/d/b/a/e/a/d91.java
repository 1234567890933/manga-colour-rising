package c.d.b.a.e.a;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class d91 implements o81<e91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f4056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f4057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tl f4059e;

    public d91(tl tlVar, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i) {
        this.f4059e = tlVar;
        this.f4055a = context;
        this.f4056b = scheduledExecutorService;
        this.f4057c = executor;
        this.f4058d = i;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<e91> zza() {
        o2<Boolean> o2Var = w2.A0;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return new xs1(new Exception("Did not ad Ad ID into query param."));
        }
        tl tlVar = this.f4059e;
        Context context = this.f4055a;
        Objects.requireNonNull(tlVar);
        dn dnVar = new dn();
        im imVar = ct2Var.f3976a;
        if (im.g(context)) {
            zm.f8791a.execute(new sl(context, dnVar));
        }
        return hu0.p((qs1) hu0.r(hu0.t(qs1.x(dnVar), b91.f3662a, this.f4057c), ((Long) ct2Var.f.a(w2.B0)).longValue(), TimeUnit.MILLISECONDS, this.f4056b), Throwable.class, new tp1(this) { // from class: c.d.b.a.e.a.c91

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d91 f3853a;

            {
                this.f3853a = this;
            }

            @Override // c.d.b.a.e.a.tp1
            public final Object a(Object obj) {
                d91 d91Var = this.f3853a;
                Objects.requireNonNull(d91Var);
                im imVar2 = ct2.j.f3976a;
                ContentResolver contentResolver = d91Var.f4055a.getContentResolver();
                return new e91(null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"));
            }
        }, this.f4057c);
    }
}
