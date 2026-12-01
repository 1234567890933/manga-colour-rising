package c.d.b.b.v;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f10237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0095a f10238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10239c;

    /* JADX INFO: renamed from: c.d.b.b.v.a$a, reason: collision with other inner class name */
    public interface InterfaceC0095a {
    }

    public a(InterfaceC0095a interfaceC0095a, Typeface typeface) {
        this.f10237a = typeface;
        this.f10238b = interfaceC0095a;
    }

    @Override // c.d.b.b.v.d
    public void a(int i) {
        c(this.f10237a);
    }

    @Override // c.d.b.b.v.d
    public void b(Typeface typeface, boolean z) {
        c(typeface);
    }

    public final void c(Typeface typeface) {
        if (this.f10239c) {
            return;
        }
        c.d.b.b.t.c cVar = ((c.d.b.b.t.b) this.f10238b).f10201a;
        a aVar = cVar.v;
        boolean z = true;
        if (aVar != null) {
            aVar.f10239c = true;
        }
        if (cVar.s != typeface) {
            cVar.s = typeface;
        } else {
            z = false;
        }
        if (z) {
            cVar.k();
        }
    }
}
