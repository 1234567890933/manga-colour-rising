package c.d.b.a.e.a;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class ww extends f92 implements Closeable {
    static {
        k92.b(ww.class);
    }

    public ww(aq aqVar, zv zvVar) {
        long jLimit = aqVar.f3552b.limit();
        this.f4508c = aqVar;
        this.f4510e = aqVar.c();
        aqVar.d(aqVar.c() + jLimit);
        this.f = aqVar.c();
        this.f4507b = zvVar;
    }

    @Override // c.d.b.a.e.a.f92, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // c.d.b.a.e.a.f92
    public final String toString() {
        String string = this.f4508c.toString();
        return c.a.a.a.a.g(new StringBuilder(String.valueOf(string).length() + 7), "model(", string, ")");
    }
}
