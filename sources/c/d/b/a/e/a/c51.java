package c.d.b.a.e.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c51 implements o81<d51> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f3843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3844b;

    public c51(dt1 dt1Var, Context context) {
        this.f3843a = dt1Var;
        this.f3844b = context;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<d51> zza() {
        return this.f3843a.d(new Callable(this) { // from class: c.d.b.a.e.a.b51

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final c51 f3640a;

            {
                this.f3640a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                double intExtra;
                c51 c51Var = this.f3640a;
                Objects.requireNonNull(c51Var);
                Intent intentRegisterReceiver = c51Var.f3844b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                boolean z = false;
                if (intentRegisterReceiver != null) {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
                    intExtra = ((double) intentRegisterReceiver.getIntExtra("level", -1)) / ((double) intentRegisterReceiver.getIntExtra("scale", -1));
                    if (intExtra2 == 2 || intExtra2 == 5) {
                        z = true;
                    }
                } else {
                    intExtra = -1.0d;
                }
                return new d51(intExtra, z);
            }
        });
    }
}
