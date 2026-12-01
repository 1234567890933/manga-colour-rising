package c.d.b.a.a;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import c.d.b.a.e.a.i1;
import c.d.b.a.e.a.j1;
import c.d.b.a.e.a.t;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.x0;
import c.d.b.a.e.a.x1;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1 f2973b;

    public j(@RecentlyNonNull Context context, int i) {
        super(context);
        this.f2973b = new j1(this, i);
    }

    @RecentlyNonNull
    public c getAdListener() {
        return this.f2973b.f;
    }

    @RecentlyNullable
    public f getAdSize() {
        return this.f2973b.b();
    }

    @RecentlyNonNull
    public String getAdUnitId() {
        return this.f2973b.c();
    }

    @RecentlyNullable
    public n getOnPaidEventListener() {
        return this.f2973b.o;
    }

    @RecentlyNullable
    public p getResponseInfo() {
        x0 x0VarO;
        j1 j1Var = this.f2973b;
        Objects.requireNonNull(j1Var);
        try {
            t tVar = j1Var.i;
            x0VarO = tVar != null ? tVar.o() : null;
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
        if (x0VarO != null) {
            return new p(x0VarO);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        f adSize;
        int iA;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e2) {
                b.v.c.p1("Unable to retrieve ad size.", e2);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int iB = adSize.b(context);
                iA = adSize.a(context);
                measuredWidth = iB;
            } else {
                iA = 0;
            }
        } else {
            measureChild(childAt, i, i2);
            measuredWidth = childAt.getMeasuredWidth();
            iA = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(iA, getSuggestedMinimumHeight()), i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(@RecentlyNonNull c cVar) {
        j1 j1Var = this.f2973b;
        j1Var.f = cVar;
        i1 i1Var = j1Var.f5299d;
        synchronized (i1Var.f5106a) {
            i1Var.f5107b = cVar;
        }
        if (cVar == 0) {
            this.f2973b.d(null);
            return;
        }
        if (cVar instanceof tr2) {
            this.f2973b.d((tr2) cVar);
        }
        if (cVar instanceof c.d.b.a.a.s.c) {
            this.f2973b.f((c.d.b.a.a.s.c) cVar);
        }
    }

    public void setAdSize(@RecentlyNonNull f fVar) {
        j1 j1Var = this.f2973b;
        f[] fVarArr = {fVar};
        if (j1Var.g != null) {
            throw new IllegalStateException("The ad size can only be set once on AdView.");
        }
        j1Var.e(fVarArr);
    }

    public void setAdUnitId(@RecentlyNonNull String str) {
        j1 j1Var = this.f2973b;
        if (j1Var.k != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
        }
        j1Var.k = str;
    }

    public void setOnPaidEventListener(n nVar) {
        j1 j1Var = this.f2973b;
        Objects.requireNonNull(j1Var);
        try {
            j1Var.o = nVar;
            t tVar = j1Var.i;
            if (tVar != null) {
                tVar.o0(new x1(nVar));
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#008 Must be called on the main UI thread.", e2);
        }
    }
}
