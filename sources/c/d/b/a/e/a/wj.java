package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wj extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<wj> CREATOR = new xj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8168e;
    public final List<String> f;
    public final boolean g;
    public final boolean h;
    public final List<String> i;

    public wj(String str, String str2, boolean z, boolean z2, List<String> list, boolean z3, boolean z4, List<String> list2) {
        this.f8165b = str;
        this.f8166c = str2;
        this.f8167d = z;
        this.f8168e = z2;
        this.f = list;
        this.g = z3;
        this.h = z4;
        this.i = list2 == null ? new ArrayList<>() : list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f8165b, false);
        b.v.c.c0(parcel, 3, this.f8166c, false);
        boolean z = this.f8167d;
        parcel.writeInt(262148);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f8168e;
        parcel.writeInt(262149);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.e0(parcel, 6, this.f, false);
        boolean z3 = this.g;
        parcel.writeInt(262151);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.h;
        parcel.writeInt(262152);
        parcel.writeInt(z4 ? 1 : 0);
        b.v.c.e0(parcel, 9, this.i, false);
        b.v.c.X0(parcel, iD0);
    }
}
