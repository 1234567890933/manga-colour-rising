package c.d.b.a.e.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k5<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator<Map.Entry<K, Object>> f9037b;

    public k5(Iterator<Map.Entry<K, Object>> it) {
        this.f9037b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9037b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f9037b.next();
        return next.getValue() instanceof f5 ? new h5(next, null) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f9037b.remove();
    }
}
