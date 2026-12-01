package b.b.i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.d;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class c1 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f947e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public c n;
    public int o;
    public Drawable p;

    public class a extends b.i.j.y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f948a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f949b;

        public a(int i) {
            this.f949b = i;
        }

        @Override // b.i.j.y, b.i.j.x
        public void a(View view) {
            this.f948a = true;
        }

        @Override // b.i.j.x
        public void b(View view) {
            if (this.f948a) {
                return;
            }
            c1.this.f943a.setVisibility(this.f949b);
        }

        @Override // b.i.j.y, b.i.j.x
        public void c(View view) {
            c1.this.f943a.setVisibility(0);
        }
    }

    public c1(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.o = 0;
        this.f943a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        a1 a1VarR = a1.r(toolbar.getContext(), null, b.b.b.f701a, R.attr.actionBarStyle, 0);
        int i = 15;
        this.p = a1VarR.g(15);
        if (z) {
            CharSequence charSequenceO = a1VarR.o(27);
            if (!TextUtils.isEmpty(charSequenceO)) {
                this.h = true;
                this.i = charSequenceO;
                if ((this.f944b & 8) != 0) {
                    this.f943a.setTitle(charSequenceO);
                }
            }
            CharSequence charSequenceO2 = a1VarR.o(25);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                this.j = charSequenceO2;
                if ((this.f944b & 8) != 0) {
                    this.f943a.setSubtitle(charSequenceO2);
                }
            }
            Drawable drawableG = a1VarR.g(20);
            if (drawableG != null) {
                this.f = drawableG;
                x();
            }
            Drawable drawableG2 = a1VarR.g(17);
            if (drawableG2 != null) {
                this.f947e = drawableG2;
                x();
            }
            if (this.g == null && (drawable = this.p) != null) {
                this.g = drawable;
                w();
            }
            n(a1VarR.j(10, 0));
            int iM = a1VarR.m(9, 0);
            if (iM != 0) {
                View viewInflate = LayoutInflater.from(this.f943a.getContext()).inflate(iM, (ViewGroup) this.f943a, false);
                View view = this.f946d;
                if (view != null && (this.f944b & 16) != 0) {
                    this.f943a.removeView(view);
                }
                this.f946d = viewInflate;
                if (viewInflate != null && (this.f944b & 16) != 0) {
                    this.f943a.addView(viewInflate);
                }
                n(this.f944b | 16);
            }
            int iL = a1VarR.l(13, 0);
            if (iL > 0) {
                ViewGroup.LayoutParams layoutParams = this.f943a.getLayoutParams();
                layoutParams.height = iL;
                this.f943a.setLayoutParams(layoutParams);
            }
            int iE = a1VarR.e(7, -1);
            int iE2 = a1VarR.e(3, -1);
            if (iE >= 0 || iE2 >= 0) {
                Toolbar toolbar2 = this.f943a;
                int iMax = Math.max(iE, 0);
                int iMax2 = Math.max(iE2, 0);
                toolbar2.d();
                toolbar2.u.a(iMax, iMax2);
            }
            int iM2 = a1VarR.m(28, 0);
            if (iM2 != 0) {
                Toolbar toolbar3 = this.f943a;
                Context context = toolbar3.getContext();
                toolbar3.m = iM2;
                TextView textView = toolbar3.f92c;
                if (textView != null) {
                    textView.setTextAppearance(context, iM2);
                }
            }
            int iM3 = a1VarR.m(26, 0);
            if (iM3 != 0) {
                Toolbar toolbar4 = this.f943a;
                Context context2 = toolbar4.getContext();
                toolbar4.n = iM3;
                TextView textView2 = toolbar4.f93d;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, iM3);
                }
            }
            int iM4 = a1VarR.m(22, 0);
            if (iM4 != 0) {
                this.f943a.setPopupTheme(iM4);
            }
        } else {
            if (this.f943a.getNavigationIcon() != null) {
                this.p = this.f943a.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f944b = i;
        }
        a1VarR.f923b.recycle();
        if (R.string.abc_action_bar_up_description != this.o) {
            this.o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(this.f943a.getNavigationContentDescription())) {
                int i2 = this.o;
                this.k = i2 != 0 ? getContext().getString(i2) : null;
                v();
            }
        }
        this.k = this.f943a.getNavigationContentDescription();
        this.f943a.setNavigationOnClickListener(new b1(this));
    }

    @Override // b.b.i.f0
    public void a(Menu menu, b.b.h.i.m.a aVar) {
        b.b.h.i.i iVar;
        if (this.n == null) {
            c cVar = new c(this.f943a.getContext());
            this.n = cVar;
            cVar.j = R.id.action_menu_presenter;
        }
        c cVar2 = this.n;
        cVar2.f = aVar;
        Toolbar toolbar = this.f943a;
        b.b.h.i.g gVar = (b.b.h.i.g) menu;
        if (gVar == null && toolbar.f91b == null) {
            return;
        }
        toolbar.f();
        b.b.h.i.g gVar2 = toolbar.f91b.q;
        if (gVar2 == gVar) {
            return;
        }
        if (gVar2 != null) {
            gVar2.u(toolbar.K);
            gVar2.u(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = toolbar.new d();
        }
        cVar2.s = true;
        if (gVar != null) {
            gVar.b(cVar2, toolbar.k);
            gVar.b(toolbar.L, toolbar.k);
        } else {
            cVar2.Z(toolbar.k, null);
            Toolbar.d dVar = toolbar.L;
            b.b.h.i.g gVar3 = dVar.f98b;
            if (gVar3 != null && (iVar = dVar.f99c) != null) {
                gVar3.d(iVar);
            }
            dVar.f98b = null;
            cVar2.c0(true);
            toolbar.L.c0(true);
        }
        toolbar.f91b.setPopupTheme(toolbar.l);
        toolbar.f91b.setPresenter(cVar2);
        toolbar.K = cVar2;
    }

    @Override // b.b.i.f0
    public boolean b() {
        return this.f943a.p();
    }

    @Override // b.b.i.f0
    public void c() {
        this.m = true;
    }

    @Override // b.b.i.f0
    public void collapseActionView() {
        Toolbar.d dVar = this.f943a.L;
        b.b.h.i.i iVar = dVar == null ? null : dVar.f99c;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    @Override // b.b.i.f0
    public boolean d() {
        boolean z;
        ActionMenuView actionMenuView = this.f943a.f91b;
        if (actionMenuView != null) {
            c cVar = actionMenuView.u;
            if (cVar == null) {
                z = false;
            } else {
                if (cVar.x != null || cVar.f()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // b.b.i.f0
    public boolean e() {
        ActionMenuView actionMenuView = this.f943a.f91b;
        if (actionMenuView != null) {
            c cVar = actionMenuView.u;
            if (cVar != null && cVar.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // b.b.i.f0
    public boolean f() {
        return this.f943a.v();
    }

    @Override // b.b.i.f0
    public boolean g() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f943a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f91b) != null && actionMenuView.t;
    }

    @Override // b.b.i.f0
    public Context getContext() {
        return this.f943a.getContext();
    }

    @Override // b.b.i.f0
    public CharSequence getTitle() {
        return this.f943a.getTitle();
    }

    @Override // b.b.i.f0
    public void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f943a.f91b;
        if (actionMenuView == null || (cVar = actionMenuView.u) == null) {
            return;
        }
        cVar.a();
    }

    @Override // b.b.i.f0
    public void i(int i) {
        this.f943a.setVisibility(i);
    }

    @Override // b.b.i.f0
    public void j(s0 s0Var) {
        View view = this.f945c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f943a;
            if (parent == toolbar) {
                toolbar.removeView(this.f945c);
            }
        }
        this.f945c = null;
    }

    @Override // b.b.i.f0
    public ViewGroup k() {
        return this.f943a;
    }

    @Override // b.b.i.f0
    public void l(boolean z) {
    }

    @Override // b.b.i.f0
    public boolean m() {
        Toolbar.d dVar = this.f943a.L;
        return (dVar == null || dVar.f99c == null) ? false : true;
    }

    @Override // b.b.i.f0
    public void n(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f944b ^ i;
        this.f944b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    v();
                }
                w();
            }
            if ((i2 & 3) != 0) {
                x();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f943a.setTitle(this.i);
                    toolbar = this.f943a;
                    charSequence = this.j;
                } else {
                    charSequence = null;
                    this.f943a.setTitle((CharSequence) null);
                    toolbar = this.f943a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i2 & 16) == 0 || (view = this.f946d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f943a.addView(view);
            } else {
                this.f943a.removeView(view);
            }
        }
    }

    @Override // b.b.i.f0
    public int o() {
        return this.f944b;
    }

    @Override // b.b.i.f0
    public void p(int i) {
        this.f = i != 0 ? b.b.d.a.a.a(getContext(), i) : null;
        x();
    }

    @Override // b.b.i.f0
    public int q() {
        return 0;
    }

    @Override // b.b.i.f0
    public b.i.j.w r(int i, long j) {
        b.i.j.w wVarB = b.i.j.p.b(this.f943a);
        wVarB.a(i == 0 ? 1.0f : 0.0f);
        wVarB.c(j);
        a aVar = new a(i);
        View view = wVarB.f1584a.get();
        if (view != null) {
            wVarB.e(view, aVar);
        }
        return wVarB;
    }

    @Override // b.b.i.f0
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // b.b.i.f0
    public void setIcon(int i) {
        this.f947e = i != 0 ? b.b.d.a.a.a(getContext(), i) : null;
        x();
    }

    @Override // b.b.i.f0
    public void setIcon(Drawable drawable) {
        this.f947e = drawable;
        x();
    }

    @Override // b.b.i.f0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // b.b.i.f0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        this.i = charSequence;
        if ((this.f944b & 8) != 0) {
            this.f943a.setTitle(charSequence);
        }
    }

    @Override // b.b.i.f0
    public void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // b.b.i.f0
    public void u(boolean z) {
        this.f943a.setCollapsible(z);
    }

    public final void v() {
        if ((this.f944b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.f943a.setNavigationContentDescription(this.o);
            } else {
                this.f943a.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void w() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f944b & 4) != 0) {
            toolbar = this.f943a;
            drawable = this.g;
            if (drawable == null) {
                drawable = this.p;
            }
        } else {
            toolbar = this.f943a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void x() {
        Drawable drawable;
        int i = this.f944b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.f947e;
        }
        this.f943a.setLogo(drawable);
    }
}
