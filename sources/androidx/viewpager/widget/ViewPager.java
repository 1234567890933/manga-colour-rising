package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import b.i.j.p;
import e.a.a.x;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.ViewPagerActivity;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] W = {R.attr.layout_gravity};
    public static final Comparator<e> a0 = new a();
    public static final Interpolator b0 = new b();
    public static final k c0 = new k();
    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public int H;
    public VelocityTracker I;
    public int J;
    public int K;
    public int L;
    public int M;
    public EdgeEffect N;
    public EdgeEffect O;
    public boolean P;
    public boolean Q;
    public int R;
    public List<h> S;
    public h T;
    public final Runnable U;
    public int V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<e> f308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f310e;
    public b.z.a.a f;
    public int g;
    public int h;
    public Parcelable i;
    public ClassLoader j;
    public Scroller k;
    public boolean l;
    public i m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public float r;
    public float s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public static class a implements Comparator<e> {
        @Override // java.util.Comparator
        public int compare(e eVar, e eVar2) {
            return eVar.f313b - eVar2.f313b;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager viewPager = ViewPager.this;
            viewPager.q(viewPager.g);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f316e;
    }

    public static class f extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f321e;
        public int f;

        public f() {
            super(-1, -1);
            this.f319c = 0.0f;
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f319c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.W);
            this.f318b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class g extends b.i.j.a {
        public g() {
        }

        @Override // b.i.j.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            b.z.a.a aVar;
            this.f1500a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            b.z.a.a aVar2 = ViewPager.this.f;
            accessibilityEvent.setScrollable(aVar2 != null && ((ViewPagerActivity.h) aVar2).f10980b > 1);
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f) == null) {
                return;
            }
            accessibilityEvent.setItemCount(((ViewPagerActivity.h) aVar).f10980b);
            accessibilityEvent.setFromIndex(ViewPager.this.g);
            accessibilityEvent.setToIndex(ViewPager.this.g);
        }

        @Override // b.i.j.a
        public void d(View view, b.i.j.b0.b bVar) {
            this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
            bVar.f1521a.setClassName(ViewPager.class.getName());
            b.z.a.a aVar = ViewPager.this.f;
            bVar.f1521a.setScrollable(aVar != null && ((ViewPagerActivity.h) aVar).f10980b > 1);
            if (ViewPager.this.canScrollHorizontally(1)) {
                bVar.f1521a.addAction(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                bVar.f1521a.addAction(8192);
            }
        }

        @Override // b.i.j.a
        public boolean g(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.g(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.g - 1;
            } else {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.g + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }
    }

    public interface h {
        void a(int i, float f, int i2);

        void b(int i);

        void c(int i);
    }

    public class i extends DataSetObserver {
        public i() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.e();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.e();
        }
    }

    public static class j extends b.k.a.a {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Parcelable f325e;
        public ClassLoader f;

        public static class a implements Parcelable.ClassLoaderCreator<j> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new j(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new j[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new j(parcel, classLoader);
            }
        }

        public j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? j.class.getClassLoader() : classLoader;
            this.f324d = parcel.readInt();
            this.f325e = parcel.readParcelable(classLoader);
            this.f = classLoader;
        }

        public j(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("FragmentPager.SavedState{");
            sbJ.append(Integer.toHexString(System.identityHashCode(this)));
            sbJ.append(" position=");
            sbJ.append(this.f324d);
            sbJ.append("}");
            return sbJ.toString();
        }

        @Override // b.k.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1614b, i);
            parcel.writeInt(this.f324d);
            parcel.writeParcelable(this.f325e, i);
        }
    }

    public static class k implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            f fVar = (f) view.getLayoutParams();
            f fVar2 = (f) view2.getLayoutParams();
            boolean z = fVar.f317a;
            if (z != fVar2.f317a) {
                return z ? 1 : -1;
            }
            return fVar.f321e - fVar2.f321e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f308c = new ArrayList<>();
        this.f309d = new e();
        this.f310e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.P = true;
        this.U = new c();
        this.V = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.k = new Scroller(context2, b0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f2 = context2.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.J = (int) (400.0f * f2);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.N = new EdgeEffect(context2);
        this.O = new EdgeEffect(context2);
        this.L = (int) (25.0f * f2);
        this.M = (int) (2.0f * f2);
        this.A = (int) (f2 * 16.0f);
        p.p(this, new g());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        p.q(this, new b.z.a.b(this));
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.v != z) {
            this.v = z;
        }
    }

    public e a(int i2, int i3) {
        e eVar = new e();
        eVar.f313b = i2;
        ViewPagerActivity.h hVar = (ViewPagerActivity.h) this.f;
        View viewInflate = hVar.f10983e.inflate(tech.maryandrew.mangacolorizer.R.layout.view_pager_item, (ViewGroup) this, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(tech.maryandrew.mangacolorizer.R.id.viewPagerPhotoView);
        ((RelativeLayout) viewInflate.findViewById(tech.maryandrew.mangacolorizer.R.id.recoloringLayout)).setVisibility(8);
        StringBuilder sb = new StringBuilder();
        sb.append(hVar.f10981c.getPath());
        sb.append("/");
        int i4 = i2 + 1;
        sb.append(new DecimalFormat("000").format(i4));
        sb.append(".jpeg");
        hVar.f10982d = new File(sb.toString());
        try {
            InputStream inputStreamOpenInputStream = ViewPagerActivity.this.getContentResolver().openInputStream(Uri.fromFile(hVar.f10982d));
            hVar.f = inputStreamOpenInputStream;
            ViewPagerActivity.this.A = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            imageView.setImageBitmap(ViewPagerActivity.this.A);
            if (ViewPagerActivity.this.y) {
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(0.0f);
                imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            if (hVar.f10979a && i4 == hVar.f10980b) {
                ViewPagerActivity.H.setVisibility(8);
                imageView.setClickable(false);
            }
        }
        addView(viewInflate);
        imageView.setOnClickListener(new x(hVar));
        eVar.f312a = viewInflate;
        Objects.requireNonNull(this.f);
        eVar.f315d = 1.0f;
        if (i3 < 0 || i3 >= this.f308c.size()) {
            this.f308c.add(eVar);
        } else {
            this.f308c.add(i3, eVar);
        }
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        e eVarH;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f313b == this.g) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        e eVarH;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f313b == this.g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        f fVar = (f) layoutParams;
        boolean z = fVar.f317a | (view.getClass().getAnnotation(d.class) != null);
        fVar.f317a = z;
        if (!this.u) {
            super.addView(view, i2, layoutParams);
        } else {
            if (z) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            fVar.f320d = true;
            addViewInLayout(view, i2, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    public boolean b(int i2) {
        boolean zN;
        boolean z;
        View viewFindFocus = findFocus();
        boolean zM = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z = false;
                    break;
                }
                if (parent == this) {
                    z = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                StringBuilder sbJ = c.a.a.a.a.j("arrowScroll tried to find focus based on non-child current focused view ");
                sbJ.append(sb.toString());
                Log.e("ViewPager", sbJ.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i2);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i2 == 17 || i2 == 1) {
                zM = m();
            } else if (i2 == 66 || i2 == 2) {
                zM = n();
            }
        } else if (i2 == 17) {
            int i3 = g(this.f310e, viewFindNextFocus).left;
            int i4 = g(this.f310e, viewFindFocus).left;
            if (viewFindFocus == null || i3 < i4) {
                zN = viewFindNextFocus.requestFocus();
            } else {
                zN = m();
            }
            zM = zN;
        } else if (i2 == 66) {
            int i5 = g(this.f310e, viewFindNextFocus).left;
            int i6 = g(this.f310e, viewFindFocus).left;
            if (viewFindFocus == null || i5 > i6) {
                zN = viewFindNextFocus.requestFocus();
            } else {
                zN = n();
            }
            zM = zN;
        }
        if (zM) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i2));
        }
        return zM;
    }

    public boolean c(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && c(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i2);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        if (this.f == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i2 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.r));
        }
        return i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.s));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.l = true;
        if (this.k.isFinished() || !this.k.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.k.getCurrX();
        int currY = this.k.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!o(currX)) {
                this.k.abortAnimation();
                scrollTo(0, currY);
            }
        }
        AtomicInteger atomicInteger = p.f1567a;
        postInvalidateOnAnimation();
    }

    public final void d(boolean z) {
        boolean z2 = this.V == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.k.isFinished()) {
                this.k.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.k.getCurrX();
                int currY = this.k.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.w = false;
        for (int i2 = 0; i2 < this.f308c.size(); i2++) {
            e eVar = this.f308c.get(i2);
            if (eVar.f314c) {
                eVar.f314c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (!z) {
                this.U.run();
                return;
            }
            Runnable runnable = this.U;
            AtomicInteger atomicInteger = p.f1567a;
            postOnAnimation(runnable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM;
        int i2;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zM = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode != 61) {
                            zM = false;
                        } else if (keyEvent.hasNoModifiers()) {
                            zM = b(2);
                        } else if (keyEvent.hasModifiers(1)) {
                            zM = b(1);
                        } else {
                            zM = false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zM = n();
                    } else {
                        i2 = 66;
                        zM = b(i2);
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zM = m();
                } else {
                    i2 = 17;
                    zM = b(i2);
                }
            }
            if (!zM) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e eVarH;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f313b == this.g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        b.z.a.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f) != null && ((ViewPagerActivity.h) aVar).f10980b > 1)) {
            if (!this.N.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.r * width);
                this.N.setSize(height, width);
                zDraw = false | this.N.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.O.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.s + 1.0f)) * width2);
                this.O.setSize(height2, width2);
                zDraw |= this.O.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.N.finish();
            this.O.finish();
        }
        if (zDraw) {
            AtomicInteger atomicInteger = p.f1567a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.o;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void e() {
        int i2 = ((ViewPagerActivity.h) this.f).f10980b;
        this.f307b = i2;
        boolean z = this.f308c.size() < (this.x * 2) + 1 && this.f308c.size() < i2;
        int i3 = this.g;
        for (int i4 = 0; i4 < this.f308c.size(); i4++) {
            e eVar = this.f308c.get(i4);
            b.z.a.a aVar = this.f;
            Object obj = eVar.f312a;
            Objects.requireNonNull(aVar);
        }
        Collections.sort(this.f308c, a0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                f fVar = (f) getChildAt(i5).getLayoutParams();
                if (!fVar.f317a) {
                    fVar.f319c = 0.0f;
                }
            }
            v(i3, false, true, 0);
            requestLayout();
        }
    }

    public final void f(int i2) {
        h hVar = this.T;
        if (hVar != null) {
            hVar.c(i2);
        }
        List<h> list = this.S;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                h hVar2 = this.S.get(i3);
                if (hVar2 != null) {
                    hVar2.c(i2);
                }
            }
        }
    }

    public final Rect g(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public b.z.a.a getAdapter() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        throw null;
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getPageMargin() {
        return this.n;
    }

    public e h(View view) {
        for (int i2 = 0; i2 < this.f308c.size(); i2++) {
            e eVar = this.f308c.get(i2);
            b.z.a.a aVar = this.f;
            Object obj = eVar.f312a;
            Objects.requireNonNull((ViewPagerActivity.h) aVar);
            if (view == ((FrameLayout) obj)) {
                return eVar;
            }
        }
        return null;
    }

    public final e i() {
        int i2;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f3 = clientWidth > 0 ? this.n / clientWidth : 0.0f;
        e eVar = null;
        int i3 = 0;
        int i4 = -1;
        boolean z = true;
        float f4 = 0.0f;
        while (i3 < this.f308c.size()) {
            e eVar2 = this.f308c.get(i3);
            if (!z && eVar2.f313b != (i2 = i4 + 1)) {
                eVar2 = this.f309d;
                eVar2.f316e = f2 + f4 + f3;
                eVar2.f313b = i2;
                Objects.requireNonNull(this.f);
                eVar2.f315d = 1.0f;
                i3--;
            }
            f2 = eVar2.f316e;
            float f5 = eVar2.f315d + f2 + f3;
            if (!z && scrollX < f2) {
                return eVar;
            }
            if (scrollX < f5 || i3 == this.f308c.size() - 1) {
                return eVar2;
            }
            i4 = eVar2.f313b;
            f4 = eVar2.f315d;
            i3++;
            z = false;
            eVar = eVar2;
        }
        return eVar;
    }

    public e j(int i2) {
        for (int i3 = 0; i3 < this.f308c.size(); i3++) {
            e eVar = this.f308c.get(i3);
            if (eVar.f313b == i2) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    public void k(int i2, float f2, int i3) {
        int iMax;
        int width;
        int left;
        if (this.R > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f317a) {
                    int i5 = fVar.f318b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = iMax;
                    width = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        h hVar = this.T;
        if (hVar != null) {
            hVar.a(i2, f2, i3);
        }
        List<h> list = this.S;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                h hVar2 = this.S.get(i7);
                if (hVar2 != null) {
                    hVar2.a(i2, f2, i3);
                }
            }
        }
        this.Q = true;
    }

    public final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.D = motionEvent.getX(i2);
            this.H = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean m() {
        int i2 = this.g;
        if (i2 <= 0) {
            return false;
        }
        this.w = false;
        v(i2 - 1, true, false, 0);
        return true;
    }

    public boolean n() {
        int i2;
        b.z.a.a aVar = this.f;
        if (aVar == null || (i2 = this.g) >= ((ViewPagerActivity.h) aVar).f10980b - 1) {
            return false;
        }
        this.w = false;
        v(i2 + 1, true, false, 0);
        return true;
    }

    public final boolean o(int i2) {
        if (this.f308c.size() == 0) {
            if (this.P) {
                return false;
            }
            this.Q = false;
            k(0, 0.0f, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e eVarI = i();
        int clientWidth = getClientWidth();
        int i3 = this.n;
        int i4 = clientWidth + i3;
        float f2 = clientWidth;
        int i5 = eVarI.f313b;
        float f3 = ((i2 / f2) - eVarI.f316e) / (eVarI.f315d + (i3 / f2));
        this.Q = false;
        k(i5, f3, (int) (i4 * f3));
        if (this.Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.U);
        Scroller scroller = this.k;
        if (scroller != null && !scroller.isFinished()) {
            this.k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i2;
        float f2;
        super.onDraw(canvas);
        if (this.n <= 0 || this.o == null || this.f308c.size() <= 0 || this.f == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f3 = width;
        float f4 = this.n / f3;
        int i3 = 0;
        e eVar = this.f308c.get(0);
        float f5 = eVar.f316e;
        int size = this.f308c.size();
        int i4 = eVar.f313b;
        int i5 = this.f308c.get(size - 1).f313b;
        while (i4 < i5) {
            while (true) {
                i2 = eVar.f313b;
                if (i4 <= i2 || i3 >= size) {
                    break;
                }
                i3++;
                eVar = this.f308c.get(i3);
            }
            if (i4 == i2) {
                float f6 = eVar.f316e;
                float f7 = eVar.f315d;
                f2 = (f6 + f7) * f3;
                f5 = f6 + f7 + f4;
            } else {
                Objects.requireNonNull(this.f);
                f2 = (f5 + 1.0f) * f3;
                f5 = 1.0f + f4 + f5;
            }
            if (this.n + f2 > scrollX) {
                this.o.setBounds(Math.round(f2), this.p, Math.round(this.n + f2), this.q);
                this.o.draw(canvas);
            }
            if (f2 > scrollX + width) {
                return;
            }
            i4++;
            f4 = f4;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            t();
            return false;
        }
        if (action != 0) {
            if (this.y) {
                return true;
            }
            if (this.z) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.F = x;
            this.D = x;
            float y = motionEvent.getY();
            this.G = y;
            this.E = y;
            this.H = motionEvent.getPointerId(0);
            this.z = false;
            this.l = true;
            this.k.computeScrollOffset();
            if (this.V != 2 || Math.abs(this.k.getFinalX() - this.k.getCurrX()) <= this.M) {
                d(false);
                this.y = false;
            } else {
                this.k.abortAnimation();
                this.w = false;
                q(this.g);
                this.y = true;
                s(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.H;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f2 = x2 - this.D;
                float fAbs = Math.abs(f2);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.G);
                if (f2 != 0.0f) {
                    float f3 = this.D;
                    if (!((f3 < ((float) this.B) && f2 > 0.0f) || (f3 > ((float) (getWidth() - this.B)) && f2 < 0.0f)) && c(this, false, (int) f2, (int) x2, (int) y2)) {
                        this.D = x2;
                        this.E = y2;
                        this.z = true;
                        return false;
                    }
                }
                int i3 = this.C;
                if (fAbs > i3 && fAbs * 0.5f > fAbs2) {
                    this.y = true;
                    s(true);
                    setScrollState(1);
                    float f4 = this.F;
                    float f5 = this.C;
                    this.D = f2 > 0.0f ? f4 + f5 : f4 - f5;
                    this.E = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i3) {
                    this.z = true;
                }
                if (this.y && p(x2)) {
                    AtomicInteger atomicInteger = p.f1567a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            l(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        return this.y;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        e eVarH;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f317a) {
                    int i10 = fVar.f318b;
                    int i11 = i10 & 7;
                    int i12 = i10 & 112;
                    if (i11 != 1) {
                        if (i11 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i11 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i6 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i12 != 16) {
                            if (i12 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i12 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i13 = paddingLeft + scrollX;
                            childAt.layout(i13, paddingTop, childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + paddingTop);
                            i8++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i14 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i14;
                        int i15 = paddingLeft + scrollX;
                        childAt.layout(i15, paddingTop, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i6 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i16;
                    if (i12 != 16) {
                        if (i12 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i12 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i17 = paddingLeft + scrollX;
                        childAt.layout(i17, paddingTop, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i18 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i18;
                    int i19 = paddingLeft + scrollX;
                    childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + paddingTop);
                    i8++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i6 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                f fVar2 = (f) childAt2.getLayoutParams();
                if (!fVar2.f317a && (eVarH = h(childAt2)) != null) {
                    float f2 = i20;
                    int i22 = ((int) (eVarH.f316e * f2)) + paddingLeft;
                    if (fVar2.f320d) {
                        fVar2.f320d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f2 * fVar2.f319c), 1073741824), View.MeasureSpec.makeMeasureSpec((i7 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.p = paddingTop;
        this.q = i7 - paddingBottom;
        this.R = i8;
        if (this.P) {
            z2 = false;
            u(this.g, false, 0, false);
        } else {
            z2 = false;
        }
        this.P = z2;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        f fVar;
        f fVar2;
        int i4;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i2), ViewGroup.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.B = Math.min(measuredWidth / 10, this.A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z = true;
            int i6 = 1073741824;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8 && (fVar2 = (f) childAt.getLayoutParams()) != null && fVar2.f317a) {
                int i7 = fVar2.f318b;
                int i8 = i7 & 7;
                int i9 = i7 & 112;
                boolean z2 = i9 == 48 || i9 == 80;
                if (i8 != 3 && i8 != 5) {
                    z = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z2) {
                    i4 = Integer.MIN_VALUE;
                    i10 = 1073741824;
                } else {
                    i4 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i11 = ((ViewGroup.LayoutParams) fVar2).width;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingLeft;
                    }
                    i10 = 1073741824;
                } else {
                    i11 = paddingLeft;
                }
                int i12 = ((ViewGroup.LayoutParams) fVar2).height;
                if (i12 == -2) {
                    i12 = measuredHeight;
                    i6 = i4;
                } else if (i12 == -1) {
                    i12 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i10), View.MeasureSpec.makeMeasureSpec(i12, i6));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.u = true;
        q(this.g);
        this.u = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((fVar = (f) childAt2.getLayoutParams()) == null || !fVar.f317a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * fVar.f319c), 1073741824), this.t);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        e eVarH;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i3 = 0;
            i4 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
        }
        while (i3 != i5) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f313b == this.g && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.f1614b);
        if (this.f != null) {
            v(jVar.f324d, false, true, 0);
            return;
        }
        this.h = jVar.f324d;
        this.i = jVar.f325e;
        this.j = jVar.f;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f324d = this.g;
        b.z.a.a aVar = this.f;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
            jVar.f325e = null;
        }
        return jVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.n;
            r(i2, i4, i6, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b.z.a.a aVar;
        int pointerId;
        boolean zT = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f) == null || ((ViewPagerActivity.h) aVar).f10980b == 0) {
            return false;
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.y) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.H);
                        if (iFindPointerIndex == -1) {
                            zT = t();
                        } else {
                            float x = motionEvent.getX(iFindPointerIndex);
                            float fAbs = Math.abs(x - this.D);
                            float y = motionEvent.getY(iFindPointerIndex);
                            float fAbs2 = Math.abs(y - this.E);
                            if (fAbs > this.C && fAbs > fAbs2) {
                                this.y = true;
                                s(true);
                                float f2 = this.F;
                                this.D = x - f2 > 0.0f ? f2 + this.C : f2 - this.C;
                                this.E = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.y) {
                        zT = false | p(motionEvent.getX(motionEvent.findPointerIndex(this.H)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.D = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        l(motionEvent);
                        this.D = motionEvent.getX(motionEvent.findPointerIndex(this.H));
                    }
                } else if (this.y) {
                    u(this.g, true, 0, false);
                    zT = t();
                }
            } else if (this.y) {
                VelocityTracker velocityTracker = this.I;
                velocityTracker.computeCurrentVelocity(1000, this.K);
                int xVelocity = (int) velocityTracker.getXVelocity(this.H);
                this.w = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e eVarI = i();
                float f3 = clientWidth;
                float f4 = this.n / f3;
                int iMax = eVarI.f313b;
                float f5 = ((scrollX / f3) - eVarI.f316e) / (eVarI.f315d + f4);
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.H)) - this.F)) <= this.L || Math.abs(xVelocity) <= this.J) {
                    iMax += (int) (f5 + (iMax >= this.g ? 0.4f : 0.6f));
                } else if (xVelocity <= 0) {
                    iMax++;
                }
                if (this.f308c.size() > 0) {
                    e eVar = this.f308c.get(0);
                    ArrayList<e> arrayList = this.f308c;
                    iMax = Math.max(eVar.f313b, Math.min(iMax, arrayList.get(arrayList.size() - 1).f313b));
                }
                v(iMax, true, true, xVelocity);
                zT = t();
            }
            if (zT) {
                AtomicInteger atomicInteger = p.f1567a;
                postInvalidateOnAnimation();
            }
            return true;
        }
        this.k.abortAnimation();
        this.w = false;
        q(this.g);
        float x2 = motionEvent.getX();
        this.F = x2;
        this.D = x2;
        float y2 = motionEvent.getY();
        this.G = y2;
        this.E = y2;
        pointerId = motionEvent.getPointerId(0);
        this.H = pointerId;
        if (zT) {
            AtomicInteger atomicInteger2 = p.f1567a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    public final boolean p(float f2) {
        boolean z;
        boolean z2;
        float f3 = this.D - f2;
        this.D = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.r * clientWidth;
        float f5 = this.s * clientWidth;
        boolean z3 = false;
        e eVar = this.f308c.get(0);
        ArrayList<e> arrayList = this.f308c;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f313b != 0) {
            f4 = eVar.f316e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (eVar2.f313b != ((ViewPagerActivity.h) this.f).f10980b - 1) {
            f5 = eVar2.f316e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f4) {
            if (z) {
                this.N.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z2) {
                this.O.onPull(Math.abs(scrollX - f5) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.D = (scrollX - i2) + this.D;
        scrollTo(i2, getScrollY());
        o(i2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00da A[PHI: r2 r6 r12
      0x00da: PHI (r2v20 int) = (r2v19 int), (r2v8 int), (r2v23 int) binds: [B:59:0x00d8, B:56:0x00ca, B:50:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00da: PHI (r6v6 int) = (r6v1 int), (r6v5 int), (r6v9 int) binds: [B:59:0x00d8, B:56:0x00ca, B:50:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00da: PHI (r12v5 float) = (r12v3 float), (r12v4 float), (r12v2 float) binds: [B:59:0x00d8, B:56:0x00ca, B:50:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3 A[PHI: r2 r6 r12
      0x00e3: PHI (r2v22 int) = (r2v19 int), (r2v8 int), (r2v23 int) binds: [B:59:0x00d8, B:56:0x00ca, B:50:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r6v8 int) = (r6v1 int), (r6v5 int), (r6v9 int) binds: [B:59:0x00d8, B:56:0x00ca, B:50:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r12v7 float) = (r12v3 float), (r12v4 float), (r12v2 float) binds: [B:59:0x00d8, B:56:0x00ca, B:50:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0166 A[PHI: r1 r9
      0x0166: PHI (r1v18 float) = (r1v16 float), (r1v17 float), (r1v15 float) binds: [B:93:0x0164, B:90:0x0152, B:84:0x013e] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r9v22 int) = (r9v20 int), (r9v21 int), (r9v19 int) binds: [B:93:0x0164, B:90:0x0152, B:84:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x016f A[PHI: r1 r9
      0x016f: PHI (r1v20 float) = (r1v16 float), (r1v17 float), (r1v15 float) binds: [B:93:0x0164, B:90:0x0152, B:84:0x013e] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r9v24 int) = (r9v20 int), (r9v21 int), (r9v19 int) binds: [B:93:0x0164, B:90:0x0152, B:84:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    public void q(int i2) {
        e eVarJ;
        String hexString;
        e eVarA;
        e eVarH;
        e eVarH2;
        int i3;
        int i4;
        e eVar;
        e eVar2;
        int i5 = this.g;
        if (i5 != i2) {
            eVarJ = j(i5);
            this.g = i2;
        } else {
            eVarJ = null;
        }
        if (this.f == null || this.w || getWindowToken() == null) {
            return;
        }
        Objects.requireNonNull(this.f);
        int i6 = this.x;
        int i7 = 0;
        int iMax = Math.max(0, this.g - i6);
        int i8 = ((ViewPagerActivity.h) this.f).f10980b;
        int iMin = Math.min(i8 - 1, this.g + i6);
        if (i8 != this.f307b) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sbJ = c.a.a.a.a.j("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            sbJ.append(this.f307b);
            sbJ.append(", found: ");
            sbJ.append(i8);
            sbJ.append(" Pager id: ");
            sbJ.append(hexString);
            sbJ.append(" Pager class: ");
            sbJ.append(getClass());
            sbJ.append(" Problematic adapter: ");
            sbJ.append(this.f.getClass());
            throw new IllegalStateException(sbJ.toString());
        }
        while (true) {
            if (i7 < this.f308c.size()) {
                eVarA = this.f308c.get(i7);
                int i9 = eVarA.f313b;
                int i10 = this.g;
                if (i9 >= i10) {
                    if (i9 != i10) {
                        break;
                    } else {
                        break;
                    }
                }
                i7++;
            }
            eVarA = null;
            break;
        }
        if (eVarA == null && i8 > 0) {
            eVarA = a(this.g, i7);
        }
        if (eVarA != null) {
            int i11 = i7 - 1;
            e eVar3 = i11 >= 0 ? this.f308c.get(i11) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - eVarA.f315d);
            float f2 = 0.0f;
            for (int i12 = this.g - 1; i12 >= 0; i12--) {
                if (f2 >= paddingLeft && i12 < iMax) {
                    if (eVar3 == null) {
                        break;
                    }
                    if (i12 == eVar3.f313b && !eVar3.f314c) {
                        this.f308c.remove(i11);
                        b.z.a.a aVar = this.f;
                        Object obj = eVar3.f312a;
                        Objects.requireNonNull((ViewPagerActivity.h) aVar);
                        removeView((FrameLayout) obj);
                        i11--;
                        i7--;
                        if (i11 >= 0) {
                            eVar3 = this.f308c.get(i11);
                        } else {
                            eVar3 = null;
                        }
                    }
                } else if (eVar3 == null || i12 != eVar3.f313b) {
                    f2 += a(i12, i11 + 1).f315d;
                    i7++;
                    if (i11 >= 0) {
                        eVar3 = this.f308c.get(i11);
                    } else {
                        eVar3 = null;
                    }
                } else {
                    f2 += eVar3.f315d;
                    i11--;
                    if (i11 >= 0) {
                        eVar3 = this.f308c.get(i11);
                    } else {
                        eVar3 = null;
                    }
                }
            }
            float f3 = eVarA.f315d;
            int i13 = i7 + 1;
            if (f3 < 2.0f) {
                e eVar4 = i13 < this.f308c.size() ? this.f308c.get(i13) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i14 = i13;
                for (int i15 = this.g + 1; i15 < i8; i15++) {
                    if (f3 >= paddingRight && i15 > iMin) {
                        if (eVar4 == null) {
                            break;
                        }
                        if (i15 == eVar4.f313b && !eVar4.f314c) {
                            this.f308c.remove(i14);
                            b.z.a.a aVar2 = this.f;
                            Object obj2 = eVar4.f312a;
                            Objects.requireNonNull((ViewPagerActivity.h) aVar2);
                            removeView((FrameLayout) obj2);
                            if (i14 < this.f308c.size()) {
                                eVar4 = this.f308c.get(i14);
                            } else {
                                eVar4 = null;
                            }
                        }
                    } else if (eVar4 == null || i15 != eVar4.f313b) {
                        e eVarA2 = a(i15, i14);
                        i14++;
                        f3 += eVarA2.f315d;
                        if (i14 < this.f308c.size()) {
                            eVar4 = this.f308c.get(i14);
                        } else {
                            eVar4 = null;
                        }
                    } else {
                        f3 += eVar4.f315d;
                        i14++;
                        if (i14 < this.f308c.size()) {
                            eVar4 = this.f308c.get(i14);
                        } else {
                            eVar4 = null;
                        }
                    }
                }
            }
            int i16 = ((ViewPagerActivity.h) this.f).f10980b;
            int clientWidth2 = getClientWidth();
            float f4 = clientWidth2 > 0 ? this.n / clientWidth2 : 0.0f;
            if (eVarJ != null) {
                int i17 = eVarJ.f313b;
                int i18 = eVarA.f313b;
                if (i17 < i18) {
                    float f5 = eVarJ.f316e + eVarJ.f315d + f4;
                    int i19 = 0;
                    while (true) {
                        i17++;
                        if (i17 > eVarA.f313b || i19 >= this.f308c.size()) {
                            break;
                        }
                        while (true) {
                            eVar2 = this.f308c.get(i19);
                            if (i17 <= eVar2.f313b || i19 >= this.f308c.size() - 1) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                        while (i17 < eVar2.f313b) {
                            Objects.requireNonNull(this.f);
                            f5 += 1.0f + f4;
                            i17++;
                        }
                        eVar2.f316e = f5;
                        f5 += eVar2.f315d + f4;
                    }
                } else if (i17 > i18) {
                    int size = this.f308c.size() - 1;
                    float f6 = eVarJ.f316e;
                    while (true) {
                        i17--;
                        if (i17 < eVarA.f313b || size < 0) {
                            break;
                        }
                        while (true) {
                            eVar = this.f308c.get(size);
                            if (i17 >= eVar.f313b || size <= 0) {
                                break;
                            } else {
                                size--;
                            }
                        }
                        while (i17 > eVar.f313b) {
                            Objects.requireNonNull(this.f);
                            f6 -= 1.0f + f4;
                            i17--;
                        }
                        f6 -= eVar.f315d + f4;
                        eVar.f316e = f6;
                    }
                }
            }
            int size2 = this.f308c.size();
            float f7 = eVarA.f316e;
            int i20 = eVarA.f313b;
            int i21 = i20 - 1;
            this.r = i20 == 0 ? f7 : -3.4028235E38f;
            int i22 = i16 - 1;
            this.s = i20 == i22 ? (eVarA.f315d + f7) - 1.0f : Float.MAX_VALUE;
            int i23 = i7 - 1;
            while (i23 >= 0) {
                e eVar5 = this.f308c.get(i23);
                while (true) {
                    i4 = eVar5.f313b;
                    if (i21 <= i4) {
                        break;
                    }
                    i21--;
                    Objects.requireNonNull(this.f);
                    f7 -= 1.0f + f4;
                }
                f7 -= eVar5.f315d + f4;
                eVar5.f316e = f7;
                if (i4 == 0) {
                    this.r = f7;
                }
                i23--;
                i21--;
            }
            float f8 = eVarA.f316e + eVarA.f315d + f4;
            int i24 = eVarA.f313b;
            while (true) {
                i24++;
                if (i13 >= size2) {
                    break;
                }
                e eVar6 = this.f308c.get(i13);
                while (true) {
                    i3 = eVar6.f313b;
                    if (i24 >= i3) {
                        break;
                    }
                    i24++;
                    Objects.requireNonNull(this.f);
                    f8 += 1.0f + f4;
                }
                if (i3 == i22) {
                    this.s = (eVar6.f315d + f8) - 1.0f;
                }
                eVar6.f316e = f8;
                f8 += eVar6.f315d + f4;
                i13++;
            }
            Objects.requireNonNull(this.f);
        }
        Objects.requireNonNull(this.f);
        int childCount = getChildCount();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt = getChildAt(i25);
            f fVar = (f) childAt.getLayoutParams();
            fVar.f = i25;
            if (!fVar.f317a && fVar.f319c == 0.0f && (eVarH2 = h(childAt)) != null) {
                fVar.f319c = eVarH2.f315d;
                fVar.f321e = eVarH2.f313b;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == null) {
                eVarH = null;
                break;
            }
            while (true) {
                Object parent = viewFindFocus.getParent();
                if (parent == this) {
                    eVarH = h(viewFindFocus);
                    break;
                } else {
                    if (parent == null || !(parent instanceof View)) {
                        eVarH = null;
                        break;
                    }
                    viewFindFocus = (View) parent;
                }
            }
            if (eVarH == null || eVarH.f313b != this.g) {
                for (int i26 = 0; i26 < getChildCount(); i26++) {
                    View childAt2 = getChildAt(i26);
                    e eVarH3 = h(childAt2);
                    if (eVarH3 != null && eVarH3.f313b == this.g && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public final void r(int i2, int i3, int i4, int i5) {
        int iMin;
        if (i3 <= 0 || this.f308c.isEmpty()) {
            e eVarJ = j(this.g);
            iMin = (int) ((eVarJ != null ? Math.min(eVarJ.f316e, this.s) : 0.0f) * ((i2 - getPaddingLeft()) - getPaddingRight()));
            if (iMin == getScrollX()) {
                return;
            } else {
                d(false);
            }
        } else if (!this.k.isFinished()) {
            this.k.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            iMin = (int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4));
        }
        scrollTo(iMin, getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAdapter(b.z.a.a aVar) {
        b.z.a.a aVar2 = this.f;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            Objects.requireNonNull(this.f);
            for (int i2 = 0; i2 < this.f308c.size(); i2++) {
                e eVar = this.f308c.get(i2);
                b.z.a.a aVar3 = this.f;
                int i3 = eVar.f313b;
                Object obj = eVar.f312a;
                Objects.requireNonNull((ViewPagerActivity.h) aVar3);
                removeView((FrameLayout) obj);
            }
            Objects.requireNonNull(this.f);
            this.f308c.clear();
            int i4 = 0;
            while (i4 < getChildCount()) {
                if (!((f) getChildAt(i4).getLayoutParams()).f317a) {
                    removeViewAt(i4);
                    i4--;
                }
                i4++;
            }
            this.g = 0;
            scrollTo(0, 0);
        }
        this.f = aVar;
        this.f307b = 0;
        if (aVar != null) {
            if (this.m == null) {
                this.m = new i();
            }
            synchronized (this.f) {
            }
            this.w = false;
            boolean z = this.P;
            this.P = true;
            b.z.a.a aVar4 = this.f;
            this.f307b = ((ViewPagerActivity.h) aVar4).f10980b;
            if (this.h < 0) {
                if (z) {
                    requestLayout();
                    return;
                } else {
                    q(this.g);
                    return;
                }
            }
            Objects.requireNonNull(aVar4);
            v(this.h, false, true, 0);
            this.h = -1;
            this.i = null;
            this.j = null;
        }
    }

    public void setCurrentItem(int i2) {
        this.w = false;
        v(i2, !this.P, false, 0);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.x) {
            this.x = i2;
            q(this.g);
        }
    }

    @Deprecated
    public void setOnPageChangeListener(h hVar) {
        this.T = hVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.n;
        this.n = i2;
        int width = getWidth();
        r(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(int i2) {
        Context context = getContext();
        Object obj = b.i.c.a.f1379a;
        setPageMarginDrawable(b.i.c.a.c.b(context, i2));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.o = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i2) {
        if (this.V == i2) {
            return;
        }
        this.V = i2;
        h hVar = this.T;
        if (hVar != null) {
            hVar.b(i2);
        }
        List<h> list = this.S;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                h hVar2 = this.S.get(i3);
                if (hVar2 != null) {
                    hVar2.b(i2);
                }
            }
        }
    }

    public final boolean t() {
        this.H = -1;
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
        this.N.onRelease();
        this.O.onRelease();
        return this.N.isFinished() || this.O.isFinished();
    }

    public final void u(int i2, boolean z, int i3, boolean z2) {
        int iMax;
        int scrollX;
        int iAbs;
        e eVarJ = j(i2);
        if (eVarJ != null) {
            iMax = (int) (Math.max(this.r, Math.min(eVarJ.f316e, this.s)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z) {
            if (z2) {
                f(i2);
            }
            d(false);
            scrollTo(iMax, 0);
            o(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.k;
            if ((scroller == null || scroller.isFinished()) ? false : true) {
                scrollX = this.l ? this.k.getCurrX() : this.k.getStartX();
                this.k.abortAnimation();
                setScrollingCacheEnabled(false);
            } else {
                scrollX = getScrollX();
            }
            int i4 = scrollX;
            int scrollY = getScrollY();
            int i5 = iMax - i4;
            int i6 = 0 - scrollY;
            if (i5 == 0 && i6 == 0) {
                d(false);
                q(this.g);
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i7 = clientWidth / 2;
                float f2 = clientWidth;
                float f3 = i7;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i5) * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
                int iAbs2 = Math.abs(i3);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    Objects.requireNonNull(this.f);
                    iAbs = (int) (((Math.abs(i5) / ((f2 * 1.0f) + this.n)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.l = false;
                this.k.startScroll(i4, scrollY, i5, i6, iMin);
                AtomicInteger atomicInteger = p.f1567a;
                postInvalidateOnAnimation();
            }
        }
        if (z2) {
            f(i2);
        }
    }

    public void v(int i2, boolean z, boolean z2, int i3) {
        b.z.a.a aVar = this.f;
        if (aVar == null || ((ViewPagerActivity.h) aVar).f10980b <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.g == i2 && this.f308c.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else {
            b.z.a.a aVar2 = this.f;
            if (i2 >= ((ViewPagerActivity.h) aVar2).f10980b) {
                i2 = ((ViewPagerActivity.h) aVar2).f10980b - 1;
            }
        }
        int i4 = this.x;
        int i5 = this.g;
        if (i2 > i5 + i4 || i2 < i5 - i4) {
            for (int i6 = 0; i6 < this.f308c.size(); i6++) {
                this.f308c.get(i6).f314c = true;
            }
        }
        boolean z3 = this.g != i2;
        if (!this.P) {
            q(i2);
            u(i2, z, i3, z3);
        } else {
            this.g = i2;
            if (z3) {
                f(i2);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o;
    }
}
