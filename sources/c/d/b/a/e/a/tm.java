package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class tm extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<tm> CREATOR = new um();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7522e;
    public boolean f;

    public tm(int i, int i2, boolean z, boolean z2, boolean z3) {
        String str = z ? "0" : "1";
        StringBuilder sb = new StringBuilder(str.length() + 36);
        sb.append("afma-sdk-a-v");
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        this.f7519b = c.a.a.a.a.f(sb, ".", str);
        this.f7520c = i;
        this.f7521d = i2;
        this.f7522e = z;
        this.f = false;
    }

    public tm(String str, int i, int i2, boolean z, boolean z2) {
        this.f7519b = str;
        this.f7520c = i;
        this.f7521d = i2;
        this.f7522e = z;
        this.f = z2;
    }

    public static tm t() {
        return new tm(12451000, 12451000, true, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f7519b, false);
        int i2 = this.f7520c;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        int i3 = this.f7521d;
        parcel.writeInt(262148);
        parcel.writeInt(i3);
        boolean z = this.f7522e;
        parcel.writeInt(262149);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f;
        parcel.writeInt(262150);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }
}
