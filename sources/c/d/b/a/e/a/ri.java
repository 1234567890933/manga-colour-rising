package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ri extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<ri> CREATOR = new si();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ds2 f7098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7099c;

    public ri(ds2 ds2Var, String str) {
        this.f7098b = ds2Var;
        this.f7099c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.b0(parcel, 2, this.f7098b, i, false);
        b.v.c.c0(parcel, 3, this.f7099c, false);
        b.v.c.X0(parcel, iD0);
    }
}
