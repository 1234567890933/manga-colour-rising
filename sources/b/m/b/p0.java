package b.m.b;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class p0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b.f.a f1774e;
    public final /* synthetic */ View f;
    public final /* synthetic */ t0 g;
    public final /* synthetic */ Rect h;

    public p0(m mVar, m mVar2, boolean z, b.f.a aVar, View view, t0 t0Var, Rect rect) {
        this.f1771b = mVar;
        this.f1772c = mVar2;
        this.f1773d = z;
        this.f1774e = aVar;
        this.f = view;
        this.g = t0Var;
        this.h = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0.c(this.f1771b, this.f1772c, this.f1773d, this.f1774e, false);
        View view = this.f;
        if (view != null) {
            this.g.j(view, this.h);
        }
    }
}
