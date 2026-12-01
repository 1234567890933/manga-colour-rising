package b.z.a;

import android.graphics.Rect;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import b.i.j.a0;
import b.i.j.k;
import b.i.j.p;

/* JADX INFO: loaded from: classes.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2247a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager f2248b;

    public b(ViewPager viewPager) {
        this.f2248b = viewPager;
    }

    @Override // b.i.j.k
    public a0 a(View view, a0 a0Var) {
        a0 a0VarK = p.k(view, a0Var);
        if (a0VarK.f()) {
            return a0VarK;
        }
        Rect rect = this.f2247a;
        rect.left = a0VarK.b();
        rect.top = a0VarK.d();
        rect.right = a0VarK.c();
        rect.bottom = a0VarK.a();
        int childCount = this.f2248b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            a0 a0VarC = p.c(this.f2248b.getChildAt(i), a0VarK);
            rect.left = Math.min(a0VarC.b(), rect.left);
            rect.top = Math.min(a0VarC.d(), rect.top);
            rect.right = Math.min(a0VarC.c(), rect.right);
            rect.bottom = Math.min(a0VarC.a(), rect.bottom);
        }
        return a0VarK.g(rect.left, rect.top, rect.right, rect.bottom);
    }
}
