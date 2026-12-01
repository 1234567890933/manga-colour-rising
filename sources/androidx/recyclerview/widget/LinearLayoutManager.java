package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import b.i.b.e;
import b.r.b.m;
import b.r.b.o;
import b.r.b.s;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    public int A;
    public d B;
    public final a C;
    public final b D;
    public int E;
    public int[] F;
    public int r;
    public c s;
    public s t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f193e;

        public a() {
            d();
        }

        public void a() {
            this.f191c = this.f192d ? this.f189a.g() : this.f189a.k();
        }

        public void b(View view, int i) {
            if (this.f192d) {
                this.f191c = this.f189a.m() + this.f189a.b(view);
            } else {
                this.f191c = this.f189a.e(view);
            }
            this.f190b = i;
        }

        public void c(View view, int i) {
            int iMin;
            int iM = this.f189a.m();
            if (iM >= 0) {
                b(view, i);
                return;
            }
            this.f190b = i;
            if (this.f192d) {
                int iG = (this.f189a.g() - iM) - this.f189a.b(view);
                this.f191c = this.f189a.g() - iG;
                if (iG <= 0) {
                    return;
                }
                int iC = this.f191c - this.f189a.c(view);
                int iK = this.f189a.k();
                int iMin2 = iC - (Math.min(this.f189a.e(view) - iK, 0) + iK);
                if (iMin2 >= 0) {
                    return;
                }
                iMin = Math.min(iG, -iMin2) + this.f191c;
            } else {
                int iE = this.f189a.e(view);
                int iK2 = iE - this.f189a.k();
                this.f191c = iE;
                if (iK2 <= 0) {
                    return;
                }
                int iG2 = (this.f189a.g() - Math.min(0, (this.f189a.g() - iM) - this.f189a.b(view))) - (this.f189a.c(view) + iE);
                if (iG2 >= 0) {
                    return;
                } else {
                    iMin = this.f191c - Math.min(iK2, -iG2);
                }
            }
            this.f191c = iMin;
        }

        public void d() {
            this.f190b = -1;
            this.f191c = Integer.MIN_VALUE;
            this.f192d = false;
            this.f193e = false;
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("AnchorInfo{mPosition=");
            sbJ.append(this.f190b);
            sbJ.append(", mCoordinate=");
            sbJ.append(this.f191c);
            sbJ.append(", mLayoutFromEnd=");
            sbJ.append(this.f192d);
            sbJ.append(", mValid=");
            sbJ.append(this.f193e);
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f197d;
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f202e;
        public int f;
        public int g;
        public int j;
        public boolean l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f198a = true;
        public int h = 0;
        public int i = 0;
        public List<RecyclerView.a0> k = null;

        public void a(View view) {
            int iA;
            int size = this.k.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.k.get(i2).f211a;
                RecyclerView.n nVar = (RecyclerView.n) view3.getLayoutParams();
                if (view3 != view && !nVar.c() && (iA = (nVar.a() - this.f201d) * this.f202e) >= 0 && iA < i) {
                    view2 = view3;
                    if (iA == 0) {
                        break;
                    } else {
                        i = iA;
                    }
                }
            }
            this.f201d = view2 == null ? -1 : ((RecyclerView.n) view2.getLayoutParams()).a();
        }

        public boolean b(RecyclerView.x xVar) {
            int i = this.f201d;
            return i >= 0 && i < xVar.b();
        }

        public View c(RecyclerView.s sVar) {
            List<RecyclerView.a0> list = this.k;
            if (list == null) {
                View view = sVar.j(this.f201d, false, Long.MAX_VALUE).f211a;
                this.f201d += this.f202e;
                return view;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view2 = this.k.get(i).f211a;
                RecyclerView.n nVar = (RecyclerView.n) view2.getLayoutParams();
                if (!nVar.c() && this.f201d == nVar.a()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f205d;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f203b = parcel.readInt();
            this.f204c = parcel.readInt();
            this.f205d = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f203b = dVar.f203b;
            this.f204c = dVar.f204c;
            this.f205d = dVar.f205d;
        }

        public boolean a() {
            return this.f203b >= 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f203b);
            parcel.writeInt(this.f204c);
            parcel.writeInt(this.f205d ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i, boolean z) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        C1(i);
        d(null);
        if (z == this.v) {
            return;
        }
        this.v = z;
        K0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable A0() {
        d dVar = this.B;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (y() > 0) {
            f1();
            boolean z = this.u ^ this.w;
            dVar2.f205d = z;
            if (z) {
                View viewS1 = s1();
                dVar2.f204c = this.t.g() - this.t.b(viewS1);
                dVar2.f203b = R(viewS1);
            } else {
                View viewT1 = t1();
                dVar2.f203b = R(viewT1);
                dVar2.f204c = this.t.e(viewT1) - this.t.k();
            }
        } else {
            dVar2.f203b = -1;
        }
        return dVar2;
    }

    public final void A1() {
        this.w = (this.r == 1 || !u1()) ? this.v : !this.v;
    }

    public int B1(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        f1();
        this.s.f198a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        E1(i2, iAbs, true, xVar);
        c cVar = this.s;
        int iG1 = g1(sVar, cVar, xVar, false) + cVar.g;
        if (iG1 < 0) {
            return 0;
        }
        if (iAbs > iG1) {
            i = i2 * iG1;
        }
        this.t.p(-i);
        this.s.j = i;
        return i;
    }

    public void C1(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(c.a.a.a.a.r("invalid orientation:", i));
        }
        d(null);
        if (i != this.r || this.t == null) {
            s sVarA = s.a(this, i);
            this.t = sVarA;
            this.C.f189a = sVarA;
            this.r = i;
            K0();
        }
    }

    public void D1(boolean z) {
        d(null);
        if (this.x == z) {
            return;
        }
        this.x = z;
        K0();
    }

    public final void E1(int i, int i2, boolean z, RecyclerView.x xVar) {
        int iK;
        this.s.l = z1();
        this.s.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        Z0(xVar, iArr);
        int iMax = Math.max(0, this.F[0]);
        int iMax2 = Math.max(0, this.F[1]);
        boolean z2 = i == 1;
        c cVar = this.s;
        int i3 = z2 ? iMax2 : iMax;
        cVar.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        cVar.i = iMax;
        if (z2) {
            cVar.h = this.t.h() + i3;
            View viewS1 = s1();
            c cVar2 = this.s;
            cVar2.f202e = this.w ? -1 : 1;
            int iR = R(viewS1);
            c cVar3 = this.s;
            cVar2.f201d = iR + cVar3.f202e;
            cVar3.f199b = this.t.b(viewS1);
            iK = this.t.b(viewS1) - this.t.g();
        } else {
            View viewT1 = t1();
            c cVar4 = this.s;
            cVar4.h = this.t.k() + cVar4.h;
            c cVar5 = this.s;
            cVar5.f202e = this.w ? 1 : -1;
            int iR2 = R(viewT1);
            c cVar6 = this.s;
            cVar5.f201d = iR2 + cVar6.f202e;
            cVar6.f199b = this.t.e(viewT1);
            iK = (-this.t.e(viewT1)) + this.t.k();
        }
        c cVar7 = this.s;
        cVar7.f200c = i2;
        if (z) {
            cVar7.f200c = i2 - iK;
        }
        cVar7.g = iK;
    }

    public final void F1(int i, int i2) {
        this.s.f200c = this.t.g() - i2;
        c cVar = this.s;
        cVar.f202e = this.w ? -1 : 1;
        cVar.f201d = i;
        cVar.f = 1;
        cVar.f199b = i2;
        cVar.g = Integer.MIN_VALUE;
    }

    public final void G1(int i, int i2) {
        this.s.f200c = i2 - this.t.k();
        c cVar = this.s;
        cVar.f201d = i;
        cVar.f202e = this.w ? 1 : -1;
        cVar.f = -1;
        cVar.f199b = i2;
        cVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int L0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.r == 1) {
            return 0;
        }
        return B1(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void M0(int i) {
        this.z = i;
        this.A = Integer.MIN_VALUE;
        d dVar = this.B;
        if (dVar != null) {
            dVar.f203b = -1;
        }
        K0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int N0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.r == 0) {
            return 0;
        }
        return B1(i, sVar, xVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean U0() {
        boolean z;
        if (this.o == 1073741824 || this.n == 1073741824) {
            return false;
        }
        int iY = y();
        for (int i = 0; i < iY; i++) {
            ViewGroup.LayoutParams layoutParams = x(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                z = true;
                if (z) {
                    return true;
                }
                return false;
            }
        }
        z = false;
        if (z) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean W() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void W0(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.f256a = i;
        X0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean Y0() {
        return this.B == null && this.u == this.x;
    }

    public void Z0(RecyclerView.x xVar, int[] iArr) {
        int i;
        int iL = xVar.f266a != -1 ? this.t.l() : 0;
        if (this.s.f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF a(int i) {
        if (y() == 0) {
            return null;
        }
        int i2 = (i < R(x(0))) != this.w ? -1 : 1;
        return this.r == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public void a1(RecyclerView.x xVar, c cVar, RecyclerView.m.c cVar2) {
        int i = cVar.f201d;
        if (i < 0 || i >= xVar.b()) {
            return;
        }
        ((m.b) cVar2).a(i, Math.max(0, cVar.g));
    }

    public final int b1(RecyclerView.x xVar) {
        if (y() == 0) {
            return 0;
        }
        f1();
        return e.i(xVar, this.t, j1(!this.y, true), i1(!this.y, true), this, this.y);
    }

    public final int c1(RecyclerView.x xVar) {
        if (y() == 0) {
            return 0;
        }
        f1();
        return e.j(xVar, this.t, j1(!this.y, true), i1(!this.y, true), this, this.y, this.w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.f229b) == null) {
            return;
        }
        recyclerView.i(str);
    }

    public final int d1(RecyclerView.x xVar) {
        if (y() == 0) {
            return 0;
        }
        f1();
        return e.k(xVar, this.t, j1(!this.y, true), i1(!this.y, true), this, this.y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean e() {
        return this.r == 0;
    }

    public int e1(int i) {
        if (i == 1) {
            return (this.r != 1 && u1()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.r != 1 && u1()) ? -1 : 1;
        }
        if (i == 17) {
            return this.r == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.r == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.r == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.r == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f() {
        return this.r == 1;
    }

    public void f1() {
        if (this.s == null) {
            this.s = new c();
        }
    }

    public int g1(RecyclerView.s sVar, c cVar, RecyclerView.x xVar, boolean z) {
        int i = cVar.f200c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            x1(sVar, cVar);
        }
        int i3 = cVar.f200c + cVar.h;
        b bVar = this.D;
        while (true) {
            if ((!cVar.l && i3 <= 0) || !cVar.b(xVar)) {
                break;
            }
            bVar.f194a = 0;
            bVar.f195b = false;
            bVar.f196c = false;
            bVar.f197d = false;
            v1(sVar, xVar, cVar, bVar);
            if (!bVar.f195b) {
                int i4 = cVar.f199b;
                int i5 = bVar.f194a;
                cVar.f199b = (cVar.f * i5) + i4;
                if (!bVar.f196c || cVar.k != null || !xVar.g) {
                    cVar.f200c -= i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    cVar.g = i7;
                    int i8 = cVar.f200c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    x1(sVar, cVar);
                }
                if (z && bVar.f197d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f200c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void h0(RecyclerView recyclerView, RecyclerView.s sVar) {
        g0();
    }

    public final View h1(RecyclerView.s sVar, RecyclerView.x xVar) {
        return p1(sVar, xVar, 0, y(), xVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void i(int i, int i2, RecyclerView.x xVar, RecyclerView.m.c cVar) {
        if (this.r != 0) {
            i = i2;
        }
        if (y() == 0 || i == 0) {
            return;
        }
        f1();
        E1(i > 0 ? 1 : -1, Math.abs(i), true, xVar);
        a1(xVar, this.s, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View i0(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        int iE1;
        View viewN1;
        A1();
        if (y() == 0 || (iE1 = e1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        f1();
        E1(iE1, (int) (this.t.l() * 0.33333334f), false, xVar);
        c cVar = this.s;
        cVar.g = Integer.MIN_VALUE;
        cVar.f198a = false;
        g1(sVar, cVar, xVar, true);
        if (iE1 == -1) {
            viewN1 = this.w ? n1(y() - 1, -1) : n1(0, y());
        } else {
            viewN1 = this.w ? n1(0, y()) : n1(y() - 1, -1);
        }
        View viewT1 = iE1 == -1 ? t1() : s1();
        if (!viewT1.hasFocusable()) {
            return viewN1;
        }
        if (viewN1 == null) {
            return null;
        }
        return viewT1;
    }

    public View i1(boolean z, boolean z2) {
        int iY;
        int iY2;
        if (this.w) {
            iY = 0;
            iY2 = y();
        } else {
            iY = y() - 1;
            iY2 = -1;
        }
        return o1(iY, iY2, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j(int i, RecyclerView.m.c cVar) {
        boolean z;
        int i2;
        d dVar = this.B;
        if (dVar == null || !dVar.a()) {
            A1();
            z = this.w;
            i2 = this.z;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            d dVar2 = this.B;
            z = dVar2.f205d;
            i2 = dVar2.f203b;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.E && i2 >= 0 && i2 < i; i4++) {
            ((m.b) cVar).a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j0(AccessibilityEvent accessibilityEvent) {
        RecyclerView.s sVar = this.f229b.f207c;
        k0(accessibilityEvent);
        if (y() > 0) {
            accessibilityEvent.setFromIndex(k1());
            accessibilityEvent.setToIndex(m1());
        }
    }

    public View j1(boolean z, boolean z2) {
        int iY;
        int iY2;
        if (this.w) {
            iY = y() - 1;
            iY2 = -1;
        } else {
            iY = 0;
            iY2 = y();
        }
        return o1(iY, iY2, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int k(RecyclerView.x xVar) {
        return b1(xVar);
    }

    public int k1() {
        View viewO1 = o1(0, y(), false, true);
        if (viewO1 == null) {
            return -1;
        }
        return R(viewO1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.x xVar) {
        return c1(xVar);
    }

    public final View l1(RecyclerView.s sVar, RecyclerView.x xVar) {
        return p1(sVar, xVar, y() - 1, -1, xVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int m(RecyclerView.x xVar) {
        return d1(xVar);
    }

    public int m1() {
        View viewO1 = o1(y() - 1, -1, false, true);
        if (viewO1 == null) {
            return -1;
        }
        return R(viewO1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n(RecyclerView.x xVar) {
        return b1(xVar);
    }

    public View n1(int i, int i2) {
        byte b2;
        int i3;
        int i4;
        f1();
        if (i2 > i) {
            b2 = 1;
        } else {
            b2 = i2 < i ? (byte) -1 : (byte) 0;
        }
        if (b2 == 0) {
            return x(i);
        }
        if (this.t.e(x(i)) < this.t.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return (this.r == 0 ? this.f232e : this.f).a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.x xVar) {
        return c1(xVar);
    }

    public View o1(int i, int i2, boolean z, boolean z2) {
        f1();
        return (this.r == 0 ? this.f232e : this.f).a(i, i2, z ? 24579 : 320, z2 ? 320 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int p(RecyclerView.x xVar) {
        return d1(xVar);
    }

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
            if (iR >= 0 && iR < i3) {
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

    public final int q1(int i, RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iG;
        int iG2 = this.t.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -B1(-iG2, sVar, xVar);
        int i3 = i + i2;
        if (!z || (iG = this.t.g() - i3) <= 0) {
            return i2;
        }
        this.t.p(iG);
        return iG + i2;
    }

    public final int r1(int i, RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iK;
        int iK2 = i - this.t.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -B1(iK2, sVar, xVar);
        int i3 = i + i2;
        if (!z || (iK = i3 - this.t.k()) <= 0) {
            return i2;
        }
        this.t.p(-iK);
        return i2 - iK;
    }

    public final View s1() {
        return x(this.w ? 0 : y() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View t(int i) {
        int iY = y();
        if (iY == 0) {
            return null;
        }
        int iR = i - R(x(0));
        if (iR >= 0 && iR < iY) {
            View viewX = x(iR);
            if (R(viewX) == i) {
                return viewX;
            }
        }
        return super.t(i);
    }

    public final View t1() {
        return x(this.w ? y() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n u() {
        return new RecyclerView.n(-2, -2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0206  */
    /* JADX WARN: Code duplicated, block: B:128:0x0209  */
    /* JADX WARN: Code duplicated, block: B:130:0x020d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0214  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u0(RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z;
        boolean z2;
        View viewH1;
        boolean z3;
        int iK;
        int i;
        int iK2;
        int i2;
        int iG;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iQ1;
        int i9;
        View viewT;
        int iE;
        int iG2;
        if (!(this.B == null && this.z == -1) && xVar.b() == 0) {
            E0(sVar);
            return;
        }
        d dVar = this.B;
        if (dVar != null && dVar.a()) {
            this.z = this.B.f203b;
        }
        f1();
        this.s.f198a = false;
        A1();
        View viewI = I();
        a aVar = this.C;
        boolean z4 = true;
        if (!aVar.f193e || this.z != -1 || this.B != null) {
            aVar.d();
            a aVar2 = this.C;
            aVar2.f192d = this.w ^ this.x;
            if (xVar.g || (i = this.z) == -1) {
                z = false;
            } else if (i < 0 || i >= xVar.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                z = false;
            } else {
                aVar2.f190b = this.z;
                d dVar2 = this.B;
                if (dVar2 != null && dVar2.a()) {
                    boolean z5 = this.B.f205d;
                    aVar2.f192d = z5;
                    if (z5) {
                        iG = this.t.g();
                        i3 = this.B.f204c;
                        i4 = iG - i3;
                        aVar2.f191c = i4;
                    } else {
                        iK2 = this.t.k();
                        i2 = this.B.f204c;
                        i4 = iK2 + i2;
                        aVar2.f191c = i4;
                    }
                } else if (this.A == Integer.MIN_VALUE) {
                    View viewT2 = t(this.z);
                    if (viewT2 != null) {
                        if (this.t.c(viewT2) <= this.t.l()) {
                            if (this.t.e(viewT2) - this.t.k() < 0) {
                                aVar2.f191c = this.t.k();
                                aVar2.f192d = false;
                            } else if (this.t.g() - this.t.b(viewT2) < 0) {
                                aVar2.f191c = this.t.g();
                                aVar2.f192d = true;
                            } else {
                                aVar2.f191c = aVar2.f192d ? this.t.m() + this.t.b(viewT2) : this.t.e(viewT2);
                            }
                        }
                    } else if (y() > 0) {
                        aVar2.f192d = (this.z < R(x(0))) == this.w;
                    }
                    aVar2.a();
                } else {
                    boolean z6 = this.w;
                    aVar2.f192d = z6;
                    if (z6) {
                        iG = this.t.g();
                        i3 = this.A;
                        i4 = iG - i3;
                        aVar2.f191c = i4;
                    } else {
                        iK2 = this.t.k();
                        i2 = this.A;
                        i4 = iK2 + i2;
                        aVar2.f191c = i4;
                    }
                }
                z = true;
            }
            if (!z) {
                if (y() != 0) {
                    View viewI2 = I();
                    if (viewI2 != null) {
                        RecyclerView.n nVar = (RecyclerView.n) viewI2.getLayoutParams();
                        if (!nVar.c() && nVar.a() >= 0 && nVar.a() < xVar.b()) {
                            aVar2.c(viewI2, R(viewI2));
                        } else {
                            if (this.u == this.x) {
                                if (aVar2.f192d) {
                                    if (this.w) {
                                        viewH1 = h1(sVar, xVar);
                                    } else {
                                        viewH1 = l1(sVar, xVar);
                                    }
                                } else if (this.w) {
                                    viewH1 = l1(sVar, xVar);
                                } else {
                                    viewH1 = h1(sVar, xVar);
                                }
                                if (viewH1 != null) {
                                    aVar2.b(viewH1, R(viewH1));
                                    if (!xVar.g && Y0()) {
                                        if (this.t.e(viewH1) < this.t.g() || this.t.b(viewH1) < this.t.k()) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            if (aVar2.f192d) {
                                                iK = this.t.g();
                                            } else {
                                                iK = this.t.k();
                                            }
                                            aVar2.f191c = iK;
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        }
                        z2 = true;
                    } else {
                        if (this.u == this.x) {
                            if (aVar2.f192d) {
                                if (this.w) {
                                    viewH1 = h1(sVar, xVar);
                                } else {
                                    viewH1 = l1(sVar, xVar);
                                }
                            } else if (this.w) {
                                viewH1 = l1(sVar, xVar);
                            } else {
                                viewH1 = h1(sVar, xVar);
                            }
                            if (viewH1 != null) {
                                aVar2.b(viewH1, R(viewH1));
                                if (!xVar.g) {
                                    if (this.t.e(viewH1) < this.t.g()) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3) {
                                        if (aVar2.f192d) {
                                            iK = this.t.g();
                                        } else {
                                            iK = this.t.k();
                                        }
                                        aVar2.f191c = iK;
                                    }
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    aVar2.a();
                    aVar2.f190b = this.x ? xVar.b() - 1 : 0;
                }
            }
            this.C.f193e = true;
        } else if (viewI != null && (this.t.e(viewI) >= this.t.g() || this.t.b(viewI) <= this.t.k())) {
            this.C.c(viewI, R(viewI));
        }
        c cVar = this.s;
        cVar.f = cVar.j >= 0 ? 1 : -1;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        Z0(xVar, iArr);
        int iK3 = this.t.k() + Math.max(0, this.F[0]);
        int iH = this.t.h() + Math.max(0, this.F[1]);
        if (xVar.g && (i9 = this.z) != -1 && this.A != Integer.MIN_VALUE && (viewT = t(i9)) != null) {
            if (this.w) {
                iG2 = this.t.g() - this.t.b(viewT);
                iE = this.A;
            } else {
                iE = this.t.e(viewT) - this.t.k();
                iG2 = this.A;
            }
            int i10 = iG2 - iE;
            if (i10 > 0) {
                iK3 += i10;
            } else {
                iH -= i10;
            }
        }
        a aVar3 = this.C;
        w1(sVar, xVar, aVar3, (!aVar3.f192d ? this.w : !this.w) ? 1 : -1);
        q(sVar);
        this.s.l = z1();
        Objects.requireNonNull(this.s);
        this.s.i = 0;
        a aVar4 = this.C;
        if (aVar4.f192d) {
            G1(aVar4.f190b, aVar4.f191c);
            c cVar2 = this.s;
            cVar2.h = iK3;
            g1(sVar, cVar2, xVar, false);
            c cVar3 = this.s;
            i6 = cVar3.f199b;
            int i11 = cVar3.f201d;
            int i12 = cVar3.f200c;
            if (i12 > 0) {
                iH += i12;
            }
            a aVar5 = this.C;
            F1(aVar5.f190b, aVar5.f191c);
            c cVar4 = this.s;
            cVar4.h = iH;
            cVar4.f201d += cVar4.f202e;
            g1(sVar, cVar4, xVar, false);
            c cVar5 = this.s;
            i5 = cVar5.f199b;
            int i13 = cVar5.f200c;
            if (i13 > 0) {
                G1(i11, i6);
                c cVar6 = this.s;
                cVar6.h = i13;
                g1(sVar, cVar6, xVar, false);
                i6 = this.s.f199b;
            }
        } else {
            F1(aVar4.f190b, aVar4.f191c);
            c cVar7 = this.s;
            cVar7.h = iH;
            g1(sVar, cVar7, xVar, false);
            c cVar8 = this.s;
            i5 = cVar8.f199b;
            int i14 = cVar8.f201d;
            int i15 = cVar8.f200c;
            if (i15 > 0) {
                iK3 += i15;
            }
            a aVar6 = this.C;
            G1(aVar6.f190b, aVar6.f191c);
            c cVar9 = this.s;
            cVar9.h = iK3;
            cVar9.f201d += cVar9.f202e;
            g1(sVar, cVar9, xVar, false);
            c cVar10 = this.s;
            i6 = cVar10.f199b;
            int i16 = cVar10.f200c;
            if (i16 > 0) {
                F1(i14, i5);
                c cVar11 = this.s;
                cVar11.h = i16;
                g1(sVar, cVar11, xVar, false);
                i5 = this.s.f199b;
            }
        }
        if (y() > 0) {
            if (this.w ^ this.x) {
                int iQ2 = q1(i5, sVar, xVar, true);
                i7 = i6 + iQ2;
                i8 = i5 + iQ2;
                iQ1 = r1(i7, sVar, xVar, false);
            } else {
                int iR1 = r1(i6, sVar, xVar, true);
                i7 = i6 + iR1;
                i8 = i5 + iR1;
                iQ1 = q1(i8, sVar, xVar, false);
            }
            i6 = i7 + iQ1;
            i5 = i8 + iQ1;
        }
        if (xVar.k && y() != 0 && !xVar.g && Y0()) {
            List<RecyclerView.a0> list = sVar.f252d;
            int size = list.size();
            int iR = R(x(0));
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i17 < size) {
                RecyclerView.a0 a0Var = list.get(i17);
                if (!a0Var.m()) {
                    byte b2 = (a0Var.f() < iR ? z4 : false) != this.w ? (byte) -1 : (byte) 1;
                    int iC = this.t.c(a0Var.f211a);
                    if (b2 == -1) {
                        i18 += iC;
                    } else {
                        i19 += iC;
                    }
                }
                i17++;
                z4 = true;
            }
            this.s.k = list;
            if (i18 > 0) {
                G1(R(t1()), i6);
                c cVar12 = this.s;
                cVar12.h = i18;
                cVar12.f200c = 0;
                cVar12.a(null);
                g1(sVar, this.s, xVar, false);
            }
            if (i19 > 0) {
                F1(R(s1()), i5);
                c cVar13 = this.s;
                cVar13.h = i19;
                cVar13.f200c = 0;
                cVar13.a(null);
                g1(sVar, this.s, xVar, false);
            }
            this.s.k = null;
        }
        if (xVar.g) {
            this.C.d();
        } else {
            s sVar2 = this.t;
            sVar2.f1995b = sVar2.l();
        }
        this.u = this.x;
    }

    public boolean u1() {
        return K() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void v0(RecyclerView.x xVar) {
        this.B = null;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.C.d();
    }

    public void v1(RecyclerView.s sVar, RecyclerView.x xVar, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int iO;
        int iD;
        View viewC = cVar.c(sVar);
        if (viewC == null) {
            bVar.f195b = true;
            return;
        }
        RecyclerView.n nVar = (RecyclerView.n) viewC.getLayoutParams();
        if (cVar.k == null) {
            if (this.w == (cVar.f == -1)) {
                c(viewC, -1, false);
            } else {
                c(viewC, 0, false);
            }
        } else {
            if (this.w == (cVar.f == -1)) {
                c(viewC, -1, true);
            } else {
                c(viewC, 0, true);
            }
        }
        RecyclerView.n nVar2 = (RecyclerView.n) viewC.getLayoutParams();
        Rect rectL = this.f229b.L(viewC);
        int i4 = rectL.left + rectL.right + 0;
        int i5 = rectL.top + rectL.bottom + 0;
        int iZ = RecyclerView.m.z(this.p, this.n, P() + O() + ((ViewGroup.MarginLayoutParams) nVar2).leftMargin + ((ViewGroup.MarginLayoutParams) nVar2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) nVar2).width, e());
        int iZ2 = RecyclerView.m.z(this.q, this.o, N() + Q() + ((ViewGroup.MarginLayoutParams) nVar2).topMargin + ((ViewGroup.MarginLayoutParams) nVar2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) nVar2).height, f());
        if (T0(viewC, iZ, iZ2, nVar2)) {
            viewC.measure(iZ, iZ2);
        }
        bVar.f194a = this.t.c(viewC);
        if (this.r == 1) {
            if (u1()) {
                iD = this.p - P();
                iO = iD - this.t.d(viewC);
            } else {
                iO = O();
                iD = this.t.d(viewC) + iO;
            }
            int i6 = cVar.f;
            int i7 = cVar.f199b;
            if (i6 == -1) {
                i3 = i7;
                i2 = iD;
                i = i7 - bVar.f194a;
            } else {
                i = i7;
                i2 = iD;
                i3 = bVar.f194a + i7;
            }
        } else {
            int iQ = Q();
            int iD2 = this.t.d(viewC) + iQ;
            int i8 = cVar.f;
            int i9 = cVar.f199b;
            if (i8 == -1) {
                i2 = i9;
                i = iQ;
                i3 = iD2;
                iO = i9 - bVar.f194a;
            } else {
                i = iQ;
                i2 = bVar.f194a + i9;
                i3 = iD2;
                iO = i9;
            }
        }
        a0(viewC, iO, i, i2, i3);
        if (nVar.c() || nVar.b()) {
            bVar.f196c = true;
        }
        bVar.f197d = viewC.hasFocusable();
    }

    public void w1(RecyclerView.s sVar, RecyclerView.x xVar, a aVar, int i) {
    }

    public final void x1(RecyclerView.s sVar, c cVar) {
        if (!cVar.f198a || cVar.l) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            int iY = y();
            if (i < 0) {
                return;
            }
            int iF = (this.t.f() - i) + i2;
            if (this.w) {
                for (int i3 = 0; i3 < iY; i3++) {
                    View viewX = x(i3);
                    if (this.t.e(viewX) < iF || this.t.o(viewX) < iF) {
                        y1(sVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iY - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewX2 = x(i5);
                if (this.t.e(viewX2) < iF || this.t.o(viewX2) < iF) {
                    y1(sVar, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iY2 = y();
        if (!this.w) {
            for (int i7 = 0; i7 < iY2; i7++) {
                View viewX3 = x(i7);
                if (this.t.b(viewX3) > i6 || this.t.n(viewX3) > i6) {
                    y1(sVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iY2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewX4 = x(i9);
            if (this.t.b(viewX4) > i6 || this.t.n(viewX4) > i6) {
                y1(sVar, i8, i9);
                return;
            }
        }
    }

    public final void y1(RecyclerView.s sVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                H0(i, sVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                H0(i3, sVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void z0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.B = (d) parcelable;
            K0();
        }
    }

    public boolean z1() {
        return this.t.i() == 0 && this.t.f() == 0;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        RecyclerView.m.d dVarS = RecyclerView.m.S(context, attributeSet, i, i2);
        C1(dVarS.f235a);
        boolean z = dVarS.f237c;
        d(null);
        if (z != this.v) {
            this.v = z;
            K0();
        }
        D1(dVarS.f238d);
    }
}
