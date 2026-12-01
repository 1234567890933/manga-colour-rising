package c.d.b.a.e.a;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d52<F, T> extends AbstractList<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<F> f4039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c52<F, T> f4040c;

    public d52(List<F> list, c52<F, T> c52Var) {
        this.f4039b = list;
        this.f4040c = c52Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i) {
        return (T) this.f4040c.a(this.f4039b.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4039b.size();
    }
}
