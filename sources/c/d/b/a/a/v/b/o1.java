package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.TelephonyManager;
import c.d.b.a.e.a.kp2;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(26)
public class o1 extends n1 {
    @Override // c.d.b.a.a.v.b.d
    public final kp2 p(Context context, TelephonyManager telephonyManager) {
        kp2 kp2Var = kp2.ENUM_FALSE;
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        return (g1.c(context, "android.permission.ACCESS_NETWORK_STATE") && telephonyManager.isDataEnabled()) ? kp2.ENUM_TRUE : kp2Var;
    }
}
