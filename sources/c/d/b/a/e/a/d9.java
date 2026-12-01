package c.d.b.a.e.a;

import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class d9 extends uc2 implements IInterface {
    public d9() {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        ((f9) this).f4502b.a((ParcelFileDescriptor) vc2.a(parcel, ParcelFileDescriptor.CREATOR));
        return true;
    }
}
