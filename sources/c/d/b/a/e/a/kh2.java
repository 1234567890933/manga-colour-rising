package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class kh2 extends nh2 {
    public static final Parcelable.Creator<kh2> CREATOR = new ih2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5643e;
    public final byte[] f;

    public kh2(Parcel parcel) {
        super("APIC");
        this.f5641c = parcel.readString();
        this.f5642d = parcel.readString();
        this.f5643e = parcel.readInt();
        this.f = parcel.createByteArray();
    }

    public kh2(String str, byte[] bArr) {
        super("APIC");
        this.f5641c = str;
        this.f5642d = null;
        this.f5643e = 3;
        this.f = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kh2.class == obj.getClass()) {
            kh2 kh2Var = (kh2) obj;
            if (this.f5643e == kh2Var.f5643e && hk2.a(this.f5641c, kh2Var.f5641c) && hk2.a(this.f5642d, kh2Var.f5642d) && Arrays.equals(this.f, kh2Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.f5643e + 527) * 31;
        String str = this.f5641c;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f5642d;
        return Arrays.hashCode(this.f) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5641c);
        parcel.writeString(this.f5642d);
        parcel.writeInt(this.f5643e);
        parcel.writeByteArray(this.f);
    }
}
