package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class lh extends c.d.b.a.a.v.e<sh> {
    public lh(Context context, Looper looper, c.d.b.a.b.i.b.a aVar, c.d.b.a.b.i.b.InterfaceC0081b interfaceC0081b) {
        super(li.a(context), looper, 8, aVar, interfaceC0081b);
    }

    @Override // c.d.b.a.b.i.b
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
        return iInterfaceQueryLocalInterface instanceof sh ? (sh) iInterfaceQueryLocalInterface : new qh(iBinder);
    }

    @Override // c.d.b.a.b.i.b
    public final String g() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    @Override // c.d.b.a.b.i.b
    public final String h() {
        return "com.google.android.gms.ads.service.START";
    }

    public final sh p() {
        return (sh) f();
    }
}
