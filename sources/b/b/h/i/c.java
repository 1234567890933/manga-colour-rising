package b.b.h.i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.f.h<b.i.e.a.b, MenuItem> f849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.f.h<b.i.e.a.c, SubMenu> f850c;

    public c(Context context) {
        this.f848a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b.i.e.a.b)) {
            return menuItem;
        }
        b.i.e.a.b bVar = (b.i.e.a.b) menuItem;
        if (this.f849b == null) {
            this.f849b = new b.f.h<>();
        }
        MenuItem orDefault = this.f849b.getOrDefault(menuItem, null);
        if (orDefault != null) {
            return orDefault;
        }
        j jVar = new j(this.f848a, bVar);
        this.f849b.put(bVar, jVar);
        return jVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof b.i.e.a.c)) {
            return subMenu;
        }
        b.i.e.a.c cVar = (b.i.e.a.c) subMenu;
        if (this.f850c == null) {
            this.f850c = new b.f.h<>();
        }
        SubMenu subMenu2 = this.f850c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f848a, cVar);
        this.f850c.put(cVar, sVar);
        return sVar;
    }
}
