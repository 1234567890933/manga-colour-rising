package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ei0 extends uc2 implements aa {
    public ei0() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            parcel.readInt();
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // c.d.b.a.e.a.aa
    public final void G(int i) {
    }

    @Override // c.d.b.a.e.a.aa
    public final void c() {
    }
}
