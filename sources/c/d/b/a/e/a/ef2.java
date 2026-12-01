package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class ef2 implements Parcelable {
    public static final Parcelable.Creator<ef2> CREATOR = new df2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f4321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f4323e;
    public final boolean f;

    public ef2(Parcel parcel) {
        this.f4321c = new UUID(parcel.readLong(), parcel.readLong());
        this.f4322d = parcel.readString();
        this.f4323e = parcel.createByteArray();
        this.f = parcel.readByte() != 0;
    }

    public ef2(UUID uuid, String str, byte[] bArr) {
        Objects.requireNonNull(uuid);
        this.f4321c = uuid;
        this.f4322d = str;
        Objects.requireNonNull(bArr);
        this.f4323e = bArr;
        this.f = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ef2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ef2 ef2Var = (ef2) obj;
        return this.f4322d.equals(ef2Var.f4322d) && hk2.a(this.f4321c, ef2Var.f4321c) && Arrays.equals(this.f4323e, ef2Var.f4323e);
    }

    public final int hashCode() {
        int i = this.f4320b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f4323e) + ((this.f4322d.hashCode() + (this.f4321c.hashCode() * 31)) * 31);
        this.f4320b = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f4321c.getMostSignificantBits());
        parcel.writeLong(this.f4321c.getLeastSignificantBits());
        parcel.writeString(this.f4322d);
        parcel.writeByteArray(this.f4323e);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
    }
}
