package c.d.b.a.e.a;

import android.os.Parcel;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class l3 extends uc2 implements m3 {
    public l3() {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                    k3 k3Var = (k3) this;
                    if (aVarH0 != null) {
                        k3Var.f5527b.c((View) c.d.b.a.c.b.J1(aVarH0));
                    }
                } else if (i == 4) {
                    ((k3) this).f5527b.a();
                } else {
                    if (i != 5) {
                        return false;
                    }
                    ((k3) this).f5527b.b();
                }
                parcel2.writeNoException();
            } else {
                str = ((k3) this).f5529d;
            }
            return true;
        }
        str = ((k3) this).f5528c;
        parcel2.writeNoException();
        parcel2.writeString(str);
        return true;
    }
}
