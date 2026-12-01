package c.d.b.a.a.v.b;

import android.os.Parcel;
import c.d.b.a.e.a.uc2;
import c.d.b.a.e.a.vc2;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends uc2 implements g0 {
    public f0() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            boolean zZze = zze(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            ClassLoader classLoader = vc2.f7895a;
            parcel2.writeInt(zZze ? 1 : 0);
        } else {
            if (i != 2) {
                return false;
            }
            zzf(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
            parcel2.writeNoException();
        }
        return true;
    }
}
