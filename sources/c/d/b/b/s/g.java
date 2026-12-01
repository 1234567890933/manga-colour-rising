package c.d.b.b.s;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public class g implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f10199b;

    public g(e eVar) {
        this.f10199b = eVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        e eVar = this.f10199b;
        float rotation = eVar.y.getRotation();
        if (eVar.r == rotation) {
            return true;
        }
        eVar.r = rotation;
        eVar.v();
        return true;
    }
}
