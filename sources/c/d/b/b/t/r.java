package c.d.b.b.t;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class r extends ImageButton {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10235b;

    public r(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f10235b = getVisibility();
    }

    public r(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f10235b = getVisibility();
    }

    public final void b(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f10235b = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f10235b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f10235b = i;
    }
}
