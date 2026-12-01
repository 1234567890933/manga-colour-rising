package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class uo1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<uo1> CREATOR = new vo1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w01 f7761c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f7762d;

    public uo1(int i, byte[] bArr) {
        this.f7760b = i;
        this.f7762d = bArr;
        a();
    }

    public final void a() {
        w01 w01Var = this.f7761c;
        if (w01Var != null || this.f7762d == null) {
            if (w01Var == null || this.f7762d != null) {
                if (w01Var != null && this.f7762d != null) {
                    throw new IllegalStateException("Invalid internal representation - full");
                }
                if (w01Var != null || this.f7762d != null) {
                    throw new IllegalStateException("Impossible");
                }
                throw new IllegalStateException("Invalid internal representation - empty");
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f7760b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        byte[] bArrE = this.f7762d;
        if (bArrE == null) {
            bArrE = this.f7761c.E();
        }
        b.v.c.Z(parcel, 2, bArrE, false);
        b.v.c.X0(parcel, iD0);
    }
}
