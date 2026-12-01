package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import b.v.c;
import c.c.a.a.d;
import c.c.a.a.e;
import c.c.a.a.f;
import c.c.a.a.g;
import c.c.a.a.h;
import c.c.a.a.i;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class PhotoView extends ImageView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f10627b;

    public PhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f10627b = new h(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public h getAttacher() {
        return this.f10627b;
    }

    public RectF getDisplayRect() {
        return this.f10627b.c();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f10627b.m;
    }

    public float getMaximumScale() {
        return this.f10627b.f;
    }

    public float getMediumScale() {
        return this.f10627b.f2911e;
    }

    public float getMinimumScale() {
        return this.f10627b.f2910d;
    }

    public float getScale() {
        return this.f10627b.l();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f10627b.A;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f10627b.g = z;
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f10627b.s();
        }
        return frame;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        h hVar = this.f10627b;
        if (hVar != null) {
            hVar.s();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        h hVar = this.f10627b;
        if (hVar != null) {
            hVar.s();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        h hVar = this.f10627b;
        if (hVar != null) {
            hVar.s();
        }
    }

    public void setMaximumScale(float f) {
        h hVar = this.f10627b;
        c.l(hVar.f2910d, hVar.f2911e, f);
        hVar.f = f;
    }

    public void setMediumScale(float f) {
        h hVar = this.f10627b;
        c.l(hVar.f2910d, f, hVar.f);
        hVar.f2911e = f;
    }

    public void setMinimumScale(float f) {
        h hVar = this.f10627b;
        c.l(f, hVar.f2911e, hVar.f);
        hVar.f2910d = f;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f10627b.t = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f10627b.j.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f10627b.u = onLongClickListener;
    }

    public void setOnMatrixChangeListener(c.c.a.a.c cVar) {
        this.f10627b.q = cVar;
    }

    public void setOnOutsidePhotoTapListener(d dVar) {
        this.f10627b.s = dVar;
    }

    public void setOnPhotoTapListener(e eVar) {
        this.f10627b.r = eVar;
    }

    public void setOnScaleChangeListener(f fVar) {
        this.f10627b.v = fVar;
    }

    public void setOnSingleFlingListener(g gVar) {
        this.f10627b.w = gVar;
    }

    public void setRotationBy(float f) {
        h hVar = this.f10627b;
        hVar.n.postRotate(f % 360.0f);
        hVar.a();
    }

    public void setRotationTo(float f) {
        h hVar = this.f10627b;
        hVar.n.setRotate(f % 360.0f);
        hVar.a();
    }

    public void setScale(float f) {
        h hVar = this.f10627b;
        hVar.r(f, hVar.i.getRight() / 2, hVar.i.getBottom() / 2, false);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        boolean z;
        h hVar = this.f10627b;
        if (hVar != null) {
            Objects.requireNonNull(hVar);
            if (scaleType == null) {
                z = false;
            } else {
                if (i.f2923a[scaleType.ordinal()] == 1) {
                    throw new IllegalStateException("Matrix scale type is not supported");
                }
                z = true;
            }
            if (!z || scaleType == hVar.A) {
                return;
            }
            hVar.A = scaleType;
            hVar.s();
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f10627b.f2909c = i;
    }

    public void setZoomable(boolean z) {
        h hVar = this.f10627b;
        hVar.z = z;
        hVar.s();
    }
}
