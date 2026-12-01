package c.b.a.l.w.g;

import android.graphics.Bitmap;
import c.b.a.l.u.s;

/* JADX INFO: loaded from: classes.dex */
public class e extends c.b.a.l.w.e.b<c> implements s {
    public e(c cVar) {
        super(cVar);
    }

    @Override // c.b.a.l.w.e.b, c.b.a.l.u.s
    public void a() {
        ((c) this.f2759b).b().prepareToDraw();
    }

    @Override // c.b.a.l.u.w
    public int b() {
        g gVar = ((c) this.f2759b).f2770b.f2774a;
        return gVar.f2776a.f() + gVar.o;
    }

    @Override // c.b.a.l.u.w
    public Class<c> c() {
        return c.class;
    }

    @Override // c.b.a.l.u.w
    public void d() {
        ((c) this.f2759b).stop();
        c cVar = (c) this.f2759b;
        cVar.f2773e = true;
        g gVar = cVar.f2770b.f2774a;
        gVar.f2778c.clear();
        Bitmap bitmap = gVar.l;
        if (bitmap != null) {
            gVar.f2780e.e(bitmap);
            gVar.l = null;
        }
        gVar.f = false;
        g.a aVar = gVar.i;
        if (aVar != null) {
            gVar.f2779d.m(aVar);
            gVar.i = null;
        }
        g.a aVar2 = gVar.k;
        if (aVar2 != null) {
            gVar.f2779d.m(aVar2);
            gVar.k = null;
        }
        g.a aVar3 = gVar.n;
        if (aVar3 != null) {
            gVar.f2779d.m(aVar3);
            gVar.n = null;
        }
        gVar.f2776a.clear();
        gVar.j = true;
    }
}
