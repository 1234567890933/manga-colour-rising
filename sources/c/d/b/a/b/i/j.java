package c.d.b.a.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes.dex */
public class j extends c.d.b.a.b.i.k.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<j> CREATOR = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3326e;
    public final int f;

    public j(int i, boolean z, boolean z2, int i2, int i3) {
        this.f3323b = i;
        this.f3324c = z;
        this.f3325d = z2;
        this.f3326e = i2;
        this.f = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f3323b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        boolean z = this.f3324c;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f3325d;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        int i3 = this.f3326e;
        parcel.writeInt(262148);
        parcel.writeInt(i3);
        int i4 = this.f;
        parcel.writeInt(262149);
        parcel.writeInt(i4);
        b.v.c.X0(parcel, iD0);
    }
}
