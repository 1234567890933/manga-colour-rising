package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class kk2 implements Parcelable {
    public static final Parcelable.Creator<kk2> CREATOR = new jk2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f5666e;
    public int f;

    public kk2(int i, int i2, int i3, byte[] bArr) {
        this.f5663b = i;
        this.f5664c = i2;
        this.f5665d = i3;
        this.f5666e = bArr;
    }

    public kk2(Parcel parcel) {
        this.f5663b = parcel.readInt();
        this.f5664c = parcel.readInt();
        this.f5665d = parcel.readInt();
        this.f5666e = parcel.readInt() != 0 ? parcel.createByteArray() : null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kk2.class == obj.getClass()) {
            kk2 kk2Var = (kk2) obj;
            if (this.f5663b == kk2Var.f5663b && this.f5664c == kk2Var.f5664c && this.f5665d == kk2Var.f5665d && Arrays.equals(this.f5666e, kk2Var.f5666e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f5666e) + ((((((this.f5663b + 527) * 31) + this.f5664c) * 31) + this.f5665d) * 31);
        this.f = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        int i = this.f5663b;
        int i2 = this.f5664c;
        int i3 = this.f5665d;
        boolean z = this.f5666e != null;
        StringBuilder sb = new StringBuilder(55);
        sb.append("ColorInfo(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5663b);
        parcel.writeInt(this.f5664c);
        parcel.writeInt(this.f5665d);
        parcel.writeInt(this.f5666e != null ? 1 : 0);
        byte[] bArr = this.f5666e;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
