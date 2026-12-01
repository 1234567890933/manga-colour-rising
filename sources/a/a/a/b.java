package a.a.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f0b = 0;

        /* JADX INFO: renamed from: a.a.a.b$a$a, reason: collision with other inner class name */
        public static class C0001a implements b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public IBinder f1b;

            public C0001a(IBinder iBinder) {
                this.f1b = iBinder;
            }

            @Override // a.a.a.b
            public boolean Y0(a.a.a.a aVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeStrongBinder((a.a.a.a.AbstractBinderC0000a) aVar);
                    this.f1b.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1b;
            }

            @Override // a.a.a.b
            public boolean b3(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeLong(j);
                    this.f1b.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    boolean Y0(a.a.a.a aVar);

    boolean b3(long j);
}
