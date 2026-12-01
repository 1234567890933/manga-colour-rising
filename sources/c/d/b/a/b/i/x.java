package c.d.b.a.b.i;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x extends l {
    public final IBinder g;
    public final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b bVar, int i, IBinder iBinder, Bundle bundle) {
        super(bVar, i, bundle);
        this.h = bVar;
        this.g = iBinder;
    }

    @Override // c.d.b.a.b.i.l
    public final boolean d() {
        try {
            IBinder iBinder = this.g;
            Objects.requireNonNull(iBinder, "null reference");
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.h.g().equals(interfaceDescriptor)) {
                String strG = this.h.g();
                Log.e("GmsClient", c.a.a.a.a.h(new StringBuilder(String.valueOf(strG).length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strG, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceB = this.h.b(this.g);
            if (iInterfaceB == null || !(b.n(this.h, 2, 4, iInterfaceB) || b.n(this.h, 3, 4, iInterfaceB))) {
                return false;
            }
            b bVar = this.h;
            bVar.r = null;
            b.a aVar = bVar.n;
            if (aVar == null) {
                return true;
            }
            aVar.c(null);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // c.d.b.a.b.i.l
    public final void e(c.d.b.a.b.b bVar) {
        b.InterfaceC0081b interfaceC0081b = this.h.o;
        if (interfaceC0081b != null) {
            interfaceC0081b.b(bVar);
        }
        Objects.requireNonNull(this.h);
        System.currentTimeMillis();
    }
}
