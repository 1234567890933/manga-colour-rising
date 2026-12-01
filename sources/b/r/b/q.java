package b.r.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class q extends s {
    public q(RecyclerView.m mVar) {
        super(mVar, null);
    }

    @Override // b.r.b.s
    public int b(View view) {
        return this.f1994a.G(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.n) view.getLayoutParams())).rightMargin;
    }

    @Override // b.r.b.s
    public int c(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return this.f1994a.F(view) + ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
    }

    @Override // b.r.b.s
    public int d(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return this.f1994a.E(view) + ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
    }

    @Override // b.r.b.s
    public int e(View view) {
        return this.f1994a.D(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.n) view.getLayoutParams())).leftMargin;
    }

    @Override // b.r.b.s
    public int f() {
        return this.f1994a.p;
    }

    @Override // b.r.b.s
    public int g() {
        RecyclerView.m mVar = this.f1994a;
        return mVar.p - mVar.P();
    }

    @Override // b.r.b.s
    public int h() {
        return this.f1994a.P();
    }

    @Override // b.r.b.s
    public int i() {
        return this.f1994a.n;
    }

    @Override // b.r.b.s
    public int j() {
        return this.f1994a.o;
    }

    @Override // b.r.b.s
    public int k() {
        return this.f1994a.O();
    }

    @Override // b.r.b.s
    public int l() {
        RecyclerView.m mVar = this.f1994a;
        return (mVar.p - mVar.O()) - this.f1994a.P();
    }

    @Override // b.r.b.s
    public int n(View view) {
        this.f1994a.V(view, true, this.f1996c);
        return this.f1996c.right;
    }

    @Override // b.r.b.s
    public int o(View view) {
        this.f1994a.V(view, true, this.f1996c);
        return this.f1996c.left;
    }

    @Override // b.r.b.s
    public void p(int i) {
        this.f1994a.b0(i);
    }
}
