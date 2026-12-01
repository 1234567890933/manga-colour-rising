package c.d.b.a.b;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import c.d.b.a.b.i.k0;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class t extends c.d.b.a.e.c.b implements k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3361c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3362b;

    public t(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        b.v.c.b(bArr.length == 25);
        this.f3362b = Arrays.hashCode(bArr);
    }

    public static byte[] J1(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // c.d.b.a.e.c.b
    public final boolean X(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            c.d.b.a.c.a aVarE = e();
            parcel2.writeNoException();
            c.d.b.a.e.c.c.b(parcel2, aVarE);
            return true;
        }
        if (i != 2) {
            return false;
        }
        int i3 = this.f3362b;
        parcel2.writeNoException();
        parcel2.writeInt(i3);
        return true;
    }

    @Override // c.d.b.a.b.i.k0
    public final int c() {
        return this.f3362b;
    }

    @Override // c.d.b.a.b.i.k0
    public final c.d.b.a.c.a e() {
        return new c.d.b.a.c.b(h0());
    }

    public final boolean equals(Object obj) {
        c.d.b.a.c.a aVarE;
        if (obj != null && (obj instanceof k0)) {
            try {
                k0 k0Var = (k0) obj;
                if (k0Var.c() == this.f3362b && (aVarE = k0Var.e()) != null) {
                    return Arrays.equals(h0(), (byte[]) c.d.b.a.c.b.J1(aVarE));
                }
                return false;
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    public abstract byte[] h0();

    public final int hashCode() {
        return this.f3362b;
    }
}
