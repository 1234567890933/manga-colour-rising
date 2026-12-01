package c.d.e;

import java.io.IOException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class w<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f10625a;

    public w(x xVar) {
        this.f10625a = xVar;
    }

    @Override // c.d.e.x
    public T a(c.d.e.c0.a aVar) {
        if (aVar.x() != c.d.e.c0.b.NULL) {
            return (T) this.f10625a.a(aVar);
        }
        aVar.t();
        return null;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, T t) throws IOException {
        if (t == null) {
            cVar.k();
        } else {
            this.f10625a.b(cVar, t);
        }
    }
}
