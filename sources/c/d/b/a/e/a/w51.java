package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class w51 implements o81<x51> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f8089a;

    public w51(Context context, dt1 dt1Var) {
        this.f8089a = dt1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<x51> zza() {
        return this.f8089a.d(new Callable(this) { // from class: c.d.b.a.e.a.v51
            @Override // java.util.concurrent.Callable
            public final Object call() {
                vl2 vl2Var;
                List<vl2> list;
                String str;
                String strI;
                String str2;
                String str3;
                c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
                gm2 gm2VarD = ((c.d.b.a.a.v.b.y0) uVar.g.e()).d();
                Bundle bundle = null;
                if (gm2VarD != null && (!((c.d.b.a.a.v.b.y0) uVar.g.e()).e() || !((c.d.b.a.a.v.b.y0) uVar.g.e()).g())) {
                    int i = 0;
                    if (gm2VarD.f4812c) {
                        synchronized (gm2VarD.f4813d) {
                            gm2VarD.f4812c = false;
                            gm2VarD.f4813d.notifyAll();
                            b.v.c.h1("ContentFetchThread: wakeup");
                        }
                    }
                    wl2 wl2Var = gm2VarD.f4814e;
                    boolean z = gm2VarD.q;
                    synchronized (wl2Var.f8184a) {
                        if (wl2Var.f8186c.size() == 0) {
                            b.v.c.h1("Queue empty");
                            vl2Var = null;
                        } else {
                            if (wl2Var.f8186c.size() >= 2) {
                                vl2Var = null;
                                int i2 = Integer.MIN_VALUE;
                                int i3 = 0;
                                for (vl2 vl2Var2 : wl2Var.f8186c) {
                                    int i4 = vl2Var2.n;
                                    if (i4 > i2) {
                                        i = i3;
                                    }
                                    int i5 = i4 > i2 ? i4 : i2;
                                    if (i4 > i2) {
                                        vl2Var = vl2Var2;
                                    }
                                    i3++;
                                    i2 = i5;
                                }
                                list = wl2Var.f8186c;
                            } else {
                                vl2Var = wl2Var.f8186c.get(0);
                                if (z) {
                                    list = wl2Var.f8186c;
                                } else {
                                    synchronized (vl2Var.g) {
                                        vl2Var.n -= 100;
                                    }
                                }
                            }
                            list.remove(i);
                        }
                    }
                    if (vl2Var != null) {
                        str2 = vl2Var.o;
                        str3 = vl2Var.p;
                        strI = vl2Var.q;
                        if (str2 != null) {
                            ((c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e()).f(str2);
                        }
                        if (strI != null) {
                            ((c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e()).h(strI);
                        }
                    } else {
                        c.d.b.a.a.v.u uVar2 = c.d.b.a.a.v.u.B;
                        c.d.b.a.a.v.b.y0 y0Var = (c.d.b.a.a.v.b.y0) uVar2.g.e();
                        y0Var.a();
                        synchronized (y0Var.f3142a) {
                            str = y0Var.i;
                        }
                        strI = ((c.d.b.a.a.v.b.y0) uVar2.g.e()).i();
                        str2 = str;
                        str3 = null;
                    }
                    Bundle bundle2 = new Bundle(1);
                    c.d.b.a.a.v.u uVar3 = c.d.b.a.a.v.u.B;
                    if (!((c.d.b.a.a.v.b.y0) uVar3.g.e()).g()) {
                        if (strI == null || TextUtils.isEmpty(strI)) {
                            bundle2.putString("v_fp_vertical", "no_hash");
                        } else {
                            bundle2.putString("v_fp_vertical", strI);
                        }
                    }
                    if (str2 != null && !((c.d.b.a.a.v.b.y0) uVar3.g.e()).e()) {
                        bundle2.putString("fingerprint", str2);
                        if (!str2.equals(str3)) {
                            bundle2.putString("v_fp", str3);
                        }
                    }
                    if (!bundle2.isEmpty()) {
                        bundle = bundle2;
                    }
                }
                return new x51(bundle);
            }
        });
    }
}
