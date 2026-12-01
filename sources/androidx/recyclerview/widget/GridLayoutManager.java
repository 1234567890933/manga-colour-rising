package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import b.r.b.m;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean G;
    public int H;
    public int[] I;
    public View[] J;
    public final SparseIntArray K;
    public final SparseIntArray L;
    public c M;
    public final Rect N;

    public static final class a extends c {
    }

    public static class b extends RecyclerView.n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f186e;
        public int f;

        public b(int i, int i2) {
            super(i, i2);
            this.f186e = -1;
            this.f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f186e = -1;
            this.f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f186e = -1;
            this.f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f186e = -1;
            this.f = 0;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f187a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f188b = new SparseIntArray();

        public int a(int i, int i2) {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i3++;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = 1;
                }
            }
            return i3 + 1 > i2 ? i4 + 1 : i4;
        }
    }

    public GridLayoutManager(Context context, int i) {
        super(1, false);
        this.G = false;
        this.H = -1;
        this.K = new SparseIntArray();
        this.L = new SparseIntArray();
        this.M = new a();
        this.N = new Rect();
        P1(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(i2, z);
        this.G = false;
        this.H = -1;
        this.K = new SparseIntArray();
        this.L = new SparseIntArray();
        this.M = new a();
        this.N = new Rect();
        P1(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.G = false;
        this.H = -1;
        this.K = new SparseIntArray();
        this.L = new SparseIntArray();
        this.M = new a();
        this.N = new Rect();
        P1(RecyclerView.m.S(context, attributeSet, i, i2).f236b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int A(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.r == 1) {
            return this.H;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return K1(sVar, xVar, xVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void D1(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        d(null);
        if (this.x) {
            this.x = false;
            K0();
        }
    }

    public final void H1(int i) {
        int i2;
        int[] iArr = this.I;
        int i3 = this.H;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.I = iArr;
    }

    public final void I1() {
        View[] viewArr = this.J;
        if (viewArr == null || viewArr.length != this.H) {
            this.J = new View[this.H];
        }
    }

    public int J1(int i, int i2) {
        if (this.r != 1 || !u1()) {
            int[] iArr = this.I;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.I;
        int i3 = this.H;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int K1(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (!xVar.g) {
            return this.M.a(i, this.H);
        }
        int iC = sVar.c(i);
        if (iC != -1) {
            return this.M.a(iC, this.H);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int L0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        Q1();
        I1();
        if (this.r == 1) {
            return 0;
        }
        return B1(i, sVar, xVar);
    }

    public final int L1(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (!xVar.g) {
            c cVar = this.M;
            int i2 = this.H;
            Objects.requireNonNull(cVar);
            return i % i2;
        }
        int i3 = this.L.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iC = sVar.c(i);
        if (iC != -1) {
            c cVar2 = this.M;
            int i4 = this.H;
            Objects.requireNonNull(cVar2);
            return iC % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int M1(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (!xVar.g) {
            Objects.requireNonNull(this.M);
            return 1;
        }
        int i2 = this.K.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (sVar.c(i) != -1) {
            Objects.requireNonNull(this.M);
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int N0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        Q1();
        I1();
        if (this.r == 0) {
            return 0;
        }
        return B1(i, sVar, xVar);
    }

    public final void N1(View view, int i, boolean z) {
        int iZ;
        int iZ2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f240b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iJ1 = J1(bVar.f186e, bVar.f);
        if (this.r == 1) {
            iZ2 = RecyclerView.m.z(iJ1, i, i3, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iZ = RecyclerView.m.z(this.t.l(), this.o, i2, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iZ3 = RecyclerView.m.z(iJ1, i, i2, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iZ4 = RecyclerView.m.z(this.t.l(), this.n, i3, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iZ = iZ3;
            iZ2 = iZ4;
        }
        O1(view, iZ2, iZ, z);
    }

    public final void O1(View view, int i, int i2, boolean z) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        if (z ? V0(view, i, i2, nVar) : T0(view, i, i2, nVar)) {
            view.measure(i, i2);
        }
    }

    public void P1(int i) {
        if (i == this.H) {
            return;
        }
        this.G = true;
        if (i < 1) {
            throw new IllegalArgumentException(c.a.a.a.a.r("Span count should be at least 1. Provided ", i));
        }
        this.H = i;
        this.M.f187a.clear();
        K0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void Q0(Rect rect, int i, int i2) {
        int iH;
        int iH2;
        if (this.I == null) {
            super.Q0(rect, i, i2);
        }
        int iP = P() + O();
        int iN = N() + Q();
        if (this.r == 1) {
            iH2 = RecyclerView.m.h(i2, rect.height() + iN, L());
            int[] iArr = this.I;
            iH = RecyclerView.m.h(i, iArr[iArr.length - 1] + iP, M());
        } else {
            iH = RecyclerView.m.h(i, rect.width() + iP, M());
            int[] iArr2 = this.I;
            iH2 = RecyclerView.m.h(i2, iArr2[iArr2.length - 1] + iN, L());
        }
        this.f229b.setMeasuredDimension(iH, iH2);
    }

    public final void Q1() {
        int iN;
        int iQ;
        if (this.r == 1) {
            iN = this.p - P();
            iQ = O();
        } else {
            iN = this.q - N();
            iQ = Q();
        }
        H1(iN - iQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int T(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.r == 0) {
            return this.H;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return K1(sVar, xVar, xVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public boolean Y0() {
        return this.B == null && !this.G;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void a1(RecyclerView.x xVar, LinearLayoutManager.c cVar, RecyclerView.m.c cVar2) {
        int i = this.H;
        for (int i2 = 0; i2 < this.H && cVar.b(xVar) && i > 0; i2++) {
            ((m.b) cVar2).a(cVar.f201d, Math.max(0, cVar.g));
            Objects.requireNonNull(this.M);
            i--;
            cVar.f201d += cVar.f202e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.n nVar) {
        return nVar instanceof b;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public View i0(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        int iY;
        int i2;
        int iY2;
        View view2;
        View view3;
        int iMin;
        boolean z;
        boolean z2;
        RecyclerView.s sVar2 = sVar;
        RecyclerView.x xVar2 = xVar;
        View viewS = s(view);
        View view4 = null;
        if (viewS == null) {
            return null;
        }
        b bVar = (b) viewS.getLayoutParams();
        int i3 = bVar.f186e;
        int i4 = bVar.f + i3;
        if (super.i0(view, i, sVar, xVar) == null) {
            return null;
        }
        if ((e1(i) == 1) != this.w) {
            iY2 = y() - 1;
            iY = -1;
            i2 = -1;
        } else {
            iY = y();
            i2 = 1;
            iY2 = 0;
        }
        boolean z3 = this.r == 1 && u1();
        int iK1 = K1(sVar2, xVar2, iY2);
        int i5 = -1;
        int i6 = -1;
        int i7 = i2;
        int i8 = 0;
        int iMin2 = 0;
        int i9 = iY2;
        View view5 = null;
        while (i9 != iY) {
            int i10 = iY;
            int iK2 = K1(sVar2, xVar2, i9);
            View viewX = x(i9);
            if (viewX == viewS) {
                break;
            }
            if (!viewX.hasFocusable() || iK2 == iK1) {
                b bVar2 = (b) viewX.getLayoutParams();
                int i11 = bVar2.f186e;
                view2 = viewS;
                int i12 = bVar2.f + i11;
                if (viewX.hasFocusable() && i11 == i3 && i12 == i4) {
                    return viewX;
                }
                if (!(viewX.hasFocusable() && view4 == null) && (viewX.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i12, i4) - Math.max(i11, i3);
                    if (!viewX.hasFocusable()) {
                        if (view4 == null) {
                            iMin = i8;
                            z = false;
                            if (Z(viewX, false)) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z3 == (i11 > i5)) {
                                        }
                                    }
                                }
                                z2 = true;
                            }
                            if (z2) {
                                if (viewX.hasFocusable()) {
                                    int i13 = bVar2.f186e;
                                    iMin = Math.min(i12, i4) - Math.max(i11, i3);
                                    i6 = i13;
                                    view5 = view3;
                                    view4 = viewX;
                                } else {
                                    int i14 = bVar2.f186e;
                                    iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                                    i5 = i14;
                                    view5 = viewX;
                                }
                            }
                            i9 += i7;
                            sVar2 = sVar;
                            xVar2 = xVar;
                            iY = i10;
                            viewS = view2;
                            i8 = iMin;
                        }
                        z2 = z;
                        if (z2) {
                            if (viewX.hasFocusable()) {
                                int i15 = bVar2.f186e;
                                iMin = Math.min(i12, i4) - Math.max(i11, i3);
                                i6 = i15;
                                view5 = view3;
                                view4 = viewX;
                            } else {
                                int i16 = bVar2.f186e;
                                iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                                i5 = i16;
                                view5 = viewX;
                            }
                        }
                        i9 += i7;
                        sVar2 = sVar;
                        xVar2 = xVar;
                        iY = i10;
                        viewS = view2;
                        i8 = iMin;
                    } else if (iMin3 <= i8) {
                        if (iMin3 == i8) {
                            if (z3 == (i11 > i6)) {
                            }
                            if (z2) {
                                if (viewX.hasFocusable()) {
                                    int i17 = bVar2.f186e;
                                    iMin = Math.min(i12, i4) - Math.max(i11, i3);
                                    i6 = i17;
                                    view5 = view3;
                                    view4 = viewX;
                                } else {
                                    int i18 = bVar2.f186e;
                                    iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                                    i5 = i18;
                                    view5 = viewX;
                                }
                            }
                            i9 += i7;
                            sVar2 = sVar;
                            xVar2 = xVar;
                            iY = i10;
                            viewS = view2;
                            i8 = iMin;
                        }
                    }
                    iMin = i8;
                    z = false;
                    z2 = z;
                    if (z2) {
                        if (viewX.hasFocusable()) {
                            int i19 = bVar2.f186e;
                            iMin = Math.min(i12, i4) - Math.max(i11, i3);
                            i6 = i19;
                            view5 = view3;
                            view4 = viewX;
                        } else {
                            int i110 = bVar2.f186e;
                            iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                            i5 = i110;
                            view5 = viewX;
                        }
                    }
                    i9 += i7;
                    sVar2 = sVar;
                    xVar2 = xVar;
                    iY = i10;
                    viewS = view2;
                    i8 = iMin;
                } else {
                    view3 = view5;
                }
                iMin = i8;
                z2 = true;
                if (z2) {
                    if (viewX.hasFocusable()) {
                        int i111 = bVar2.f186e;
                        iMin = Math.min(i12, i4) - Math.max(i11, i3);
                        i6 = i111;
                        view5 = view3;
                        view4 = viewX;
                    } else {
                        int i112 = bVar2.f186e;
                        iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                        i5 = i112;
                        view5 = viewX;
                    }
                }
                i9 += i7;
                sVar2 = sVar;
                xVar2 = xVar;
                iY = i10;
                viewS = view2;
                i8 = iMin;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewS;
                view3 = view5;
                iMin = i8;
            }
            view5 = view3;
            i9 += i7;
            sVar2 = sVar;
            xVar2 = xVar;
            iY = i10;
            viewS = view2;
            i8 = iMin;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.x xVar) {
        return c1(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int m(RecyclerView.x xVar) {
        return d1(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void m0(RecyclerView.s sVar, RecyclerView.x xVar, View view, b.i.j.b0.b bVar) {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            l0(view, bVar);
            return;
        }
        b bVar2 = (b) layoutParams;
        int iK1 = K1(sVar, xVar, bVar2.a());
        if (this.r == 0) {
            i4 = bVar2.f186e;
            i = bVar2.f;
            i3 = 1;
            z = false;
            z2 = false;
            i2 = iK1;
        } else {
            i = 1;
            i2 = bVar2.f186e;
            i3 = bVar2.f;
            z = false;
            z2 = false;
            i4 = iK1;
        }
        bVar.j(b.i.j.b0.b.c.a(i4, i, i2, i3, z, z2));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.x xVar) {
        return c1(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void o0(RecyclerView recyclerView, int i, int i2) {
        this.M.f187a.clear();
        this.M.f188b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int p(RecyclerView.x xVar) {
        return d1(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void p0(RecyclerView recyclerView) {
        this.M.f187a.clear();
        this.M.f188b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View p1(RecyclerView.s sVar, RecyclerView.x xVar, int i, int i2, int i3) {
        f1();
        int iK = this.t.k();
        int iG = this.t.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewX = x(i);
            int iR = R(viewX);
            if (iR >= 0 && iR < i3 && L1(sVar, xVar, iR) == 0) {
                if (((RecyclerView.n) viewX.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewX;
                    }
                } else {
                    if (this.t.e(viewX) < iG && this.t.b(viewX) >= iK) {
                        return viewX;
                    }
                    if (view == null) {
                        view = viewX;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void q0(RecyclerView recyclerView, int i, int i2, int i3) {
        this.M.f187a.clear();
        this.M.f188b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void r0(RecyclerView recyclerView, int i, int i2) {
        this.M.f187a.clear();
        this.M.f188b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void t0(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.M.f187a.clear();
        this.M.f188b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n u() {
        return this.r == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void u0(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (xVar.g) {
            int iY = y();
            for (int i = 0; i < iY; i++) {
                b bVar = (b) x(i).getLayoutParams();
                int iA = bVar.a();
                this.K.put(iA, bVar.f);
                this.L.put(iA, bVar.f186e);
            }
        }
        super.u0(sVar, xVar);
        this.K.clear();
        this.L.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n v(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void v0(RecyclerView.x xVar) {
        this.B = null;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.C.d();
        this.G = false;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0259  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void v1(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iD;
        int iQ;
        int iO;
        int iD2;
        int i7;
        int i8;
        int iD3;
        int i9;
        int i10;
        int iZ;
        int iZ2;
        View viewC;
        int iJ = this.t.j();
        boolean z = iJ != 1073741824;
        int i11 = y() > 0 ? this.I[this.H] : 0;
        if (z) {
            Q1();
        }
        boolean z2 = cVar.f202e == 1;
        int iL1 = this.H;
        if (!z2) {
            iL1 = L1(sVar, xVar, cVar.f201d) + M1(sVar, xVar, cVar.f201d);
        }
        int i12 = 0;
        while (i12 < this.H && cVar.b(xVar) && iL1 > 0) {
            int i13 = cVar.f201d;
            int iM1 = M1(sVar, xVar, i13);
            if (iM1 > this.H) {
                throw new IllegalArgumentException("Item at position " + i13 + " requires " + iM1 + " spans but GridLayoutManager has only " + this.H + " spans.");
            }
            iL1 -= iM1;
            if (iL1 < 0 || (viewC = cVar.c(sVar)) == null) {
                break;
            }
            this.J[i12] = viewC;
            i12++;
        }
        if (i12 == 0) {
            bVar.f195b = true;
            return;
        }
        if (z2) {
            i = 0;
            i2 = 0;
            i4 = 1;
            i3 = i12;
        } else {
            i = i12 - 1;
            i2 = 0;
            i3 = -1;
            i4 = -1;
        }
        while (i != i3) {
            View view = this.J[i];
            b bVar2 = (b) view.getLayoutParams();
            int iM2 = M1(sVar, xVar, R(view));
            bVar2.f = iM2;
            bVar2.f186e = i2;
            i2 += iM2;
            i += i4;
        }
        float f = 0.0f;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            View view2 = this.J[i15];
            if (cVar.k == null) {
                if (z2) {
                    b(view2);
                } else {
                    c(view2, 0, false);
                }
            } else if (z2) {
                c(view2, -1, true);
            } else {
                c(view2, 0, true);
            }
            Rect rect = this.N;
            RecyclerView recyclerView = this.f229b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.L(view2));
            }
            N1(view2, iJ, false);
            int iC = this.t.c(view2);
            if (iC > i14) {
                i14 = iC;
            }
            float fD = (this.t.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z) {
            H1(Math.max(Math.round(f * this.H), i11));
            i14 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                View view3 = this.J[i16];
                N1(view3, 1073741824, true);
                int iC2 = this.t.c(view3);
                if (iC2 > i14) {
                    i14 = iC2;
                }
            }
        }
        for (int i17 = 0; i17 < i12; i17++) {
            View view4 = this.J[i17];
            if (this.t.c(view4) != i14) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.f240b;
                int i18 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i19 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iJ1 = J1(bVar3.f186e, bVar3.f);
                if (this.r == 1) {
                    iZ2 = RecyclerView.m.z(iJ1, 1073741824, i19, ((ViewGroup.MarginLayoutParams) bVar3).width, false);
                    iZ = View.MeasureSpec.makeMeasureSpec(i14 - i18, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - i19, 1073741824);
                    iZ = RecyclerView.m.z(iJ1, 1073741824, i18, ((ViewGroup.MarginLayoutParams) bVar3).height, false);
                    iZ2 = iMakeMeasureSpec;
                }
                O1(view4, iZ2, iZ, true);
            }
        }
        bVar.f194a = i14;
        if (this.r == 1) {
            if (cVar.f == -1) {
                iD2 = cVar.f199b;
                i10 = iD2 - i14;
            } else {
                i10 = cVar.f199b;
                iD2 = i14 + i10;
            }
            iQ = i10;
            iO = 0;
            iD = 0;
        } else {
            if (cVar.f == -1) {
                i6 = cVar.f199b;
                i5 = i6 - i14;
            } else {
                i5 = cVar.f199b;
                i6 = i14 + i5;
            }
            iD = i5;
            iQ = 0;
            iO = i6;
            iD2 = 0;
        }
        int i20 = 0;
        while (i20 < i12) {
            View view5 = this.J[i20];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.r == 1) {
                if (u1()) {
                    iO = O() + this.I[this.H - bVar4.f186e];
                    iD = iO - this.t.d(view5);
                } else {
                    int iO2 = O() + this.I[bVar4.f186e];
                    i9 = iD2;
                    i7 = iO2;
                    i8 = iQ;
                    iD3 = this.t.d(view5) + iO2;
                }
                a0(view5, i7, i8, iD3, i9);
                if (bVar4.c() || bVar4.b()) {
                    bVar.f196c = true;
                }
                bVar.f197d |= view5.hasFocusable();
                i20++;
                iD2 = i9;
                iO = iD3;
                iQ = i8;
                iD = i7;
            } else {
                iQ = this.I[bVar4.f186e] + Q();
                iD2 = this.t.d(view5) + iQ;
            }
            i9 = iD2;
            iD3 = iO;
            i8 = iQ;
            i7 = iD;
            a0(view5, i7, i8, iD3, i9);
            if (bVar4.c()) {
                bVar.f196c = true;
            } else {
                bVar.f196c = true;
            }
            bVar.f197d |= view5.hasFocusable();
            i20++;
            iD2 = i9;
            iO = iD3;
            iQ = i8;
            iD = i7;
        }
        Arrays.fill(this.J, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n w(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void w1(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i) {
        Q1();
        if (xVar.b() > 0 && !xVar.g) {
            boolean z = i == 1;
            int iL1 = L1(sVar, xVar, aVar.f190b);
            if (z) {
                while (iL1 > 0) {
                    int i2 = aVar.f190b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    aVar.f190b = i3;
                    iL1 = L1(sVar, xVar, i3);
                }
            } else {
                int iB = xVar.b() - 1;
                int i4 = aVar.f190b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iL2 = L1(sVar, xVar, i5);
                    if (iL2 <= iL1) {
                        break;
                    }
                    i4 = i5;
                    iL1 = iL2;
                }
                aVar.f190b = i4;
            }
        }
        I1();
    }
}
