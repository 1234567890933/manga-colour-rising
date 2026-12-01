package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class z8 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<z8> CREATOR = new a9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f8706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f8707d;

    public z8(String str, String[] strArr, String[] strArr2) {
        this.f8705b = str;
        this.f8706c = strArr;
        this.f8707d = strArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f8705b, false);
        b.v.c.d0(parcel, 2, this.f8706c, false);
        b.v.c.d0(parcel, 3, this.f8707d, false);
        b.v.c.X0(parcel, iD0);
    }
}
