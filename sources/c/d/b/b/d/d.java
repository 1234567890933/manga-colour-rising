package c.d.b.b.d;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public class d implements b.i.j.b0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f9995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9996b;

    public d(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z) {
        this.f9995a = appBarLayout;
        this.f9996b = z;
    }

    @Override // b.i.j.b0.d
    public boolean a(View view, b.i.j.b0.d.a aVar) {
        this.f9995a.setExpanded(this.f9996b);
        return true;
    }
}
