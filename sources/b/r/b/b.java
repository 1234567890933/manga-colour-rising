package b.r.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0041b f1917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1918b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<View> f1919c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1920a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f1921b;

        public void a(int i) {
            if (i < 64) {
                this.f1920a &= ~(1 << i);
                return;
            }
            a aVar = this.f1921b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        public int b(int i) {
            long j;
            a aVar = this.f1921b;
            if (aVar == null) {
                if (i >= 64) {
                    j = this.f1920a;
                }
                return Long.bitCount(j);
            }
            if (i >= 64) {
                return Long.bitCount(this.f1920a) + aVar.b(i - 64);
            }
            j = this.f1920a & ((1 << i) - 1);
            return Long.bitCount(j);
        }

        public final void c() {
            if (this.f1921b == null) {
                this.f1921b = new a();
            }
        }

        public boolean d(int i) {
            if (i < 64) {
                return (this.f1920a & (1 << i)) != 0;
            }
            c();
            return this.f1921b.d(i - 64);
        }

        public void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.f1921b.e(i - 64, z);
                return;
            }
            long j = this.f1920a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f1920a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.f1921b != null) {
                c();
                this.f1921b.e(0, z2);
            }
        }

        public boolean f(int i) {
            if (i >= 64) {
                c();
                return this.f1921b.f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f1920a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f1920a = j3;
            long j4 = j - 1;
            this.f1920a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            a aVar = this.f1921b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1921b.f(0);
            }
            return z;
        }

        public void g() {
            this.f1920a = 0L;
            a aVar = this.f1921b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public void h(int i) {
            if (i < 64) {
                this.f1920a |= 1 << i;
            } else {
                c();
                this.f1921b.h(i - 64);
            }
        }

        public String toString() {
            if (this.f1921b == null) {
                return Long.toBinaryString(this.f1920a);
            }
            return this.f1921b.toString() + "xx" + Long.toBinaryString(this.f1920a);
        }
    }

    /* JADX INFO: renamed from: b.r.b.b$b, reason: collision with other inner class name */
    public interface InterfaceC0041b {
    }

    public b(InterfaceC0041b interfaceC0041b) {
        this.f1917a = interfaceC0041b;
    }

    public void a(View view, int i, boolean z) {
        int iB = i < 0 ? ((v) this.f1917a).b() : f(i);
        this.f1918b.e(iB, z);
        if (z) {
            i(view);
        }
        v vVar = (v) this.f1917a;
        vVar.f1999a.addView(view, iB);
        RecyclerView recyclerView = vVar.f1999a;
        Objects.requireNonNull(recyclerView);
        RecyclerView.K(view);
        recyclerView.S();
    }

    public void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iB = i < 0 ? ((v) this.f1917a).b() : f(i);
        this.f1918b.e(iB, z);
        if (z) {
            i(view);
        }
        v vVar = (v) this.f1917a;
        Objects.requireNonNull(vVar);
        RecyclerView.a0 a0VarK = RecyclerView.K(view);
        if (a0VarK != null) {
            if (!a0VarK.o() && !a0VarK.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(a0VarK);
                throw new IllegalArgumentException(c.a.a.a.a.q(vVar.f1999a, sb));
            }
            a0VarK.j &= -257;
        }
        vVar.f1999a.attachViewToParent(view, iB, layoutParams);
    }

    public void c(int i) {
        RecyclerView.a0 a0VarK;
        int iF = f(i);
        this.f1918b.f(iF);
        v vVar = (v) this.f1917a;
        View childAt = vVar.f1999a.getChildAt(iF);
        if (childAt != null && (a0VarK = RecyclerView.K(childAt)) != null) {
            if (a0VarK.o() && !a0VarK.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(a0VarK);
                throw new IllegalArgumentException(c.a.a.a.a.q(vVar.f1999a, sb));
            }
            a0VarK.b(256);
        }
        vVar.f1999a.detachViewFromParent(iF);
    }

    public View d(int i) {
        return ((v) this.f1917a).a(f(i));
    }

    public int e() {
        return ((v) this.f1917a).b() - this.f1919c.size();
    }

    public final int f(int i) {
        if (i < 0) {
            return -1;
        }
        int iB = ((v) this.f1917a).b();
        int i2 = i;
        while (i2 < iB) {
            int iB2 = i - (i2 - this.f1918b.b(i2));
            if (iB2 == 0) {
                while (this.f1918b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB2;
        }
        return -1;
    }

    public View g(int i) {
        return ((v) this.f1917a).f1999a.getChildAt(i);
    }

    public int h() {
        return ((v) this.f1917a).b();
    }

    public final void i(View view) {
        this.f1919c.add(view);
        v vVar = (v) this.f1917a;
        Objects.requireNonNull(vVar);
        RecyclerView.a0 a0VarK = RecyclerView.K(view);
        if (a0VarK != null) {
            RecyclerView recyclerView = vVar.f1999a;
            int importantForAccessibility = a0VarK.q;
            if (importantForAccessibility == -1) {
                View view2 = a0VarK.f211a;
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                importantForAccessibility = view2.getImportantForAccessibility();
            }
            a0VarK.p = importantForAccessibility;
            recyclerView.j0(a0VarK, 4);
        }
    }

    public int j(View view) {
        int iIndexOfChild = ((v) this.f1917a).f1999a.indexOfChild(view);
        if (iIndexOfChild == -1 || this.f1918b.d(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.f1918b.b(iIndexOfChild);
    }

    public boolean k(View view) {
        return this.f1919c.contains(view);
    }

    public final boolean l(View view) {
        if (!this.f1919c.remove(view)) {
            return false;
        }
        v vVar = (v) this.f1917a;
        Objects.requireNonNull(vVar);
        RecyclerView.a0 a0VarK = RecyclerView.K(view);
        if (a0VarK == null) {
            return true;
        }
        vVar.f1999a.j0(a0VarK, a0VarK.p);
        a0VarK.p = 0;
        return true;
    }

    public String toString() {
        return this.f1918b.toString() + ", hidden list:" + this.f1919c.size();
    }
}
