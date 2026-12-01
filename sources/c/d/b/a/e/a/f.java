package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends uc2 implements g {
    public f() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                a();
                break;
            case 2:
                L(parcel.readInt());
                break;
            case 3:
                break;
            case 4:
                d();
                break;
            case 5:
                g();
                break;
            case 6:
                f();
                break;
            case 7:
                i();
                break;
            case 8:
                a0((xr2) vc2.a(parcel, xr2.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
