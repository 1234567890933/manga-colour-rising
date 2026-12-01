package b.r.b;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {
    public static final ThreadLocal<m> f = new ThreadLocal<>();
    public static Comparator<c> g = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1977d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<RecyclerView> f1975b = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<c> f1978e = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        
            if (r0 == null) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
        
            if (r0 != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
        
            return 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
        
            return -1;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.f1986d;
            if ((recyclerView == null) == (cVar4.f1986d == null)) {
                boolean z = cVar3.f1983a;
                if (z == cVar4.f1983a) {
                    int i = cVar4.f1984b - cVar3.f1984b;
                    if (i != 0) {
                        return i;
                    }
                    int i2 = cVar3.f1985c - cVar4.f1985c;
                    if (i2 != 0) {
                        return i2;
                    }
                    return 0;
                }
            }
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.m.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f1981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1982d;

        public void a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f1982d * 2;
            int[] iArr = this.f1981c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f1981c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.f1981c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f1981c;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.f1982d++;
        }

        public void b(RecyclerView recyclerView, boolean z) {
            this.f1982d = 0;
            int[] iArr = this.f1981c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.m mVar = recyclerView.n;
            if (recyclerView.m == null || mVar == null || !mVar.k) {
                return;
            }
            if (z) {
                if (!recyclerView.f209e.g()) {
                    mVar.j(recyclerView.m.a(), this);
                }
            } else if (!recyclerView.M()) {
                mVar.i(this.f1979a, this.f1980b, recyclerView.h0, this);
            }
            int i = this.f1982d;
            if (i > mVar.l) {
                mVar.l = i;
                mVar.m = z;
                recyclerView.f207c.l();
            }
        }

        public boolean c(int i) {
            if (this.f1981c != null) {
                int i2 = this.f1982d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f1981c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f1986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1987e;
    }

    public void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f1976c == 0) {
            this.f1976c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.g0;
        bVar.f1979a = i;
        bVar.f1980b = i2;
    }

    public void b(long j) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        int size = this.f1975b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = this.f1975b.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.g0.b(recyclerView3, false);
                i += recyclerView3.g0.f1982d;
            }
        }
        this.f1978e.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = this.f1975b.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar = recyclerView4.g0;
                int iAbs = Math.abs(bVar.f1980b) + Math.abs(bVar.f1979a);
                for (int i5 = 0; i5 < bVar.f1982d * 2; i5 += 2) {
                    if (i3 >= this.f1978e.size()) {
                        cVar2 = new c();
                        this.f1978e.add(cVar2);
                    } else {
                        cVar2 = this.f1978e.get(i3);
                    }
                    int[] iArr = bVar.f1981c;
                    int i6 = iArr[i5 + 1];
                    cVar2.f1983a = i6 <= iAbs;
                    cVar2.f1984b = iAbs;
                    cVar2.f1985c = i6;
                    cVar2.f1986d = recyclerView4;
                    cVar2.f1987e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f1978e, g);
        for (int i7 = 0; i7 < this.f1978e.size() && (recyclerView = (cVar = this.f1978e.get(i7)).f1986d) != null; i7++) {
            RecyclerView.a0 a0VarC = c(recyclerView, cVar.f1987e, cVar.f1983a ? Long.MAX_VALUE : j);
            if (a0VarC != null && a0VarC.f212b != null && a0VarC.j() && !a0VarC.k() && (recyclerView2 = a0VarC.f212b.get()) != null) {
                if (recyclerView2.D && recyclerView2.f.h() != 0) {
                    recyclerView2.d0();
                }
                b bVar2 = recyclerView2.g0;
                bVar2.b(recyclerView2, true);
                if (bVar2.f1982d != 0) {
                    try {
                        int i8 = b.i.f.b.f1428a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.x xVar = recyclerView2.h0;
                        RecyclerView.e eVar = recyclerView2.m;
                        xVar.f269d = 1;
                        xVar.f270e = eVar.a();
                        xVar.g = false;
                        xVar.h = false;
                        xVar.i = false;
                        for (int i9 = 0; i9 < bVar2.f1982d * 2; i9 += 2) {
                            c(recyclerView2, bVar2.f1981c[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = b.i.f.b.f1428a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            cVar.f1983a = false;
            cVar.f1984b = 0;
            cVar.f1985c = 0;
            cVar.f1986d = null;
            cVar.f1987e = 0;
        }
    }

    public final RecyclerView.a0 c(RecyclerView recyclerView, int i, long j) {
        boolean z;
        int iH = recyclerView.f.h();
        int i2 = 0;
        while (true) {
            if (i2 >= iH) {
                z = false;
                break;
            }
            RecyclerView.a0 a0VarK = RecyclerView.K(recyclerView.f.g(i2));
            if (a0VarK.f213c == i && !a0VarK.k()) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            return null;
        }
        RecyclerView.s sVar = recyclerView.f207c;
        try {
            recyclerView.U();
            RecyclerView.a0 a0VarJ = sVar.j(i, false, j);
            if (a0VarJ != null) {
                if (!a0VarJ.j() || a0VarJ.k()) {
                    sVar.a(a0VarJ, false);
                } else {
                    sVar.g(a0VarJ.f211a);
                }
            }
            return a0VarJ;
        } finally {
            recyclerView.V(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i = b.i.f.b.f1428a;
            Trace.beginSection("RV Prefetch");
            if (this.f1975b.isEmpty()) {
                this.f1976c = 0L;
                return;
            }
            int size = this.f1975b.size();
            long jMax = 0;
            for (int i2 = 0; i2 < size; i2++) {
                RecyclerView recyclerView = this.f1975b.get(i2);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f1976c = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1977d);
                this.f1976c = 0L;
            }
        } finally {
            this.f1976c = 0L;
            int i3 = b.i.f.b.f1428a;
            Trace.endSection();
        }
    }
}
