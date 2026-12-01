package c.d.b.b.h;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import b.b.h.i.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b.b.h.i.g {
    public c(Context context) {
        super(context);
    }

    @Override // b.b.h.i.g
    public MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 > 5) {
            throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
        }
        A();
        MenuItem menuItemA = super.a(i, i2, i3, charSequence);
        ((i) menuItemA).k(true);
        z();
        return menuItemA;
    }

    @Override // b.b.h.i.g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }
}
