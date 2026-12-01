package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class lg extends c.d.b.a.c.c<pg> {
    public lg() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    @Override // c.d.b.a.c.c
    public final /* bridge */ /* synthetic */ pg a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
        return iInterfaceQueryLocalInterface instanceof pg ? (pg) iInterfaceQueryLocalInterface : new pg(iBinder);
    }
}
