package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class co2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yc2 f3953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3954b;

    public co2() {
    }

    public co2(Context context) {
        w2.a(context);
        if (((Boolean) ct2.j.f.a(w2.I2)).booleanValue()) {
            try {
                this.f3953a = (yc2) b.v.c.n0(context, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", bo2.f3763a);
                new c.d.b.a.c.b(context);
                this.f3953a.B1(new c.d.b.a.c.b(context), "GMA_SDK");
                this.f3954b = true;
            } catch (RemoteException | rm | NullPointerException unused) {
                b.v.c.h1("Cannot dynamite load clearcut");
            }
        }
    }

    public co2(Context context, String str, String str2) {
        w2.a(context);
        try {
            this.f3953a = (yc2) b.v.c.n0(context, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", ao2.f3540a);
            new c.d.b.a.c.b(context);
            this.f3953a.s1(new c.d.b.a.c.b(context), str, null);
            this.f3954b = true;
        } catch (RemoteException | rm | NullPointerException unused) {
            b.v.c.h1("Cannot dynamite load clearcut");
        }
    }
}
