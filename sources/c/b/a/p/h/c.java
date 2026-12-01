package c.b.a.p.h;

import android.graphics.drawable.Drawable;
import c.b.a.r.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.b.a.p.b f2854d;

    public c() {
        if (j.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f2852b = Integer.MIN_VALUE;
            this.f2853c = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    @Override // c.b.a.p.h.h
    public final void a(g gVar) {
    }

    @Override // c.b.a.p.h.h
    public void c(Drawable drawable) {
    }

    @Override // c.b.a.m.i
    public void d() {
    }

    @Override // c.b.a.p.h.h
    public void e(Drawable drawable) {
    }

    @Override // c.b.a.p.h.h
    public final c.b.a.p.b f() {
        return this.f2854d;
    }

    @Override // c.b.a.p.h.h
    public final void h(g gVar) throws Throwable {
        ((c.b.a.p.g) gVar).e(this.f2852b, this.f2853c);
    }

    @Override // c.b.a.m.i
    public void i() {
    }

    @Override // c.b.a.p.h.h
    public final void j(c.b.a.p.b bVar) {
        this.f2854d = bVar;
    }

    @Override // c.b.a.m.i
    public void onDestroy() {
    }
}
