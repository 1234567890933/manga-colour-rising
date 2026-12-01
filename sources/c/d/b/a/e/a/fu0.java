package c.d.b.a.e.a;

import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class fu0 {
    public static final SparseArray<hq2> h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y30 f4645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TelephonyManager f4646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yt0 f4647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ut0 f4648e;
    public final c.d.b.a.a.v.b.v0 f;
    public kp2 g;

    static {
        SparseArray<hq2> sparseArray = new SparseArray<>();
        h = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), hq2.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        hq2 hq2Var = hq2.CONNECTING;
        sparseArray.put(iOrdinal, hq2Var);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), hq2Var);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), hq2Var);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), hq2.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        hq2 hq2Var2 = hq2.DISCONNECTED;
        sparseArray.put(iOrdinal2, hq2Var2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), hq2Var2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), hq2Var2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), hq2Var2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), hq2Var2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), hq2.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), hq2Var);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), hq2Var);
    }

    public fu0(Context context, y30 y30Var, yt0 yt0Var, ut0 ut0Var, c.d.b.a.a.v.b.v0 v0Var) {
        this.f4644a = context;
        this.f4645b = y30Var;
        this.f4647d = yt0Var;
        this.f4648e = ut0Var;
        this.f4646c = (TelephonyManager) context.getSystemService("phone");
        this.f = v0Var;
    }

    public static final kp2 a(boolean z) {
        return z ? kp2.ENUM_TRUE : kp2.ENUM_FALSE;
    }
}
