package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import b.b.h.i.i;
import b.b.h.i.m;
import b.b.h.i.r;
import b.b.i.a1;
import b.b.i.b0;
import b.b.i.c1;
import b.b.i.f0;
import b.b.i.g1;
import b.b.i.l;
import b.b.i.n;
import b.b.i.r0;
import b.i.j.p;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public boolean D;
    public final ArrayList<View> E;
    public final ArrayList<View> F;
    public final int[] G;
    public f H;
    public final ActionMenuView.e I;
    public c1 J;
    public b.b.i.c K;
    public d L;
    public boolean M;
    public final Runnable N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ActionMenuView f91b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f92c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f93d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageButton f94e;
    public ImageView f;
    public Drawable g;
    public CharSequence h;
    public ImageButton i;
    public View j;
    public Context k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public r0 u;
    public int v;
    public int w;
    public int x;
    public CharSequence y;
    public CharSequence z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.v();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = Toolbar.this.L;
            i iVar = dVar == null ? null : dVar.f99c;
            if (iVar != null) {
                iVar.collapseActionView();
            }
        }
    }

    public class d implements m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.b.h.i.g f98b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public i f99c;

        public d() {
        }

        @Override // b.b.h.i.m
        public int Y() {
            return 0;
        }

        @Override // b.b.h.i.m
        public void Z(Context context, b.b.h.i.g gVar) {
            i iVar;
            b.b.h.i.g gVar2 = this.f98b;
            if (gVar2 != null && (iVar = this.f99c) != null) {
                gVar2.d(iVar);
            }
            this.f98b = gVar;
        }

        @Override // b.b.h.i.m
        public void a0(Parcelable parcelable) {
        }

        @Override // b.b.h.i.m
        public void b(b.b.h.i.g gVar, boolean z) {
        }

        @Override // b.b.h.i.m
        public boolean b0(r rVar) {
            return false;
        }

        @Override // b.b.h.i.m
        public void c0(boolean z) {
            if (this.f99c != null) {
                b.b.h.i.g gVar = this.f98b;
                boolean z2 = false;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f98b.getItem(i) == this.f99c) {
                            z2 = true;
                            break;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                f0(this.f98b, this.f99c);
            }
        }

        @Override // b.b.h.i.m
        public boolean d0() {
            return false;
        }

        @Override // b.b.h.i.m
        public Parcelable e0() {
            return null;
        }

        @Override // b.b.h.i.m
        public boolean f0(b.b.h.i.g gVar, i iVar) {
            KeyEvent.Callback callback = Toolbar.this.j;
            if (callback instanceof b.b.h.b) {
                ((b.b.h.b) callback).e();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.j);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.i);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.j = null;
            int size = toolbar3.F.size();
            while (true) {
                size--;
                if (size < 0) {
                    toolbar3.F.clear();
                    this.f99c = null;
                    Toolbar.this.requestLayout();
                    iVar.C = false;
                    iVar.n.q(false);
                    return true;
                }
                toolbar3.addView(toolbar3.F.get(size));
            }
        }

        @Override // b.b.h.i.m
        public boolean g0(b.b.h.i.g gVar, i iVar) {
            Toolbar.this.c();
            ViewParent parent = Toolbar.this.i.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.i);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.i);
            }
            Toolbar.this.j = iVar.getActionView();
            this.f99c = iVar;
            ViewParent parent2 = Toolbar.this.j.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.j);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f706a = 8388611 | (toolbar4.o & 112);
                eVarGenerateDefaultLayoutParams.f101b = 2;
                toolbar4.j.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.j);
            }
            Toolbar toolbar6 = Toolbar.this;
            int childCount = toolbar6.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar6.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f101b != 2 && childAt != toolbar6.f91b) {
                    toolbar6.removeViewAt(childCount);
                    toolbar6.F.add(childAt);
                }
            }
            Toolbar.this.requestLayout();
            iVar.C = true;
            iVar.n.q(false);
            KeyEvent.Callback callback = Toolbar.this.j;
            if (callback instanceof b.b.h.b) {
                ((b.b.h.b) callback).c();
            }
            return true;
        }
    }

    public static class e extends b.b.c.a.C0009a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f101b;

        public e(int i, int i2) {
            super(i, i2);
            this.f101b = 0;
            this.f706a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f101b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f101b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f101b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(e eVar) {
            super((b.b.c.a.C0009a) eVar);
            this.f101b = 0;
            this.f101b = eVar.f101b;
        }

        public e(b.b.c.a.C0009a c0009a) {
            super(c0009a);
            this.f101b = 0;
        }
    }

    public interface f {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public static class g extends b.k.a.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f103e;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new g[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f102d = parcel.readInt();
            this.f103e = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // b.k.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1614b, i);
            parcel.writeInt(this.f102d);
            parcel.writeInt(this.f103e ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = 8388627;
        this.E = new ArrayList<>();
        this.F = new ArrayList<>();
        this.G = new int[2];
        this.I = new a();
        this.N = new b();
        Context context2 = getContext();
        int[] iArr = b.b.b.x;
        a1 a1VarR = a1.r(context2, attributeSet, iArr, i, 0);
        p.o(this, context, iArr, attributeSet, a1VarR.f923b, i, 0);
        this.m = a1VarR.m(28, 0);
        this.n = a1VarR.m(19, 0);
        this.x = a1VarR.k(0, this.x);
        this.o = a1VarR.k(2, 48);
        int iE = a1VarR.e(22, 0);
        iE = a1VarR.p(27) ? a1VarR.e(27, iE) : iE;
        this.t = iE;
        this.s = iE;
        this.r = iE;
        this.q = iE;
        int iE2 = a1VarR.e(25, -1);
        if (iE2 >= 0) {
            this.q = iE2;
        }
        int iE3 = a1VarR.e(24, -1);
        if (iE3 >= 0) {
            this.r = iE3;
        }
        int iE4 = a1VarR.e(26, -1);
        if (iE4 >= 0) {
            this.s = iE4;
        }
        int iE5 = a1VarR.e(23, -1);
        if (iE5 >= 0) {
            this.t = iE5;
        }
        this.p = a1VarR.f(13, -1);
        int iE6 = a1VarR.e(9, Integer.MIN_VALUE);
        int iE7 = a1VarR.e(5, Integer.MIN_VALUE);
        int iF = a1VarR.f(7, 0);
        int iF2 = a1VarR.f(8, 0);
        d();
        r0 r0Var = this.u;
        r0Var.h = false;
        if (iF != Integer.MIN_VALUE) {
            r0Var.f1052e = iF;
            r0Var.f1048a = iF;
        }
        if (iF2 != Integer.MIN_VALUE) {
            r0Var.f = iF2;
            r0Var.f1049b = iF2;
        }
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            r0Var.a(iE6, iE7);
        }
        this.v = a1VarR.e(10, Integer.MIN_VALUE);
        this.w = a1VarR.e(6, Integer.MIN_VALUE);
        this.g = a1VarR.g(4);
        this.h = a1VarR.o(3);
        CharSequence charSequenceO = a1VarR.o(21);
        if (!TextUtils.isEmpty(charSequenceO)) {
            setTitle(charSequenceO);
        }
        CharSequence charSequenceO2 = a1VarR.o(18);
        if (!TextUtils.isEmpty(charSequenceO2)) {
            setSubtitle(charSequenceO2);
        }
        this.k = getContext();
        setPopupTheme(a1VarR.m(17, 0));
        Drawable drawableG = a1VarR.g(16);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceO3 = a1VarR.o(15);
        if (!TextUtils.isEmpty(charSequenceO3)) {
            setNavigationContentDescription(charSequenceO3);
        }
        Drawable drawableG2 = a1VarR.g(11);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceO4 = a1VarR.o(12);
        if (!TextUtils.isEmpty(charSequenceO4)) {
            setLogoDescription(charSequenceO4);
        }
        if (a1VarR.p(29)) {
            setTitleTextColor(a1VarR.c(29));
        }
        if (a1VarR.p(20)) {
            setSubtitleTextColor(a1VarR.c(20));
        }
        if (a1VarR.p(14)) {
            getMenuInflater().inflate(a1VarR.m(14, 0), getMenu());
        }
        a1VarR.f923b.recycle();
    }

    private MenuInflater getMenuInflater() {
        return new b.b.h.f(getContext());
    }

    public final void a(List<View> list, int i) {
        AtomicInteger atomicInteger = p.f1567a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f101b == 0 && u(childAt) && j(eVar.f706a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f101b == 0 && u(childAt2) && j(eVar2.f706a) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z) {
        e eVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            eVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        }
        eVarGenerateLayoutParams.f101b = 1;
        if (!z || this.j == null) {
            addView(view, eVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateLayoutParams);
            this.F.add(view);
        }
    }

    public void c() {
        if (this.i == null) {
            l lVar = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.i = lVar;
            lVar.setImageDrawable(this.g);
            this.i.setContentDescription(this.h);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f706a = 8388611 | (this.o & 112);
            eVarGenerateDefaultLayoutParams.f101b = 2;
            this.i.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.i.setOnClickListener(new c());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public final void d() {
        if (this.u == null) {
            this.u = new r0();
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f91b;
        if (actionMenuView.q == null) {
            b.b.h.i.g gVar = (b.b.h.i.g) actionMenuView.getMenu();
            if (this.L == null) {
                this.L = new d();
            }
            this.f91b.setExpandedActionViewsExclusive(true);
            gVar.b(this.L, this.k);
        }
    }

    public final void f() {
        if (this.f91b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f91b = actionMenuView;
            actionMenuView.setPopupTheme(this.l);
            this.f91b.setOnMenuItemClickListener(this.I);
            ActionMenuView actionMenuView2 = this.f91b;
            actionMenuView2.v = null;
            actionMenuView2.w = null;
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f706a = 8388613 | (this.o & 112);
            this.f91b.setLayoutParams(eVarGenerateDefaultLayoutParams);
            b(this.f91b, false);
        }
    }

    public final void g() {
        if (this.f94e == null) {
            this.f94e = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f706a = 8388611 | (this.o & 112);
            this.f94e.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        r0 r0Var = this.u;
        if (r0Var != null) {
            return r0Var.g ? r0Var.f1048a : r0Var.f1049b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.w;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        r0 r0Var = this.u;
        if (r0Var != null) {
            return r0Var.f1048a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        r0 r0Var = this.u;
        if (r0Var != null) {
            return r0Var.f1049b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        r0 r0Var = this.u;
        if (r0Var != null) {
            return r0Var.g ? r0Var.f1049b : r0Var.f1048a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.v;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        b.b.h.i.g gVar;
        ActionMenuView actionMenuView = this.f91b;
        return actionMenuView != null && (gVar = actionMenuView.q) != null && gVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.w, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        AtomicInteger atomicInteger = p.f1567a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        AtomicInteger atomicInteger = p.f1567a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f91b.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f94e;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f94e;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public b.b.i.c getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f91b.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.k;
    }

    public int getPopupTheme() {
        return this.l;
    }

    public CharSequence getSubtitle() {
        return this.z;
    }

    public final TextView getSubtitleTextView() {
        return this.f93d;
    }

    public CharSequence getTitle() {
        return this.y;
    }

    public int getTitleMarginBottom() {
        return this.t;
    }

    public int getTitleMarginEnd() {
        return this.r;
    }

    public int getTitleMarginStart() {
        return this.q;
    }

    public int getTitleMarginTop() {
        return this.s;
    }

    public final TextView getTitleTextView() {
        return this.f92c;
    }

    public f0 getWrapper() {
        if (this.J == null) {
            this.J = new c1(this, true);
        }
        return this.J;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof b.b.c.a.C0009a) {
            return new e((b.b.c.a.C0009a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public final int j(int i) {
        AtomicInteger atomicInteger = p.f1567a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    public final int k(View view, int i) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = eVar.f706a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.x & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public final int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public void n(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.N);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0236  */
    /* JADX WARN: Code duplicated, block: B:101:0x0259  */
    /* JADX WARN: Code duplicated, block: B:103:0x025c  */
    /* JADX WARN: Code duplicated, block: B:104:0x027e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0281  */
    /* JADX WARN: Code duplicated, block: B:107:0x0286  */
    /* JADX WARN: Code duplicated, block: B:110:0x0297 A[LOOP:0: B:109:0x0295->B:110:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02b9 A[LOOP:1: B:112:0x02b7->B:113:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02de A[LOOP:2: B:115:0x02dc->B:116:0x02de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x031f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0321  */
    /* JADX WARN: Code duplicated, block: B:122:0x0325  */
    /* JADX WARN: Code duplicated, block: B:125:0x0333 A[LOOP:3: B:124:0x0331->B:125:0x0333, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x0178  */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f  */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x0212  */
    /* JADX WARN: Code duplicated, block: B:93:0x0215  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x021f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0222  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        e eVar;
        e eVar2;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int iMax2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iMax3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int size;
        int iQ2;
        int i18;
        int i19;
        int size2;
        int i20;
        ArrayList<View> arrayList;
        int i21;
        int size3;
        int i22;
        int i23;
        int measuredWidth;
        int i24;
        int i25;
        int size4;
        int i26;
        int iQ3;
        ImageView imageView;
        View view;
        ActionMenuView actionMenuView;
        ImageButton imageButton;
        AtomicInteger atomicInteger = p.f1567a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (u(this.f94e)) {
            ImageButton imageButton2 = this.f94e;
            if (z3) {
                iR = r(imageButton2, i27, iArr, iMin2);
                iQ = paddingLeft;
            } else {
                iQ = q(imageButton2, paddingLeft, iArr, iMin2);
            }
            if (u(this.i)) {
                imageButton = this.i;
                if (z3) {
                    iR = r(imageButton, iR, iArr, iMin2);
                } else {
                    iQ = q(imageButton, iQ, iArr, iMin2);
                }
            }
            if (u(this.f91b)) {
                actionMenuView = this.f91b;
                if (z3) {
                    iQ = q(actionMenuView, iQ, iArr, iMin2);
                } else {
                    iR = r(actionMenuView, iR, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i27 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i27 - currentContentInsetRight);
            if (u(this.j)) {
                view = this.j;
                if (z3) {
                    iMin = r(view, iMin, iArr, iMin2);
                } else {
                    iMax = q(view, iMax, iArr, iMin2);
                }
            }
            if (u(this.f)) {
                imageView = this.f;
                if (z3) {
                    iMin = r(imageView, iMin, iArr, iMin2);
                } else {
                    iMax = q(imageView, iMax, iArr, iMin2);
                }
            }
            zU = u(this.f92c);
            zU2 = u(this.f93d);
            if (zU) {
                e eVar3 = (e) this.f92c.getLayoutParams();
                measuredHeight = this.f92c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin + 0;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                e eVar4 = (e) this.f93d.getLayoutParams();
                measuredHeight += this.f93d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin + ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin;
            }
            if (!zU || zU2) {
                if (zU) {
                    textView = this.f92c;
                } else {
                    textView = this.f93d;
                }
                if (zU2) {
                    textView2 = this.f93d;
                } else {
                    textView2 = this.f92c;
                }
                eVar = (e) textView.getLayoutParams();
                eVar2 = (e) textView2.getLayoutParams();
                z2 = (!zU && this.f92c.getMeasuredWidth() > 0) || (zU2 && this.f93d.getMeasuredWidth() > 0);
                i5 = this.x & 112;
                i6 = paddingLeft;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.s;
                } else if (i5 != 80) {
                    iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    i14 = this.s;
                    if (iMax3 < i13 + i14) {
                        iMax3 = i13 + i14;
                    } else {
                        i15 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        i17 = this.t;
                        if (i15 < i16 + i17) {
                            iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax3;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.t) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i10 = this.q;
                    } else {
                        i10 = 0;
                    }
                    int i28 = i10 - iArr[1];
                    iMin -= Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (zU) {
                        e eVar5 = (e) this.f92c.getLayoutParams();
                        int measuredWidth2 = iMin - this.f92c.getMeasuredWidth();
                        int measuredHeight2 = this.f92c.getMeasuredHeight() + paddingTop;
                        this.f92c.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i11 = measuredWidth2 - this.r;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                    } else {
                        i11 = iMin;
                    }
                    if (zU2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f93d.getLayoutParams())).topMargin;
                        this.f93d.layout(iMin - this.f93d.getMeasuredWidth(), i29, iMin, this.f93d.getMeasuredHeight() + i29);
                        i12 = iMin - this.r;
                    } else {
                        i12 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i11, i12);
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i7 = this.q;
                    } else {
                        i7 = 0;
                    }
                    int i30 = i7 - iArr[0];
                    iMax2 = Math.max(0, i30) + iMax;
                    iArr[0] = Math.max(0, -i30);
                    if (zU) {
                        e eVar6 = (e) this.f92c.getLayoutParams();
                        int measuredWidth3 = this.f92c.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.f92c.getMeasuredHeight() + paddingTop;
                        this.f92c.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i8 = measuredWidth3 + this.r;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i8 = iMax2;
                    }
                    if (zU2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f93d.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f93d.getMeasuredWidth() + iMax2;
                        this.f93d.layout(iMax2, i31, measuredWidth4, this.f93d.getMeasuredHeight() + i31);
                        i9 = measuredWidth4 + this.r;
                    } else {
                        i9 = iMax2;
                    }
                    if (z2) {
                        iMax = Math.max(i8, i9);
                    } else {
                        iMax = iMax2;
                    }
                }
            } else {
                i6 = paddingLeft;
                iMin2 = iMin2;
            }
            a(this.E, 3);
            size = this.E.size();
            iQ2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iQ2 = q(this.E.get(i18), iQ2, iArr, iMin2);
            }
            i19 = iMin2;
            a(this.E, 5);
            size2 = this.E.size();
            for (i20 = 0; i20 < size2; i20++) {
                iMin = r(this.E.get(i20), iMin, iArr, i19);
            }
            a(this.E, 1);
            arrayList = this.E;
            int i32 = iArr[0];
            i21 = iArr[1];
            size3 = arrayList.size();
            i22 = i32;
            i23 = 0;
            measuredWidth = 0;
            while (i23 < size3) {
                View view2 = arrayList.get(i23);
                e eVar7 = (e) view2.getLayoutParams();
                int i33 = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin - i22;
                int i34 = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin - i21;
                int iMax4 = Math.max(0, i33);
                int iMax5 = Math.max(0, i34);
                int iMax6 = Math.max(0, -i33);
                int iMax7 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax4 + iMax5;
                i23++;
                i21 = iMax7;
                i22 = iMax6;
            }
            i24 = ((((width - i6) - paddingRight) / 2) + i6) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iQ2) {
                if (i25 > iMin) {
                    iQ2 = i24 - (i25 - iMin);
                } else {
                    iQ2 = i24;
                }
            }
            size4 = this.E.size();
            int i35 = iQ2;
            iQ3 = i35;
            for (i26 = 0; i26 < size4; i26++) {
                iQ3 = q(this.E.get(i26), iQ3, iArr, i19);
            }
            this.E.clear();
        }
        iQ = paddingLeft;
        iR = i27;
        if (u(this.i)) {
            imageButton = this.i;
            if (z3) {
                iR = r(imageButton, iR, iArr, iMin2);
            } else {
                iQ = q(imageButton, iQ, iArr, iMin2);
            }
        }
        if (u(this.f91b)) {
            actionMenuView = this.f91b;
            if (z3) {
                iQ = q(actionMenuView, iQ, iArr, iMin2);
            } else {
                iR = r(actionMenuView, iR, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i27 - currentContentInsetRight2);
        if (u(this.j)) {
            view = this.j;
            if (z3) {
                iMin = r(view, iMin, iArr, iMin2);
            } else {
                iMax = q(view, iMax, iArr, iMin2);
            }
        }
        if (u(this.f)) {
            imageView = this.f;
            if (z3) {
                iMin = r(imageView, iMin, iArr, iMin2);
            } else {
                iMax = q(imageView, iMax, iArr, iMin2);
            }
        }
        zU = u(this.f92c);
        zU2 = u(this.f93d);
        if (zU) {
            e eVar8 = (e) this.f92c.getLayoutParams();
            measuredHeight = this.f92c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar8).topMargin + ((ViewGroup.MarginLayoutParams) eVar8).bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            e eVar9 = (e) this.f93d.getLayoutParams();
            measuredHeight += this.f93d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar9).topMargin + ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin;
        }
        if (zU) {
            if (zU) {
                textView = this.f92c;
            } else {
                textView = this.f93d;
            }
            if (zU2) {
                textView2 = this.f93d;
            } else {
                textView2 = this.f92c;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zU) {
            }
            i5 = this.x & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.s;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i14 = this.s;
                if (iMax3 < i13 + i14) {
                    iMax3 = i13 + i14;
                } else {
                    i15 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i17 = this.t;
                    if (i15 < i16 + i17) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.t) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.q;
                } else {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zU) {
                    e eVar10 = (e) this.f92c.getLayoutParams();
                    int measuredWidth5 = iMin - this.f92c.getMeasuredWidth();
                    int measuredHeight4 = this.f92c.getMeasuredHeight() + paddingTop;
                    this.f92c.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i11 = measuredWidth5 - this.r;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) eVar10).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zU2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f93d.getLayoutParams())).topMargin;
                    this.f93d.layout(iMin - this.f93d.getMeasuredWidth(), i211, iMin, this.f93d.getMeasuredHeight() + i211);
                    i12 = iMin - this.r;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.q;
                } else {
                    i7 = 0;
                }
                int i36 = i7 - iArr[0];
                iMax2 = Math.max(0, i36) + iMax;
                iArr[0] = Math.max(0, -i36);
                if (zU) {
                    e eVar11 = (e) this.f92c.getLayoutParams();
                    int measuredWidth6 = this.f92c.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.f92c.getMeasuredHeight() + paddingTop;
                    this.f92c.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i8 = measuredWidth6 + this.r;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) eVar11).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zU2) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f93d.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f93d.getMeasuredWidth() + iMax2;
                    this.f93d.layout(iMax2, i37, measuredWidth7, this.f93d.getMeasuredHeight() + i37);
                    i9 = measuredWidth7 + this.r;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        } else {
            if (zU) {
                textView = this.f92c;
            } else {
                textView = this.f93d;
            }
            if (zU2) {
                textView2 = this.f93d;
            } else {
                textView2 = this.f92c;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zU) {
            }
            i5 = this.x & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.s;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i14 = this.s;
                if (iMax3 < i13 + i14) {
                    iMax3 = i13 + i14;
                } else {
                    i15 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i17 = this.t;
                    if (i15 < i16 + i17) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.t) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.q;
                } else {
                    i10 = 0;
                }
                int i212 = i10 - iArr[1];
                iMin -= Math.max(0, i212);
                iArr[1] = Math.max(0, -i212);
                if (zU) {
                    e eVar12 = (e) this.f92c.getLayoutParams();
                    int measuredWidth8 = iMin - this.f92c.getMeasuredWidth();
                    int measuredHeight6 = this.f92c.getMeasuredHeight() + paddingTop;
                    this.f92c.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i11 = measuredWidth8 - this.r;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) eVar12).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zU2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f93d.getLayoutParams())).topMargin;
                    this.f93d.layout(iMin - this.f93d.getMeasuredWidth(), i213, iMin, this.f93d.getMeasuredHeight() + i213);
                    i12 = iMin - this.r;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.q;
                } else {
                    i7 = 0;
                }
                int i38 = i7 - iArr[0];
                iMax2 = Math.max(0, i38) + iMax;
                iArr[0] = Math.max(0, -i38);
                if (zU) {
                    e eVar13 = (e) this.f92c.getLayoutParams();
                    int measuredWidth9 = this.f92c.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.f92c.getMeasuredHeight() + paddingTop;
                    this.f92c.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i8 = measuredWidth9 + this.r;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) eVar13).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zU2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f93d.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f93d.getMeasuredWidth() + iMax2;
                    this.f93d.layout(iMax2, i39, measuredWidth10, this.f93d.getMeasuredHeight() + i39);
                    i9 = measuredWidth10 + this.r;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        }
        a(this.E, 3);
        size = this.E.size();
        iQ2 = iMax;
        while (i18 < size) {
            iQ2 = q(this.E.get(i18), iQ2, iArr, iMin2);
        }
        i19 = iMin2;
        a(this.E, 5);
        size2 = this.E.size();
        while (i20 < size2) {
            iMin = r(this.E.get(i20), iMin, iArr, i19);
        }
        a(this.E, 1);
        arrayList = this.E;
        int i310 = iArr[0];
        i21 = iArr[1];
        size3 = arrayList.size();
        i22 = i310;
        i23 = 0;
        measuredWidth = 0;
        while (i23 < size3) {
            View view3 = arrayList.get(i23);
            e eVar14 = (e) view3.getLayoutParams();
            int i311 = ((ViewGroup.MarginLayoutParams) eVar14).leftMargin - i22;
            int i312 = ((ViewGroup.MarginLayoutParams) eVar14).rightMargin - i21;
            int iMax8 = Math.max(0, i311);
            int iMax9 = Math.max(0, i312);
            int iMax10 = Math.max(0, -i311);
            int iMax11 = Math.max(0, -i312);
            measuredWidth += view3.getMeasuredWidth() + iMax8 + iMax9;
            i23++;
            i21 = iMax11;
            i22 = iMax10;
        }
        i24 = ((((width - i6) - paddingRight) / 2) + i6) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iQ2) {
            if (i25 > iMin) {
                iQ2 = i24 - (i25 - iMin);
            } else {
                iQ2 = i24;
            }
        }
        size4 = this.E.size();
        int i313 = iQ2;
        iQ3 = i313;
        while (i26 < size4) {
            iQ3 = q(this.E.get(i26), iQ3, iArr, i19);
        }
        this.E.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        char c2;
        char c3;
        int iL;
        int iMax;
        int iCombineMeasuredStates;
        int iL2;
        int iM;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.G;
        boolean z = true;
        if (g1.b(this)) {
            c3 = 1;
            c2 = 0;
        } else {
            c2 = 1;
            c3 = 0;
        }
        if (u(this.f94e)) {
            t(this.f94e, i, 0, i2, 0, this.p);
            iL = l(this.f94e) + this.f94e.getMeasuredWidth();
            iMax = Math.max(0, m(this.f94e) + this.f94e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f94e.getMeasuredState());
        } else {
            iL = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.i)) {
            t(this.i, i, 0, i2, 0, this.p);
            iL = l(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iL) + 0;
        iArr[c3] = Math.max(0, currentContentInsetStart - iL);
        if (u(this.f91b)) {
            t(this.f91b, i, iMax3, i2, 0, this.p);
            iL2 = l(this.f91b) + this.f91b.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f91b) + this.f91b.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f91b.getMeasuredState());
        } else {
            iL2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = Math.max(currentContentInsetEnd, iL2) + iMax3;
        iArr[c2] = Math.max(0, currentContentInsetEnd - iL2);
        if (u(this.j)) {
            iMax4 += s(this.j, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, m(this.j) + this.j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.j.getMeasuredState());
        }
        if (u(this.f)) {
            iMax4 += s(this.f, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, m(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (((e) childAt.getLayoutParams()).f101b == 0 && u(childAt)) {
                iMax4 += s(childAt, i, iMax4, i2, 0, iArr);
                iMax = Math.max(iMax, m(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i4 = this.s + this.t;
        int i5 = this.q + this.r;
        if (u(this.f92c)) {
            s(this.f92c, i, iMax4 + i5, i2, i4, iArr);
            int iL3 = l(this.f92c) + this.f92c.getMeasuredWidth();
            iM = m(this.f92c) + this.f92c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f92c.getMeasuredState());
            iMax2 = iL3;
        } else {
            iM = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.f93d)) {
            iMax2 = Math.max(iMax2, s(this.f93d, i, iMax4 + i5, i2, iM + i4, iArr));
            iM = m(this.f93d) + this.f93d.getMeasuredHeight() + iM;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f93d.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, iM);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax5;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax4 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.M) {
            z = false;
            break;
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z = false;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, z ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f1614b);
        ActionMenuView actionMenuView = this.f91b;
        b.b.h.i.g gVar2 = actionMenuView != null ? actionMenuView.q : null;
        int i = gVar.f102d;
        if (i != 0 && this.L != null && gVar2 != null && (menuItemFindItem = gVar2.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f103e) {
            removeCallbacks(this.N);
            post(this.N);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        int i2;
        super.onRtlPropertiesChanged(i);
        d();
        r0 r0Var = this.u;
        boolean z = i == 1;
        if (z == r0Var.g) {
            return;
        }
        r0Var.g = z;
        if (r0Var.h) {
            if (z) {
                int i3 = r0Var.f1051d;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = r0Var.f1052e;
                }
                r0Var.f1048a = i3;
                i2 = r0Var.f1050c;
                if (i2 == Integer.MIN_VALUE) {
                }
            } else {
                int i4 = r0Var.f1050c;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = r0Var.f1052e;
                }
                r0Var.f1048a = i4;
                i2 = r0Var.f1051d;
                if (i2 == Integer.MIN_VALUE) {
                }
            }
            r0Var.f1049b = i2;
        }
        r0Var.f1048a = r0Var.f1052e;
        i2 = r0Var.f;
        r0Var.f1049b = i2;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar;
        g gVar = new g(super.onSaveInstanceState());
        d dVar = this.L;
        if (dVar != null && (iVar = dVar.f99c) != null) {
            gVar.f102d = iVar.f882a;
        }
        gVar.f103e = p();
        return gVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    public boolean p() {
        ActionMenuView actionMenuView = this.f91b;
        if (actionMenuView != null) {
            b.b.i.c cVar = actionMenuView.u;
            if (cVar != null && cVar.f()) {
                return true;
            }
        }
        return false;
    }

    public final int q(View view, int i, int[] iArr, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iK = k(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iK, iMax + measuredWidth, view.getMeasuredHeight() + iK);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + iMax;
    }

    public final int r(View view, int i, int[] iArr, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iK = k(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iK, iMax, view.getMeasuredHeight() + iK);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final int s(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(b.b.d.a.a.a(getContext(), i));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.i.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.i;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.g);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.M = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.w) {
            this.w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.v) {
            this.v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(b.b.d.a.a.a(getContext(), i));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f == null) {
                this.f = new n(getContext(), null, 0);
            }
            if (!o(this.f)) {
                b(this.f, true);
            }
        } else {
            ImageView imageView = this.f;
            if (imageView != null && o(imageView)) {
                removeView(this.f);
                this.F.remove(this.f);
            }
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f == null) {
            this.f = new n(getContext(), null, 0);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f94e;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(b.b.d.a.a.a(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f94e)) {
                b(this.f94e, true);
            }
        } else {
            ImageButton imageButton = this.f94e;
            if (imageButton != null && o(imageButton)) {
                removeView(this.f94e);
                this.F.remove(this.f94e);
            }
        }
        ImageButton imageButton2 = this.f94e;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f94e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.H = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f91b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.l != i) {
            this.l = i;
            if (i == 0) {
                this.k = getContext();
            } else {
                this.k = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f93d;
            if (textView != null && o(textView)) {
                removeView(this.f93d);
                this.F.remove(this.f93d);
            }
        } else {
            if (this.f93d == null) {
                Context context = getContext();
                b0 b0Var = new b0(context, null);
                this.f93d = b0Var;
                b0Var.setSingleLine();
                this.f93d.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.n;
                if (i != 0) {
                    this.f93d.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f93d.setTextColor(colorStateList);
                }
            }
            if (!o(this.f93d)) {
                b(this.f93d, true);
            }
        }
        TextView textView2 = this.f93d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.z = charSequence;
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        TextView textView = this.f93d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f92c;
            if (textView != null && o(textView)) {
                removeView(this.f92c);
                this.F.remove(this.f92c);
            }
        } else {
            if (this.f92c == null) {
                Context context = getContext();
                b0 b0Var = new b0(context, null);
                this.f92c = b0Var;
                b0Var.setSingleLine();
                this.f92c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.f92c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f92c.setTextColor(colorStateList);
                }
            }
            if (!o(this.f92c)) {
                b(this.f92c, true);
            }
        }
        TextView textView2 = this.f92c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.t = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.r = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.q = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f92c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final void t(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public boolean v() {
        ActionMenuView actionMenuView = this.f91b;
        if (actionMenuView != null) {
            b.b.i.c cVar = actionMenuView.u;
            if (cVar != null && cVar.g()) {
                return true;
            }
        }
        return false;
    }
}
