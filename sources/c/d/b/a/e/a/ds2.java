package c.d.b.a.e.a;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ds2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<ds2> CREATOR = new es2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final long f4173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f4174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public final int f4175e;
    public final List<String> f;
    public final boolean g;
    public final int h;
    public final boolean i;
    public final String j;
    public final a2 k;
    public final Location l;
    public final String m;
    public final Bundle n;
    public final Bundle o;
    public final List<String> p;
    public final String q;
    public final String r;

    @Deprecated
    public final boolean s;
    public final vr2 t;
    public final int u;
    public final String v;
    public final List<String> w;
    public final int x;

    public ds2(int i, long j, Bundle bundle, int i2, List<String> list, boolean z, int i3, boolean z2, String str, a2 a2Var, Location location, String str2, Bundle bundle2, Bundle bundle3, List<String> list2, String str3, String str4, boolean z3, vr2 vr2Var, int i4, String str5, List<String> list3, int i5) {
        this.f4172b = i;
        this.f4173c = j;
        this.f4174d = bundle == null ? new Bundle() : bundle;
        this.f4175e = i2;
        this.f = list;
        this.g = z;
        this.h = i3;
        this.i = z2;
        this.j = str;
        this.k = a2Var;
        this.l = location;
        this.m = str2;
        this.n = bundle2 == null ? new Bundle() : bundle2;
        this.o = bundle3;
        this.p = list2;
        this.q = str3;
        this.r = str4;
        this.s = z3;
        this.t = vr2Var;
        this.u = i4;
        this.v = str5;
        this.w = list3 == null ? new ArrayList<>() : list3;
        this.x = i5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ds2)) {
            return false;
        }
        ds2 ds2Var = (ds2) obj;
        return this.f4172b == ds2Var.f4172b && this.f4173c == ds2Var.f4173c && b.v.c.z0(this.f4174d, ds2Var.f4174d) && this.f4175e == ds2Var.f4175e && b.v.c.w(this.f, ds2Var.f) && this.g == ds2Var.g && this.h == ds2Var.h && this.i == ds2Var.i && b.v.c.w(this.j, ds2Var.j) && b.v.c.w(this.k, ds2Var.k) && b.v.c.w(this.l, ds2Var.l) && b.v.c.w(this.m, ds2Var.m) && b.v.c.z0(this.n, ds2Var.n) && b.v.c.z0(this.o, ds2Var.o) && b.v.c.w(this.p, ds2Var.p) && b.v.c.w(this.q, ds2Var.q) && b.v.c.w(this.r, ds2Var.r) && this.s == ds2Var.s && this.u == ds2Var.u && b.v.c.w(this.v, ds2Var.v) && b.v.c.w(this.w, ds2Var.w) && this.x == ds2Var.x;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4172b), Long.valueOf(this.f4173c), this.f4174d, Integer.valueOf(this.f4175e), this.f, Boolean.valueOf(this.g), Integer.valueOf(this.h), Boolean.valueOf(this.i), this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, Boolean.valueOf(this.s), Integer.valueOf(this.u), this.v, this.w, Integer.valueOf(this.x)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f4172b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        long j = this.f4173c;
        parcel.writeInt(524290);
        parcel.writeLong(j);
        b.v.c.Y(parcel, 3, this.f4174d, false);
        int i3 = this.f4175e;
        parcel.writeInt(262148);
        parcel.writeInt(i3);
        b.v.c.e0(parcel, 5, this.f, false);
        boolean z = this.g;
        parcel.writeInt(262150);
        parcel.writeInt(z ? 1 : 0);
        int i4 = this.h;
        parcel.writeInt(262151);
        parcel.writeInt(i4);
        boolean z2 = this.i;
        parcel.writeInt(262152);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.c0(parcel, 9, this.j, false);
        b.v.c.b0(parcel, 10, this.k, i, false);
        b.v.c.b0(parcel, 11, this.l, i, false);
        b.v.c.c0(parcel, 12, this.m, false);
        b.v.c.Y(parcel, 13, this.n, false);
        b.v.c.Y(parcel, 14, this.o, false);
        b.v.c.e0(parcel, 15, this.p, false);
        b.v.c.c0(parcel, 16, this.q, false);
        b.v.c.c0(parcel, 17, this.r, false);
        boolean z3 = this.s;
        parcel.writeInt(262162);
        parcel.writeInt(z3 ? 1 : 0);
        b.v.c.b0(parcel, 19, this.t, i, false);
        int i5 = this.u;
        parcel.writeInt(262164);
        parcel.writeInt(i5);
        b.v.c.c0(parcel, 21, this.v, false);
        b.v.c.e0(parcel, 22, this.w, false);
        int i6 = this.x;
        parcel.writeInt(262167);
        parcel.writeInt(i6);
        b.v.c.X0(parcel, iD0);
    }
}
