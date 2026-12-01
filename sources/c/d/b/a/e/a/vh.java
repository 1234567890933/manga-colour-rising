package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class vh extends uc2 implements wh {
    public vh() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((ir0) this).f5254b.f5471a.a(new ParcelFileDescriptor.AutoCloseInputStream((ParcelFileDescriptor) vc2.a(parcel, ParcelFileDescriptor.CREATOR)));
        } else {
            if (i != 2) {
                return false;
            }
            c.d.b.a.a.v.b.r rVar = (c.d.b.a.a.v.b.r) vc2.a(parcel, c.d.b.a.a.v.b.r.CREATOR);
            ((ir0) this).f5254b.f5471a.b(new c.d.b.a.a.v.b.q(rVar.f3113b, rVar.f3114c));
        }
        parcel2.writeNoException();
        return true;
    }
}
