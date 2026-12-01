package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e5 extends uc2 implements f5 {
    public e5() {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    public static f5 D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        return iInterfaceQueryLocalInterface instanceof f5 ? (f5) iInterfaceQueryLocalInterface : new d5(iBinder);
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            String str = ((v4) this).f7852b;
            parcel2.writeNoException();
            parcel2.writeString(str);
            return true;
        }
        if (i != 3) {
            return false;
        }
        List<l5> list = ((v4) this).f7854d;
        parcel2.writeNoException();
        parcel2.writeList(list);
        return true;
    }
}
