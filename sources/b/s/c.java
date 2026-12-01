package b.s;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {

        /* JADX INFO: renamed from: b.s.c$a$a, reason: collision with other inner class name */
        public static class C0042a implements c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public IBinder f2014b;

            public C0042a(IBinder iBinder) {
                this.f2014b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2014b;
            }

            @Override // b.s.c
            public void v1(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    parcelObtain.writeStringArray(strArr);
                    this.f2014b.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static c X(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new C0042a(iBinder) : (c) iInterfaceQueryLocalInterface;
        }
    }

    void v1(String[] strArr);
}
