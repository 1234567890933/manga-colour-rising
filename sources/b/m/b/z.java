package b.m.b;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class z<E> extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f1856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f1859e;

    public z(p pVar) {
        Handler handler = new Handler();
        this.f1859e = new d0();
        this.f1856b = pVar;
        b.i.b.e.f(pVar, "context == null");
        this.f1857c = pVar;
        b.i.b.e.f(handler, "handler == null");
        this.f1858d = handler;
    }

    public abstract E g();

    public abstract LayoutInflater h();

    public abstract boolean k(m mVar);

    public abstract void l();
}
