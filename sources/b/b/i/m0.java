package b.b.i;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class m0 implements b.b.h.i.p {
    public static Method B;
    public static Method C;
    public static Method D;
    public PopupWindow A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f1023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListAdapter f1024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f1025d;
    public int g;
    public int h;
    public boolean j;
    public boolean k;
    public boolean l;
    public DataSetObserver p;
    public View q;
    public AdapterView.OnItemClickListener r;
    public final Handler w;
    public Rect y;
    public boolean z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1026e = -2;
    public int f = -2;
    public int i = 1002;
    public int m = 0;
    public int n = Integer.MAX_VALUE;
    public int o = 0;
    public final e s = new e();
    public final d t = new d();
    public final c u = new c();
    public final a v = new a();
    public final Rect x = new Rect();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = m0.this.f1025d;
            if (h0Var != null) {
                h0Var.setListSelectionHidden(true);
                h0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (m0.this.c()) {
                m0.this.a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            m0.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1) {
                if ((m0.this.A.getInputMethodMode() == 2) || m0.this.A.getContentView() == null) {
                    return;
                }
                m0 m0Var = m0.this;
                m0Var.w.removeCallbacks(m0Var.s);
                m0.this.s.run();
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = m0.this.A) != null && popupWindow.isShowing() && x >= 0 && x < m0.this.A.getWidth() && y >= 0 && y < m0.this.A.getHeight()) {
                m0 m0Var = m0.this;
                m0Var.w.postDelayed(m0Var.s, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            m0 m0Var2 = m0.this;
            m0Var2.w.removeCallbacks(m0Var2.s);
            return false;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = m0.this.f1025d;
            if (h0Var != null) {
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                if (!h0Var.isAttachedToWindow() || m0.this.f1025d.getCount() <= m0.this.f1025d.getChildCount()) {
                    return;
                }
                int childCount = m0.this.f1025d.getChildCount();
                m0 m0Var = m0.this;
                if (childCount <= m0Var.n) {
                    m0Var.A.setInputMethodMode(2);
                    m0.this.a();
                }
            }
        }
    }

    static {
        Class cls = Boolean.TYPE;
        int i = Build.VERSION.SDK_INT;
        if (i <= 28) {
            try {
                B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (i <= 23) {
            try {
                C = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public m0(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1023b = context;
        this.w = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b.b.n, i, i2);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i, i2);
        this.A = pVar;
        pVar.setInputMethodMode(1);
    }

    @Override // b.b.h.i.p
    public void a() {
        int i;
        int maxAvailableHeight;
        int i2;
        int paddingBottom;
        h0 h0Var;
        int i3 = Build.VERSION.SDK_INT;
        if (this.f1025d == null) {
            h0 h0VarQ = q(this.f1023b, !this.z);
            this.f1025d = h0VarQ;
            h0VarQ.setAdapter(this.f1024c);
            this.f1025d.setOnItemClickListener(this.r);
            this.f1025d.setFocusable(true);
            this.f1025d.setFocusableInTouchMode(true);
            this.f1025d.setOnItemSelectedListener(new l0(this));
            this.f1025d.setOnScrollListener(this.u);
            this.A.setContentView(this.f1025d);
        }
        Drawable background = this.A.getBackground();
        if (background != null) {
            background.getPadding(this.x);
            Rect rect = this.x;
            int i4 = rect.top;
            i = rect.bottom + i4;
            if (!this.j) {
                this.h = -i4;
            }
        } else {
            this.x.setEmpty();
            i = 0;
        }
        boolean z = this.A.getInputMethodMode() == 2;
        View view = this.q;
        int i5 = this.h;
        if (i3 <= 23) {
            Method method = C;
            if (method != null) {
                try {
                    maxAvailableHeight = ((Integer) method.invoke(this.A, view, Integer.valueOf(i5), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    maxAvailableHeight = this.A.getMaxAvailableHeight(view, i5);
                }
            } else {
                maxAvailableHeight = this.A.getMaxAvailableHeight(view, i5);
            }
        } else {
            maxAvailableHeight = this.A.getMaxAvailableHeight(view, i5, z);
        }
        if (this.f1026e == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i6 = this.f;
            if (i6 != -2) {
                i2 = 1073741824;
                if (i6 == -1) {
                    int i7 = this.f1023b.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.x;
                    i6 = i7 - (rect2.left + rect2.right);
                }
            } else {
                int i8 = this.f1023b.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.x;
                i6 = i8 - (rect3.left + rect3.right);
                i2 = Integer.MIN_VALUE;
            }
            int iA = this.f1025d.a(View.MeasureSpec.makeMeasureSpec(i6, i2), maxAvailableHeight - 0, -1);
            paddingBottom = iA + (iA > 0 ? this.f1025d.getPaddingBottom() + this.f1025d.getPaddingTop() + i + 0 : 0);
        }
        boolean z2 = this.A.getInputMethodMode() == 2;
        this.A.setWindowLayoutType(this.i);
        if (this.A.isShowing()) {
            View view2 = this.q;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (view2.isAttachedToWindow()) {
                int width = this.f;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.q.getWidth();
                }
                int i9 = this.f1026e;
                if (i9 == -1) {
                    if (!z2) {
                        paddingBottom = -1;
                    }
                    if (z2) {
                        this.A.setWidth(this.f == -1 ? -1 : 0);
                        this.A.setHeight(0);
                    } else {
                        this.A.setWidth(this.f == -1 ? -1 : 0);
                        this.A.setHeight(-1);
                    }
                } else if (i9 != -2) {
                    paddingBottom = i9;
                }
                this.A.setOutsideTouchable(true);
                this.A.update(this.q, this.g, this.h, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.q.getWidth();
        }
        int i10 = this.f1026e;
        if (i10 == -1) {
            paddingBottom = -1;
        } else if (i10 != -2) {
            paddingBottom = i10;
        }
        this.A.setWidth(width2);
        this.A.setHeight(paddingBottom);
        if (i3 <= 28) {
            Method method2 = B;
            if (method2 != null) {
                try {
                    method2.invoke(this.A, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.A.setIsClippedToScreen(true);
        }
        this.A.setOutsideTouchable(true);
        this.A.setTouchInterceptor(this.t);
        if (this.l) {
            this.A.setOverlapAnchor(this.k);
        }
        if (i3 <= 28) {
            Method method3 = D;
            if (method3 != null) {
                try {
                    method3.invoke(this.A, this.y);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            this.A.setEpicenterBounds(this.y);
        }
        this.A.showAsDropDown(this.q, this.g, this.h, this.m);
        this.f1025d.setSelection(-1);
        if ((!this.z || this.f1025d.isInTouchMode()) && (h0Var = this.f1025d) != null) {
            h0Var.setListSelectionHidden(true);
            h0Var.requestLayout();
        }
        if (this.z) {
            return;
        }
        this.w.post(this.v);
    }

    public int b() {
        return this.g;
    }

    @Override // b.b.h.i.p
    public boolean c() {
        return this.A.isShowing();
    }

    @Override // b.b.h.i.p
    public void dismiss() {
        this.A.dismiss();
        this.A.setContentView(null);
        this.f1025d = null;
        this.w.removeCallbacks(this.s);
    }

    public Drawable f() {
        return this.A.getBackground();
    }

    @Override // b.b.h.i.p
    public ListView g() {
        return this.f1025d;
    }

    public void i(Drawable drawable) {
        this.A.setBackgroundDrawable(drawable);
    }

    public void j(int i) {
        this.h = i;
        this.j = true;
    }

    public void l(int i) {
        this.g = i;
    }

    public int n() {
        if (this.j) {
            return this.h;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.p;
        if (dataSetObserver == null) {
            this.p = new b();
        } else {
            ListAdapter listAdapter2 = this.f1024c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1024c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.p);
        }
        h0 h0Var = this.f1025d;
        if (h0Var != null) {
            h0Var.setAdapter(this.f1024c);
        }
    }

    public h0 q(Context context, boolean z) {
        return new h0(context, z);
    }

    public void r(int i) {
        Drawable background = this.A.getBackground();
        if (background == null) {
            this.f = i;
            return;
        }
        background.getPadding(this.x);
        Rect rect = this.x;
        this.f = rect.left + rect.right + i;
    }

    public void s(boolean z) {
        this.z = z;
        this.A.setFocusable(z);
    }
}
