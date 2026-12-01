package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class y8 extends c.d.b.a.a.v.e<e9> {
    public y8(Context context, Looper looper, c.d.b.a.b.i.b.a aVar, c.d.b.a.b.i.b.InterfaceC0081b interfaceC0081b) {
        super(li.a(context), looper, 166, aVar, interfaceC0081b);
    }

    @Override // c.d.b.a.b.i.b
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
        return iInterfaceQueryLocalInterface instanceof e9 ? (e9) iInterfaceQueryLocalInterface : new e9(iBinder);
    }

    @Override // c.d.b.a.b.i.b
    public final String g() {
        return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
    }

    @Override // c.d.b.a.b.i.b
    public final String h() {
        return "com.google.android.gms.ads.service.HTTP";
    }
}
