package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ba extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<ba> CREATOR = new da();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9320e;
    public final long f;
    public final long g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final long k;
    public final String l;
    public final long m;
    public final long n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final String s;
    public final Boolean t;
    public final long u;
    public final List<String> v;
    public final String w;
    public final String x;

    public ba(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, boolean z5, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        b.v.c.f(str);
        this.f9317b = str;
        this.f9318c = TextUtils.isEmpty(str2) ? null : str2;
        this.f9319d = str3;
        this.k = j;
        this.f9320e = str4;
        this.f = j2;
        this.g = j3;
        this.h = str5;
        this.i = z;
        this.j = z2;
        this.l = str6;
        this.m = j4;
        this.n = j5;
        this.o = i;
        this.p = z3;
        this.q = z4;
        this.r = z5;
        this.s = str7;
        this.t = bool;
        this.u = j6;
        this.v = list;
        this.w = str8;
        this.x = str9;
    }

    public ba(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, boolean z5, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        this.f9317b = str;
        this.f9318c = str2;
        this.f9319d = str3;
        this.k = j3;
        this.f9320e = str4;
        this.f = j;
        this.g = j2;
        this.h = str5;
        this.i = z;
        this.j = z2;
        this.l = str6;
        this.m = j4;
        this.n = j5;
        this.o = i;
        this.p = z3;
        this.q = z4;
        this.r = z5;
        this.s = str7;
        this.t = bool;
        this.u = j6;
        this.v = list;
        this.w = str8;
        this.x = str9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f9317b, false);
        b.v.c.c0(parcel, 3, this.f9318c, false);
        b.v.c.c0(parcel, 4, this.f9319d, false);
        b.v.c.c0(parcel, 5, this.f9320e, false);
        long j = this.f;
        parcel.writeInt(524294);
        parcel.writeLong(j);
        long j2 = this.g;
        parcel.writeInt(524295);
        parcel.writeLong(j2);
        b.v.c.c0(parcel, 8, this.h, false);
        boolean z = this.i;
        parcel.writeInt(262153);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.j;
        parcel.writeInt(262154);
        parcel.writeInt(z2 ? 1 : 0);
        long j3 = this.k;
        parcel.writeInt(524299);
        parcel.writeLong(j3);
        b.v.c.c0(parcel, 12, this.l, false);
        long j4 = this.m;
        parcel.writeInt(524301);
        parcel.writeLong(j4);
        long j5 = this.n;
        parcel.writeInt(524302);
        parcel.writeLong(j5);
        int i2 = this.o;
        parcel.writeInt(262159);
        parcel.writeInt(i2);
        boolean z3 = this.p;
        parcel.writeInt(262160);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.q;
        parcel.writeInt(262161);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.r;
        parcel.writeInt(262162);
        parcel.writeInt(z5 ? 1 : 0);
        b.v.c.c0(parcel, 19, this.s, false);
        Boolean bool = this.t;
        if (bool != null) {
            parcel.writeInt(262165);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        long j6 = this.u;
        parcel.writeInt(524310);
        parcel.writeLong(j6);
        b.v.c.e0(parcel, 23, this.v, false);
        b.v.c.c0(parcel, 24, this.w, false);
        b.v.c.c0(parcel, 25, this.x, false);
        b.v.c.X0(parcel, iD0);
    }
}
