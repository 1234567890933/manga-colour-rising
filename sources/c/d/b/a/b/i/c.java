package c.d.b.a.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes.dex */
public class c extends c.d.b.a.b.i.k.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<c> CREATOR = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f3295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3298e;
    public final int f;
    public final int[] g;

    public c(@RecentlyNonNull j jVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f3295b = jVar;
        this.f3296c = z;
        this.f3297d = z2;
        this.f3298e = iArr;
        this.f = i;
        this.g = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.b0(parcel, 1, this.f3295b, i, false);
        boolean z = this.f3296c;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f3297d;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        int[] iArr = this.f3298e;
        if (iArr != null) {
            int iD1 = b.v.c.D0(parcel, 4);
            parcel.writeIntArray(iArr);
            b.v.c.X0(parcel, iD1);
        }
        int i2 = this.f;
        parcel.writeInt(262149);
        parcel.writeInt(i2);
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            int iD2 = b.v.c.D0(parcel, 6);
            parcel.writeIntArray(iArr2);
            b.v.c.X0(parcel, iD2);
        }
        b.v.c.X0(parcel, iD0);
    }
}
