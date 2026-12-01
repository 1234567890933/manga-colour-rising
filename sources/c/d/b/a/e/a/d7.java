package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class d7 extends c.d.b.a.c.c<s5> {
    public d7() {
        super("com.google.android.gms.ads.NativeAdViewHolderDelegateCreatorImpl");
    }

    @Override // c.d.b.a.c.c
    public final /* bridge */ /* synthetic */ s5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegateCreator");
        return iInterfaceQueryLocalInterface instanceof s5 ? (s5) iInterfaceQueryLocalInterface : new s5(iBinder);
    }
}
