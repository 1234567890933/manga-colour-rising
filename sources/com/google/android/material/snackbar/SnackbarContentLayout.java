package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import b.i.j.p;
import c.d.b.b.b;
import c.d.b.b.z.n;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f10774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Button f10775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10777e;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.C);
        this.f10776d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f10777e = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f10774b.getPaddingTop() == i2 && this.f10774b.getPaddingBottom() == i3) {
            return z;
        }
        TextView textView = this.f10774b;
        AtomicInteger atomicInteger = p.f1567a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i2, textView.getPaddingEnd(), i3);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i2, textView.getPaddingRight(), i3);
        return true;
    }

    public Button getActionView() {
        return this.f10775c;
    }

    public TextView getMessageView() {
        return this.f10774b;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f10774b = (TextView) findViewById(R.id.snackbar_text);
        this.f10775c = (Button) findViewById(R.id.snackbar_action);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f10776d > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.f10776d;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        boolean z = false;
        boolean z2 = this.f10774b.getLayout().getLineCount() > 1;
        if (!z2 || this.f10777e <= 0 || this.f10775c.getMeasuredWidth() <= this.f10777e) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (a(0, dimensionPixelSize, dimensionPixelSize)) {
                z = true;
            }
        } else if (a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            z = true;
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }

    public void setMaxInlineActionWidth(int i) {
        this.f10777e = i;
    }
}
