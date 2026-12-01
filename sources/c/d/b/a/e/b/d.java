package c.d.b.a.e.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b, IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f8876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8877c = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    public d(IBinder iBinder) {
        this.f8876b = iBinder;
    }

    public final Parcel X() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f8877c);
        return parcelObtain;
    }

    @Override // c.d.b.a.e.b.b
    public final String Y() {
        Parcel parcelH0 = h0(1, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f8876b;
    }

    @Override // c.d.b.a.e.b.b
    public final boolean b() {
        Parcel parcelH0 = h0(6, X());
        int i = a.f8874a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    public final Parcel h0(int i, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f8876b.transact(i, parcel, parcelObtain, 0);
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

    @Override // c.d.b.a.e.b.b
    public final boolean z2(boolean z) {
        Parcel parcelX = X();
        int i = a.f8874a;
        parcelX.writeInt(1);
        Parcel parcelH0 = h0(2, parcelX);
        boolean z2 = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z2;
    }
}
