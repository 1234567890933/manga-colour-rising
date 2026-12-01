package b.b.h.i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import b.b.i.h0;
import b.b.i.n0;
import b.b.i.o0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    public PopupWindow.OnDismissListener A;
    public boolean B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f853e;
    public final int f;
    public final boolean g;
    public final Handler h;
    public View p;
    public View q;
    public int r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public boolean x;
    public m.a y;
    public ViewTreeObserver z;
    public final List<g> i = new ArrayList();
    public final List<C0014d> j = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener k = new a();
    public final View.OnAttachStateChangeListener l = new b();
    public final n0 m = new c();
    public int n = 0;
    public int o = 0;
    public boolean w = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.c() || d.this.j.size() <= 0 || d.this.j.get(0).f861a.z) {
                return;
            }
            View view = d.this.q;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator<C0014d> it = d.this.j.iterator();
            while (it.hasNext()) {
                it.next().f861a.a();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.z = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.z.removeGlobalOnLayoutListener(dVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements n0 {

        public class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0014d f857b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MenuItem f858c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ g f859d;

            public a(C0014d c0014d, MenuItem menuItem, g gVar) {
                this.f857b = c0014d;
                this.f858c = menuItem;
                this.f859d = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0014d c0014d = this.f857b;
                if (c0014d != null) {
                    d.this.B = true;
                    c0014d.f862b.c(false);
                    d.this.B = false;
                }
                if (this.f858c.isEnabled() && this.f858c.hasSubMenu()) {
                    this.f859d.r(this.f858c, 4);
                }
            }
        }

        public c() {
        }

        @Override // b.b.i.n0
        public void d(g gVar, MenuItem menuItem) {
            d.this.h.removeCallbacksAndMessages(null);
            int size = d.this.j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.j.get(i).f862b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            d.this.h.postAtTime(new a(i2 < d.this.j.size() ? d.this.j.get(i2) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // b.b.i.n0
        public void e(g gVar, MenuItem menuItem) {
            d.this.h.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: b.b.h.i.d$d, reason: collision with other inner class name */
    public static class C0014d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o0 f861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f863c;

        public C0014d(o0 o0Var, g gVar, int i) {
            this.f861a = o0Var;
            this.f862b = gVar;
            this.f863c = i;
        }
    }

    public d(Context context, View view, int i, int i2, boolean z) {
        this.f851c = context;
        this.p = view;
        this.f853e = i;
        this.f = i2;
        this.g = z;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        this.r = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f852d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.h = new Handler();
    }

    @Override // b.b.h.i.p
    public void a() {
        if (c()) {
            return;
        }
        Iterator<g> it = this.i.iterator();
        while (it.hasNext()) {
            p(it.next());
        }
        this.i.clear();
        View view = this.p;
        this.q = view;
        if (view != null) {
            boolean z = this.z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.z = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.k);
            }
            this.q.addOnAttachStateChangeListener(this.l);
        }
    }

    @Override // b.b.h.i.m
    public void a0(Parcelable parcelable) {
    }

    @Override // b.b.h.i.m
    public void b(g gVar, boolean z) {
        int i;
        int size = this.j.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (gVar == this.j.get(i2).f862b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        if (i3 < this.j.size()) {
            this.j.get(i3).f862b.c(false);
        }
        C0014d c0014dRemove = this.j.remove(i2);
        c0014dRemove.f862b.u(this);
        if (this.B) {
            c0014dRemove.f861a.A.setExitTransition(null);
            c0014dRemove.f861a.A.setAnimationStyle(0);
        }
        c0014dRemove.f861a.dismiss();
        int size2 = this.j.size();
        if (size2 > 0) {
            i = this.j.get(size2 - 1).f863c;
        } else {
            View view = this.p;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            i = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        this.r = i;
        if (size2 != 0) {
            if (z) {
                this.j.get(0).f862b.c(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.y;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.z.removeGlobalOnLayoutListener(this.k);
            }
            this.z = null;
        }
        this.q.removeOnAttachStateChangeListener(this.l);
        this.A.onDismiss();
    }

    @Override // b.b.h.i.m
    public boolean b0(r rVar) {
        for (C0014d c0014d : this.j) {
            if (rVar == c0014d.f862b) {
                c0014d.f861a.f1025d.requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        rVar.b(this, this.f851c);
        if (c()) {
            p(rVar);
        } else {
            this.i.add(rVar);
        }
        m.a aVar = this.y;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // b.b.h.i.p
    public boolean c() {
        return this.j.size() > 0 && this.j.get(0).f861a.c();
    }

    @Override // b.b.h.i.m
    public void c0(boolean z) {
        Iterator<C0014d> it = this.j.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = it.next().f861a.f1025d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((f) adapter).notifyDataSetChanged();
        }
    }

    @Override // b.b.h.i.k
    public void d(g gVar) {
        gVar.b(this, this.f851c);
        if (c()) {
            p(gVar);
        } else {
            this.i.add(gVar);
        }
    }

    @Override // b.b.h.i.m
    public boolean d0() {
        return false;
    }

    @Override // b.b.h.i.p
    public void dismiss() {
        int size = this.j.size();
        if (size > 0) {
            C0014d[] c0014dArr = (C0014d[]) this.j.toArray(new C0014d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0014d c0014d = c0014dArr[i];
                if (c0014d.f861a.c()) {
                    c0014d.f861a.dismiss();
                }
            }
        }
    }

    @Override // b.b.h.i.k
    public boolean e() {
        return false;
    }

    @Override // b.b.h.i.m
    public Parcelable e0() {
        return null;
    }

    @Override // b.b.h.i.p
    public ListView g() {
        if (this.j.isEmpty()) {
            return null;
        }
        List<C0014d> list = this.j;
        return list.get(list.size() - 1).f861a.f1025d;
    }

    @Override // b.b.h.i.k
    public void h(View view) {
        if (this.p != view) {
            this.p = view;
            int i = this.n;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            this.o = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // b.b.h.i.m
    public void h0(m.a aVar) {
        this.y = aVar;
    }

    @Override // b.b.h.i.k
    public void i(boolean z) {
        this.w = z;
    }

    @Override // b.b.h.i.k
    public void j(int i) {
        if (this.n != i) {
            this.n = i;
            View view = this.p;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            this.o = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // b.b.h.i.k
    public void k(int i) {
        this.s = true;
        this.u = i;
    }

    @Override // b.b.h.i.k
    public void l(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // b.b.h.i.k
    public void m(boolean z) {
        this.x = z;
    }

    @Override // b.b.h.i.k
    public void n(int i) {
        this.t = true;
        this.v = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0014d c0014d;
        int size = this.j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0014d = null;
                break;
            }
            c0014d = this.j.get(i);
            if (!c0014d.f861a.c()) {
                break;
            } else {
                i++;
            }
        }
        if (c0014d != null) {
            c0014d.f862b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:61:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150  */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0162  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175  */
    /* JADX WARN: Code duplicated, block: B:72:0x018b  */
    /* JADX WARN: Code duplicated, block: B:76:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x019f  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01aa A[PHI: r5
      0x01aa: PHI (r5v10 int) = (r5v9 int), (r5v5 int) binds: [B:80:0x01a6, B:76:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ac A[PHI: r5
      0x01ac: PHI (r5v11 int) = (r5v5 int), (r5v12 int) binds: [B:79:0x01a4, B:78:0x019f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d2  */
    public final void p(g gVar) {
        C0014d c0014d;
        Rect rect;
        Rect rect2;
        h0 h0Var;
        int[] iArr;
        Rect rect3;
        int i;
        boolean z;
        int[] iArr2;
        int[] iArr3;
        char c2;
        int i2;
        int i3;
        int i4;
        Method method;
        MenuItem item;
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        int i5 = Build.VERSION.SDK_INT;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f851c);
        f fVar2 = new f(gVar, layoutInflaterFrom, this.g, R.layout.abc_cascading_menu_item_layout);
        if (!c() && this.w) {
            fVar2.f872d = true;
        } else if (c()) {
            fVar2.f872d = k.o(gVar);
        }
        View childAt = null;
        int iF = k.f(fVar2, null, this.f851c, this.f852d);
        o0 o0Var = new o0(this.f851c, null, this.f853e, this.f);
        o0Var.E = this.m;
        o0Var.r = this;
        o0Var.A.setOnDismissListener(this);
        o0Var.q = this.p;
        o0Var.m = this.o;
        o0Var.s(true);
        o0Var.A.setInputMethodMode(2);
        o0Var.p(fVar2);
        o0Var.r(iF);
        o0Var.m = this.o;
        if (this.j.size() > 0) {
            List<C0014d> list = this.j;
            c0014d = list.get(list.size() - 1);
            g gVar2 = c0014d.f862b;
            int size = gVar2.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    item = null;
                    break;
                }
                item = gVar2.getItem(i6);
                if (item.hasSubMenu() && gVar == item.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (item != null) {
                h0 h0Var2 = c0014d.f861a.f1025d;
                ListAdapter adapter = h0Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    fVar = (f) headerViewListAdapter.getWrappedAdapter();
                } else {
                    fVar = (f) adapter;
                    headersCount = 0;
                }
                int count = fVar.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == fVar.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - h0Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < h0Var2.getChildCount()) {
                    childAt = h0Var2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                if (i5 <= 28) {
                    method = o0.F;
                    if (method != null) {
                        try {
                            method.invoke(o0Var.A, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    o0Var.A.setTouchModal(false);
                }
                o0Var.A.setEnterTransition(null);
                List<C0014d> list2 = this.j;
                h0Var = list2.get(list2.size() - 1).f861a.f1025d;
                iArr = new int[2];
                h0Var.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.q.getWindowVisibleDisplayFrame(rect3);
                if (this.r == 1) {
                    if (h0Var.getWidth() + iArr[0] + iF > rect3.right) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                } else if (iArr[0] - iF < 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.r = i;
                if (i5 >= 26) {
                    o0Var.q = childAt;
                    i3 = 0;
                    i2 = 0;
                } else {
                    iArr2 = new int[2];
                    this.p.getLocationOnScreen(iArr2);
                    iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.o & 7) == 5) {
                        c2 = 0;
                        iArr2[0] = this.p.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    } else {
                        c2 = 0;
                    }
                    i2 = iArr3[c2] - iArr2[c2];
                    i3 = iArr3[1] - iArr2[1];
                }
                if ((this.o & 5) == 5) {
                    if (z) {
                        i4 = i2 + iF;
                    } else {
                        iF = childAt.getWidth();
                        i4 = i2 - iF;
                    }
                } else if (z) {
                    iF = childAt.getWidth();
                    i4 = i2 + iF;
                } else {
                    i4 = i2 - iF;
                }
                o0Var.g = i4;
                o0Var.l = true;
                o0Var.k = true;
                o0Var.j(i3);
            } else {
                if (this.s) {
                    o0Var.g = this.u;
                }
                if (this.t) {
                    o0Var.j(this.v);
                }
                rect = this.f898b;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                o0Var.y = rect2;
            }
            this.j.add(new C0014d(o0Var, gVar, this.r));
            o0Var.a();
            h0 h0Var3 = o0Var.f1025d;
            h0Var3.setOnKeyListener(this);
            if (c0014d == null || !this.x || gVar.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.m);
            h0Var3.addHeaderView(frameLayout, null, false);
            o0Var.a();
            return;
        }
        c0014d = null;
        childAt = null;
        if (childAt != null) {
            if (i5 <= 28) {
                method = o0.F;
                if (method != null) {
                    method.invoke(o0Var.A, Boolean.FALSE);
                }
            } else {
                o0Var.A.setTouchModal(false);
            }
            o0Var.A.setEnterTransition(null);
            List<C0014d> list3 = this.j;
            h0Var = list3.get(list3.size() - 1).f861a.f1025d;
            iArr = new int[2];
            h0Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.q.getWindowVisibleDisplayFrame(rect3);
            if (this.r == 1) {
                if (h0Var.getWidth() + iArr[0] + iF > rect3.right) {
                    i = 0;
                } else {
                    i = 1;
                }
            } else if (iArr[0] - iF < 0) {
                i = 1;
            } else {
                i = 0;
            }
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            this.r = i;
            if (i5 >= 26) {
                o0Var.q = childAt;
                i3 = 0;
                i2 = 0;
            } else {
                iArr2 = new int[2];
                this.p.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.o & 7) == 5) {
                    c2 = 0;
                    iArr2[0] = this.p.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                } else {
                    c2 = 0;
                }
                i2 = iArr3[c2] - iArr2[c2];
                i3 = iArr3[1] - iArr2[1];
            }
            if ((this.o & 5) == 5) {
                if (z) {
                    i4 = i2 + iF;
                } else {
                    iF = childAt.getWidth();
                    i4 = i2 - iF;
                }
            } else if (z) {
                iF = childAt.getWidth();
                i4 = i2 + iF;
            } else {
                i4 = i2 - iF;
            }
            o0Var.g = i4;
            o0Var.l = true;
            o0Var.k = true;
            o0Var.j(i3);
        } else {
            if (this.s) {
                o0Var.g = this.u;
            }
            if (this.t) {
                o0Var.j(this.v);
            }
            rect = this.f898b;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            o0Var.y = rect2;
        }
        this.j.add(new C0014d(o0Var, gVar, this.r));
        o0Var.a();
        h0 h0Var4 = o0Var.f1025d;
        h0Var4.setOnKeyListener(this);
        if (c0014d == null) {
        }
    }
}
