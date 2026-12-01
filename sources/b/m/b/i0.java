package b.m.b;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import b.p.d;
import b.p.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f1721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f1722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f1723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1724d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1725e = -1;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f1726b;

        public a(i0 i0Var, View view) {
            this.f1726b = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f1726b.removeOnAttachStateChangeListener(this);
            View view2 = this.f1726b;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            view2.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public i0(b0 b0Var, j0 j0Var, m mVar) {
        this.f1721a = b0Var;
        this.f1722b = j0Var;
        this.f1723c = mVar;
    }

    public i0(b0 b0Var, j0 j0Var, m mVar, h0 h0Var) {
        this.f1721a = b0Var;
        this.f1722b = j0Var;
        this.f1723c = mVar;
        mVar.f1753d = null;
        mVar.f1754e = null;
        mVar.r = 0;
        mVar.o = false;
        mVar.l = false;
        m mVar2 = mVar.h;
        mVar.i = mVar2 != null ? mVar2.f : null;
        mVar.h = null;
        Bundle bundle = h0Var.n;
        mVar.f1752c = bundle == null ? new Bundle() : bundle;
    }

    public i0(b0 b0Var, j0 j0Var, ClassLoader classLoader, y yVar, h0 h0Var) {
        this.f1721a = b0Var;
        this.f1722b = j0Var;
        m mVarA = yVar.a(classLoader, h0Var.f1714b);
        this.f1723c = mVarA;
        Bundle bundle = h0Var.k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        mVarA.r0(h0Var.k);
        mVarA.f = h0Var.f1715c;
        mVarA.n = h0Var.f1716d;
        mVarA.p = true;
        mVarA.w = h0Var.f1717e;
        mVarA.x = h0Var.f;
        mVarA.y = h0Var.g;
        mVarA.B = h0Var.h;
        mVarA.m = h0Var.i;
        mVarA.A = h0Var.j;
        mVarA.z = h0Var.l;
        mVarA.N = b.p.d.b.values()[h0Var.m];
        Bundle bundle2 = h0Var.n;
        mVarA.f1752c = bundle2 == null ? new Bundle() : bundle2;
        if (c0.N(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + mVarA);
        }
    }

    public void a() {
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("moveto ACTIVITY_CREATED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        Bundle bundle = mVar.f1752c;
        mVar.u.U();
        mVar.f1751b = 3;
        mVar.D = false;
        mVar.G();
        if (!mVar.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar, " did not call through to super.onActivityCreated()"));
        }
        if (c0.N(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + mVar);
        }
        View view = mVar.F;
        if (view != null) {
            Bundle bundle2 = mVar.f1752c;
            SparseArray<Parcelable> sparseArray = mVar.f1753d;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                mVar.f1753d = null;
            }
            if (mVar.F != null) {
                mVar.P.f1828d.a(mVar.f1754e);
                mVar.f1754e = null;
            }
            mVar.D = false;
            mVar.h0(bundle2);
            if (!mVar.D) {
                throw new a1(c.a.a.a.a.c("Fragment ", mVar, " did not call through to super.onViewStateRestored()"));
            }
            if (mVar.F != null) {
                mVar.P.c(b.p.d.a.ON_CREATE);
            }
        }
        mVar.f1752c = null;
        c0 c0Var = mVar.u;
        c0Var.B = false;
        c0Var.C = false;
        c0Var.J.g = false;
        c0Var.w(4);
        b0 b0Var = this.f1721a;
        m mVar2 = this.f1723c;
        b0Var.a(mVar2, mVar2.f1752c, false);
    }

    public void b() {
        View view;
        View view2;
        j0 j0Var = this.f1722b;
        m mVar = this.f1723c;
        Objects.requireNonNull(j0Var);
        ViewGroup viewGroup = mVar.E;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = j0Var.f1728a.indexOf(mVar);
            for (int i = iIndexOf - 1; i >= 0; i--) {
                m mVar2 = j0Var.f1728a.get(i);
                if (mVar2.E == viewGroup && (view2 = mVar2.F) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= j0Var.f1728a.size()) {
                    break;
                }
                m mVar3 = j0Var.f1728a.get(iIndexOf);
                if (mVar3.E == viewGroup && (view = mVar3.F) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        m mVar4 = this.f1723c;
        mVar4.E.addView(mVar4.F, iIndexOfChild);
    }

    public void c() {
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("moveto ATTACHED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        m mVar2 = mVar.h;
        i0 i0VarH = null;
        if (mVar2 != null) {
            i0 i0VarH2 = this.f1722b.h(mVar2.f);
            if (i0VarH2 == null) {
                StringBuilder sbJ2 = c.a.a.a.a.j("Fragment ");
                sbJ2.append(this.f1723c);
                sbJ2.append(" declared target fragment ");
                sbJ2.append(this.f1723c.h);
                sbJ2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sbJ2.toString());
            }
            m mVar3 = this.f1723c;
            mVar3.i = mVar3.h.f;
            mVar3.h = null;
            i0VarH = i0VarH2;
        } else {
            String str = mVar.i;
            if (str != null && (i0VarH = this.f1722b.h(str)) == null) {
                StringBuilder sbJ3 = c.a.a.a.a.j("Fragment ");
                sbJ3.append(this.f1723c);
                sbJ3.append(" declared target fragment ");
                throw new IllegalStateException(c.a.a.a.a.f(sbJ3, this.f1723c.i, " that does not belong to this FragmentManager!"));
            }
        }
        if (i0VarH != null) {
            i0VarH.k();
        }
        m mVar4 = this.f1723c;
        c0 c0Var = mVar4.s;
        mVar4.t = c0Var.q;
        mVar4.v = c0Var.s;
        this.f1721a.g(mVar4, false);
        m mVar5 = this.f1723c;
        Iterator<m.d> it = mVar5.S.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        mVar5.S.clear();
        mVar5.u.b(mVar5.t, mVar5.c(), mVar5);
        mVar5.f1751b = 0;
        mVar5.D = false;
        mVar5.J(mVar5.t.f1857c);
        if (!mVar5.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar5, " did not call through to super.onAttach()"));
        }
        c0 c0Var2 = mVar5.s;
        Iterator<g0> it2 = c0Var2.o.iterator();
        while (it2.hasNext()) {
            it2.next().c(c0Var2, mVar5);
        }
        c0 c0Var3 = mVar5.u;
        c0Var3.B = false;
        c0Var3.C = false;
        c0Var3.J.g = false;
        c0Var3.w(0);
        this.f1721a.b(this.f1723c, false);
    }

    public int d() {
        y0.d next;
        y0.d.b bVar;
        m mVar = this.f1723c;
        if (mVar.s == null) {
            return mVar.f1751b;
        }
        int iMin = this.f1725e;
        int iOrdinal = mVar.N.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        m mVar2 = this.f1723c;
        if (mVar2.n) {
            if (mVar2.o) {
                iMin = Math.max(this.f1725e, 2);
                View view = this.f1723c.F;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1725e < 4 ? Math.min(iMin, mVar2.f1751b) : Math.min(iMin, 1);
            }
        }
        if (!this.f1723c.l) {
            iMin = Math.min(iMin, 1);
        }
        m mVar3 = this.f1723c;
        ViewGroup viewGroup = mVar3.E;
        y0.d.b bVar2 = null;
        if (viewGroup != null) {
            y0 y0VarG = y0.g(viewGroup, mVar3.t().L());
            Objects.requireNonNull(y0VarG);
            y0.d dVarD = y0VarG.d(this.f1723c);
            if (dVarD != null) {
                bVar = dVarD.f1843b;
            } else {
                m mVar4 = this.f1723c;
                Iterator<y0.d> it = y0VarG.f1835c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.f1844c.equals(mVar4) && !next.f) {
                        break;
                    }
                }
                if (next != null) {
                    bVar = next.f1843b;
                }
            }
            bVar2 = bVar;
        }
        if (bVar2 == y0.d.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVar2 == y0.d.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            m mVar5 = this.f1723c;
            if (mVar5.m) {
                iMin = mVar5.D() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        m mVar6 = this.f1723c;
        if (mVar6.G && mVar6.f1751b < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (c0.N(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f1723c);
        }
        return iMin;
    }

    public void e() {
        Parcelable parcelable;
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("moveto CREATED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        if (mVar.M) {
            Bundle bundle = mVar.f1752c;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                mVar.u.Z(parcelable);
                mVar.u.m();
            }
            this.f1723c.f1751b = 1;
            return;
        }
        this.f1721a.h(mVar, mVar.f1752c, false);
        final m mVar2 = this.f1723c;
        Bundle bundle2 = mVar2.f1752c;
        mVar2.u.U();
        mVar2.f1751b = 1;
        mVar2.D = false;
        mVar2.O.a(new b.p.e() { // from class: androidx.fragment.app.Fragment$5
            @Override // b.p.e
            public void d(g gVar, d.a aVar) {
                View view;
                if (aVar != d.a.ON_STOP || (view = mVar2.F) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        mVar2.R.a(bundle2);
        mVar2.M(bundle2);
        mVar2.M = true;
        if (!mVar2.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar2, " did not call through to super.onCreate()"));
        }
        mVar2.O.d(b.p.d.a.ON_CREATE);
        b0 b0Var = this.f1721a;
        m mVar3 = this.f1723c;
        b0Var.c(mVar3, mVar3.f1752c, false);
    }

    public void f() {
        String resourceName;
        if (this.f1723c.n) {
            return;
        }
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("moveto CREATE_VIEW: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        LayoutInflater layoutInflaterT = mVar.T(mVar.f1752c);
        mVar.L = layoutInflaterT;
        ViewGroup viewGroup = null;
        m mVar2 = this.f1723c;
        ViewGroup viewGroup2 = mVar2.E;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = mVar2.x;
            if (i != 0) {
                if (i == -1) {
                    StringBuilder sbJ2 = c.a.a.a.a.j("Cannot create fragment ");
                    sbJ2.append(this.f1723c);
                    sbJ2.append(" for a container view with no id");
                    throw new IllegalArgumentException(sbJ2.toString());
                }
                viewGroup = (ViewGroup) mVar2.s.r.e(i);
                if (viewGroup == null) {
                    m mVar3 = this.f1723c;
                    if (!mVar3.p) {
                        try {
                            resourceName = mVar3.y().getResourceName(this.f1723c.x);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        StringBuilder sbJ3 = c.a.a.a.a.j("No view found for id 0x");
                        sbJ3.append(Integer.toHexString(this.f1723c.x));
                        sbJ3.append(" (");
                        sbJ3.append(resourceName);
                        sbJ3.append(") for fragment ");
                        sbJ3.append(this.f1723c);
                        throw new IllegalArgumentException(sbJ3.toString());
                    }
                }
            }
        }
        m mVar4 = this.f1723c;
        mVar4.E = viewGroup;
        mVar4.i0(layoutInflaterT, viewGroup, mVar4.f1752c);
        View view = this.f1723c.F;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            m mVar5 = this.f1723c;
            mVar5.F.setTag(R.id.fragment_container_view_tag, mVar5);
            if (viewGroup != null) {
                b();
            }
            m mVar6 = this.f1723c;
            if (mVar6.z) {
                mVar6.F.setVisibility(8);
            }
            View view2 = this.f1723c.F;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (view2.isAttachedToWindow()) {
                this.f1723c.F.requestApplyInsets();
            } else {
                View view3 = this.f1723c.F;
                view3.addOnAttachStateChangeListener(new a(this, view3));
            }
            m mVar7 = this.f1723c;
            mVar7.g0();
            mVar7.u.w(2);
            b0 b0Var = this.f1721a;
            m mVar8 = this.f1723c;
            b0Var.m(mVar8, mVar8.F, mVar8.f1752c, false);
            int visibility = this.f1723c.F.getVisibility();
            this.f1723c.f().n = this.f1723c.F.getAlpha();
            m mVar9 = this.f1723c;
            if (mVar9.E != null && visibility == 0) {
                View viewFindFocus = mVar9.F.findFocus();
                if (viewFindFocus != null) {
                    this.f1723c.f().o = viewFindFocus;
                    if (c0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f1723c);
                    }
                }
                this.f1723c.F.setAlpha(0.0f);
            }
        }
        this.f1723c.f1751b = 2;
    }

    public void g() {
        m mVarD;
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("movefrom CREATED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        boolean zIsChangingConfigurations = true;
        boolean z = mVar.m && !mVar.D();
        if (!(z || this.f1722b.f1730c.c(this.f1723c))) {
            String str = this.f1723c.i;
            if (str != null && (mVarD = this.f1722b.d(str)) != null && mVarD.B) {
                this.f1723c.h = mVarD;
            }
            this.f1723c.f1751b = 0;
            return;
        }
        z<?> zVar = this.f1723c.t;
        if (zVar instanceof b.p.w) {
            zIsChangingConfigurations = this.f1722b.f1730c.f;
        } else {
            Context context = zVar.f1857c;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            f0 f0Var = this.f1722b.f1730c;
            m mVar2 = this.f1723c;
            Objects.requireNonNull(f0Var);
            if (c0.N(3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + mVar2);
            }
            f0 f0Var2 = f0Var.f1704c.get(mVar2.f);
            if (f0Var2 != null) {
                f0Var2.a();
                f0Var.f1704c.remove(mVar2.f);
            }
            b.p.v vVar = f0Var.f1705d.get(mVar2.f);
            if (vVar != null) {
                vVar.a();
                f0Var.f1705d.remove(mVar2.f);
            }
        }
        m mVar3 = this.f1723c;
        mVar3.u.o();
        mVar3.O.d(b.p.d.a.ON_DESTROY);
        mVar3.f1751b = 0;
        mVar3.D = false;
        mVar3.M = false;
        mVar3.Q();
        if (!mVar3.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar3, " did not call through to super.onDestroy()"));
        }
        this.f1721a.d(this.f1723c, false);
        for (i0 i0Var : (ArrayList) this.f1722b.f()) {
            if (i0Var != null) {
                m mVar4 = i0Var.f1723c;
                if (this.f1723c.f.equals(mVar4.i)) {
                    mVar4.h = this.f1723c;
                    mVar4.i = null;
                }
            }
        }
        m mVar5 = this.f1723c;
        String str2 = mVar5.i;
        if (str2 != null) {
            mVar5.h = this.f1722b.d(str2);
        }
        this.f1722b.k(this);
    }

    public void h() {
        View view;
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("movefrom CREATE_VIEW: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        ViewGroup viewGroup = mVar.E;
        if (viewGroup != null && (view = mVar.F) != null) {
            viewGroup.removeView(view);
        }
        this.f1723c.j0();
        this.f1721a.n(this.f1723c, false);
        m mVar2 = this.f1723c;
        mVar2.E = null;
        mVar2.F = null;
        mVar2.P = null;
        mVar2.Q.g(null);
        this.f1723c.o = false;
    }

    public void i() {
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("movefrom ATTACHED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        mVar.f1751b = -1;
        mVar.D = false;
        mVar.S();
        mVar.L = null;
        if (!mVar.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar, " did not call through to super.onDetach()"));
        }
        c0 c0Var = mVar.u;
        if (!c0Var.D) {
            c0Var.o();
            mVar.u = new d0();
        }
        this.f1721a.e(this.f1723c, false);
        m mVar2 = this.f1723c;
        mVar2.f1751b = -1;
        mVar2.t = null;
        mVar2.v = null;
        mVar2.s = null;
        if ((mVar2.m && !mVar2.D()) || this.f1722b.f1730c.c(this.f1723c)) {
            if (c0.N(3)) {
                StringBuilder sbJ2 = c.a.a.a.a.j("initState called for fragment: ");
                sbJ2.append(this.f1723c);
                Log.d("FragmentManager", sbJ2.toString());
            }
            m mVar3 = this.f1723c;
            Objects.requireNonNull(mVar3);
            mVar3.O = new b.p.h(mVar3);
            mVar3.R = new b.t.b(mVar3);
            mVar3.f = UUID.randomUUID().toString();
            mVar3.l = false;
            mVar3.m = false;
            mVar3.n = false;
            mVar3.o = false;
            mVar3.p = false;
            mVar3.r = 0;
            mVar3.s = null;
            mVar3.u = new d0();
            mVar3.t = null;
            mVar3.w = 0;
            mVar3.x = 0;
            mVar3.y = null;
            mVar3.z = false;
            mVar3.A = false;
        }
    }

    public void j() {
        m mVar = this.f1723c;
        if (mVar.n && mVar.o && !mVar.q) {
            if (c0.N(3)) {
                StringBuilder sbJ = c.a.a.a.a.j("moveto CREATE_VIEW: ");
                sbJ.append(this.f1723c);
                Log.d("FragmentManager", sbJ.toString());
            }
            m mVar2 = this.f1723c;
            LayoutInflater layoutInflaterT = mVar2.T(mVar2.f1752c);
            mVar2.L = layoutInflaterT;
            mVar2.i0(layoutInflaterT, null, this.f1723c.f1752c);
            View view = this.f1723c.F;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                m mVar3 = this.f1723c;
                mVar3.F.setTag(R.id.fragment_container_view_tag, mVar3);
                m mVar4 = this.f1723c;
                if (mVar4.z) {
                    mVar4.F.setVisibility(8);
                }
                m mVar5 = this.f1723c;
                mVar5.g0();
                mVar5.u.w(2);
                b0 b0Var = this.f1721a;
                m mVar6 = this.f1723c;
                b0Var.m(mVar6, mVar6.F, mVar6.f1752c, false);
                this.f1723c.f1751b = 2;
            }
        }
    }

    public void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        y0.d.b bVar = y0.d.b.NONE;
        if (this.f1724d) {
            if (c0.N(2)) {
                StringBuilder sbJ = c.a.a.a.a.j("Ignoring re-entrant call to moveToExpectedState() for ");
                sbJ.append(this.f1723c);
                Log.v("FragmentManager", sbJ.toString());
                return;
            }
            return;
        }
        try {
            this.f1724d = true;
            while (true) {
                int iD = d();
                m mVar = this.f1723c;
                int i = mVar.f1751b;
                if (iD == i) {
                    if (mVar.J) {
                        if (mVar.F != null && (viewGroup = mVar.E) != null) {
                            y0 y0VarG = y0.g(viewGroup, mVar.t().L());
                            if (this.f1723c.z) {
                                Objects.requireNonNull(y0VarG);
                                if (c0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + this.f1723c);
                                }
                                y0VarG.a(y0.d.c.GONE, bVar, this);
                            } else {
                                Objects.requireNonNull(y0VarG);
                                if (c0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + this.f1723c);
                                }
                                y0VarG.a(y0.d.c.VISIBLE, bVar, this);
                            }
                        }
                        m mVar2 = this.f1723c;
                        c0 c0Var = mVar2.s;
                        if (c0Var != null && mVar2.l && c0Var.O(mVar2)) {
                            c0Var.A = true;
                        }
                        m mVar3 = this.f1723c;
                        mVar3.J = false;
                        mVar3.U();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            this.f1723c.f1751b = 1;
                            break;
                        case 2:
                            mVar.o = false;
                            mVar.f1751b = 2;
                            break;
                        case 3:
                            if (c0.N(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f1723c);
                            }
                            m mVar4 = this.f1723c;
                            if (mVar4.F != null && mVar4.f1753d == null) {
                                o();
                            }
                            m mVar5 = this.f1723c;
                            if (mVar5.F != null && (viewGroup3 = mVar5.E) != null) {
                                y0 y0VarG2 = y0.g(viewGroup3, mVar5.t().L());
                                Objects.requireNonNull(y0VarG2);
                                if (c0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + this.f1723c);
                                }
                                y0VarG2.a(y0.d.c.REMOVED, y0.d.b.REMOVING, this);
                            }
                            this.f1723c.f1751b = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            mVar.f1751b = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (mVar.F != null && (viewGroup2 = mVar.E) != null) {
                                y0 y0VarG3 = y0.g(viewGroup2, mVar.t().L());
                                y0.d.c cVarF = y0.d.c.f(this.f1723c.F.getVisibility());
                                Objects.requireNonNull(y0VarG3);
                                if (c0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + this.f1723c);
                                }
                                y0VarG3.a(cVarF, y0.d.b.ADDING, this);
                            }
                            this.f1723c.f1751b = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            mVar.f1751b = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.f1724d = false;
        }
    }

    public void l() {
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("movefrom RESUMED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        mVar.u.w(5);
        if (mVar.F != null) {
            mVar.P.c(b.p.d.a.ON_PAUSE);
        }
        mVar.O.d(b.p.d.a.ON_PAUSE);
        mVar.f1751b = 6;
        mVar.D = false;
        mVar.Y();
        if (!mVar.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar, " did not call through to super.onPause()"));
        }
        this.f1721a.f(this.f1723c, false);
    }

    public void m(ClassLoader classLoader) {
        Bundle bundle = this.f1723c.f1752c;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        m mVar = this.f1723c;
        mVar.f1753d = mVar.f1752c.getSparseParcelableArray("android:view_state");
        m mVar2 = this.f1723c;
        mVar2.f1754e = mVar2.f1752c.getBundle("android:view_registry_state");
        m mVar3 = this.f1723c;
        mVar3.i = mVar3.f1752c.getString("android:target_state");
        m mVar4 = this.f1723c;
        if (mVar4.i != null) {
            mVar4.j = mVar4.f1752c.getInt("android:target_req_state", 0);
        }
        m mVar5 = this.f1723c;
        Objects.requireNonNull(mVar5);
        mVar5.H = mVar5.f1752c.getBoolean("android:user_visible_hint", true);
        m mVar6 = this.f1723c;
        if (mVar6.H) {
            return;
        }
        mVar6.G = true;
    }

    public void n() {
        boolean z;
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("moveto RESUMED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        m.b bVar = mVar.I;
        View view = bVar == null ? null : bVar.o;
        if (view != null) {
            if (view != mVar.F) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent == null) {
                        z = false;
                        break;
                    } else {
                        if (parent == this.f1723c.F) {
                            z = true;
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
            } else {
                z = true;
                break;
            }
            if (z) {
                boolean zRequestFocus = view.requestFocus();
                if (c0.N(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    sb.append(zRequestFocus ? "succeeded" : "failed");
                    sb.append(" on Fragment ");
                    sb.append(this.f1723c);
                    sb.append(" resulting in focused view ");
                    sb.append(this.f1723c.F.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            }
        }
        this.f1723c.s0(null);
        m mVar2 = this.f1723c;
        mVar2.u.U();
        mVar2.u.C(true);
        mVar2.f1751b = 7;
        mVar2.D = false;
        mVar2.c0();
        if (!mVar2.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar2, " did not call through to super.onResume()"));
        }
        b.p.h hVar = mVar2.O;
        b.p.d.a aVar = b.p.d.a.ON_RESUME;
        hVar.d(aVar);
        if (mVar2.F != null) {
            mVar2.P.c(aVar);
        }
        c0 c0Var = mVar2.u;
        c0Var.B = false;
        c0Var.C = false;
        c0Var.J.g = false;
        c0Var.w(7);
        this.f1721a.i(this.f1723c, false);
        m mVar3 = this.f1723c;
        mVar3.f1752c = null;
        mVar3.f1753d = null;
        mVar3.f1754e = null;
    }

    public void o() {
        if (this.f1723c.F == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f1723c.F.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f1723c.f1753d = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f1723c.P.f1828d.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f1723c.f1754e = bundle;
    }

    public void p() {
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("moveto STARTED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        mVar.u.U();
        mVar.u.C(true);
        mVar.f1751b = 5;
        mVar.D = false;
        mVar.e0();
        if (!mVar.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar, " did not call through to super.onStart()"));
        }
        b.p.h hVar = mVar.O;
        b.p.d.a aVar = b.p.d.a.ON_START;
        hVar.d(aVar);
        if (mVar.F != null) {
            mVar.P.c(aVar);
        }
        c0 c0Var = mVar.u;
        c0Var.B = false;
        c0Var.C = false;
        c0Var.J.g = false;
        c0Var.w(5);
        this.f1721a.k(this.f1723c, false);
    }

    public void q() {
        if (c0.N(3)) {
            StringBuilder sbJ = c.a.a.a.a.j("movefrom STARTED: ");
            sbJ.append(this.f1723c);
            Log.d("FragmentManager", sbJ.toString());
        }
        m mVar = this.f1723c;
        c0 c0Var = mVar.u;
        c0Var.C = true;
        c0Var.J.g = true;
        c0Var.w(4);
        if (mVar.F != null) {
            mVar.P.c(b.p.d.a.ON_STOP);
        }
        mVar.O.d(b.p.d.a.ON_STOP);
        mVar.f1751b = 4;
        mVar.D = false;
        mVar.f0();
        if (!mVar.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", mVar, " did not call through to super.onStop()"));
        }
        this.f1721a.l(this.f1723c, false);
    }
}
