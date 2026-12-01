package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class pl extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<pl> CREATOR = new ql();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final String f6691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public final hs2 f6693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ds2 f6694e;

    public pl(String str, String str2, hs2 hs2Var, ds2 ds2Var) {
        this.f6691b = str;
        this.f6692c = str2;
        this.f6693d = hs2Var;
        this.f6694e = ds2Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f6691b, false);
        b.v.c.c0(parcel, 2, this.f6692c, false);
        b.v.c.b0(parcel, 3, this.f6693d, i, false);
        b.v.c.b0(parcel, 4, this.f6694e, i, false);
        b.v.c.X0(parcel, iD0);
    }
}
