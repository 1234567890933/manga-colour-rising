package c.d.b.b.p;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dialog f10159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10162e;

    public a(Dialog dialog, Rect rect) {
        this.f10159b = dialog;
        this.f10160c = rect.left;
        this.f10161d = rect.top;
        this.f10162e = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f10160c;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f10161d;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i = this.f10162e;
            motionEventObtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f10159b.onTouchEvent(motionEventObtain);
    }
}
