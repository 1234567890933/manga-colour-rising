package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uq1<K, V> extends oq1<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient mq1<K, V> f7771e;
    public final transient Object[] f;
    public final transient int g;

    public uq1(mq1 mq1Var, Object[] objArr, int i) {
        this.f7771e = mq1Var;
        this.f = objArr;
        this.g = i;
    }

    @Override // c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f7771e.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // c.d.b.a.e.a.hq1
    /* JADX INFO: renamed from: d */
    public final cr1<Map.Entry<K, V>> iterator() {
        return m().listIterator(0);
    }

    @Override // c.d.b.a.e.a.oq1, c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return m().listIterator(0);
    }

    @Override // c.d.b.a.e.a.hq1
    public final int p(Object[] objArr, int i) {
        return m().p(objArr, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.g;
    }

    @Override // c.d.b.a.e.a.oq1
    public final kq1<Map.Entry<K, V>> u() {
        return new tq1(this);
    }
}
