package c.b.a.l.u;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements g, c.b.a.l.t.d.a<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c.b.a.l.m> f2433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h<?> f2434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g.a f2435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2436e;
    public c.b.a.l.m f;
    public List<c.b.a.l.v.n<File, ?>> g;
    public int h;
    public volatile c.b.a.l.v.n.a<?> i;
    public File j;

    public d(h<?> hVar, g.a aVar) {
        List<c.b.a.l.m> listA = hVar.a();
        this.f2436e = -1;
        this.f2433b = listA;
        this.f2434c = hVar;
        this.f2435d = aVar;
    }

    public d(List<c.b.a.l.m> list, h<?> hVar, g.a aVar) {
        this.f2436e = -1;
        this.f2433b = list;
        this.f2434c = hVar;
        this.f2435d = aVar;
    }

    @Override // c.b.a.l.u.g
    public boolean a() {
        while (true) {
            List<c.b.a.l.v.n<File, ?>> list = this.g;
            if (list != null) {
                if (this.h < list.size()) {
                    this.i = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.h < this.g.size())) {
                            break;
                        }
                        List<c.b.a.l.v.n<File, ?>> list2 = this.g;
                        int i = this.h;
                        this.h = i + 1;
                        c.b.a.l.v.n<File, ?> nVar = list2.get(i);
                        File file = this.j;
                        h<?> hVar = this.f2434c;
                        this.i = nVar.a(file, hVar.f2484e, hVar.f, hVar.i);
                        if (this.i != null && this.f2434c.g(this.i.f2618c.a())) {
                            this.i.f2618c.f(this.f2434c.o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.f2436e + 1;
            this.f2436e = i2;
            if (i2 >= this.f2433b.size()) {
                return false;
            }
            c.b.a.l.m mVar = this.f2433b.get(this.f2436e);
            h<?> hVar2 = this.f2434c;
            File fileB = hVar2.b().b(new e(mVar, hVar2.n));
            this.j = fileB;
            if (fileB != null) {
                this.f = mVar;
                this.g = this.f2434c.f2482c.f2259b.f(fileB);
                this.h = 0;
            }
        }
    }

    @Override // c.b.a.l.t.d.a
    public void c(Exception exc) {
        this.f2435d.f(this.f, exc, this.i.f2618c, c.b.a.l.a.DATA_DISK_CACHE);
    }

    @Override // c.b.a.l.u.g
    public void cancel() {
        c.b.a.l.v.n.a<?> aVar = this.i;
        if (aVar != null) {
            aVar.f2618c.cancel();
        }
    }

    @Override // c.b.a.l.t.d.a
    public void d(Object obj) {
        this.f2435d.g(this.f, obj, this.i.f2618c, c.b.a.l.a.DATA_DISK_CACHE, this.f);
    }
}
