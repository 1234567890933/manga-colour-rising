package b.g.c;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class g extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f1338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1339d;

    public void a() {
        if (this.f1338c == null) {
            return;
        }
        ConstraintLayout.a aVar = (ConstraintLayout.a) getLayoutParams();
        ConstraintLayout.a aVar2 = (ConstraintLayout.a) this.f1338c.getLayoutParams();
        aVar2.l0.c0 = 0;
        b.g.b.h.d.a aVarM = aVar.l0.m();
        b.g.b.h.d.a aVar3 = b.g.b.h.d.a.FIXED;
        if (aVarM != aVar3) {
            aVar.l0.M(aVar2.l0.r());
        }
        if (aVar.l0.q() != aVar3) {
            aVar.l0.H(aVar2.l0.l());
        }
        aVar2.l0.c0 = 8;
    }

    public View getContent() {
        return this.f1338c;
    }

    public int getEmptyVisibility() {
        return this.f1339d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.f1337b == i) {
            return;
        }
        View view = this.f1338c;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.a) this.f1338c.getLayoutParams()).a0 = false;
            this.f1338c = null;
        }
        this.f1337b = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.f1339d = i;
    }
}
