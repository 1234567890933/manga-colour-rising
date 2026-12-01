package c.d.e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n implements Iterable<n> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<n> f10621b = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof k) && ((k) obj).f10621b.equals(this.f10621b));
    }

    public int hashCode() {
        return this.f10621b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<n> iterator() {
        return this.f10621b.iterator();
    }
}
