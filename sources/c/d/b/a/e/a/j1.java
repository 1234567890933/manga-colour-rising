package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uc f5296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gs2 f5297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.b.a.a.q f5298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i1 f5299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public tr2 f5300e;
    public c.d.b.a.a.c f;
    public c.d.b.a.a.f[] g;
    public c.d.b.a.a.s.c h;
    public t i;
    public c.d.b.a.a.r j;
    public String k;
    public final ViewGroup l;
    public int m;
    public boolean n;
    public c.d.b.a.a.n o;

    public j1(ViewGroup viewGroup, int i) {
        gs2 gs2Var = gs2.f4851a;
        this.f5296a = new uc();
        this.f5298c = new c.d.b.a.a.q();
        this.f5299d = new i1(this);
        this.l = viewGroup;
        this.f5297b = gs2Var;
        this.i = null;
        new AtomicBoolean(false);
        this.m = i;
    }

    public static hs2 a(Context context, c.d.b.a.a.f[] fVarArr, int i) {
        for (c.d.b.a.a.f fVar : fVarArr) {
            if (fVar.equals(c.d.b.a.a.f.p)) {
                return hs2.u();
            }
        }
        hs2 hs2Var = new hs2(context, fVarArr);
        hs2Var.k = i == 1;
        return hs2Var;
    }

    public final c.d.b.a.a.f b() {
        hs2 hs2VarP;
        try {
            t tVar = this.i;
            if (tVar != null && (hs2VarP = tVar.p()) != null) {
                return new c.d.b.a.a.f(hs2VarP.f, hs2VarP.f5074c, hs2VarP.f5073b);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
        c.d.b.a.a.f[] fVarArr = this.g;
        if (fVarArr != null) {
            return fVarArr[0];
        }
        return null;
    }

    public final String c() {
        t tVar;
        if (this.k == null && (tVar = this.i) != null) {
            try {
                this.k = tVar.q();
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
        return this.k;
    }

    public final void d(tr2 tr2Var) {
        try {
            this.f5300e = tr2Var;
            t tVar = this.i;
            if (tVar != null) {
                tVar.r2(tr2Var != null ? new ur2(tr2Var) : null);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void e(c.d.b.a.a.f... fVarArr) {
        this.g = fVarArr;
        try {
            t tVar = this.i;
            if (tVar != null) {
                tVar.E2(a(this.l.getContext(), this.g, this.m));
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
        this.l.requestLayout();
    }

    public final void f(c.d.b.a.a.s.c cVar) {
        try {
            this.h = cVar;
            t tVar = this.i;
            if (tVar != null) {
                tVar.s3(cVar != null ? new ul2(cVar) : null);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
