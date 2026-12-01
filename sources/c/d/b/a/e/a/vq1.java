package c.d.b.a.e.a;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class vq1<K> extends oq1<K> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient mq1<K, ?> f8007e;
    public final transient kq1<K> f;

    public vq1(mq1<K, ?> mq1Var, kq1<K> kq1Var) {
        this.f8007e = mq1Var;
        this.f = kq1Var;
    }

    @Override // c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@NullableDecl Object obj) {
        return this.f8007e.get(obj) != null;
    }

    @Override // c.d.b.a.e.a.hq1
    /* JADX INFO: renamed from: d */
    public final cr1<K> iterator() {
        return this.f.listIterator(0);
    }

    @Override // c.d.b.a.e.a.oq1, c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return this.f.listIterator(0);
    }

    @Override // c.d.b.a.e.a.oq1, c.d.b.a.e.a.hq1
    public final kq1<K> m() {
        return this.f;
    }

    @Override // c.d.b.a.e.a.hq1
    public final int p(Object[] objArr, int i) {
        return this.f.p(objArr, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((yq1) this.f8007e).g;
    }
}
