package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class r9 extends uc2 implements s9 {
    public r9() {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        ((ep0) this).f4389b.b(parcel.createTypedArrayList(m9.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
