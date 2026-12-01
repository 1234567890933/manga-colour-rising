package c.d.b.a.e.a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j72 implements Iterator<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator<String> f5336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k72 f5337c;

    public j72(k72 k72Var) {
        this.f5337c = k72Var;
        this.f5336b = k72Var.f5574b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5336b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.f5336b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
