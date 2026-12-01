package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mh2 extends nh2 {
    public static final Parcelable.Creator<mh2> CREATOR = new lh2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6060e;

    public mh2(Parcel parcel) {
        super("COMM");
        this.f6058c = parcel.readString();
        this.f6059d = parcel.readString();
        this.f6060e = parcel.readString();
    }

    public mh2(String str, String str2) {
        super("COMM");
        this.f6058c = "und";
        this.f6059d = str;
        this.f6060e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mh2.class == obj.getClass()) {
            mh2 mh2Var = (mh2) obj;
            if (hk2.a(this.f6059d, mh2Var.f6059d) && hk2.a(this.f6058c, mh2Var.f6058c) && hk2.a(this.f6060e, mh2Var.f6060e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6058c;
        int iHashCode = ((str != null ? str.hashCode() : 0) + 527) * 31;
        String str2 = this.f6059d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f6060e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6266b);
        parcel.writeString(this.f6058c);
        parcel.writeString(this.f6060e);
    }
}
