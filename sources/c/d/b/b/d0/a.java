package c.d.b.b.d0;

import android.view.ViewTreeObserver;
import com.google.android.material.timepicker.ClockFaceView;
import com.google.android.material.timepicker.ClockHandView;

/* JADX INFO: loaded from: classes.dex */
public class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f10013b;

    public a(ClockFaceView clockFaceView) {
        this.f10013b = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (!this.f10013b.isShown()) {
            return true;
        }
        this.f10013b.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = this.f10013b.getHeight() / 2;
        ClockFaceView clockFaceView = this.f10013b;
        int i = (height - clockFaceView.x.h) - clockFaceView.E;
        if (i != clockFaceView.v) {
            clockFaceView.v = i;
            clockFaceView.k();
            ClockHandView clockHandView = clockFaceView.x;
            clockHandView.p = clockFaceView.v;
            clockHandView.invalidate();
        }
        return true;
    }
}
