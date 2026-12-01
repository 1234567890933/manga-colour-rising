package c.d.b.b.f;

import android.view.View;
import b.i.j.b0.d;
import b.i.j.p;
import c.d.b.b.z.m;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f10031a;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f10031a = swipeDismissBehavior;
    }

    @Override // b.i.j.b0.d
    public boolean a(View view, d.a aVar) {
        boolean z = false;
        if (!this.f10031a.B(view)) {
            return false;
        }
        AtomicInteger atomicInteger = p.f1567a;
        boolean z2 = view.getLayoutDirection() == 1;
        int i = this.f10031a.f10689d;
        if ((i == 0 && z2) || (i == 1 && !z2)) {
            z = true;
        }
        int width = view.getWidth();
        if (z) {
            width = -width;
        }
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        SwipeDismissBehavior.b bVar = this.f10031a.f10687b;
        if (bVar != null) {
            ((m) bVar).a(view);
        }
        return true;
    }
}
