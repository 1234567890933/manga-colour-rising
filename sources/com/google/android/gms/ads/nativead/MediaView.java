package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.a.m;
import c.d.b.a.a.y.d;
import c.d.b.a.a.y.e;
import c.d.b.a.e.a.a5;

/* JADX INFO: loaded from: classes.dex */
public class MediaView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f10640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f10642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView.ScaleType f10643e;
    public boolean f;
    public a5 g;

    public MediaView(@RecentlyNonNull Context context, @RecentlyNonNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setImageScaleType(@RecentlyNonNull ImageView.ScaleType scaleType) {
        this.f = true;
        this.f10643e = scaleType;
        a5 a5Var = this.g;
        if (a5Var != null) {
            ((e) a5Var).a(scaleType);
        }
    }

    public void setMediaContent(@RecentlyNonNull m mVar) {
        this.f10641c = true;
        this.f10640b = mVar;
        d dVar = this.f10642d;
        if (dVar != null) {
            dVar.a(mVar);
        }
    }
}
