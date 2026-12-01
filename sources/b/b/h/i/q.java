package b.b.h.i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import b.b.i.h0;
import b.b.i.o0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f908e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final o0 j;
    public PopupWindow.OnDismissListener m;
    public View n;
    public View o;
    public m.a p;
    public ViewTreeObserver q;
    public boolean r;
    public boolean s;
    public int t;
    public boolean v;
    public final ViewTreeObserver.OnGlobalLayoutListener k = new a();
    public final View.OnAttachStateChangeListener l = new b();
    public int u = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (q.this.c()) {
                q qVar = q.this;
                if (qVar.j.z) {
                    return;
                }
                View view = qVar.o;
                if (view == null || !view.isShown()) {
                    q.this.dismiss();
                } else {
                    q.this.j.a();
                }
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
            ViewTreeObserver viewTreeObserver = q.this.q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.q = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.q.removeGlobalOnLayoutListener(qVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i, int i2, boolean z) {
        this.f906c = context;
        this.f907d = gVar;
        this.f = z;
        this.f908e = new f(gVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        this.i = i2;
        Resources resources = context.getResources();
        this.g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.n = view;
        this.j = new o0(context, null, i, i2);
        gVar.b(this, context);
    }

    @Override // b.b.h.i.p
    public void a() {
        View view;
        boolean z = true;
        if (!c()) {
            if (this.r || (view = this.n) == null) {
                z = false;
            } else {
                this.o = view;
                this.j.A.setOnDismissListener(this);
                o0 o0Var = this.j;
                o0Var.r = this;
                o0Var.s(true);
                View view2 = this.o;
                boolean z2 = this.q == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.q = viewTreeObserver;
                if (z2) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.k);
                }
                view2.addOnAttachStateChangeListener(this.l);
                o0 o0Var2 = this.j;
                o0Var2.q = view2;
                o0Var2.m = this.u;
                if (!this.s) {
                    this.t = k.f(this.f908e, null, this.f906c, this.g);
                    this.s = true;
                }
                this.j.r(this.t);
                this.j.A.setInputMethodMode(2);
                o0 o0Var3 = this.j;
                Rect rect = this.f898b;
                Objects.requireNonNull(o0Var3);
                o0Var3.y = rect != null ? new Rect(rect) : null;
                this.j.a();
                h0 h0Var = this.j.f1025d;
                h0Var.setOnKeyListener(this);
                if (this.v && this.f907d.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f906c).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                    if (textView != null) {
                        textView.setText(this.f907d.m);
                    }
                    frameLayout.setEnabled(false);
                    h0Var.addHeaderView(frameLayout, null, false);
                }
                this.j.p(this.f908e);
                this.j.a();
            }
        }
        if (!z) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // b.b.h.i.m
    public void a0(Parcelable parcelable) {
    }

    @Override // b.b.h.i.m
    public void b(g gVar, boolean z) {
        if (gVar != this.f907d) {
            return;
        }
        dismiss();
        m.a aVar = this.p;
        if (aVar != null) {
            aVar.b(gVar, z);
        }
    }

    @Override // b.b.h.i.m
    public boolean b0(r rVar) {
        boolean z;
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f906c, rVar, this.o, this.f, this.h, this.i);
            lVar.d(this.p);
            boolean zO = k.o(rVar);
            lVar.h = zO;
            k kVar = lVar.j;
            if (kVar != null) {
                kVar.i(zO);
            }
            lVar.k = this.m;
            this.m = null;
            this.f907d.c(false);
            o0 o0Var = this.j;
            int width = o0Var.g;
            int i = !o0Var.j ? 0 : o0Var.h;
            int i2 = this.u;
            View view = this.n;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if ((Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 7) == 5) {
                width += this.n.getWidth();
            }
            if (lVar.b()) {
                z = true;
            } else if (lVar.f == null) {
                z = false;
            } else {
                lVar.e(width, i, true, true);
                z = true;
            }
            if (z) {
                m.a aVar = this.p;
                if (aVar != null) {
                    aVar.c(rVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // b.b.h.i.p
    public boolean c() {
        return !this.r && this.j.c();
    }

    @Override // b.b.h.i.m
    public void c0(boolean z) {
        this.s = false;
        f fVar = this.f908e;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // b.b.h.i.k
    public void d(g gVar) {
    }

    @Override // b.b.h.i.m
    public boolean d0() {
        return false;
    }

    @Override // b.b.h.i.p
    public void dismiss() {
        if (c()) {
            this.j.dismiss();
        }
    }

    @Override // b.b.h.i.m
    public Parcelable e0() {
        return null;
    }

    @Override // b.b.h.i.p
    public ListView g() {
        return this.j.f1025d;
    }

    @Override // b.b.h.i.k
    public void h(View view) {
        this.n = view;
    }

    @Override // b.b.h.i.m
    public void h0(m.a aVar) {
        this.p = aVar;
    }

    @Override // b.b.h.i.k
    public void i(boolean z) {
        this.f908e.f872d = z;
    }

    @Override // b.b.h.i.k
    public void j(int i) {
        this.u = i;
    }

    @Override // b.b.h.i.k
    public void k(int i) {
        this.j.g = i;
    }

    @Override // b.b.h.i.k
    public void l(PopupWindow.OnDismissListener onDismissListener) {
        this.m = onDismissListener;
    }

    @Override // b.b.h.i.k
    public void m(boolean z) {
        this.v = z;
    }

    @Override // b.b.h.i.k
    public void n(int i) {
        o0 o0Var = this.j;
        o0Var.h = i;
        o0Var.j = true;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.r = true;
        this.f907d.c(true);
        ViewTreeObserver viewTreeObserver = this.q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.q = this.o.getViewTreeObserver();
            }
            this.q.removeGlobalOnLayoutListener(this.k);
            this.q = null;
        }
        this.o.removeOnAttachStateChangeListener(this.l);
        PopupWindow.OnDismissListener onDismissListener = this.m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
}
