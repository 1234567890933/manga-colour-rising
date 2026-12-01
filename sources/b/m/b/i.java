package b.m.b;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f1718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f1720d;

    public i(c cVar, t0 t0Var, View view, Rect rect) {
        this.f1718b = t0Var;
        this.f1719c = view;
        this.f1720d = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1718b.j(this.f1719c, this.f1720d);
    }
}
