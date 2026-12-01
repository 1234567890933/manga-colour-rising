package c.d.b.a.e.a;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class mr implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yj f6128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pr f6129c;

    public mr(pr prVar, yj yjVar) {
        this.f6129c = prVar;
        this.f6128b = yjVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f6129c.c(view, this.f6128b, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
