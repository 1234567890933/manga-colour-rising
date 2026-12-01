package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class v9 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<v9> CREATOR = new w9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7874e;

    public v9(int i, int i2, String str, int i3) {
        this.f7871b = i;
        this.f7872c = i2;
        this.f7873d = str;
        this.f7874e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f7872c;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.c0(parcel, 2, this.f7873d, false);
        int i3 = this.f7874e;
        parcel.writeInt(262147);
        parcel.writeInt(i3);
        int i4 = this.f7871b;
        parcel.writeInt(263144);
        parcel.writeInt(i4);
        b.v.c.X0(parcel, iD0);
    }
}
