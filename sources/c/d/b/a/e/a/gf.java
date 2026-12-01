package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class gf extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<gf> CREATOR = new hf();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4759d;

    public gf(int i, int i2, int i3) {
        this.f4757b = i;
        this.f4758c = i2;
        this.f4759d = i3;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof gf)) {
            gf gfVar = (gf) obj;
            if (gfVar.f4759d == this.f4759d && gfVar.f4758c == this.f4758c && gfVar.f4757b == this.f4757b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.f4757b, this.f4758c, this.f4759d});
    }

    public final String toString() {
        int i = this.f4757b;
        int i2 = this.f4758c;
        int i3 = this.f4759d;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        sb.append(".");
        sb.append(i3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f4757b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f4758c;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        int i4 = this.f4759d;
        parcel.writeInt(262147);
        parcel.writeInt(i4);
        b.v.c.X0(parcel, iD0);
    }
}
