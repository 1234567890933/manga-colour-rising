package b.b.h;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class d extends a implements b.b.h.i.g.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActionBarContextView f810e;
    public a.InterfaceC0013a f;
    public WeakReference<View> g;
    public boolean h;
    public b.b.h.i.g i;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0013a interfaceC0013a, boolean z) {
        this.f809d = context;
        this.f810e = actionBarContextView;
        this.f = interfaceC0013a;
        b.b.h.i.g gVar = new b.b.h.i.g(actionBarContextView.getContext());
        gVar.l = 1;
        this.i = gVar;
        gVar.f878e = this;
    }

    @Override // b.b.h.i.g.a
    public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
        return this.f.c(this, menuItem);
    }

    @Override // b.b.h.i.g.a
    public void b(b.b.h.i.g gVar) {
        i();
        b.b.i.c cVar = this.f810e.f915e;
        if (cVar != null) {
            cVar.g();
        }
    }

    @Override // b.b.h.a
    public void c() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f810e.sendAccessibilityEvent(32);
        this.f.b(this);
    }

    @Override // b.b.h.a
    public View d() {
        WeakReference<View> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // b.b.h.a
    public Menu e() {
        return this.i;
    }

    @Override // b.b.h.a
    public MenuInflater f() {
        return new f(this.f810e.getContext());
    }

    @Override // b.b.h.a
    public CharSequence g() {
        return this.f810e.getSubtitle();
    }

    @Override // b.b.h.a
    public CharSequence h() {
        return this.f810e.getTitle();
    }

    @Override // b.b.h.a
    public void i() {
        this.f.a(this, this.i);
    }

    @Override // b.b.h.a
    public boolean j() {
        return this.f810e.t;
    }

    @Override // b.b.h.a
    public void k(View view) {
        this.f810e.setCustomView(view);
        this.g = view != null ? new WeakReference<>(view) : null;
    }

    @Override // b.b.h.a
    public void l(int i) {
        this.f810e.setSubtitle(this.f809d.getString(i));
    }

    @Override // b.b.h.a
    public void m(CharSequence charSequence) {
        this.f810e.setSubtitle(charSequence);
    }

    @Override // b.b.h.a
    public void n(int i) {
        this.f810e.setTitle(this.f809d.getString(i));
    }

    @Override // b.b.h.a
    public void o(CharSequence charSequence) {
        this.f810e.setTitle(charSequence);
    }

    @Override // b.b.h.a
    public void p(boolean z) {
        this.f803c = z;
        this.f810e.setTitleOptional(z);
    }
}
