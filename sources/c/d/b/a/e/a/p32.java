package c.d.b.a.e.a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class p32 implements Iterator {
    public abstract byte a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
