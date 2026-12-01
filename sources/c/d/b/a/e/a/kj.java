package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class kj extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<kj> CREATOR = new lj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5656c;

    public kj(String str, String str2) {
        this.f5655b = str;
        this.f5656c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f5655b, false);
        b.v.c.c0(parcel, 2, this.f5656c, false);
        b.v.c.X0(parcel, iD0);
    }
}
