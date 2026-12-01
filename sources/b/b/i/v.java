package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class v extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f1071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f1072e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public boolean h;
    public boolean i;

    public v(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.f1071d = seekBar;
    }

    @Override // b.b.i.q
    public void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        Context context = this.f1071d.getContext();
        int[] iArr = b.b.b.g;
        a1 a1VarR = a1.r(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1071d;
        b.i.j.p.o(seekBar, seekBar.getContext(), iArr, attributeSet, a1VarR.f923b, i, 0);
        Drawable drawableH = a1VarR.h(0);
        if (drawableH != null) {
            this.f1071d.setThumb(drawableH);
        }
        Drawable drawableG = a1VarR.g(1);
        Drawable drawable = this.f1072e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f1072e = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this.f1071d);
            SeekBar seekBar2 = this.f1071d;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            drawableG.setLayoutDirection(seekBar2.getLayoutDirection());
            if (drawableG.isStateful()) {
                drawableG.setState(this.f1071d.getDrawableState());
            }
            c();
        }
        this.f1071d.invalidate();
        if (a1VarR.p(3)) {
            this.g = g0.c(a1VarR.j(3, -1), this.g);
            this.i = true;
        }
        if (a1VarR.p(2)) {
            this.f = a1VarR.c(2);
            this.h = true;
        }
        a1VarR.f923b.recycle();
        c();
    }

    public final void c() {
        Drawable drawable = this.f1072e;
        if (drawable != null) {
            if (this.h || this.i) {
                Drawable drawableMutate = drawable.mutate();
                this.f1072e = drawableMutate;
                if (this.h) {
                    drawableMutate.setTintList(this.f);
                }
                if (this.i) {
                    this.f1072e.setTintMode(this.g);
                }
                if (this.f1072e.isStateful()) {
                    this.f1072e.setState(this.f1071d.getDrawableState());
                }
            }
        }
    }

    public void d(Canvas canvas) {
        if (this.f1072e != null) {
            int max = this.f1071d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1072e.getIntrinsicWidth();
                int intrinsicHeight = this.f1072e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1072e.setBounds(-i, -i2, i, i2);
                float width = ((this.f1071d.getWidth() - this.f1071d.getPaddingLeft()) - this.f1071d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1071d.getPaddingLeft(), this.f1071d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1072e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
