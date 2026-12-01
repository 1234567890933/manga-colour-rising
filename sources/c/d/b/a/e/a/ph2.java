package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ph2 extends nh2 {
    public static final Parcelable.Creator<ph2> CREATOR = new oh2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6672d;

    public ph2(Parcel parcel) {
        super(parcel.readString());
        this.f6671c = parcel.readString();
        this.f6672d = parcel.readString();
    }

    public ph2(String str, String str2) {
        super(str);
        this.f6671c = null;
        this.f6672d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ph2.class == obj.getClass()) {
            ph2 ph2Var = (ph2) obj;
            if (this.f6266b.equals(ph2Var.f6266b) && hk2.a(this.f6671c, ph2Var.f6671c) && hk2.a(this.f6672d, ph2Var.f6672d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f6266b.hashCode() + 527) * 31;
        String str = this.f6671c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f6672d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6266b);
        parcel.writeString(this.f6671c);
        parcel.writeString(this.f6672d);
    }
}
