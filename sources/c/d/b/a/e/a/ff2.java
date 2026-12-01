package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class ff2 implements Comparator<ef2>, Parcelable {
    public static final Parcelable.Creator<ff2> CREATOR = new cf2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ef2[] f4542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4544d;

    public ff2(Parcel parcel) {
        ef2[] ef2VarArr = (ef2[]) parcel.createTypedArray(ef2.CREATOR);
        this.f4542b = ef2VarArr;
        this.f4544d = ef2VarArr.length;
    }

    public ff2(boolean z, ef2... ef2VarArr) {
        ef2VarArr = z ? (ef2[]) ef2VarArr.clone() : ef2VarArr;
        Arrays.sort(ef2VarArr, this);
        int i = 1;
        while (true) {
            int length = ef2VarArr.length;
            if (i >= length) {
                this.f4542b = ef2VarArr;
                this.f4544d = length;
                return;
            } else {
                if (ef2VarArr[i - 1].f4321c.equals(ef2VarArr[i].f4321c)) {
                    String strValueOf = String.valueOf(ef2VarArr[i].f4321c);
                    throw new IllegalArgumentException(c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 25), "Duplicate data for uuid: ", strValueOf));
                }
                i++;
            }
        }
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(ef2 ef2Var, ef2 ef2Var2) {
        ef2 ef2Var3 = ef2Var;
        ef2 ef2Var4 = ef2Var2;
        UUID uuid = bd2.f3687b;
        if (uuid.equals(ef2Var3.f4321c)) {
            return !uuid.equals(ef2Var4.f4321c) ? 1 : 0;
        }
        return ef2Var3.f4321c.compareTo(ef2Var4.f4321c);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ff2.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4542b, ((ff2) obj).f4542b);
    }

    public final int hashCode() {
        int i = this.f4543c;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f4542b);
        this.f4543c = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.f4542b, 0);
    }
}
