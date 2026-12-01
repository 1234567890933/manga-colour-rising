package c.d.a.d;

import android.os.Bundle;
import android.os.RemoteException;
import c.d.b.a.a.q;
import c.d.b.a.a.t.g;
import c.d.b.a.e.a.b7;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<c.d.b.a.a.t.c> f2938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.d.b.a.a.t.c f2940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2941e;
    public String f;
    public Double g;
    public String h;
    public String i;
    public q j;
    public Object k;
    public Bundle l = new Bundle();
    public boolean m;
    public boolean n;

    public h(g gVar) {
        String strC;
        String strG;
        String strI;
        String strH;
        Double dValueOf;
        String strK;
        String strM;
        b7 b7Var = (b7) gVar;
        Objects.requireNonNull(b7Var);
        Object objJ1 = null;
        try {
            strC = b7Var.f3645a.c();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            strC = null;
        }
        this.f2937a = strC;
        this.f2938b = b7Var.f3646b;
        try {
            strG = b7Var.f3645a.g();
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
            strG = null;
        }
        this.f2939c = strG;
        this.f2940d = b7Var.f3647c;
        try {
            strI = b7Var.f3645a.i();
        } catch (RemoteException e4) {
            b.v.c.p1("", e4);
            strI = null;
        }
        this.f2941e = strI;
        try {
            strH = b7Var.f3645a.h();
        } catch (RemoteException e5) {
            b.v.c.p1("", e5);
            strH = null;
        }
        this.f = strH;
        try {
            double dJ = b7Var.f3645a.j();
            dValueOf = dJ == -1.0d ? null : Double.valueOf(dJ);
        } catch (RemoteException e6) {
            b.v.c.p1("", e6);
        }
        this.g = dValueOf;
        try {
            strK = b7Var.f3645a.k();
        } catch (RemoteException e7) {
            b.v.c.p1("", e7);
            strK = null;
        }
        this.h = strK;
        try {
            strM = b7Var.f3645a.m();
        } catch (RemoteException e8) {
            b.v.c.p1("", e8);
            strM = null;
        }
        this.i = strM;
        try {
            c.d.b.a.c.a aVarY = b7Var.f3645a.y();
            if (aVarY != null) {
                objJ1 = c.d.b.a.c.b.J1(aVarY);
            }
        } catch (RemoteException e9) {
            b.v.c.p1("", e9);
        }
        this.k = objJ1;
        this.m = true;
        this.n = true;
        try {
            if (b7Var.f3645a.p() != null) {
                b7Var.f3648d.c(b7Var.f3645a.p());
            }
        } catch (RemoteException e10) {
            b.v.c.p1("Exception occurred while getting video controller", e10);
        }
        this.j = b7Var.f3648d;
    }
}
