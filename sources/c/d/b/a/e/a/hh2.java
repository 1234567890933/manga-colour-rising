package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class hh2 implements Parcelable {
    public static final Parcelable.Creator<hh2> CREATOR = new fh2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gh2[] f5003b;

    public hh2(Parcel parcel) {
        this.f5003b = new gh2[parcel.readInt()];
        int i = 0;
        while (true) {
            gh2[] gh2VarArr = this.f5003b;
            if (i >= gh2VarArr.length) {
                return;
            }
            gh2VarArr[i] = (gh2) parcel.readParcelable(gh2.class.getClassLoader());
            i++;
        }
    }

    public hh2(List<? extends gh2> list) {
        gh2[] gh2VarArr = new gh2[list.size()];
        this.f5003b = gh2VarArr;
        list.toArray(gh2VarArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hh2.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f5003b, ((hh2) obj).f5003b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5003b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5003b.length);
        for (gh2 gh2Var : this.f5003b) {
            parcel.writeParcelable(gh2Var, 0);
        }
    }
}
