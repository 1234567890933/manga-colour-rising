package c.d.b.b.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f10136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10137c;

    public m(g gVar, v vVar) {
        this.f10137c = gVar;
        this.f10136b = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iM1 = this.f10137c.z0().m1() - 1;
        if (iM1 >= 0) {
            this.f10137c.B0(this.f10136b.e(iM1));
        }
    }
}
