package c.d.b.a.b.i;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class o extends c.d.b.a.e.c.a implements q {
    public o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // c.d.b.a.b.i.q
    public final c.d.b.a.b.a0 c3(c.d.b.a.b.y yVar) {
        Parcel parcelH0 = h0();
        int i = c.d.b.a.e.c.c.f8880a;
        parcelH0.writeInt(1);
        yVar.writeToParcel(parcelH0, 0);
        Parcel parcelX = X(6, parcelH0);
        c.d.b.a.b.a0 a0Var = (c.d.b.a.b.a0) c.d.b.a.e.c.c.a(parcelX, c.d.b.a.b.a0.CREATOR);
        parcelX.recycle();
        return a0Var;
    }

    @Override // c.d.b.a.b.i.q
    public final boolean g() {
        Parcel parcelX = X(7, h0());
        int i = c.d.b.a.e.c.c.f8880a;
        boolean z = parcelX.readInt() != 0;
        parcelX.recycle();
        return z;
    }

    @Override // c.d.b.a.b.i.q
    public final boolean u0(c.d.b.a.b.c0 c0Var, c.d.b.a.c.a aVar) {
        Parcel parcelH0 = h0();
        int i = c.d.b.a.e.c.c.f8880a;
        parcelH0.writeInt(1);
        c0Var.writeToParcel(parcelH0, 0);
        c.d.b.a.e.c.c.b(parcelH0, aVar);
        Parcel parcelX = X(5, parcelH0);
        boolean z = parcelX.readInt() != 0;
        parcelX.recycle();
        return z;
    }
}
