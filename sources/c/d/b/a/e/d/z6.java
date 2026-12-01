package c.d.b.a.e.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
public final class z6<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9261b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator<Map.Entry<K, V>> f9263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t6 f9264e;

    public z6(t6 t6Var, v6 v6Var) {
        this.f9264e = t6Var;
    }

    public final Iterator<Map.Entry<K, V>> a() {
        if (this.f9263d == null) {
            this.f9263d = this.f9264e.f9184d.entrySet().iterator();
        }
        return this.f9263d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9261b + 1 < this.f9264e.f9183c.size() || (!this.f9264e.f9184d.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f9262c = true;
        int i = this.f9261b + 1;
        this.f9261b = i;
        return i < this.f9264e.f9183c.size() ? this.f9264e.f9183c.get(this.f9261b) : a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f9262c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f9262c = false;
        t6 t6Var = this.f9264e;
        int i = t6.h;
        t6Var.h();
        if (this.f9261b >= this.f9264e.f9183c.size()) {
            a().remove();
            return;
        }
        t6 t6Var2 = this.f9264e;
        int i2 = this.f9261b;
        this.f9261b = i2 - 1;
        t6Var2.f(i2);
    }
}
