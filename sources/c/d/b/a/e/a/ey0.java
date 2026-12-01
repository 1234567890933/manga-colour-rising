package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ey0 implements pv0<fe0, zg1, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zc0 f4440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f4441c;

    public ey0(Context context, zc0 zc0Var, Executor executor) {
        this.f4439a = context;
        this.f4440b = zc0Var;
        this.f4441c = executor;
    }

    public static final boolean c(hg1 hg1Var, int i) {
        return hg1Var.f4988a.f4324a.g.contains(Integer.toString(i));
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<zg1, ex0> kv0Var) throws qg1 {
        zg1 zg1Var = kv0Var.f5730b;
        Context context = this.f4439a;
        ds2 ds2Var = hg1Var.f4988a.f4324a.f6045d;
        String string = wf1Var.u.toString();
        String strK = c.d.b.a.a.v.b.h0.k(wf1Var.r);
        ed edVar = (ed) kv0Var.f5731c;
        mg1 mg1Var = hg1Var.f4988a.f4324a;
        b5 b5Var = mg1Var.i;
        ArrayList<String> arrayList = mg1Var.g;
        Objects.requireNonNull(zg1Var);
        try {
            zg1Var.f8751a.S2(new c.d.b.a.c.b(context), ds2Var, string, strK, edVar, b5Var, arrayList);
        } catch (Throwable th) {
            throw new qg1(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x037f  */
    /* JADX WARN: Code duplicated, block: B:77:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:94:0x03a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.pv0
    public final fe0 b(hg1 hg1Var, wf1 wf1Var, kv0 kv0Var) throws qg1, yy0 {
        id idVar;
        md mdVar;
        hg1 hg1Var2;
        jd jdVar;
        jd jdVar2;
        ex0 ex0Var;
        k01 k01VarF;
        zg1 zg1Var = (zg1) kv0Var.f5730b;
        Objects.requireNonNull(zg1Var);
        try {
            id idVarG0 = zg1Var.f8751a.g0();
            zg1 zg1Var2 = (zg1) kv0Var.f5730b;
            Objects.requireNonNull(zg1Var2);
            try {
                jd jdVarB = zg1Var2.f8751a.B();
                zg1 zg1Var3 = (zg1) kv0Var.f5730b;
                Objects.requireNonNull(zg1Var3);
                try {
                    md mdVarA2 = zg1Var3.f8751a.a2();
                    ke0 ke0VarM = null;
                    if (mdVarA2 == null || !c(hg1Var, 6)) {
                        if (idVarG0 != null && c(hg1Var, 6)) {
                            try {
                                je0 je0VarO = ke0.o(idVarG0.T1(), null);
                                f5 f5VarP2 = idVarG0.p2();
                                View view = (View) ke0.n(idVarG0.q());
                                Parcel parcelH0 = idVarG0.h0(2, idVarG0.X());
                                String string = parcelH0.readString();
                                parcelH0.recycle();
                                Parcel parcelH1 = idVarG0.h0(3, idVarG0.X());
                                ArrayList arrayList = parcelH1.readArrayList(vc2.f7895a);
                                parcelH1.recycle();
                                Parcel parcelH2 = idVarG0.h0(4, idVarG0.X());
                                String string2 = parcelH2.readString();
                                parcelH2.recycle();
                                Bundle bundleP1 = idVarG0.P1();
                                Parcel parcelH3 = idVarG0.h0(6, idVarG0.X());
                                String string3 = parcelH3.readString();
                                parcelH3.recycle();
                                View view2 = (View) ke0.n(idVarG0.R2());
                                c.d.b.a.c.a aVarF3 = idVarG0.f3();
                                Parcel parcelH4 = idVarG0.h0(8, idVarG0.X());
                                String string4 = parcelH4.readString();
                                parcelH4.recycle();
                                Parcel parcelH5 = idVarG0.h0(9, idVarG0.X());
                                String string5 = parcelH5.readString();
                                parcelH5.recycle();
                                Parcel parcelH6 = idVarG0.h0(7, idVarG0.X());
                                double d2 = parcelH6.readDouble();
                                parcelH6.recycle();
                                ke0VarM = ke0.m(je0VarO, f5VarP2, view, string, arrayList, string2, bundleP1, string3, view2, aVarF3, string4, string5, d2, idVarG0.f(), null, 0.0f);
                            } catch (RemoteException e2) {
                                b.v.c.w1("Failed to get native ad assets from app install ad mapper", e2);
                            }
                        } else if (idVarG0 == null || !c(hg1Var, 2)) {
                            idVar = idVarG0;
                            mdVar = mdVarA2;
                            hg1Var2 = hg1Var;
                            if (jdVarB == null || !c(hg1Var2, 6)) {
                                jdVar = jdVarB;
                                if (jdVar == null || !c(hg1Var2, 1)) {
                                    throw new yy0(1, "No native ad mappers");
                                }
                                try {
                                    je0 je0VarO2 = ke0.o(jdVar.T1(), null);
                                    f5 f5VarP3 = jdVar.p2();
                                    View view3 = (View) ke0.n(jdVar.z());
                                    Parcel parcelH7 = jdVar.h0(2, jdVar.X());
                                    String string6 = parcelH7.readString();
                                    parcelH7.recycle();
                                    Parcel parcelH8 = jdVar.h0(3, jdVar.X());
                                    ArrayList arrayList2 = parcelH8.readArrayList(vc2.f7895a);
                                    parcelH8.recycle();
                                    Parcel parcelH9 = jdVar.h0(4, jdVar.X());
                                    String string7 = parcelH9.readString();
                                    parcelH9.recycle();
                                    Bundle bundleP2 = jdVar.P1();
                                    Parcel parcelH10 = jdVar.h0(6, jdVar.X());
                                    String string8 = parcelH10.readString();
                                    parcelH10.recycle();
                                    View view4 = (View) ke0.n(jdVar.q());
                                    c.d.b.a.c.a aVarY = jdVar.y();
                                    Parcel parcelH11 = jdVar.h0(7, jdVar.X());
                                    String string9 = parcelH11.readString();
                                    parcelH11.recycle();
                                    l5 l5VarF = jdVar.f();
                                    ke0 ke0Var = new ke0();
                                    ke0Var.f5612a = 1;
                                    ke0Var.f5613b = je0VarO2;
                                    ke0Var.f5614c = f5VarP3;
                                    ke0Var.f5615d = view3;
                                    ke0Var.p("headline", string6);
                                    ke0Var.f5616e = arrayList2;
                                    ke0Var.p("body", string7);
                                    ke0Var.h = bundleP2;
                                    ke0Var.p("call_to_action", string8);
                                    ke0Var.l = view4;
                                    ke0Var.m = aVarY;
                                    ke0Var.p("advertiser", string9);
                                    ke0Var.p = l5VarF;
                                    ke0VarM = ke0Var;
                                } catch (RemoteException e3) {
                                    b.v.c.w1("Failed to get native ad from content ad mapper", e3);
                                    ke0VarM = null;
                                }
                            } else {
                                try {
                                    je0 je0VarO3 = ke0.o(jdVarB.T1(), null);
                                    f5 f5VarP4 = jdVarB.p2();
                                    View view5 = (View) ke0.n(jdVarB.z());
                                    jdVar = jdVarB;
                                    try {
                                        Parcel parcelH12 = jdVar.h0(2, jdVarB.X());
                                        String string10 = parcelH12.readString();
                                        parcelH12.recycle();
                                        Parcel parcelH13 = jdVar.h0(3, jdVar.X());
                                        ArrayList arrayList3 = parcelH13.readArrayList(vc2.f7895a);
                                        parcelH13.recycle();
                                        Parcel parcelH14 = jdVar.h0(4, jdVar.X());
                                        String string11 = parcelH14.readString();
                                        parcelH14.recycle();
                                        Bundle bundleP3 = jdVar.P1();
                                        Parcel parcelH15 = jdVar.h0(6, jdVar.X());
                                        String string12 = parcelH15.readString();
                                        parcelH15.recycle();
                                        View view6 = (View) ke0.n(jdVar.q());
                                        c.d.b.a.c.a aVarY2 = jdVar.y();
                                        l5 l5VarF2 = jdVar.f();
                                        Parcel parcelH16 = jdVar.h0(7, jdVar.X());
                                        String string13 = parcelH16.readString();
                                        parcelH16.recycle();
                                        ke0VarM = ke0.m(je0VarO3, f5VarP4, view5, string10, arrayList3, string11, bundleP3, string12, view6, aVarY2, null, null, -1.0d, l5VarF2, string13, 0.0f);
                                    } catch (RemoteException e4) {
                                        e = e4;
                                        b.v.c.w1("Failed to get native ad assets from content ad mapper", e);
                                        ke0VarM = null;
                                    }
                                } catch (RemoteException e5) {
                                    e = e5;
                                    jdVar = jdVarB;
                                }
                            }
                        } else {
                            try {
                                je0 je0VarO4 = ke0.o(idVarG0.T1(), null);
                                f5 f5VarP5 = idVarG0.p2();
                                View view7 = (View) ke0.n(idVarG0.q());
                                Parcel parcelH17 = idVarG0.h0(2, idVarG0.X());
                                String string14 = parcelH17.readString();
                                parcelH17.recycle();
                                Parcel parcelH18 = idVarG0.h0(3, idVarG0.X());
                                ArrayList arrayList4 = parcelH18.readArrayList(vc2.f7895a);
                                parcelH18.recycle();
                                Parcel parcelH19 = idVarG0.h0(4, idVarG0.X());
                                String string15 = parcelH19.readString();
                                parcelH19.recycle();
                                Bundle bundleP4 = idVarG0.P1();
                                Parcel parcelH20 = idVarG0.h0(6, idVarG0.X());
                                String string16 = parcelH20.readString();
                                parcelH20.recycle();
                                View view8 = (View) ke0.n(idVarG0.R2());
                                c.d.b.a.c.a aVarF4 = idVarG0.f3();
                                mdVar = mdVarA2;
                                try {
                                    Parcel parcelH21 = idVarG0.h0(8, idVarG0.X());
                                    String string17 = parcelH21.readString();
                                    parcelH21.recycle();
                                    Parcel parcelH22 = idVarG0.h0(9, idVarG0.X());
                                    String string18 = parcelH22.readString();
                                    parcelH22.recycle();
                                    Parcel parcelH23 = idVarG0.h0(7, idVarG0.X());
                                    double d3 = parcelH23.readDouble();
                                    parcelH23.recycle();
                                    l5 l5VarF3 = idVarG0.f();
                                    idVar = idVarG0;
                                    try {
                                        ke0 ke0Var2 = new ke0();
                                        jdVar2 = jdVarB;
                                        try {
                                            ke0Var2.f5612a = 2;
                                            ke0Var2.f5613b = je0VarO4;
                                            ke0Var2.f5614c = f5VarP5;
                                            ke0Var2.f5615d = view7;
                                            ke0Var2.p("headline", string14);
                                            ke0Var2.f5616e = arrayList4;
                                            ke0Var2.p("body", string15);
                                            ke0Var2.h = bundleP4;
                                            ke0Var2.p("call_to_action", string16);
                                            ke0Var2.l = view8;
                                            ke0Var2.m = aVarF4;
                                            ke0Var2.p("store", string17);
                                            ke0Var2.p("price", string18);
                                            ke0Var2.n = d3;
                                            ke0Var2.o = l5VarF3;
                                            ke0VarM = ke0Var2;
                                        } catch (RemoteException e6) {
                                            e = e6;
                                            b.v.c.w1("Failed to get native ad from app install ad mapper", e);
                                            ke0VarM = null;
                                        }
                                    } catch (RemoteException e7) {
                                        e = e7;
                                        jdVar2 = jdVarB;
                                        b.v.c.w1("Failed to get native ad from app install ad mapper", e);
                                        ke0VarM = null;
                                        hg1Var2 = hg1Var;
                                        jdVar = jdVar2;
                                        if (!hg1Var2.f4988a.f4324a.g.contains(Integer.toString(ke0VarM.r()))) {
                                            throw new yy0(1, "No corresponding native ad listener");
                                        }
                                        me0 me0VarD = this.f4440b.d(new m10(hg1Var2, wf1Var, kv0Var.f5729a), new we0(ke0VarM), new jg0(jdVar, idVar, mdVar));
                                        ex0Var = (ex0) kv0Var.f5731c;
                                        k01VarF = me0VarD.f();
                                        synchronized (ex0Var) {
                                            ex0Var.f4434b = k01VarF;
                                            me0VarD.a().E0(new uw((zg1) kv0Var.f5730b), this.f4441c);
                                            return me0VarD.h();
                                        }
                                    }
                                } catch (RemoteException e8) {
                                    e = e8;
                                    idVar = idVarG0;
                                }
                            } catch (RemoteException e9) {
                                e = e9;
                                idVar = idVarG0;
                                jdVar2 = jdVarB;
                                mdVar = mdVarA2;
                            }
                            hg1Var2 = hg1Var;
                            jdVar = jdVar2;
                        }
                        if (!hg1Var2.f4988a.f4324a.g.contains(Integer.toString(ke0VarM.r()))) {
                            throw new yy0(1, "No corresponding native ad listener");
                        }
                        me0 me0VarD2 = this.f4440b.d(new m10(hg1Var2, wf1Var, kv0Var.f5729a), new we0(ke0VarM), new jg0(jdVar, idVar, mdVar));
                        ex0Var = (ex0) kv0Var.f5731c;
                        k01VarF = me0VarD2.f();
                        synchronized (ex0Var) {
                            ex0Var.f4434b = k01VarF;
                        }
                        me0VarD2.a().E0(new uw((zg1) kv0Var.f5730b), this.f4441c);
                        return me0VarD2.h();
                    }
                    ke0VarM = ke0.l(mdVarA2);
                    hg1Var2 = hg1Var;
                    idVar = idVarG0;
                    jdVar = jdVarB;
                    mdVar = mdVarA2;
                    if (!hg1Var2.f4988a.f4324a.g.contains(Integer.toString(ke0VarM.r()))) {
                        throw new yy0(1, "No corresponding native ad listener");
                    }
                    me0 me0VarD3 = this.f4440b.d(new m10(hg1Var2, wf1Var, kv0Var.f5729a), new we0(ke0VarM), new jg0(jdVar, idVar, mdVar));
                    ex0Var = (ex0) kv0Var.f5731c;
                    k01VarF = me0VarD3.f();
                    synchronized (ex0Var) {
                        ex0Var.f4434b = k01VarF;
                        me0VarD3.a().E0(new uw((zg1) kv0Var.f5730b), this.f4441c);
                        return me0VarD3.h();
                    }
                } catch (Throwable th) {
                    throw new qg1(th);
                }
            } catch (Throwable th2) {
                throw new qg1(th2);
            }
        } catch (Throwable th3) {
            throw new qg1(th3);
        }
    }
}
