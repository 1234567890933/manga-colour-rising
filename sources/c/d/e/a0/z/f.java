package c.d.e.a0.z;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c.d.e.c0.c {
    public static final Writer p = new a();
    public static final c.d.e.s q = new c.d.e.s("closed");
    public final List<c.d.e.n> m;
    public String n;
    public c.d.e.n o;

    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public f() {
        super(p);
        this.m = new ArrayList();
        this.o = c.d.e.p.f10622a;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c c() {
        c.d.e.k kVar = new c.d.e.k();
        w(kVar);
        this.m.add(kVar);
        return this;
    }

    @Override // c.d.e.c0.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.m.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.m.add(q);
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c d() {
        c.d.e.q qVar = new c.d.e.q();
        w(qVar);
        this.m.add(qVar);
        return this;
    }

    @Override // c.d.e.c0.c, java.io.Flushable
    public void flush() {
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c g() {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(v() instanceof c.d.e.k)) {
            throw new IllegalStateException();
        }
        List<c.d.e.n> list = this.m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c h() {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(v() instanceof c.d.e.q)) {
            throw new IllegalStateException();
        }
        List<c.d.e.n> list = this.m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c i(String str) {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(v() instanceof c.d.e.q)) {
            throw new IllegalStateException();
        }
        this.n = str;
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c k() {
        w(c.d.e.p.f10622a);
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c p(long j) {
        w(new c.d.e.s(Long.valueOf(j)));
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c q(Boolean bool) {
        if (bool == null) {
            w(c.d.e.p.f10622a);
            return this;
        }
        w(new c.d.e.s(bool));
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c r(Number number) {
        if (number == null) {
            w(c.d.e.p.f10622a);
            return this;
        }
        if (!this.g) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        w(new c.d.e.s(number));
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c s(String str) {
        if (str == null) {
            w(c.d.e.p.f10622a);
            return this;
        }
        w(new c.d.e.s(str));
        return this;
    }

    @Override // c.d.e.c0.c
    public c.d.e.c0.c t(boolean z) {
        w(new c.d.e.s(Boolean.valueOf(z)));
        return this;
    }

    public final c.d.e.n v() {
        List<c.d.e.n> list = this.m;
        return list.get(list.size() - 1);
    }

    public final void w(c.d.e.n nVar) {
        if (this.n != null) {
            if (!(nVar instanceof c.d.e.p) || this.j) {
                c.d.e.q qVar = (c.d.e.q) v();
                qVar.f10623a.put(this.n, nVar);
            }
            this.n = null;
            return;
        }
        if (this.m.isEmpty()) {
            this.o = nVar;
            return;
        }
        c.d.e.n nVarV = v();
        if (!(nVarV instanceof c.d.e.k)) {
            throw new IllegalStateException();
        }
        ((c.d.e.k) nVarV).f10621b.add(nVar);
    }
}
