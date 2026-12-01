package c.d.b.b.h;

import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import tech.maryandrew.mangacolorizer.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class g implements b.b.h.i.g.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomNavigationView f10067b;

    public g(BottomNavigationView bottomNavigationView) {
        this.f10067b = bottomNavigationView;
    }

    @Override // b.b.h.i.g.a
    public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
        if (this.f10067b.h != null && menuItem.getItemId() == this.f10067b.getSelectedItemId()) {
            this.f10067b.h.a(menuItem);
            return true;
        }
        BottomNavigationView.b bVar = this.f10067b.g;
        if (bVar == null) {
            return false;
        }
        int itemId = menuItem.getItemId();
        MainActivity mainActivity = MainActivity.this;
        int i = MainActivity.r;
        mainActivity.z(itemId);
        return false;
    }

    @Override // b.b.h.i.g.a
    public void b(b.b.h.i.g gVar) {
    }
}
