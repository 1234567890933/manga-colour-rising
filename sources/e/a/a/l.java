package e.a.a;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f10876b;

    public l(j jVar) {
        this.f10876b = jVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f10876b.W.getVisibility() != 0) {
            return false;
        }
        this.f10876b.y0();
        return false;
    }
}
