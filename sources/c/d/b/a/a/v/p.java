package c.d.b.a.a.v;

import android.view.MotionEvent;
import android.view.View;
import c.d.b.a.e.a.ga2;

/* JADX INFO: loaded from: classes.dex */
public final class p implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f3170b;

    public p(t tVar) {
        this.f3170b = tVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ga2 ga2Var = this.f3170b.i;
        if (ga2Var == null) {
            return false;
        }
        ga2Var.f4733b.g(motionEvent);
        return false;
    }
}
