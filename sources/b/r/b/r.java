package b.r.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class r extends s {
    public r(RecyclerView.m mVar) {
        super(mVar, null);
    }

    @Override // b.r.b.s
    public int b(View view) {
        return this.f1994a.B(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.n) view.getLayoutParams())).bottomMargin;
    }

    @Override // b.r.b.s
    public int c(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return this.f1994a.E(view) + ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
    }

    @Override // b.r.b.s
    public int d(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return this.f1994a.F(view) + ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
    }

    @Override // b.r.b.s
    public int e(View view) {
        return this.f1994a.H(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.n) view.getLayoutParams())).topMargin;
    }

    @Override // b.r.b.s
    public int f() {
        return this.f1994a.q;
    }

    @Override // b.r.b.s
    public int g() {
        RecyclerView.m mVar = this.f1994a;
        return mVar.q - mVar.N();
    }

    @Override // b.r.b.s
    public int h() {
        return this.f1994a.N();
    }

    @Override // b.r.b.s
    public int i() {
        return this.f1994a.o;
    }

    @Override // b.r.b.s
    public int j() {
        return this.f1994a.n;
    }

    @Override // b.r.b.s
    public int k() {
        return this.f1994a.Q();
    }

    @Override // b.r.b.s
    public int l() {
        RecyclerView.m mVar = this.f1994a;
        return (mVar.q - mVar.Q()) - this.f1994a.N();
    }

    @Override // b.r.b.s
    public int n(View view) {
        this.f1994a.V(view, true, this.f1996c);
        return this.f1996c.bottom;
    }

    @Override // b.r.b.s
    public int o(View view) {
        this.f1994a.V(view, true, this.f1996c);
        return this.f1996c.top;
    }

    @Override // b.r.b.s
    public void p(int i) {
        this.f1994a.c0(i);
    }
}
