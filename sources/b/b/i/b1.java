package b.b.i;

import android.R;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class b1 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.b.h.i.a f930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f931c;

    public b1(c1 c1Var) {
        this.f931c = c1Var;
        this.f930b = new b.b.h.i.a(c1Var.f943a.getContext(), 0, R.id.home, 0, c1Var.i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c1 c1Var = this.f931c;
        Window.Callback callback = c1Var.l;
        if (callback == null || !c1Var.m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f930b);
    }
}
