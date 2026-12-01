package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends uc2 implements l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5956c;

    public m1(String str, String str2) {
        super("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        this.f5955b = str;
        this.f5956c = str2;
    }

    public static l0 D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        return iInterfaceQueryLocalInterface instanceof l0 ? (l0) iInterfaceQueryLocalInterface : new k0(iBinder);
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        if (i == 1) {
            str = this.f5955b;
        } else {
            if (i != 2) {
                return false;
            }
            str = this.f5956c;
        }
        parcel2.writeNoException();
        parcel2.writeString(str);
        return true;
    }

    @Override // c.d.b.a.e.a.l0
    public final String c() {
        return this.f5955b;
    }

    @Override // c.d.b.a.e.a.l0
    public final String d() {
        return this.f5956c;
    }
}
