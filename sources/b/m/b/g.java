package b.m.b;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class g implements b.i.f.a.InterfaceC0026a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.b f1709c;

    public g(c cVar, View view, ViewGroup viewGroup, c.b bVar) {
        this.f1707a = view;
        this.f1708b = viewGroup;
        this.f1709c = bVar;
    }

    @Override // b.i.f.a.InterfaceC0026a
    public void a() {
        this.f1707a.clearAnimation();
        this.f1708b.endViewTransition(this.f1707a);
        this.f1709c.a();
    }
}
