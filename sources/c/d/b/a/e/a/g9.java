package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class g9 implements is1<e9, ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z8 f4726a;

    public g9(z8 z8Var) {
        this.f4726a = z8Var;
    }

    @Override // c.d.b.a.e.a.is1
    public final ct1<ParcelFileDescriptor> a(e9 e9Var) {
        e9 e9Var2 = e9Var;
        dn dnVar = new dn();
        z8 z8Var = this.f4726a;
        f9 f9Var = new f9(dnVar);
        Parcel parcelX = e9Var2.X();
        vc2.b(parcelX, z8Var);
        vc2.d(parcelX, f9Var);
        try {
            e9Var2.f7458b.transact(2, parcelX, null, 1);
            return dnVar;
        } finally {
            parcelX.recycle();
        }
    }
}
