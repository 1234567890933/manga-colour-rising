package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public class tc2 implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f7458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7459c;

    public tc2(IBinder iBinder, String str) {
        this.f7458b = iBinder;
        this.f7459c = str;
    }

    public final void J1(int i, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f7458b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public final Parcel X() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f7459c);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7458b;
    }

    public final Parcel h0(int i, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f7458b.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e2) {
                parcelObtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }
}
