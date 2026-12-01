package c.d.b.b.d;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public class c implements b.i.j.b0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f9990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f9991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f9992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f9994e;

    public c(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        this.f9994e = baseBehavior;
        this.f9990a = coordinatorLayout;
        this.f9991b = appBarLayout;
        this.f9992c = view;
        this.f9993d = i;
    }

    @Override // b.i.j.b0.d
    public boolean a(View view, b.i.j.b0.d.a aVar) {
        this.f9994e.L(this.f9990a, this.f9991b, this.f9992c, this.f9993d, new int[]{0, 0});
        return true;
    }
}
