package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import b.v.c;
import c.d.b.a.a.v.a.f;
import c.d.b.a.a.v.a.q;
import c.d.b.a.a.v.a.r;
import c.d.b.a.a.v.a.y;
import c.d.b.a.a.v.b.g0;
import c.d.b.a.a.v.l;
import c.d.b.a.b.i.k.a;
import c.d.b.a.c.b;
import c.d.b.a.e.a.ir;
import c.d.b.a.e.a.j7;
import c.d.b.a.e.a.l7;
import c.d.b.a.e.a.mk1;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.uu0;
import c.d.b.a.e.a.xm0;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class AdOverlayInfoParcel extends a implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f10632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tr2 f10633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f10634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ir f10635e;
    public final l7 f;

    @RecentlyNonNull
    public final String g;
    public final boolean h;

    @RecentlyNonNull
    public final String i;
    public final y j;
    public final int k;
    public final int l;

    @RecentlyNonNull
    public final String m;
    public final tm n;

    @RecentlyNonNull
    public final String o;
    public final l p;
    public final j7 q;

    @RecentlyNonNull
    public final String r;
    public final uu0 s;
    public final xm0 t;
    public final mk1 u;
    public final g0 v;

    @RecentlyNonNull
    public final String w;

    @RecentlyNonNull
    public final String x;

    public AdOverlayInfoParcel(f fVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z, String str2, IBinder iBinder5, int i, int i2, String str3, tm tmVar, String str4, l lVar, IBinder iBinder6, String str5, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, IBinder iBinder10, String str6, String str7) {
        this.f10632b = fVar;
        this.f10633c = (tr2) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder));
        this.f10634d = (r) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder2));
        this.f10635e = (ir) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder3));
        this.q = (j7) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder6));
        this.f = (l7) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder4));
        this.g = str;
        this.h = z;
        this.i = str2;
        this.j = (y) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder5));
        this.k = i;
        this.l = i2;
        this.m = str3;
        this.n = tmVar;
        this.o = str4;
        this.p = lVar;
        this.r = str5;
        this.w = str6;
        this.s = (uu0) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder7));
        this.t = (xm0) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder8));
        this.u = (mk1) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder9));
        this.v = (g0) b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder10));
        this.x = str7;
    }

    public AdOverlayInfoParcel(f fVar, tr2 tr2Var, r rVar, y yVar, tm tmVar, ir irVar) {
        this.f10632b = fVar;
        this.f10633c = tr2Var;
        this.f10634d = rVar;
        this.f10635e = irVar;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.j = yVar;
        this.k = -1;
        this.l = 4;
        this.m = null;
        this.n = tmVar;
        this.o = null;
        this.p = null;
        this.r = null;
        this.w = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = null;
    }

    public AdOverlayInfoParcel(r rVar, ir irVar, int i, tm tmVar, String str, l lVar, String str2, String str3, String str4) {
        this.f10632b = null;
        this.f10633c = null;
        this.f10634d = rVar;
        this.f10635e = irVar;
        this.q = null;
        this.f = null;
        this.g = str2;
        this.h = false;
        this.i = str3;
        this.j = null;
        this.k = i;
        this.l = 1;
        this.m = null;
        this.n = tmVar;
        this.o = str;
        this.p = lVar;
        this.r = null;
        this.w = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = str4;
    }

    public AdOverlayInfoParcel(r rVar, ir irVar, tm tmVar) {
        this.f10634d = rVar;
        this.f10635e = irVar;
        this.k = 1;
        this.n = tmVar;
        this.f10632b = null;
        this.f10633c = null;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.j = null;
        this.l = 1;
        this.m = null;
        this.o = null;
        this.p = null;
        this.r = null;
        this.w = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = null;
    }

    public AdOverlayInfoParcel(ir irVar, tm tmVar, g0 g0Var, uu0 uu0Var, xm0 xm0Var, mk1 mk1Var, String str, String str2, int i) {
        this.f10632b = null;
        this.f10633c = null;
        this.f10634d = null;
        this.f10635e = irVar;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.j = null;
        this.k = i;
        this.l = 5;
        this.m = null;
        this.n = tmVar;
        this.o = null;
        this.p = null;
        this.r = str;
        this.w = str2;
        this.s = uu0Var;
        this.t = xm0Var;
        this.u = mk1Var;
        this.v = g0Var;
        this.x = null;
    }

    public AdOverlayInfoParcel(tr2 tr2Var, r rVar, y yVar, ir irVar, boolean z, int i, tm tmVar) {
        this.f10632b = null;
        this.f10633c = tr2Var;
        this.f10634d = rVar;
        this.f10635e = irVar;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = z;
        this.i = null;
        this.j = yVar;
        this.k = i;
        this.l = 2;
        this.m = null;
        this.n = tmVar;
        this.o = null;
        this.p = null;
        this.r = null;
        this.w = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = null;
    }

    public AdOverlayInfoParcel(tr2 tr2Var, r rVar, j7 j7Var, l7 l7Var, y yVar, ir irVar, boolean z, int i, String str, tm tmVar) {
        this.f10632b = null;
        this.f10633c = tr2Var;
        this.f10634d = rVar;
        this.f10635e = irVar;
        this.q = j7Var;
        this.f = l7Var;
        this.g = null;
        this.h = z;
        this.i = null;
        this.j = yVar;
        this.k = i;
        this.l = 3;
        this.m = str;
        this.n = tmVar;
        this.o = null;
        this.p = null;
        this.r = null;
        this.w = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = null;
    }

    public AdOverlayInfoParcel(tr2 tr2Var, r rVar, j7 j7Var, l7 l7Var, y yVar, ir irVar, boolean z, int i, String str, String str2, tm tmVar) {
        this.f10632b = null;
        this.f10633c = tr2Var;
        this.f10634d = rVar;
        this.f10635e = irVar;
        this.q = j7Var;
        this.f = l7Var;
        this.g = str2;
        this.h = z;
        this.i = str;
        this.j = yVar;
        this.k = i;
        this.l = 3;
        this.m = null;
        this.n = tmVar;
        this.o = null;
        this.p = null;
        this.r = null;
        this.w = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = null;
    }

    @RecentlyNonNull
    public static AdOverlayInfoParcel t(@RecentlyNonNull Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = c.D0(parcel, 20293);
        c.b0(parcel, 2, this.f10632b, i, false);
        c.a0(parcel, 3, new b(this.f10633c), false);
        c.a0(parcel, 4, new b(this.f10634d), false);
        c.a0(parcel, 5, new b(this.f10635e), false);
        c.a0(parcel, 6, new b(this.f), false);
        c.c0(parcel, 7, this.g, false);
        boolean z = this.h;
        parcel.writeInt(262152);
        parcel.writeInt(z ? 1 : 0);
        c.c0(parcel, 9, this.i, false);
        c.a0(parcel, 10, new b(this.j), false);
        int i2 = this.k;
        parcel.writeInt(262155);
        parcel.writeInt(i2);
        int i3 = this.l;
        parcel.writeInt(262156);
        parcel.writeInt(i3);
        c.c0(parcel, 13, this.m, false);
        c.b0(parcel, 14, this.n, i, false);
        c.c0(parcel, 16, this.o, false);
        c.b0(parcel, 17, this.p, i, false);
        c.a0(parcel, 18, new b(this.q), false);
        c.c0(parcel, 19, this.r, false);
        c.a0(parcel, 20, new b(this.s), false);
        c.a0(parcel, 21, new b(this.t), false);
        c.a0(parcel, 22, new b(this.u), false);
        c.a0(parcel, 23, new b(this.v), false);
        c.c0(parcel, 24, this.w, false);
        c.c0(parcel, 25, this.x, false);
        c.X0(parcel, iD0);
    }
}
