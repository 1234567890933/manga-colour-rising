package c.d.b.a.d;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c.d.b.a.e.c.a implements IInterface {
    public l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final c.d.b.a.c.a J1(c.d.b.a.c.a aVar, String str, int i) {
        Parcel parcelH0 = h0();
        c.d.b.a.e.c.c.b(parcelH0, aVar);
        parcelH0.writeString(str);
        parcelH0.writeInt(i);
        return c.a.a.a.a.n(X(2, parcelH0));
    }

    public final c.d.b.a.c.a P1(c.d.b.a.c.a aVar, String str, int i) {
        Parcel parcelH0 = h0();
        c.d.b.a.e.c.c.b(parcelH0, aVar);
        parcelH0.writeString(str);
        parcelH0.writeInt(i);
        return c.a.a.a.a.n(X(4, parcelH0));
    }

    public final c.d.b.a.c.a T1(c.d.b.a.c.a aVar, String str, boolean z, long j) {
        Parcel parcelH0 = h0();
        c.d.b.a.e.c.c.b(parcelH0, aVar);
        parcelH0.writeString(str);
        parcelH0.writeInt(z ? 1 : 0);
        parcelH0.writeLong(j);
        return c.a.a.a.a.n(X(7, parcelH0));
    }

    public final c.d.b.a.c.a p2(c.d.b.a.c.a aVar, String str, int i, c.d.b.a.c.a aVar2) {
        Parcel parcelH0 = h0();
        c.d.b.a.e.c.c.b(parcelH0, aVar);
        parcelH0.writeString(str);
        parcelH0.writeInt(i);
        c.d.b.a.e.c.c.b(parcelH0, aVar2);
        return c.a.a.a.a.n(X(8, parcelH0));
    }
}
