package c.d.b.a.e.d;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class v3 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9209b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f9211d;

    public v3(t3 t3Var) {
        this.f9211d = t3Var;
        this.f9210c = t3Var.g();
    }

    public final byte a() {
        int i = this.f9209b;
        if (i >= this.f9210c) {
            throw new NoSuchElementException();
        }
        this.f9209b = i + 1;
        return this.f9211d.r(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9209b < this.f9210c;
    }

    @Override // java.util.Iterator
    public /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
