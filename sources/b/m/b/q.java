package b.m.b;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class q implements b.i.f.a.InterfaceC0026a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1775a;

    public q(m mVar) {
        this.f1775a = mVar;
    }

    @Override // b.i.f.a.InterfaceC0026a
    public void a() {
        if (this.f1775a.h() != null) {
            View viewH = this.f1775a.h();
            this.f1775a.o0(null);
            viewH.clearAnimation();
        }
        this.f1775a.q0(null);
    }
}
