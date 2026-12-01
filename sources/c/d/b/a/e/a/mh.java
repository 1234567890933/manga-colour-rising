package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class mh extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<mh> CREATOR = new nh();
    public final List<String> A;
    public final long B;
    public final String C;
    public final float D;
    public final int E;
    public final int F;
    public final boolean G;
    public final String H;
    public final boolean I;
    public final String J;
    public final boolean K;
    public final int L;
    public final Bundle M;
    public final String N;
    public final e1 O;
    public final boolean P;
    public final Bundle Q;
    public final String R;
    public final String S;
    public final String T;
    public final boolean U;
    public final List<Integer> V;
    public final String W;
    public final List<String> X;
    public final int Y;
    public final boolean Z;
    public final boolean a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6052b;
    public final boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f6053c;
    public final ArrayList<String> c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ds2 f6054d;
    public final String d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hs2 f6055e;
    public final v9 e0;
    public final String f;
    public final String f0;
    public final ApplicationInfo g;
    public final Bundle g0;
    public final PackageInfo h;
    public final String i;
    public final String j;
    public final String k;
    public final tm l;
    public final Bundle m;
    public final int n;
    public final List<String> o;
    public final Bundle p;
    public final boolean q;
    public final int r;
    public final int s;
    public final float t;
    public final String u;
    public final long v;
    public final String w;
    public final List<String> x;
    public final String y;
    public final b5 z;

    public mh(int i, Bundle bundle, ds2 ds2Var, hs2 hs2Var, String str, ApplicationInfo applicationInfo, PackageInfo packageInfo, String str2, String str3, String str4, tm tmVar, Bundle bundle2, int i2, List<String> list, Bundle bundle3, boolean z, int i3, int i4, float f, String str5, long j, String str6, List<String> list2, String str7, b5 b5Var, List<String> list3, long j2, String str8, float f2, boolean z2, int i5, int i6, boolean z3, String str9, String str10, boolean z4, int i7, Bundle bundle4, String str11, e1 e1Var, boolean z5, Bundle bundle5, String str12, String str13, String str14, boolean z6, List<Integer> list4, String str15, List<String> list5, int i8, boolean z7, boolean z8, boolean z9, ArrayList<String> arrayList, String str16, v9 v9Var, String str17, Bundle bundle6) {
        this.f6052b = i;
        this.f6053c = bundle;
        this.f6054d = ds2Var;
        this.f6055e = hs2Var;
        this.f = str;
        this.g = applicationInfo;
        this.h = packageInfo;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = tmVar;
        this.m = bundle2;
        this.n = i2;
        this.o = list;
        this.A = list3 == null ? Collections.emptyList() : Collections.unmodifiableList(list3);
        this.p = bundle3;
        this.q = z;
        this.r = i3;
        this.s = i4;
        this.t = f;
        this.u = str5;
        this.v = j;
        this.w = str6;
        this.x = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.y = str7;
        this.z = b5Var;
        this.B = j2;
        this.C = str8;
        this.D = f2;
        this.I = z2;
        this.E = i5;
        this.F = i6;
        this.G = z3;
        this.H = str9;
        this.J = str10;
        this.K = z4;
        this.L = i7;
        this.M = bundle4;
        this.N = str11;
        this.O = e1Var;
        this.P = z5;
        this.Q = bundle5;
        this.R = str12;
        this.S = str13;
        this.T = str14;
        this.U = z6;
        this.V = list4;
        this.W = str15;
        this.X = list5;
        this.Y = i8;
        this.Z = z7;
        this.a0 = z8;
        this.b0 = z9;
        this.c0 = arrayList;
        this.d0 = str16;
        this.e0 = v9Var;
        this.f0 = str17;
        this.g0 = bundle6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f6052b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.Y(parcel, 2, this.f6053c, false);
        b.v.c.b0(parcel, 3, this.f6054d, i, false);
        b.v.c.b0(parcel, 4, this.f6055e, i, false);
        b.v.c.c0(parcel, 5, this.f, false);
        b.v.c.b0(parcel, 6, this.g, i, false);
        b.v.c.b0(parcel, 7, this.h, i, false);
        b.v.c.c0(parcel, 8, this.i, false);
        b.v.c.c0(parcel, 9, this.j, false);
        b.v.c.c0(parcel, 10, this.k, false);
        b.v.c.b0(parcel, 11, this.l, i, false);
        b.v.c.Y(parcel, 12, this.m, false);
        int i3 = this.n;
        parcel.writeInt(262157);
        parcel.writeInt(i3);
        b.v.c.e0(parcel, 14, this.o, false);
        b.v.c.Y(parcel, 15, this.p, false);
        boolean z = this.q;
        parcel.writeInt(262160);
        parcel.writeInt(z ? 1 : 0);
        int i4 = this.r;
        parcel.writeInt(262162);
        parcel.writeInt(i4);
        int i5 = this.s;
        parcel.writeInt(262163);
        parcel.writeInt(i5);
        float f = this.t;
        parcel.writeInt(262164);
        parcel.writeFloat(f);
        b.v.c.c0(parcel, 21, this.u, false);
        long j = this.v;
        parcel.writeInt(524313);
        parcel.writeLong(j);
        b.v.c.c0(parcel, 26, this.w, false);
        b.v.c.e0(parcel, 27, this.x, false);
        b.v.c.c0(parcel, 28, this.y, false);
        b.v.c.b0(parcel, 29, this.z, i, false);
        b.v.c.e0(parcel, 30, this.A, false);
        long j2 = this.B;
        parcel.writeInt(524319);
        parcel.writeLong(j2);
        b.v.c.c0(parcel, 33, this.C, false);
        float f2 = this.D;
        parcel.writeInt(262178);
        parcel.writeFloat(f2);
        int i6 = this.E;
        parcel.writeInt(262179);
        parcel.writeInt(i6);
        int i7 = this.F;
        parcel.writeInt(262180);
        parcel.writeInt(i7);
        boolean z2 = this.G;
        parcel.writeInt(262181);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.c0(parcel, 39, this.H, false);
        boolean z3 = this.I;
        parcel.writeInt(262184);
        parcel.writeInt(z3 ? 1 : 0);
        b.v.c.c0(parcel, 41, this.J, false);
        boolean z4 = this.K;
        parcel.writeInt(262186);
        parcel.writeInt(z4 ? 1 : 0);
        int i8 = this.L;
        parcel.writeInt(262187);
        parcel.writeInt(i8);
        b.v.c.Y(parcel, 44, this.M, false);
        b.v.c.c0(parcel, 45, this.N, false);
        b.v.c.b0(parcel, 46, this.O, i, false);
        boolean z5 = this.P;
        parcel.writeInt(262191);
        parcel.writeInt(z5 ? 1 : 0);
        b.v.c.Y(parcel, 48, this.Q, false);
        b.v.c.c0(parcel, 49, this.R, false);
        b.v.c.c0(parcel, 50, this.S, false);
        b.v.c.c0(parcel, 51, this.T, false);
        boolean z6 = this.U;
        parcel.writeInt(262196);
        parcel.writeInt(z6 ? 1 : 0);
        List<Integer> list = this.V;
        if (list != null) {
            int iD1 = b.v.c.D0(parcel, 53);
            int size = list.size();
            parcel.writeInt(size);
            for (int i9 = 0; i9 < size; i9++) {
                parcel.writeInt(list.get(i9).intValue());
            }
            b.v.c.X0(parcel, iD1);
        }
        b.v.c.c0(parcel, 54, this.W, false);
        b.v.c.e0(parcel, 55, this.X, false);
        int i10 = this.Y;
        parcel.writeInt(262200);
        parcel.writeInt(i10);
        boolean z7 = this.Z;
        parcel.writeInt(262201);
        parcel.writeInt(z7 ? 1 : 0);
        boolean z8 = this.a0;
        parcel.writeInt(262202);
        parcel.writeInt(z8 ? 1 : 0);
        boolean z9 = this.b0;
        parcel.writeInt(262203);
        parcel.writeInt(z9 ? 1 : 0);
        b.v.c.e0(parcel, 60, this.c0, false);
        b.v.c.c0(parcel, 61, this.d0, false);
        b.v.c.b0(parcel, 63, this.e0, i, false);
        b.v.c.c0(parcel, 64, this.f0, false);
        b.v.c.Y(parcel, 65, this.g0, false);
        b.v.c.X0(parcel, iD0);
    }
}
