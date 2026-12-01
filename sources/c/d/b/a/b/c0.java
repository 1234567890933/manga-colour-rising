package c.d.b.a.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import c.d.b.a.b.i.j0;
import c.d.b.a.b.i.k0;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<c0> CREATOR = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final t f3263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3265e;

    public c0(String str, @Nullable IBinder iBinder, boolean z, boolean z2) {
        this.f3262b = str;
        u uVar = null;
        if (iBinder != null) {
            try {
                int i = t.f3361c;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                c.d.b.a.c.a aVarE = (iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new j0(iBinder)).e();
                byte[] bArr = aVarE == null ? null : (byte[]) c.d.b.a.c.b.J1(aVarE);
                if (bArr != null) {
                    uVar = new u(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e2) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e2);
            }
        }
        this.f3263c = uVar;
        this.f3264d = z;
        this.f3265e = z2;
    }

    public c0(String str, @Nullable t tVar, boolean z, boolean z2) {
        this.f3262b = str;
        this.f3263c = tVar;
        this.f3264d = z;
        this.f3265e = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f3262b, false);
        t tVar = this.f3263c;
        if (tVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            tVar = null;
        }
        b.v.c.a0(parcel, 2, tVar, false);
        boolean z = this.f3264d;
        parcel.writeInt(262147);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f3265e;
        parcel.writeInt(262148);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }
}
