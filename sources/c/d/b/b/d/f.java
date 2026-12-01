package c.d.b.b.d;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.i.j.a0;
import b.i.j.p;
import com.google.android.material.appbar.AppBarLayout;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends g<View> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f10004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10005e;
    public int f;

    public f() {
        this.f10003c = new Rect();
        this.f10004d = new Rect();
        this.f10005e = 0;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10003c = new Rect();
        this.f10004d = new Rect();
        this.f10005e = 0;
    }

    @Override // c.d.b.b.d.g
    public void C(CoordinatorLayout coordinatorLayout, View view, int i) {
        int bottom;
        AppBarLayout appBarLayoutF = ((AppBarLayout.ScrollingViewBehavior) this).F(coordinatorLayout.e(view));
        if (appBarLayoutF != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
            Rect rect = this.f10003c;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, appBarLayoutF.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((appBarLayoutF.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
            a0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                AtomicInteger atomicInteger = p.f1567a;
                if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rect.left = lastWindowInsets.b() + rect.left;
                    rect.right -= lastWindowInsets.c();
                }
            }
            Rect rect2 = this.f10004d;
            int i2 = fVar.f139c;
            if (i2 == 0) {
                i2 = 8388659;
            }
            Gravity.apply(i2, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int iE = E(appBarLayoutF);
            view.layout(rect2.left, rect2.top - iE, rect2.right, rect2.bottom - iE);
            bottom = rect2.top - appBarLayoutF.getBottom();
        } else {
            coordinatorLayout.s(view, i);
            bottom = 0;
        }
        this.f10005e = bottom;
    }

    public final int E(View view) {
        int i;
        if (this.f == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f137a;
            int iE = cVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) cVar).E() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iE > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = 1.0f + (iE / i);
            }
        }
        int i2 = this.f;
        return b.i.b.e.h((int) (f * i2), 0, i2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        a0 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if (i5 != -1 && i5 != -2) {
            return false;
        }
        AppBarLayout appBarLayoutF = ((AppBarLayout.ScrollingViewBehavior) this).F(coordinatorLayout.e(view));
        if (appBarLayoutF == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size > 0) {
            AtomicInteger atomicInteger = p.f1567a;
            if (appBarLayoutF.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.t(view, i, i2, View.MeasureSpec.makeMeasureSpec((size + appBarLayoutF.getTotalScrollRange()) - appBarLayoutF.getMeasuredHeight(), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }
}
