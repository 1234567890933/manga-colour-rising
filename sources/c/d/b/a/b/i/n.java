package c.d.b.a.b.i;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f3329b;

    public n(IBinder iBinder) {
        this.f3329b = iBinder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.b.i.h
    public final void G1(g gVar, d dVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder((c.d.b.a.e.c.b) gVar);
            parcelObtain.writeInt(1);
            c0.a(dVar, parcelObtain, 0);
            this.f3329b.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3329b;
    }
}
