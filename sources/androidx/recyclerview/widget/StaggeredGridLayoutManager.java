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
import b.r.b.m;
import b.r.b.n;
import b.r.b.o;
import b.r.b.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    public BitSet A;
    public boolean F;
    public boolean G;
    public e H;
    public int I;
    public int[] M;
    public int r;
    public f[] s;
    public s t;
    public s u;
    public int v;
    public int w;
    public final n x;
    public boolean y;
    public boolean z = false;
    public int B = -1;
    public int C = Integer.MIN_VALUE;
    public d D = new d();
    public int E = 2;
    public final Rect J = new Rect();
    public final b K = new b();
    public boolean L = true;
    public final Runnable N = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.a1();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f280e;
        public int[] f;

        public b() {
            b();
        }

        public void a() {
            this.f277b = this.f278c ? StaggeredGridLayoutManager.this.t.g() : StaggeredGridLayoutManager.this.t.k();
        }

        public void b() {
            this.f276a = -1;
            this.f277b = Integer.MIN_VALUE;
            this.f278c = false;
            this.f279d = false;
            this.f280e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f281e;

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<a> f283b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0003a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f284b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f285c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int[] f286d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f287e;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0003a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public a[] newArray(int i) {
                    return new a[i];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.f284b = parcel.readInt();
                this.f285c = parcel.readInt();
                this.f287e = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f286d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                StringBuilder sbJ = c.a.a.a.a.j("FullSpanItem{mPosition=");
                sbJ.append(this.f284b);
                sbJ.append(", mGapDir=");
                sbJ.append(this.f285c);
                sbJ.append(", mHasUnwantedGapAfter=");
                sbJ.append(this.f287e);
                sbJ.append(", mGapPerSpan=");
                sbJ.append(Arrays.toString(this.f286d));
                sbJ.append('}');
                return sbJ.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f284b);
                parcel.writeInt(this.f285c);
                parcel.writeInt(this.f287e ? 1 : 0);
                int[] iArr = this.f286d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f286d);
                }
            }
        }

        public void a() {
            int[] iArr = this.f282a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f283b = null;
        }

        public void b(int i) {
            int[] iArr = this.f282a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f282a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f282a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f282a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public a c(int i) {
            List<a> list = this.f283b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f283b.get(size);
                if (aVar.f284b == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        public int d(int i) {
            int i2;
            int[] iArr = this.f282a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            if (this.f283b != null) {
                a aVarC = c(i);
                if (aVarC != null) {
                    this.f283b.remove(aVarC);
                }
                int size = this.f283b.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        i3 = -1;
                        break;
                    }
                    if (this.f283b.get(i3).f284b >= i) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1) {
                    a aVar = this.f283b.get(i3);
                    this.f283b.remove(i3);
                    i2 = aVar.f284b;
                } else {
                    i2 = -1;
                }
            } else {
                i2 = -1;
            }
            if (i2 == -1) {
                int[] iArr2 = this.f282a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f282a.length;
            }
            int i4 = i2 + 1;
            Arrays.fill(this.f282a, i, i4, -1);
            return i4;
        }

        public void e(int i, int i2) {
            int[] iArr = this.f282a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            b(i3);
            int[] iArr2 = this.f282a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f282a, i, i3, -1);
            List<a> list = this.f283b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f283b.get(size);
                int i4 = aVar.f284b;
                if (i4 >= i) {
                    aVar.f284b = i4 + i2;
                }
            }
        }

        public void f(int i, int i2) {
            int[] iArr = this.f282a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            b(i3);
            int[] iArr2 = this.f282a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f282a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            List<a> list = this.f283b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f283b.get(size);
                int i4 = aVar.f284b;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f283b.remove(size);
                    } else {
                        aVar.f284b = i4 - i2;
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f291e;
        public int f;
        public int[] g;
        public List<d.a> h;
        public boolean i;
        public boolean j;
        public boolean k;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f288b = parcel.readInt();
            this.f289c = parcel.readInt();
            int i = parcel.readInt();
            this.f290d = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.f291e = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.f = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.g = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1;
            this.h = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f290d = eVar.f290d;
            this.f288b = eVar.f288b;
            this.f289c = eVar.f289c;
            this.f291e = eVar.f291e;
            this.f = eVar.f;
            this.g = eVar.g;
            this.i = eVar.i;
            this.j = eVar.j;
            this.k = eVar.k;
            this.h = eVar.h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f288b);
            parcel.writeInt(this.f289c);
            parcel.writeInt(this.f290d);
            if (this.f290d > 0) {
                parcel.writeIntArray(this.f291e);
            }
            parcel.writeInt(this.f);
            if (this.f > 0) {
                parcel.writeIntArray(this.g);
            }
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeList(this.h);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<View> f292a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f293b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f294c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f295d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f296e;

        public f(int i) {
            this.f296e = i;
        }

        public void a(View view) {
            c cVarJ = j(view);
            cVarJ.f281e = this;
            this.f292a.add(view);
            this.f294c = Integer.MIN_VALUE;
            if (this.f292a.size() == 1) {
                this.f293b = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f295d = StaggeredGridLayoutManager.this.t.c(view) + this.f295d;
            }
        }

        public void b() {
            ArrayList<View> arrayList = this.f292a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarJ = j(view);
            this.f294c = StaggeredGridLayoutManager.this.t.b(view);
            Objects.requireNonNull(cVarJ);
        }

        public void c() {
            View view = this.f292a.get(0);
            c cVarJ = j(view);
            this.f293b = StaggeredGridLayoutManager.this.t.e(view);
            Objects.requireNonNull(cVarJ);
        }

        public void d() {
            this.f292a.clear();
            this.f293b = Integer.MIN_VALUE;
            this.f294c = Integer.MIN_VALUE;
            this.f295d = 0;
        }

        public int e() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.y) {
                size = this.f292a.size() - 1;
                size2 = -1;
            } else {
                size = 0;
                size2 = this.f292a.size();
            }
            return g(size, size2, true);
        }

        public int f() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.y) {
                size = 0;
                size2 = this.f292a.size();
            } else {
                size = this.f292a.size() - 1;
                size2 = -1;
            }
            return g(size, size2, true);
        }

        public int g(int i, int i2, boolean z) {
            int iK = StaggeredGridLayoutManager.this.t.k();
            int iG = StaggeredGridLayoutManager.this.t.g();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f292a.get(i);
                int iE = StaggeredGridLayoutManager.this.t.e(view);
                int iB = StaggeredGridLayoutManager.this.t.b(view);
                boolean z2 = false;
                boolean z3 = !z ? iE >= iG : iE > iG;
                if (!z ? iB > iK : iB >= iK) {
                    z2 = true;
                }
                if (z3 && z2 && (iE < iK || iB > iG)) {
                    return StaggeredGridLayoutManager.this.R(view);
                }
                i += i3;
            }
            return -1;
        }

        public int h(int i) {
            int i2 = this.f294c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f292a.size() == 0) {
                return i;
            }
            b();
            return this.f294c;
        }

        public View i(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f292a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f292a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.y && staggeredGridLayoutManager.R(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.y && staggeredGridLayoutManager2.R(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f292a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f292a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.y && staggeredGridLayoutManager3.R(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.y && staggeredGridLayoutManager4.R(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        public c j(View view) {
            return (c) view.getLayoutParams();
        }

        public int k(int i) {
            int i2 = this.f293b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f292a.size() == 0) {
                return i;
            }
            c();
            return this.f293b;
        }

        public void l() {
            int size = this.f292a.size();
            View viewRemove = this.f292a.remove(size - 1);
            c cVarJ = j(viewRemove);
            cVarJ.f281e = null;
            if (cVarJ.c() || cVarJ.b()) {
                this.f295d -= StaggeredGridLayoutManager.this.t.c(viewRemove);
            }
            if (size == 1) {
                this.f293b = Integer.MIN_VALUE;
            }
            this.f294c = Integer.MIN_VALUE;
        }

        public void m() {
            View viewRemove = this.f292a.remove(0);
            c cVarJ = j(viewRemove);
            cVarJ.f281e = null;
            if (this.f292a.size() == 0) {
                this.f294c = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f295d -= StaggeredGridLayoutManager.this.t.c(viewRemove);
            }
            this.f293b = Integer.MIN_VALUE;
        }

        public void n(View view) {
            c cVarJ = j(view);
            cVarJ.f281e = this;
            this.f292a.add(0, view);
            this.f293b = Integer.MIN_VALUE;
            if (this.f292a.size() == 1) {
                this.f294c = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f295d = StaggeredGridLayoutManager.this.t.c(view) + this.f295d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = -1;
        this.y = false;
        RecyclerView.m.d dVarS = RecyclerView.m.S(context, attributeSet, i, i2);
        int i3 = dVarS.f235a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        d(null);
        if (i3 != this.v) {
            this.v = i3;
            s sVar = this.t;
            this.t = this.u;
            this.u = sVar;
            K0();
        }
        int i4 = dVarS.f236b;
        d(null);
        if (i4 != this.r) {
            this.D.a();
            K0();
            this.r = i4;
            this.A = new BitSet(this.r);
            this.s = new f[this.r];
            for (int i5 = 0; i5 < this.r; i5++) {
                this.s[i5] = new f(i5);
            }
            K0();
        }
        boolean z = dVarS.f237c;
        d(null);
        e eVar = this.H;
        if (eVar != null && eVar.i != z) {
            eVar.i = z;
        }
        this.y = z;
        K0();
        this.x = new n();
        this.t = s.a(this, this.v);
        this.u = s.a(this, 1 - this.v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int A(RecyclerView.s sVar, RecyclerView.x xVar) {
        return this.v == 1 ? this.r : super.A(sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable A0() {
        int iK;
        int iK2;
        int[] iArr;
        e eVar = this.H;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.i = this.y;
        eVar2.j = this.F;
        eVar2.k = this.G;
        d dVar = this.D;
        if (dVar == null || (iArr = dVar.f282a) == null) {
            eVar2.f = 0;
        } else {
            eVar2.g = iArr;
            eVar2.f = iArr.length;
            eVar2.h = dVar.f283b;
        }
        if (y() > 0) {
            eVar2.f288b = this.F ? k1() : j1();
            View viewF1 = this.z ? f1(true) : g1(true);
            eVar2.f289c = viewF1 != null ? R(viewF1) : -1;
            int i = this.r;
            eVar2.f290d = i;
            eVar2.f291e = new int[i];
            for (int i2 = 0; i2 < this.r; i2++) {
                if (this.F) {
                    iK = this.s[i2].h(Integer.MIN_VALUE);
                    if (iK != Integer.MIN_VALUE) {
                        iK2 = this.t.g();
                        iK -= iK2;
                    }
                } else {
                    iK = this.s[i2].k(Integer.MIN_VALUE);
                    if (iK != Integer.MIN_VALUE) {
                        iK2 = this.t.k();
                        iK -= iK2;
                    }
                }
                eVar2.f291e[i2] = iK;
            }
        } else {
            eVar2.f288b = -1;
            eVar2.f289c = -1;
            eVar2.f290d = 0;
        }
        return eVar2;
    }

    public final void A1(int i, int i2) {
        for (int i3 = 0; i3 < this.r; i3++) {
            if (!this.s[i3].f292a.isEmpty()) {
                C1(this.s[i3], i, i2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void B0(int i) {
        if (i == 0) {
            a1();
        }
    }

    public final void B1(int i, RecyclerView.x xVar) {
        int iL;
        int iL2;
        int i2;
        n nVar = this.x;
        boolean z = false;
        nVar.f1989b = 0;
        nVar.f1990c = i;
        RecyclerView.w wVar = this.g;
        if (!(wVar != null && wVar.f260e) || (i2 = xVar.f266a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.z == (i2 < i)) {
                iL = this.t.l();
                iL2 = 0;
            } else {
                iL2 = this.t.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f229b;
        if (recyclerView != null && recyclerView.h) {
            this.x.f = this.t.k() - iL2;
            this.x.g = this.t.g() + iL;
        } else {
            this.x.g = this.t.f() + iL;
            this.x.f = -iL2;
        }
        n nVar2 = this.x;
        nVar2.h = false;
        nVar2.f1988a = true;
        if (this.t.i() == 0 && this.t.f() == 0) {
            z = true;
        }
        nVar2.i = z;
    }

    public final void C1(f fVar, int i, int i2) {
        int i3 = fVar.f295d;
        if (i == -1) {
            int i4 = fVar.f293b;
            if (i4 == Integer.MIN_VALUE) {
                fVar.c();
                i4 = fVar.f293b;
            }
            if (i4 + i3 > i2) {
                return;
            }
        } else {
            int i5 = fVar.f294c;
            if (i5 == Integer.MIN_VALUE) {
                fVar.b();
                i5 = fVar.f294c;
            }
            if (i5 - i3 < i2) {
                return;
            }
        }
        this.A.set(fVar.f296e, false);
    }

    public final int D1(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int L0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return y1(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void M0(int i) {
        e eVar = this.H;
        if (eVar != null && eVar.f288b != i) {
            eVar.f291e = null;
            eVar.f290d = 0;
            eVar.f288b = -1;
            eVar.f289c = -1;
        }
        this.B = i;
        this.C = Integer.MIN_VALUE;
        K0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int N0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return y1(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void Q0(Rect rect, int i, int i2) {
        int iH;
        int iH2;
        int iP = P() + O();
        int iN = N() + Q();
        if (this.v == 1) {
            iH2 = RecyclerView.m.h(i2, rect.height() + iN, L());
            iH = RecyclerView.m.h(i, (this.w * this.r) + iP, M());
        } else {
            iH = RecyclerView.m.h(i, rect.width() + iP, M());
            iH2 = RecyclerView.m.h(i2, (this.w * this.r) + iN, L());
        }
        this.f229b.setMeasuredDimension(iH, iH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int T(RecyclerView.s sVar, RecyclerView.x xVar) {
        return this.v == 0 ? this.r : super.T(sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean W() {
        return this.E != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void W0(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.f256a = i;
        X0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean Y0() {
        return this.H == null;
    }

    public final int Z0(int i) {
        if (y() == 0) {
            return this.z ? 1 : -1;
        }
        return (i < j1()) != this.z ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF a(int i) {
        int iZ0 = Z0(i);
        PointF pointF = new PointF();
        if (iZ0 == 0) {
            return null;
        }
        if (this.v == 0) {
            pointF.x = iZ0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iZ0;
        }
        return pointF;
    }

    public boolean a1() {
        int iJ1;
        if (y() != 0 && this.E != 0 && this.i) {
            if (this.z) {
                iJ1 = k1();
                j1();
            } else {
                iJ1 = j1();
                k1();
            }
            if (iJ1 == 0 && o1() != null) {
                this.D.a();
                this.h = true;
                K0();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void b0(int i) {
        super.b0(i);
        for (int i2 = 0; i2 < this.r; i2++) {
            f fVar = this.s[i2];
            int i3 = fVar.f293b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f293b = i3 + i;
            }
            int i4 = fVar.f294c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f294c = i4 + i;
            }
        }
    }

    public final int b1(RecyclerView.x xVar) {
        if (y() == 0) {
            return 0;
        }
        return b.i.b.e.i(xVar, this.t, g1(!this.L), f1(!this.L), this, this.L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void c0(int i) {
        super.c0(i);
        for (int i2 = 0; i2 < this.r; i2++) {
            f fVar = this.s[i2];
            int i3 = fVar.f293b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f293b = i3 + i;
            }
            int i4 = fVar.f294c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f294c = i4 + i;
            }
        }
    }

    public final int c1(RecyclerView.x xVar) {
        if (y() == 0) {
            return 0;
        }
        return b.i.b.e.j(xVar, this.t, g1(!this.L), f1(!this.L), this, this.L, this.z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.H != null || (recyclerView = this.f229b) == null) {
            return;
        }
        recyclerView.i(str);
    }

    public final int d1(RecyclerView.x xVar) {
        if (y() == 0) {
            return 0;
        }
        return b.i.b.e.k(xVar, this.t, g1(!this.L), f1(!this.L), this, this.L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean e() {
        return this.v == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v34, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    public final int e1(RecyclerView.s sVar, n nVar, RecyclerView.x xVar) {
        int i;
        int iL1;
        f fVar;
        ?? r2;
        int iZ;
        boolean z;
        int iZ2;
        int iK;
        int iC;
        int iK2;
        int iC2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        ?? r3;
        int i6;
        ?? r4;
        ?? r5;
        boolean z3 = false;
        this.A.set(0, this.r, true);
        if (this.x.i) {
            i = nVar.f1992e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = nVar.f1992e == 1 ? nVar.g + nVar.f1989b : nVar.f - nVar.f1989b;
        }
        A1(nVar.f1992e, i);
        int iG = this.z ? this.t.g() : this.t.k();
        boolean z4 = false;
        while (true) {
            int i7 = nVar.f1990c;
            if (!((i7 < 0 || i7 >= xVar.b()) ? z3 : true) || (!this.x.i && this.A.isEmpty())) {
                break;
            }
            View view = sVar.j(nVar.f1990c, z3, Long.MAX_VALUE).f211a;
            nVar.f1990c += nVar.f1991d;
            c cVar = (c) view.getLayoutParams();
            int iA = cVar.a();
            int[] iArr = this.D.f282a;
            int i8 = (iArr == null || iA >= iArr.length) ? -1 : iArr[iA];
            if (i8 == -1 ? true : z3) {
                if (s1(nVar.f1992e)) {
                    i5 = -1;
                    i6 = -1;
                    r3 = this.r - 1;
                } else {
                    i5 = this.r;
                    r3 = z3;
                    i6 = 1;
                }
                f fVar2 = null;
                if (nVar.f1992e == 1) {
                    int iK3 = this.t.k();
                    int i9 = Integer.MAX_VALUE;
                    while (r5 != i5) {
                        f fVar3 = this.s[r5];
                        int iH = fVar3.h(iK3);
                        if (iH < i9) {
                            r5 = r3;
                            fVar2 = fVar3;
                            i9 = iH;
                        } else {
                            r5 = r3;
                        }
                        r5 += i6;
                    }
                    r5 = r3;
                } else {
                    int iG2 = this.t.g();
                    int i10 = Integer.MIN_VALUE;
                    while (r4 != i5) {
                        f fVar4 = this.s[r4];
                        int iK4 = fVar4.k(iG2);
                        if (iK4 > i10) {
                            r4 = r3;
                            fVar2 = fVar4;
                            i10 = iK4;
                        } else {
                            r4 = r3;
                        }
                        r4 += i6;
                    }
                    r4 = r3;
                }
                fVar = fVar2;
                d dVar = this.D;
                dVar.b(iA);
                dVar.f282a[iA] = fVar.f296e;
            } else {
                fVar = this.s[i8];
            }
            f fVar5 = fVar;
            cVar.f281e = fVar5;
            if (nVar.f1992e == 1) {
                r2 = 0;
                c(view, -1, false);
            } else {
                r2 = 0;
                c(view, 0, false);
            }
            if (this.v == 1) {
                iZ = RecyclerView.m.z(this.w, this.n, r2, ((ViewGroup.MarginLayoutParams) cVar).width, r2);
                iZ2 = RecyclerView.m.z(this.q, this.o, N() + Q(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
                z = false;
            } else {
                iZ = RecyclerView.m.z(this.p, this.n, P() + O(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                z = false;
                iZ2 = RecyclerView.m.z(this.w, this.o, 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            }
            q1(view, iZ, iZ2, z);
            if (nVar.f1992e == 1) {
                iC = fVar5.h(iG);
                iK = this.t.c(view) + iC;
            } else {
                iK = fVar5.k(iG);
                iC = iK - this.t.c(view);
            }
            int i11 = nVar.f1992e;
            f fVar6 = cVar.f281e;
            if (i11 == 1) {
                fVar6.a(view);
            } else {
                fVar6.n(view);
            }
            if (p1() && this.v == 1) {
                iC2 = this.u.g() - (((this.r - 1) - fVar5.f296e) * this.w);
                iK2 = iC2 - this.u.c(view);
            } else {
                iK2 = this.u.k() + (fVar5.f296e * this.w);
                iC2 = this.u.c(view) + iK2;
            }
            if (this.v == 1) {
                i3 = iC2;
                i2 = iK;
                i4 = iK2;
                iK2 = iC;
            } else {
                i2 = iC2;
                i3 = iK;
                i4 = iC;
            }
            a0(view, i4, iK2, i3, i2);
            C1(fVar5, this.x.f1992e, i);
            u1(sVar, this.x);
            if (this.x.h && view.hasFocusable()) {
                z2 = false;
                this.A.set(fVar5.f296e, false);
            } else {
                z2 = false;
            }
            z3 = z2;
            z4 = true;
        }
        boolean z5 = z3;
        if (!z4) {
            u1(sVar, this.x);
        }
        if (this.x.f1992e == -1) {
            iL1 = this.t.k() - m1(this.t.k());
        } else {
            iL1 = l1(this.t.g()) - this.t.g();
        }
        return iL1 > 0 ? Math.min(nVar.f1989b, iL1) : z5 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f() {
        return this.v == 1;
    }

    public View f1(boolean z) {
        int iK = this.t.k();
        int iG = this.t.g();
        View view = null;
        for (int iY = y() - 1; iY >= 0; iY--) {
            View viewX = x(iY);
            int iE = this.t.e(viewX);
            int iB = this.t.b(viewX);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewX;
                }
                if (view == null) {
                    view = viewX;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.n nVar) {
        return nVar instanceof c;
    }

    public View g1(boolean z) {
        int iK = this.t.k();
        int iG = this.t.g();
        int iY = y();
        View view = null;
        for (int i = 0; i < iY; i++) {
            View viewX = x(i);
            int iE = this.t.e(viewX);
            if (this.t.b(viewX) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewX;
                }
                if (view == null) {
                    view = viewX;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void h0(RecyclerView recyclerView, RecyclerView.s sVar) {
        g0();
        Runnable runnable = this.N;
        RecyclerView recyclerView2 = this.f229b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(runnable);
        }
        for (int i = 0; i < this.r; i++) {
            this.s[i].d();
        }
        recyclerView.requestLayout();
    }

    public final void h1(RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iG;
        int iL1 = l1(Integer.MIN_VALUE);
        if (iL1 != Integer.MIN_VALUE && (iG = this.t.g() - iL1) > 0) {
            int i = iG - (-y1(-iG, sVar, xVar));
            if (!z || i <= 0) {
                return;
            }
            this.t.p(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void i(int i, int i2, RecyclerView.x xVar, RecyclerView.m.c cVar) {
        int iH;
        int iK;
        if (this.v != 0) {
            i = i2;
        }
        if (y() == 0 || i == 0) {
            return;
        }
        t1(i, xVar);
        int[] iArr = this.M;
        if (iArr == null || iArr.length < this.r) {
            this.M = new int[this.r];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.r; i4++) {
            n nVar = this.x;
            if (nVar.f1991d == -1) {
                iH = nVar.f;
                iK = this.s[i4].k(iH);
            } else {
                iH = this.s[i4].h(nVar.g);
                iK = this.x.g;
            }
            int i5 = iH - iK;
            if (i5 >= 0) {
                this.M[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.M, 0, i3);
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = this.x.f1990c;
            if (!(i7 >= 0 && i7 < xVar.b())) {
                return;
            }
            ((m.b) cVar).a(this.x.f1990c, this.M[i6]);
            n nVar2 = this.x;
            nVar2.f1990c += nVar2.f1991d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0059  */
    /* JADX WARN: Code duplicated, block: B:46:0x005b  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View i0(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        View viewS;
        int i2;
        if (y() == 0 || (viewS = s(view)) == null) {
            return null;
        }
        x1();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.v == 0 : !(i != 130 || this.v != 1)) {
                            i2 = 1;
                        }
                    } else if (this.v == 1) {
                        i2 = -1;
                    }
                    i2 = Integer.MIN_VALUE;
                } else if (this.v == 0) {
                    i2 = -1;
                } else {
                    i2 = Integer.MIN_VALUE;
                }
            } else if (this.v != 1 && p1()) {
                i2 = -1;
            } else {
                i2 = 1;
            }
        } else if (this.v != 1 && p1()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewS.getLayoutParams();
        Objects.requireNonNull(cVar);
        f fVar = cVar.f281e;
        int iK1 = i2 == 1 ? k1() : j1();
        B1(iK1, xVar);
        z1(i2);
        n nVar = this.x;
        nVar.f1990c = nVar.f1991d + iK1;
        nVar.f1989b = (int) (this.t.l() * 0.33333334f);
        n nVar2 = this.x;
        nVar2.h = true;
        nVar2.f1988a = false;
        e1(sVar, nVar2, xVar);
        this.F = this.z;
        View viewI = fVar.i(iK1, i2);
        if (viewI != null && viewI != viewS) {
            return viewI;
        }
        if (s1(i2)) {
            for (int i3 = this.r - 1; i3 >= 0; i3--) {
                View viewI2 = this.s[i3].i(iK1, i2);
                if (viewI2 != null && viewI2 != viewS) {
                    return viewI2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.r; i4++) {
                View viewI3 = this.s[i4].i(iK1, i2);
                if (viewI3 != null && viewI3 != viewS) {
                    return viewI3;
                }
            }
        }
        boolean z = (this.y ^ true) == (i2 == -1);
        View viewT = t(z ? fVar.e() : fVar.f());
        if (viewT != null && viewT != viewS) {
            return viewT;
        }
        if (s1(i2)) {
            for (int i5 = this.r - 1; i5 >= 0; i5--) {
                if (i5 != fVar.f296e) {
                    f[] fVarArr = this.s;
                    View viewT2 = t(z ? fVarArr[i5].e() : fVarArr[i5].f());
                    if (viewT2 != null && viewT2 != viewS) {
                        return viewT2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.r; i6++) {
                f[] fVarArr2 = this.s;
                View viewT3 = t(z ? fVarArr2[i6].e() : fVarArr2[i6].f());
                if (viewT3 != null && viewT3 != viewS) {
                    return viewT3;
                }
            }
        }
        return null;
    }

    public final void i1(RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iK;
        int iM1 = m1(Integer.MAX_VALUE);
        if (iM1 != Integer.MAX_VALUE && (iK = iM1 - this.t.k()) > 0) {
            int iY1 = iK - y1(iK, sVar, xVar);
            if (!z || iY1 <= 0) {
                return;
            }
            this.t.p(-iY1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j0(AccessibilityEvent accessibilityEvent) {
        RecyclerView.s sVar = this.f229b.f207c;
        k0(accessibilityEvent);
        if (y() > 0) {
            View viewG1 = g1(false);
            View viewF1 = f1(false);
            if (viewG1 == null || viewF1 == null) {
                return;
            }
            int iR = R(viewG1);
            int iR2 = R(viewF1);
            if (iR < iR2) {
                accessibilityEvent.setFromIndex(iR);
                accessibilityEvent.setToIndex(iR2);
            } else {
                accessibilityEvent.setFromIndex(iR2);
                accessibilityEvent.setToIndex(iR);
            }
        }
    }

    public int j1() {
        if (y() == 0) {
            return 0;
        }
        return R(x(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int k(RecyclerView.x xVar) {
        return b1(xVar);
    }

    public int k1() {
        int iY = y();
        if (iY == 0) {
            return 0;
        }
        return R(x(iY - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.x xVar) {
        return c1(xVar);
    }

    public final int l1(int i) {
        int iH = this.s[0].h(i);
        for (int i2 = 1; i2 < this.r; i2++) {
            int iH2 = this.s[i2].h(i);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int m(RecyclerView.x xVar) {
        return d1(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void m0(RecyclerView.s sVar, RecyclerView.x xVar, View view, b.i.j.b0.b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            l0(view, bVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.v == 0) {
            f fVar = cVar.f281e;
            i3 = fVar == null ? -1 : fVar.f296e;
            i4 = 1;
            i = -1;
            i2 = -1;
        } else {
            f fVar2 = cVar.f281e;
            i = fVar2 == null ? -1 : fVar2.f296e;
            i2 = 1;
            i3 = -1;
            i4 = -1;
        }
        bVar.j(b.i.j.b0.b.c.a(i3, i4, i, i2, false, false));
    }

    public final int m1(int i) {
        int iK = this.s[0].k(i);
        for (int i2 = 1; i2 < this.r; i2++) {
            int iK2 = this.s[i2].k(i);
            if (iK2 < iK) {
                iK = iK2;
            }
        }
        return iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n(RecyclerView.x xVar) {
        return b1(xVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void n1(int i, int i2, int i3) {
        int i4;
        int i5;
        int iK1;
        int iK2 = this.z ? k1() : j1();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.D.d(i5);
            if (i3 != 1) {
                this.D.e(i, i2);
            } else if (i3 != 2) {
                this.D.f(i, i2);
            } else if (i3 == 8) {
                this.D.f(i, 1);
                this.D.e(i2, 1);
            }
            if (i4 <= iK2) {
                return;
            }
            if (this.z) {
                iK1 = j1();
            } else {
                iK1 = k1();
            }
            if (i5 <= iK1) {
                K0();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.D.d(i5);
        if (i3 != 1) {
            this.D.e(i, i2);
        } else if (i3 != 2) {
            this.D.f(i, i2);
        } else if (i3 == 8) {
            this.D.f(i, 1);
            this.D.e(i2, 1);
        }
        if (i4 <= iK2) {
            return;
        }
        if (this.z) {
            iK1 = j1();
        } else {
            iK1 = k1();
        }
        if (i5 <= iK1) {
            K0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.x xVar) {
        return c1(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void o0(RecyclerView recyclerView, int i, int i2) {
        n1(i, i2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    public View o1() {
        int i;
        boolean z;
        View view;
        boolean z2;
        int iY = y() - 1;
        BitSet bitSet = new BitSet(this.r);
        bitSet.set(0, this.r, true);
        byte b2 = (this.v == 1 && p1()) ? (byte) 1 : (byte) -1;
        if (this.z) {
            i = -1;
        } else {
            i = iY + 1;
            iY = 0;
        }
        int i2 = iY < i ? 1 : -1;
        while (iY != i) {
            View viewX = x(iY);
            c cVar = (c) viewX.getLayoutParams();
            if (bitSet.get(cVar.f281e.f296e)) {
                f fVar = cVar.f281e;
                if (this.z) {
                    int i3 = fVar.f294c;
                    if (i3 == Integer.MIN_VALUE) {
                        fVar.b();
                        i3 = fVar.f294c;
                    }
                    if (i3 < this.t.g()) {
                        ArrayList<View> arrayList = fVar.f292a;
                        view = arrayList.get(arrayList.size() - 1);
                        Objects.requireNonNull(fVar.j(view));
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    int i4 = fVar.f293b;
                    if (i4 == Integer.MIN_VALUE) {
                        fVar.c();
                        i4 = fVar.f293b;
                    }
                    if (i4 > this.t.k()) {
                        view = fVar.f292a.get(0);
                        Objects.requireNonNull(fVar.j(view));
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    return viewX;
                }
                bitSet.clear(cVar.f281e.f296e);
            }
            int i5 = iY + i2;
            if (i5 != i) {
                View viewX2 = x(i5);
                if (this.z) {
                    int iB = this.t.b(viewX);
                    int iB2 = this.t.b(viewX2);
                    if (iB < iB2) {
                        return viewX;
                    }
                    if (iB == iB2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    int iE = this.t.e(viewX);
                    int iE2 = this.t.e(viewX2);
                    if (iE > iE2) {
                        return viewX;
                    }
                    if (iE == iE2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    if ((cVar.f281e.f296e - ((c) viewX2.getLayoutParams()).f281e.f296e < 0) != (b2 < 0)) {
                        return viewX;
                    }
                } else {
                    continue;
                }
            }
            iY += i2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int p(RecyclerView.x xVar) {
        return d1(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void p0(RecyclerView recyclerView) {
        this.D.a();
        K0();
    }

    public boolean p1() {
        return K() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void q0(RecyclerView recyclerView, int i, int i2, int i3) {
        n1(i, i2, 8);
    }

    public final void q1(View view, int i, int i2, boolean z) {
        Rect rect = this.J;
        RecyclerView recyclerView = this.f229b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect2 = this.J;
        int iD1 = D1(i, i3 + rect2.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect2.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect3 = this.J;
        int iD2 = D1(i2, i4 + rect3.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect3.bottom);
        if (z ? V0(view, iD1, iD2, cVar) : T0(view, iD1, iD2, cVar)) {
            view.measure(iD1, iD2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void r0(RecyclerView recyclerView, int i, int i2) {
        n1(i, i2, 2);
    }

    /* JADX WARN: Code duplicated, block: B:250:0x03f7  */
    public final void r1(RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        boolean z2;
        e eVar;
        boolean z3;
        int iR;
        int i;
        int iG;
        int iG2;
        int iK;
        int iE;
        boolean z4;
        b bVar = this.K;
        if (!(this.H == null && this.B == -1) && xVar.b() == 0) {
            E0(sVar);
            bVar.b();
            return;
        }
        boolean z5 = (bVar.f280e && this.B == -1 && this.H == null) ? false : true;
        if (z5) {
            bVar.b();
            e eVar2 = this.H;
            if (eVar2 != null) {
                int i2 = eVar2.f290d;
                if (i2 > 0) {
                    if (i2 == this.r) {
                        for (int i3 = 0; i3 < this.r; i3++) {
                            this.s[i3].d();
                            e eVar3 = this.H;
                            int iG3 = eVar3.f291e[i3];
                            if (iG3 != Integer.MIN_VALUE) {
                                iG3 += eVar3.j ? this.t.g() : this.t.k();
                            }
                            f fVar = this.s[i3];
                            fVar.f293b = iG3;
                            fVar.f294c = iG3;
                        }
                    } else {
                        eVar2.f291e = null;
                        eVar2.f290d = 0;
                        eVar2.f = 0;
                        eVar2.g = null;
                        eVar2.h = null;
                        eVar2.f288b = eVar2.f289c;
                    }
                }
                e eVar4 = this.H;
                this.G = eVar4.k;
                boolean z6 = eVar4.i;
                d(null);
                e eVar5 = this.H;
                if (eVar5 != null && eVar5.i != z6) {
                    eVar5.i = z6;
                }
                this.y = z6;
                K0();
                x1();
                e eVar6 = this.H;
                int i4 = eVar6.f288b;
                if (i4 != -1) {
                    this.B = i4;
                    z4 = eVar6.j;
                } else {
                    z4 = this.z;
                }
                bVar.f278c = z4;
                if (eVar6.f > 1) {
                    d dVar = this.D;
                    dVar.f282a = eVar6.g;
                    dVar.f283b = eVar6.h;
                }
            } else {
                x1();
                bVar.f278c = this.z;
            }
            if (xVar.g || (i = this.B) == -1) {
                z3 = false;
            } else if (i < 0 || i >= xVar.b()) {
                this.B = -1;
                this.C = Integer.MIN_VALUE;
                z3 = false;
            } else {
                e eVar7 = this.H;
                if (eVar7 == null || eVar7.f288b == -1 || eVar7.f290d < 1) {
                    View viewT = t(this.B);
                    if (viewT != null) {
                        bVar.f276a = this.z ? k1() : j1();
                        if (this.C != Integer.MIN_VALUE) {
                            if (bVar.f278c) {
                                iK = this.t.g() - this.C;
                                iE = this.t.b(viewT);
                            } else {
                                iK = this.t.k() + this.C;
                                iE = this.t.e(viewT);
                            }
                            iG = iK - iE;
                        } else {
                            if (this.t.c(viewT) > this.t.l()) {
                                iG2 = bVar.f278c ? this.t.g() : this.t.k();
                            } else {
                                int iE2 = this.t.e(viewT) - this.t.k();
                                if (iE2 < 0) {
                                    iG2 = -iE2;
                                } else {
                                    iG = this.t.g() - this.t.b(viewT);
                                    if (iG >= 0) {
                                        bVar.f277b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                            bVar.f277b = iG2;
                        }
                        bVar.f277b = iG;
                    } else {
                        int i5 = this.B;
                        bVar.f276a = i5;
                        int i6 = this.C;
                        if (i6 == Integer.MIN_VALUE) {
                            bVar.f278c = Z0(i5) == 1;
                            bVar.a();
                        } else {
                            bVar.f277b = bVar.f278c ? StaggeredGridLayoutManager.this.t.g() - i6 : StaggeredGridLayoutManager.this.t.k() + i6;
                        }
                        bVar.f279d = true;
                    }
                } else {
                    bVar.f277b = Integer.MIN_VALUE;
                    bVar.f276a = this.B;
                }
                z3 = true;
            }
            if (!z3) {
                boolean z7 = this.F;
                int iB = xVar.b();
                if (z7) {
                    int iY = y();
                    while (true) {
                        iY--;
                        if (iY < 0) {
                            iR = 0;
                            break;
                        }
                        iR = R(x(iY));
                        if (iR >= 0 && iR < iB) {
                            break;
                        }
                    }
                } else {
                    int iY2 = y();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= iY2) {
                            iR = 0;
                            break;
                        }
                        int iR2 = R(x(i7));
                        if (iR2 >= 0 && iR2 < iB) {
                            iR = iR2;
                            break;
                        }
                        i7++;
                    }
                }
                bVar.f276a = iR;
                bVar.f277b = Integer.MIN_VALUE;
            }
            bVar.f280e = true;
        }
        if (this.H == null && this.B == -1 && (bVar.f278c != this.F || p1() != this.G)) {
            this.D.a();
            bVar.f279d = true;
        }
        if (y() > 0 && ((eVar = this.H) == null || eVar.f290d < 1)) {
            if (bVar.f279d) {
                for (int i8 = 0; i8 < this.r; i8++) {
                    this.s[i8].d();
                    int i9 = bVar.f277b;
                    if (i9 != Integer.MIN_VALUE) {
                        f fVar2 = this.s[i8];
                        fVar2.f293b = i9;
                        fVar2.f294c = i9;
                    }
                }
            } else if (z5 || this.K.f == null) {
                for (int i10 = 0; i10 < this.r; i10++) {
                    f fVar3 = this.s[i10];
                    boolean z8 = this.z;
                    int i11 = bVar.f277b;
                    int iH = z8 ? fVar3.h(Integer.MIN_VALUE) : fVar3.k(Integer.MIN_VALUE);
                    fVar3.d();
                    if (iH != Integer.MIN_VALUE && ((!z8 || iH >= StaggeredGridLayoutManager.this.t.g()) && (z8 || iH <= StaggeredGridLayoutManager.this.t.k()))) {
                        if (i11 != Integer.MIN_VALUE) {
                            iH += i11;
                        }
                        fVar3.f294c = iH;
                        fVar3.f293b = iH;
                    }
                }
                b bVar2 = this.K;
                f[] fVarArr = this.s;
                Objects.requireNonNull(bVar2);
                int length = fVarArr.length;
                int[] iArr = bVar2.f;
                if (iArr == null || iArr.length < length) {
                    bVar2.f = new int[StaggeredGridLayoutManager.this.s.length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    bVar2.f[i12] = fVarArr[i12].k(Integer.MIN_VALUE);
                }
            } else {
                for (int i13 = 0; i13 < this.r; i13++) {
                    f fVar4 = this.s[i13];
                    fVar4.d();
                    int i14 = this.K.f[i13];
                    fVar4.f293b = i14;
                    fVar4.f294c = i14;
                }
            }
        }
        q(sVar);
        this.x.f1988a = false;
        int iL = this.u.l();
        this.w = iL / this.r;
        this.I = View.MeasureSpec.makeMeasureSpec(iL, this.u.i());
        B1(bVar.f276a, xVar);
        if (bVar.f278c) {
            z1(-1);
            e1(sVar, this.x, xVar);
            z1(1);
        } else {
            z1(1);
            e1(sVar, this.x, xVar);
            z1(-1);
        }
        n nVar = this.x;
        nVar.f1990c = bVar.f276a + nVar.f1991d;
        e1(sVar, nVar, xVar);
        if (this.u.i() != 1073741824) {
            float fMax = 0.0f;
            int iY3 = y();
            for (int i15 = 0; i15 < iY3; i15++) {
                View viewX = x(i15);
                float fC = this.u.c(viewX);
                if (fC >= fMax) {
                    Objects.requireNonNull((c) viewX.getLayoutParams());
                    fMax = Math.max(fMax, fC);
                }
            }
            int i16 = this.w;
            int iRound = Math.round(fMax * this.r);
            if (this.u.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.u.l());
            }
            this.w = iRound / this.r;
            this.I = View.MeasureSpec.makeMeasureSpec(iRound, this.u.i());
            if (this.w != i16) {
                for (int i17 = 0; i17 < iY3; i17++) {
                    View viewX2 = x(i17);
                    c cVar = (c) viewX2.getLayoutParams();
                    Objects.requireNonNull(cVar);
                    if (p1() && this.v == 1) {
                        int i18 = this.r;
                        int i19 = cVar.f281e.f296e;
                        viewX2.offsetLeftAndRight(((-((i18 - 1) - i19)) * this.w) - ((-((i18 - 1) - i19)) * i16));
                    } else {
                        int i20 = cVar.f281e.f296e;
                        int i21 = this.v;
                        int i22 = (this.w * i20) - (i20 * i16);
                        if (i21 == 1) {
                            viewX2.offsetLeftAndRight(i22);
                        } else {
                            viewX2.offsetTopAndBottom(i22);
                        }
                    }
                }
            }
        }
        if (y() > 0) {
            if (this.z) {
                h1(sVar, xVar, true);
                i1(sVar, xVar, false);
            } else {
                i1(sVar, xVar, true);
                h1(sVar, xVar, false);
            }
        }
        if (z && !xVar.g) {
            if ((this.E == 0 || y() <= 0 || o1() == null) ? false : true) {
                Runnable runnable = this.N;
                RecyclerView recyclerView = this.f229b;
                if (recyclerView != null) {
                    recyclerView.removeCallbacks(runnable);
                }
                z2 = a1();
            }
        }
        if (xVar.g) {
            this.K.b();
        }
        this.F = bVar.f278c;
        this.G = p1();
        if (z2) {
            this.K.b();
            r1(sVar, xVar, false);
        }
    }

    public final boolean s1(int i) {
        if (this.v == 0) {
            return (i == -1) != this.z;
        }
        return ((i == -1) == this.z) == p1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void t0(RecyclerView recyclerView, int i, int i2, Object obj) {
        n1(i, i2, 4);
    }

    public void t1(int i, RecyclerView.x xVar) {
        int i2;
        int iJ1;
        if (i > 0) {
            iJ1 = k1();
            i2 = 1;
        } else {
            i2 = -1;
            iJ1 = j1();
        }
        this.x.f1988a = true;
        B1(iJ1, xVar);
        z1(i2);
        n nVar = this.x;
        nVar.f1990c = iJ1 + nVar.f1991d;
        nVar.f1989b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n u() {
        return this.v == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u0(RecyclerView.s sVar, RecyclerView.x xVar) {
        r1(sVar, xVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r6.f1992e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(RecyclerView.s sVar, n nVar) {
        int iMin;
        if (!nVar.f1988a || nVar.i) {
            return;
        }
        if (nVar.f1989b != 0) {
            int i = 1;
            if (nVar.f1992e == -1) {
                int i2 = nVar.f;
                int iK = this.s[0].k(i2);
                while (i < this.r) {
                    int iK2 = this.s[i].k(i2);
                    if (iK2 > iK) {
                        iK = iK2;
                    }
                    i++;
                }
                int i3 = i2 - iK;
                int iMin2 = i3 < 0 ? nVar.g : nVar.g - Math.min(i3, nVar.f1989b);
                v1(sVar, iMin2);
                return;
            }
            int i4 = nVar.g;
            int iH = this.s[0].h(i4);
            while (i < this.r) {
                int iH2 = this.s[i].h(i4);
                if (iH2 < iH) {
                    iH = iH2;
                }
                i++;
            }
            int i5 = iH - nVar.g;
            if (i5 < 0) {
                iMin = nVar.f;
            } else {
                iMin = Math.min(i5, nVar.f1989b) + nVar.f;
            }
            w1(sVar, iMin);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n v(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void v0(RecyclerView.x xVar) {
        this.B = -1;
        this.C = Integer.MIN_VALUE;
        this.H = null;
        this.K.b();
    }

    public final void v1(RecyclerView.s sVar, int i) {
        for (int iY = y() - 1; iY >= 0; iY--) {
            View viewX = x(iY);
            if (this.t.e(viewX) < i || this.t.o(viewX) < i) {
                return;
            }
            c cVar = (c) viewX.getLayoutParams();
            Objects.requireNonNull(cVar);
            if (cVar.f281e.f292a.size() == 1) {
                return;
            }
            cVar.f281e.l();
            G0(viewX, sVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n w(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public final void w1(RecyclerView.s sVar, int i) {
        while (y() > 0) {
            View viewX = x(0);
            if (this.t.b(viewX) > i || this.t.n(viewX) > i) {
                return;
            }
            c cVar = (c) viewX.getLayoutParams();
            Objects.requireNonNull(cVar);
            if (cVar.f281e.f292a.size() == 1) {
                return;
            }
            cVar.f281e.m();
            G0(viewX, sVar);
        }
    }

    public final void x1() {
        this.z = (this.v == 1 || !p1()) ? this.y : !this.y;
    }

    public int y1(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        t1(i, xVar);
        int iE1 = e1(sVar, this.x, xVar);
        if (this.x.f1989b >= iE1) {
            i = i < 0 ? -iE1 : iE1;
        }
        this.t.p(-i);
        this.F = this.z;
        n nVar = this.x;
        nVar.f1989b = 0;
        u1(sVar, nVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void z0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.H = (e) parcelable;
            K0();
        }
    }

    public final void z1(int i) {
        n nVar = this.x;
        nVar.f1992e = i;
        nVar.f1991d = this.z != (i == -1) ? -1 : 1;
    }
}
