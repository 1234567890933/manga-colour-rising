package c.d.b.a.b;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<a0> CREATOR = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f3253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3254d;

    public a0(boolean z, String str, int i) {
        this.f3252b = z;
        this.f3253c = str;
        this.f3254d = b.v.c.B0(i) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f3252b;
        parcel.writeInt(262145);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.c0(parcel, 2, this.f3253c, false);
        int i2 = this.f3254d;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        b.v.c.X0(parcel, iD0);
    }
}
