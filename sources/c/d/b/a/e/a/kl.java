package c.d.b.a.e.a;

import android.graphics.Point;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import c.d.b.a.e.a.b82;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ha2;
import c.d.b.a.e.a.hu0;
import c.d.b.a.e.a.tp1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class kl extends uc2 implements ll {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5667b = 0;

    public kl() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        ct1 ct1VarS;
        String str = "";
        gl elVar = null;
        switch (i) {
            case 1:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                pl plVar = (pl) vc2.a(parcel, pl.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    elVar = iInterfaceQueryLocalInterface instanceof gl ? (gl) iInterfaceQueryLocalInterface : new el(strongBinder);
                }
                ((c.d.b.a.a.z.a.r) this).O1(aVarH0, plVar, elVar);
                parcel2.writeNoException();
                return true;
            case 2:
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                c.d.b.a.a.z.a.r rVar = (c.d.b.a.a.z.a.r) this;
                if (((Boolean) ct2.j.f.a(w2.p4)).booleanValue()) {
                    MotionEvent motionEvent = (MotionEvent) c.d.b.a.c.b.J1(aVarH1);
                    dh dhVar = rVar.j;
                    rVar.k = b.v.c.r1(motionEvent, dhVar != null ? dhVar.f4107b : null);
                    if (motionEvent.getAction() == 0) {
                        rVar.l = rVar.k;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    Point point = rVar.k;
                    motionEventObtain.setLocation(point.x, point.y);
                    rVar.f3235e.f4733b.g(motionEventObtain);
                    motionEventObtain.recycle();
                }
                parcel2.writeNoException();
                return true;
            case 3:
                c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
            case 4:
                c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                parcel2.writeNoException();
                vc2.d(parcel2, null);
                return true;
            case 5:
                final ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                final c.d.b.a.c.a aVarH2 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                zg zgVarD3 = yg.D3(parcel.readStrongBinder());
                final c.d.b.a.a.z.a.r rVar2 = (c.d.b.a.a.z.a.r) this;
                if (!((Boolean) ct2.j.f.a(w2.p4)).booleanValue()) {
                    try {
                        zgVarD3.E("The updating URL feature is not enabled.");
                    } catch (RemoteException e2) {
                        b.v.c.p1("", e2);
                    }
                    break;
                } else {
                    ct1 ct1VarD = rVar2.h.d(new Callable(rVar2, arrayListCreateTypedArrayList, aVarH2) { // from class: c.d.b.a.a.z.a.e

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final r f3212a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final List f3213b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final c.d.b.a.c.a f3214c;

                        {
                            this.f3212a = rVar2;
                            this.f3213b = arrayListCreateTypedArrayList;
                            this.f3214c = aVarH2;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() throws Exception {
                            r rVar3 = this.f3212a;
                            List<Uri> list = this.f3213b;
                            c.d.b.a.c.a aVar = this.f3214c;
                            b82 b82Var = rVar3.f3235e.f4733b;
                            String strF = b82Var != null ? b82Var.f(rVar3.f3234d, (View) c.d.b.a.c.b.J1(aVar), null) : "";
                            if (TextUtils.isEmpty(strF)) {
                                throw new Exception("Failed to get view signals.");
                            }
                            ArrayList arrayList = new ArrayList();
                            for (Uri uriF3 : list) {
                                if (r.D3(uriF3, r.p, r.q)) {
                                    uriF3 = r.F3(uriF3, "ms", strF);
                                } else {
                                    String strValueOf = String.valueOf(uriF3);
                                    StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
                                    sb.append("Not a Google URL: ");
                                    sb.append(strValueOf);
                                    b.v.c.t1(sb.toString());
                                }
                                arrayList.add(uriF3);
                            }
                            if (arrayList.isEmpty()) {
                                throw new Exception("Empty impression URLs result.");
                            }
                            return arrayList;
                        }
                    });
                    if (rVar2.q()) {
                        ct1VarD = hu0.s(ct1VarD, new is1(rVar2) { // from class: c.d.b.a.a.z.a.f

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final r f3215a;

                            {
                                this.f3215a = rVar2;
                            }

                            @Override // c.d.b.a.e.a.is1
                            public final ct1 a(Object obj) {
                                final r rVar3 = this.f3215a;
                                final ArrayList arrayList = (ArrayList) obj;
                                return hu0.t(rVar3.E3("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new tp1(rVar3, arrayList) { // from class: c.d.b.a.a.z.a.i

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final List f3220a;

                                    {
                                        this.f3220a = arrayList;
                                    }

                                    @Override // c.d.b.a.e.a.tp1
                                    public final Object a(Object obj2) {
                                        List<Uri> list = this.f3220a;
                                        String str2 = (String) obj2;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Uri uriF3 : list) {
                                            if (r.D3(uriF3, r.p, r.q) && !TextUtils.isEmpty(str2)) {
                                                uriF3 = r.F3(uriF3, "nas", str2);
                                            }
                                            arrayList2.add(uriF3);
                                        }
                                        return arrayList2;
                                    }
                                }, rVar3.h);
                            }
                        }, rVar2.h);
                    } else {
                        b.v.c.s1("Asset view map is empty.");
                    }
                    ct1VarD.d(new vs1(ct1VarD, new c.d.b.a.a.z.a.p(zgVarD3)), rVar2.f3233c.f());
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                final c.d.b.a.c.a aVarH3 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                zg zgVarD4 = yg.D3(parcel.readStrongBinder());
                final c.d.b.a.a.z.a.r rVar3 = (c.d.b.a.a.z.a.r) this;
                try {
                    if (!((Boolean) ct2.j.f.a(w2.p4)).booleanValue()) {
                        zgVarD4.E("The updating URL feature is not enabled.");
                        str = str;
                    } else if (arrayListCreateTypedArrayList2.size() != 1) {
                        zgVarD4.E("There should be only 1 click URL.");
                        str = str;
                    } else {
                        final Uri uri = (Uri) arrayListCreateTypedArrayList2.get(0);
                        if (c.d.b.a.a.z.a.r.D3(uri, c.d.b.a.a.z.a.r.n, c.d.b.a.a.z.a.r.o)) {
                            ct1 ct1VarD2 = rVar3.h.d(new Callable(rVar3, uri, aVarH3) { // from class: c.d.b.a.a.z.a.g

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final r f3216a;

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final Uri f3217b;

                                /* JADX INFO: renamed from: c, reason: collision with root package name */
                                public final c.d.b.a.c.a f3218c;

                                {
                                    this.f3216a = rVar3;
                                    this.f3217b = uri;
                                    this.f3218c = aVarH3;
                                }

                                @Override // java.util.concurrent.Callable
                                public final Object call() throws Exception {
                                    r rVar4 = this.f3216a;
                                    Uri uriB = this.f3217b;
                                    c.d.b.a.c.a aVar = this.f3218c;
                                    Objects.requireNonNull(rVar4);
                                    try {
                                        uriB = rVar4.f3235e.b(uriB, rVar4.f3234d, (View) c.d.b.a.c.b.J1(aVar), null);
                                    } catch (ha2 e3) {
                                        b.v.c.w1("", e3);
                                    }
                                    if (uriB.getQueryParameter("ms") != null) {
                                        return uriB;
                                    }
                                    throw new Exception("Failed to append spam signals to click url.");
                                }
                            });
                            if (rVar3.q()) {
                                ct1VarS = hu0.s(ct1VarD2, new is1(rVar3) { // from class: c.d.b.a.a.z.a.h

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final r f3219a;

                                    {
                                        this.f3219a = rVar3;
                                    }

                                    @Override // c.d.b.a.e.a.is1
                                    public final ct1 a(Object obj) {
                                        final r rVar4 = this.f3219a;
                                        final Uri uri2 = (Uri) obj;
                                        return hu0.t(rVar4.E3("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new tp1(rVar4, uri2) { // from class: c.d.b.a.a.z.a.j

                                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                                            public final Uri f3221a;

                                            {
                                                this.f3221a = uri2;
                                            }

                                            @Override // c.d.b.a.e.a.tp1
                                            public final Object a(Object obj2) {
                                                Uri uri3 = this.f3221a;
                                                String str2 = (String) obj2;
                                                return !TextUtils.isEmpty(str2) ? r.F3(uri3, "nas", str2) : uri3;
                                            }
                                        }, rVar4.h);
                                    }
                                }, rVar3.h);
                            } else {
                                b.v.c.s1("Asset view map is empty.");
                                ct1VarS = ct1VarD2;
                            }
                            c.d.b.a.a.z.a.q qVar = new c.d.b.a.a.z.a.q(zgVarD4);
                            Executor executorF = rVar3.f3233c.f();
                            vs1 vs1Var = new vs1(ct1VarS, qVar);
                            ct1VarS.d(vs1Var, executorF);
                            str = vs1Var;
                        } else {
                            String strValueOf = String.valueOf(uri);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
                            sb.append("Not a Google URL: ");
                            sb.append(strValueOf);
                            b.v.c.t1(sb.toString());
                            zgVarD4.I2(arrayListCreateTypedArrayList2);
                            str = str;
                        }
                    }
                    break;
                } catch (RemoteException e3) {
                    b.v.c.p1(str, e3);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                dh dhVar2 = (dh) vc2.a(parcel, dh.CREATOR);
                c.d.b.a.a.z.a.r rVar4 = (c.d.b.a.a.z.a.r) this;
                rVar4.j = dhVar2;
                rVar4.g.a(1);
                parcel2.writeNoException();
                return true;
            case 8:
                c.d.b.a.c.a aVarH4 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                c.d.b.a.a.z.a.r rVar5 = (c.d.b.a.a.z.a.r) this;
                if (((Boolean) ct2.j.f.a(w2.v5)).booleanValue()) {
                    WebView webView = (WebView) c.d.b.a.c.b.J1(aVarH4);
                    if (webView == null) {
                        b.v.c.n1("The webView cannot be null.");
                    } else if (rVar5.m.contains(webView)) {
                        b.v.c.s1("This webview has already been registered.");
                    } else {
                        rVar5.m.add(webView);
                        webView.addJavascriptInterface(new c.d.b.a.a.z.a.a(webView), "gmaSdk");
                    }
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
