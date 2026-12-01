package b.r.b;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class w implements a.InterfaceC0040a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2000a;

    public w(RecyclerView recyclerView) {
        this.f2000a = recyclerView;
    }

    public void a(a.b bVar) {
        int i = bVar.f1906a;
        if (i == 1) {
            RecyclerView recyclerView = this.f2000a;
            recyclerView.n.o0(recyclerView, bVar.f1907b, bVar.f1909d);
            return;
        }
        if (i == 2) {
            RecyclerView recyclerView2 = this.f2000a;
            recyclerView2.n.r0(recyclerView2, bVar.f1907b, bVar.f1909d);
        } else if (i == 4) {
            RecyclerView recyclerView3 = this.f2000a;
            recyclerView3.n.t0(recyclerView3, bVar.f1907b, bVar.f1909d, bVar.f1908c);
        } else {
            if (i != 8) {
                return;
            }
            RecyclerView recyclerView4 = this.f2000a;
            recyclerView4.n.q0(recyclerView4, bVar.f1907b, bVar.f1909d, 1);
        }
    }

    public RecyclerView.a0 b(int i) {
        RecyclerView recyclerView = this.f2000a;
        int iH = recyclerView.f.h();
        RecyclerView.a0 a0Var = null;
        for (int i2 = 0; i2 < iH; i2++) {
            RecyclerView.a0 a0VarK = RecyclerView.K(recyclerView.f.g(i2));
            if (a0VarK != null && !a0VarK.m() && a0VarK.f213c == i) {
                if (!recyclerView.f.k(a0VarK.f211a)) {
                    a0Var = a0VarK;
                    break;
                }
                a0Var = a0VarK;
            }
        }
        if (a0Var == null || this.f2000a.f.k(a0Var.f211a)) {
            return null;
        }
        return a0Var;
    }

    public void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.f2000a;
        int iH = recyclerView.f.h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iH; i6++) {
            View viewG = recyclerView.f.g(i6);
            RecyclerView.a0 a0VarK = RecyclerView.K(viewG);
            if (a0VarK != null && !a0VarK.u() && (i4 = a0VarK.f213c) >= i && i4 < i5) {
                a0VarK.b(2);
                a0VarK.a(obj);
                ((RecyclerView.n) viewG.getLayoutParams()).f241c = true;
            }
        }
        RecyclerView.s sVar = recyclerView.f207c;
        int size = sVar.f251c.size();
        while (true) {
            size--;
            if (size < 0) {
                this.f2000a.l0 = true;
                return;
            }
            RecyclerView.a0 a0Var = sVar.f251c.get(size);
            if (a0Var != null && (i3 = a0Var.f213c) >= i && i3 < i5) {
                a0Var.b(2);
                sVar.f(size);
            }
        }
    }

    public void d(int i, int i2) {
        RecyclerView recyclerView = this.f2000a;
        int iH = recyclerView.f.h();
        for (int i3 = 0; i3 < iH; i3++) {
            RecyclerView.a0 a0VarK = RecyclerView.K(recyclerView.f.g(i3));
            if (a0VarK != null && !a0VarK.u() && a0VarK.f213c >= i) {
                a0VarK.q(i2, false);
                recyclerView.h0.f = true;
            }
        }
        RecyclerView.s sVar = recyclerView.f207c;
        int size = sVar.f251c.size();
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView.a0 a0Var = sVar.f251c.get(i4);
            if (a0Var != null && a0Var.f213c >= i) {
                a0Var.q(i2, true);
            }
        }
        recyclerView.requestLayout();
        this.f2000a.k0 = true;
    }

    public void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.f2000a;
        int iH = recyclerView.f.h();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iH; i11++) {
            RecyclerView.a0 a0VarK = RecyclerView.K(recyclerView.f.g(i11));
            if (a0VarK != null && (i9 = a0VarK.f213c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    a0VarK.q(i2 - i, false);
                } else {
                    a0VarK.q(i5, false);
                }
                recyclerView.h0.f = true;
            }
        }
        RecyclerView.s sVar = recyclerView.f207c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = sVar.f251c.size();
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.a0 a0Var = sVar.f251c.get(i12);
            if (a0Var != null && (i8 = a0Var.f213c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    a0Var.q(i2 - i, false);
                } else {
                    a0Var.q(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        this.f2000a.k0 = true;
    }
}
