package c.d.b.b.b0;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class j implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f9937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f9938c;

    public j(h hVar, AutoCompleteTextView autoCompleteTextView) {
        this.f9938c = hVar;
        this.f9937b = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.f9938c.j()) {
                this.f9938c.i = false;
            }
            h.h(this.f9938c, this.f9937b);
        }
        return false;
    }
}
