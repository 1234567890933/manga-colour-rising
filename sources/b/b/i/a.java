package b.b.i;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0015a f912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionMenuView f914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f915e;
    public int f;
    public b.i.j.w g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: b.b.i.a$a, reason: collision with other inner class name */
    public class C0015a implements b.i.j.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f916a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f917b;

        public C0015a() {
        }

        @Override // b.i.j.x
        public void a(View view) {
            this.f916a = true;
        }

        @Override // b.i.j.x
        public void b(View view) {
            if (this.f916a) {
                return;
            }
            a aVar = a.this;
            aVar.g = null;
            a.super.setVisibility(this.f917b);
        }

        @Override // b.i.j.x
        public void c(View view) {
            a.super.setVisibility(0);
            this.f916a = false;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f912b = new C0015a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f913c = context;
        } else {
            this.f913c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int d(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public b.i.j.w e(int i, long j) {
        b.i.j.w wVar = this.g;
        if (wVar != null) {
            wVar.b();
        }
        if (i != 0) {
            b.i.j.w wVarB = b.i.j.p.b(this);
            wVarB.a(0.0f);
            wVarB.c(j);
            C0015a c0015a = this.f912b;
            a.this.g = wVarB;
            c0015a.f917b = i;
            View view = wVarB.f1584a.get();
            if (view != null) {
                wVarB.e(view, c0015a);
            }
            return wVarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        b.i.j.w wVarB2 = b.i.j.p.b(this);
        wVarB2.a(1.0f);
        wVarB2.c(j);
        C0015a c0015a2 = this.f912b;
        a.this.g = wVarB2;
        c0015a2.f917b = i;
        View view2 = wVarB2.f1584a.get();
        if (view2 != null) {
            wVarB2.e(view2, c0015a2);
        }
        return wVarB2;
    }

    public int getAnimatedVisibility() {
        return this.g != null ? this.f912b.f917b : getVisibility();
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, b.b.b.f701a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f915e;
        if (cVar != null) {
            Configuration configuration2 = cVar.f845c.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            cVar.r = i;
            b.b.h.i.g gVar = cVar.f846d;
            if (gVar != null) {
                gVar.q(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.i = false;
        }
        if (!this.i) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.i = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            b.i.j.w wVar = this.g;
            if (wVar != null) {
                wVar.b();
            }
            super.setVisibility(i);
        }
    }
}
