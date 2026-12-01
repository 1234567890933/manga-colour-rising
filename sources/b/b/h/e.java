package b.b.h;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import b.b.h.i.j;
import b.b.h.i.o;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.b.h.a f812b;

    public static class a implements b.b.h.a.InterfaceC0013a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f815c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b.f.h<Menu, Menu> f816d = new b.f.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f814b = context;
            this.f813a = callback;
        }

        @Override // b.b.h.a.InterfaceC0013a
        public boolean a(b.b.h.a aVar, Menu menu) {
            return this.f813a.onPrepareActionMode(e(aVar), f(menu));
        }

        @Override // b.b.h.a.InterfaceC0013a
        public void b(b.b.h.a aVar) {
            this.f813a.onDestroyActionMode(e(aVar));
        }

        @Override // b.b.h.a.InterfaceC0013a
        public boolean c(b.b.h.a aVar, MenuItem menuItem) {
            return this.f813a.onActionItemClicked(e(aVar), new j(this.f814b, (b.i.e.a.b) menuItem));
        }

        @Override // b.b.h.a.InterfaceC0013a
        public boolean d(b.b.h.a aVar, Menu menu) {
            return this.f813a.onCreateActionMode(e(aVar), f(menu));
        }

        public ActionMode e(b.b.h.a aVar) {
            int size = this.f815c.size();
            for (int i = 0; i < size; i++) {
                e eVar = this.f815c.get(i);
                if (eVar != null && eVar.f812b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f814b, aVar);
            this.f815c.add(eVar2);
            return eVar2;
        }

        public final Menu f(Menu menu) {
            Menu orDefault = this.f816d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            o oVar = new o(this.f814b, (b.i.e.a.a) menu);
            this.f816d.put(menu, oVar);
            return oVar;
        }
    }

    public e(Context context, b.b.h.a aVar) {
        this.f811a = context;
        this.f812b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f812b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f812b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f811a, (b.i.e.a.a) this.f812b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f812b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f812b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f812b.f802b;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f812b.h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f812b.f803c;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f812b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f812b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f812b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f812b.l(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f812b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f812b.f802b = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f812b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f812b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f812b.p(z);
    }
}
