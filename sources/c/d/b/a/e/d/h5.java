package c.d.b.a.e.d;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h5<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map.Entry<K, f5> f8996b;

    public h5(Map.Entry entry, i5 i5Var) {
        this.f8996b = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f8996b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f8996b.getValue() == null) {
            return null;
        }
        int i = f5.f8955c;
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof e6)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        f5 value = this.f8996b.getValue();
        e6 e6Var = value.f9021a;
        value.f9022b = null;
        value.f9021a = (e6) obj;
        return e6Var;
    }
}
