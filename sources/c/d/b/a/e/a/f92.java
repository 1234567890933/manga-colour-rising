package c.d.b.a.e.a;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class f92 implements Iterator<ty>, Closeable, uz {
    public static final ty h = new e92();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zv f4507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public aq f4508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ty f4509d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4510e = 0;
    public long f = 0;
    public final List<ty> g = new ArrayList();

    static {
        k92.b(f92.class);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final List<ty> f() {
        return (this.f4508c == null || this.f4509d == h) ? this.g : new j92(this.g, this);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final ty next() {
        ty tyVarB;
        ty tyVar = this.f4509d;
        if (tyVar != null && tyVar != h) {
            this.f4509d = null;
            return tyVar;
        }
        aq aqVar = this.f4508c;
        if (aqVar == null || this.f4510e >= this.f) {
            this.f4509d = h;
            throw new NoSuchElementException();
        }
        try {
            synchronized (aqVar) {
                this.f4508c.d(this.f4510e);
                tyVarB = ((av) this.f4507b).b(this.f4508c, this);
                this.f4510e = this.f4508c.c();
            }
            return tyVarB;
        } catch (EOFException unused) {
            throw new NoSuchElementException();
        } catch (IOException unused2) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ty tyVar = this.f4509d;
        if (tyVar == h) {
            return false;
        }
        if (tyVar != null) {
            return true;
        }
        try {
            this.f4509d = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f4509d = h;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        for (int i = 0; i < this.g.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(this.g.get(i).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
