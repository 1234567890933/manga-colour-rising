package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import c.d.b.a.a.v.a.b0;
import c.d.b.a.a.v.a.c;
import c.d.b.a.a.v.a.d;
import c.d.b.a.a.v.a.u;
import c.d.b.a.a.v.a.v;
import c.d.b.a.a.v.a.x;
import c.d.b.a.c.a;
import c.d.b.a.c.b;
import c.d.b.a.e.a.a0;
import c.d.b.a.e.a.bg;
import c.d.b.a.e.a.ct;
import c.d.b.a.e.a.ff0;
import c.d.b.a.e.a.hs2;
import c.d.b.a.e.a.hv;
import c.d.b.a.e.a.ll;
import c.d.b.a.e.a.m21;
import c.d.b.a.e.a.mc1;
import c.d.b.a.e.a.n21;
import c.d.b.a.e.a.nc1;
import c.d.b.a.e.a.ng1;
import c.d.b.a.e.a.og;
import c.d.b.a.e.a.p;
import c.d.b.a.e.a.p5;
import c.d.b.a.e.a.p92;
import c.d.b.a.e.a.q11;
import c.d.b.a.e.a.qu;
import c.d.b.a.e.a.r21;
import c.d.b.a.e.a.r92;
import c.d.b.a.e.a.s21;
import c.d.b.a.e.a.t;
import c.d.b.a.e.a.t11;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.w92;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.a.xc;
import c.d.b.a.e.a.yu;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ClientApi extends a0 {
    @Override // c.d.b.a.e.a.b0
    public final t A1(a aVar, hs2 hs2Var, String str, xc xcVar, int i) {
        Context context = (Context) b.J1(aVar);
        yu yuVarR = ct.c(context, xcVar, i).r();
        Objects.requireNonNull(yuVarR);
        Objects.requireNonNull(context);
        yuVarR.f8636a = context;
        Objects.requireNonNull(hs2Var);
        yuVarR.f8638c = hs2Var;
        Objects.requireNonNull(str);
        yuVarR.f8637b = str;
        return yuVarR.a().g.a();
    }

    @Override // c.d.b.a.e.a.b0
    public final t H0(a aVar, hs2 hs2Var, String str, xc xcVar, int i) {
        Context context = (Context) b.J1(aVar);
        qu quVarM = ct.c(context, xcVar, i).m();
        Objects.requireNonNull(quVarM);
        Objects.requireNonNull(context);
        quVarM.f6947a = context;
        Objects.requireNonNull(hs2Var);
        quVarM.f6949c = hs2Var;
        Objects.requireNonNull(str);
        quVarM.f6948b = str;
        wh1.T0(quVarM.f6947a, Context.class);
        wh1.T0(quVarM.f6948b, String.class);
        wh1.T0(quVarM.f6949c, hs2.class);
        hv hvVar = quVarM.f6950d;
        Context context2 = quVarM.f6947a;
        String str2 = quVarM.f6948b;
        hs2 hs2Var2 = quVarM.f6949c;
        Objects.requireNonNull(context2, "instance cannot be null");
        r92 r92Var = new r92(context2);
        Objects.requireNonNull(hs2Var2, "instance cannot be null");
        r92 r92Var2 = new r92(hs2Var2);
        w92 n21Var = new n21(hvVar.n);
        Object obj = p92.f6633c;
        if (!(n21Var instanceof p92)) {
            n21Var = new p92(n21Var);
        }
        s21 s21Var = r21.f6995a;
        w92 nc1Var = new nc1(r92Var, hvVar.o, r92Var2, hvVar.M, n21Var, s21Var instanceof p92 ? s21Var : new p92(s21Var), ng1.f6258a);
        if (!(nc1Var instanceof p92)) {
            nc1Var = new p92(nc1Var);
        }
        return new t11(context2, hs2Var2, str2, (mc1) nc1Var.a(), (m21) n21Var.a());
    }

    @Override // c.d.b.a.e.a.b0
    public final og M(a aVar) {
        Activity activity = (Activity) b.J1(aVar);
        AdOverlayInfoParcel adOverlayInfoParcelT = AdOverlayInfoParcel.t(activity.getIntent());
        if (adOverlayInfoParcelT == null) {
            return new v(activity);
        }
        int i = adOverlayInfoParcelT.l;
        if (i == 1) {
            return new u(activity);
        }
        if (i == 2) {
            return new c(activity);
        }
        if (i == 3) {
            return new d(activity);
        }
        if (i != 4) {
            return i != 5 ? new v(activity) : new b0(activity);
        }
        return new x(activity, adOverlayInfoParcelT);
    }

    @Override // c.d.b.a.e.a.b0
    public final t N0(a aVar, hs2 hs2Var, String str, int i) {
        return new c.d.b.a.a.v.t((Context) b.J1(aVar), hs2Var, str, new tm(210402000, i, true, false, false));
    }

    @Override // c.d.b.a.e.a.b0
    public final p V0(a aVar, String str, xc xcVar, int i) {
        Context context = (Context) b.J1(aVar);
        return new q11(ct.c(context, xcVar, i), context, str);
    }

    @Override // c.d.b.a.e.a.b0
    public final bg g2(a aVar, xc xcVar, int i) {
        return ct.c((Context) b.J1(aVar), xcVar, i).x();
    }

    @Override // c.d.b.a.e.a.b0
    public final p5 w0(a aVar, a aVar2) {
        return new ff0((FrameLayout) b.J1(aVar), (FrameLayout) b.J1(aVar2), 210402000);
    }

    @Override // c.d.b.a.e.a.b0
    public final ll w1(a aVar, xc xcVar, int i) {
        return ct.c((Context) b.J1(aVar), xcVar, i).w();
    }
}
