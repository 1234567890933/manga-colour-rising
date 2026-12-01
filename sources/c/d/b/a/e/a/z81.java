package c.d.b.a.e.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class z81 implements o81<x81> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f8709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8710b;

    public z81(dt1 dt1Var, Context context) {
        this.f8709a = dt1Var;
        this.f8710b = context;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<x81> zza() {
        return this.f8709a.d(new Callable(this) { // from class: c.d.b.a.e.a.y81

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final z81 f8513a;

            {
                this.f8513a = this;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x002b  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int networkType;
                int i;
                boolean zIsActiveNetworkMetered;
                int i2;
                int i3;
                z81 z81Var = this.f8513a;
                TelephonyManager telephonyManager = (TelephonyManager) z81Var.f8710b.getSystemService("phone");
                String networkOperator = telephonyManager.getNetworkOperator();
                if (b.v.c.G()) {
                    if (((Boolean) ct2.j.f.a(w2.U4)).booleanValue()) {
                        networkType = 0;
                    } else {
                        networkType = telephonyManager.getNetworkType();
                    }
                } else {
                    networkType = telephonyManager.getNetworkType();
                }
                int phoneType = telephonyManager.getPhoneType();
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                int iOrdinal = -1;
                if (c.d.b.a.a.v.b.g1.c(z81Var.f8710b, "android.permission.ACCESS_NETWORK_STATE")) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) z81Var.f8710b.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        int type = activeNetworkInfo.getType();
                        iOrdinal = activeNetworkInfo.getDetailedState().ordinal();
                        i3 = type;
                    } else {
                        i3 = -1;
                    }
                    zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                    i2 = i3;
                    i = iOrdinal;
                } else {
                    i = -1;
                    zIsActiveNetworkMetered = false;
                    i2 = -2;
                }
                return new x81(networkOperator, i2, networkType, phoneType, zIsActiveNetworkMetered, i);
            }
        });
    }
}
