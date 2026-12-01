package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import b.v.c;
import c.d.b.a.a.y.d;
import c.d.b.a.a.y.e;
import c.d.b.a.c.a;
import c.d.b.a.c.b;
import c.d.b.a.e.a.at2;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.p5;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.xf;
import c.d.b.a.e.a.zs2;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class NativeAdView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f10644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p5 f10645c;

    public NativeAdView(@RecentlyNonNull Context context, @RecentlyNonNull AttributeSet attributeSet) {
        p5 p5VarD;
        super(context, attributeSet);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.f10644b = frameLayout;
        if (isInEditMode()) {
            p5VarD = null;
        } else {
            at2 at2Var = ct2.j.f3977b;
            Context context2 = frameLayout.getContext();
            Objects.requireNonNull(at2Var);
            p5VarD = new zs2(at2Var, this, frameLayout, context2).d(context2, false);
        }
        this.f10645c = p5VarD;
    }

    @RecentlyNullable
    public final View a(@RecentlyNonNull String str) {
        p5 p5Var = this.f10645c;
        if (p5Var == null) {
            return null;
        }
        try {
            a aVarW = p5Var.w(str);
            if (aVarW != null) {
                return (View) b.J1(aVarW);
            }
            return null;
        } catch (RemoteException e2) {
            c.p1("Unable to call getAssetView on delegate", e2);
            return null;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(@RecentlyNonNull View view, int i, @RecentlyNonNull ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.f10644b);
    }

    public final void b(String str, View view) {
        p5 p5Var = this.f10645c;
        if (p5Var != null) {
            try {
                p5Var.w2(str, new b(view));
            } catch (RemoteException e2) {
                c.p1("Unable to call setAssetView on delegate", e2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(@RecentlyNonNull View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f10644b;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@RecentlyNonNull MotionEvent motionEvent) {
        p5 p5Var;
        if (((Boolean) ct2.j.f.a(w2.D1)).booleanValue() && (p5Var = this.f10645c) != null) {
            try {
                p5Var.A3(new b(motionEvent));
            } catch (RemoteException e2) {
                c.p1("Unable to call handleTouchEvent on delegate", e2);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @RecentlyNullable
    public c.d.b.a.a.y.a getAdChoicesView() {
        View viewA = a("3011");
        if (viewA instanceof c.d.b.a.a.y.a) {
            return (c.d.b.a.a.y.a) viewA;
        }
        return null;
    }

    @RecentlyNullable
    public final View getAdvertiserView() {
        return a("3005");
    }

    @RecentlyNullable
    public final View getBodyView() {
        return a("3004");
    }

    @RecentlyNullable
    public final View getCallToActionView() {
        return a("3002");
    }

    @RecentlyNullable
    public final View getHeadlineView() {
        return a("3001");
    }

    @RecentlyNullable
    public final View getIconView() {
        return a("3003");
    }

    @RecentlyNullable
    public final View getImageView() {
        return a("3008");
    }

    @RecentlyNullable
    public final MediaView getMediaView() {
        View viewA = a("3010");
        if (viewA instanceof MediaView) {
            return (MediaView) viewA;
        }
        if (viewA == null) {
            return null;
        }
        c.h1("View is not an instance of MediaView");
        return null;
    }

    @RecentlyNullable
    public final View getPriceView() {
        return a("3007");
    }

    @RecentlyNullable
    public final View getStarRatingView() {
        return a("3009");
    }

    @RecentlyNullable
    public final View getStoreView() {
        return a("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@RecentlyNonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        p5 p5Var = this.f10645c;
        if (p5Var != null) {
            try {
                p5Var.f0(new b(view), i);
            } catch (RemoteException e2) {
                c.p1("Unable to call onVisibilityChanged on delegate", e2);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.f10644b);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(@RecentlyNonNull View view) {
        if (this.f10644b == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(c.d.b.a.a.y.a aVar) {
        b("3011", aVar);
    }

    public final void setAdvertiserView(View view) {
        b("3005", view);
    }

    public final void setBodyView(View view) {
        b("3004", view);
    }

    public final void setCallToActionView(View view) {
        b("3002", view);
    }

    public final void setClickConfirmingView(View view) {
        p5 p5Var = this.f10645c;
        if (p5Var != null) {
            try {
                p5Var.M(new b(view));
            } catch (RemoteException e2) {
                c.p1("Unable to call setClickConfirmingView on delegate", e2);
            }
        }
    }

    public final void setHeadlineView(View view) {
        b("3001", view);
    }

    public final void setIconView(View view) {
        b("3003", view);
    }

    public final void setImageView(View view) {
        b("3008", view);
    }

    public final void setMediaView(MediaView mediaView) {
        b("3010", mediaView);
        if (mediaView == null) {
            return;
        }
        d dVar = new d(this);
        synchronized (mediaView) {
            mediaView.f10642d = dVar;
            if (mediaView.f10641c) {
                dVar.a(mediaView.f10640b);
            }
        }
        e eVar = new e(this);
        synchronized (mediaView) {
            mediaView.g = eVar;
            if (mediaView.f) {
                eVar.a(mediaView.f10643e);
            }
        }
    }

    public void setNativeAd(@RecentlyNonNull c.d.b.a.a.y.b bVar) {
        a aVarQ;
        p5 p5Var = this.f10645c;
        if (p5Var != null) {
            try {
                xf xfVar = (xf) bVar;
                Objects.requireNonNull(xfVar);
                try {
                    aVarQ = xfVar.f8355a.q();
                } catch (RemoteException e2) {
                    c.p1("", e2);
                    aVarQ = null;
                }
                p5Var.c2(aVarQ);
            } catch (RemoteException e3) {
                c.p1("Unable to call setNativeAd on delegate", e3);
            }
        }
    }

    public final void setPriceView(View view) {
        b("3007", view);
    }

    public final void setStarRatingView(View view) {
        b("3009", view);
    }

    public final void setStoreView(View view) {
        b("3006", view);
    }
}
