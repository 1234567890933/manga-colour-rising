package c.d.b.a.a.s;

import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import c.d.b.a.a.f;
import c.d.b.a.a.j;
import c.d.b.a.a.q;
import c.d.b.a.a.r;
import c.d.b.a.e.a.d2;
import c.d.b.a.e.a.j1;
import c.d.b.a.e.a.t;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {
    @RecentlyNullable
    public f[] getAdSizes() {
        return this.f2973b.g;
    }

    @RecentlyNullable
    public c getAppEventListener() {
        return this.f2973b.h;
    }

    @RecentlyNonNull
    public q getVideoController() {
        return this.f2973b.f5298c;
    }

    @RecentlyNullable
    public r getVideoOptions() {
        return this.f2973b.j;
    }

    public void setAdSizes(@RecentlyNonNull f... fVarArr) {
        if (fVarArr == null || fVarArr.length <= 0) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.f2973b.e(fVarArr);
    }

    public void setAppEventListener(c cVar) {
        this.f2973b.f(cVar);
    }

    public void setManualImpressionsEnabled(boolean z) {
        j1 j1Var = this.f2973b;
        j1Var.n = z;
        try {
            t tVar = j1Var.i;
            if (tVar != null) {
                tVar.f1(z);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public void setVideoOptions(@RecentlyNonNull r rVar) {
        j1 j1Var = this.f2973b;
        j1Var.j = rVar;
        try {
            t tVar = j1Var.i;
            if (tVar != null) {
                tVar.T0(rVar == null ? null : new d2(rVar));
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
