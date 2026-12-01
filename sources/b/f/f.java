package b.f;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<K, V> f1158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1162e;
    public int f;
    public int g;

    public f(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f1160c = i;
        this.f1158a = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V a(K k) {
        Objects.requireNonNull(k, "key == null");
        synchronized (this) {
            V v = this.f1158a.get(k);
            if (v != null) {
                this.f++;
                return v;
            }
            this.g++;
            return null;
        }
    }

    public final V b(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f1161d++;
            this.f1159b++;
            vPut = this.f1158a.put(k, v);
            if (vPut != null) {
                this.f1159b--;
            }
        }
        c(this.f1160c);
        return vPut;
    }

    public void c(int i) {
        while (true) {
            synchronized (this) {
                if (this.f1159b < 0 || (this.f1158a.isEmpty() && this.f1159b != 0)) {
                    break;
                }
                if (this.f1159b > i && !this.f1158a.isEmpty()) {
                    Map.Entry<K, V> next = this.f1158a.entrySet().iterator().next();
                    K key = next.getKey();
                    next.getValue();
                    this.f1158a.remove(key);
                    this.f1159b--;
                    this.f1162e++;
                }
                return;
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f;
        i2 = this.g + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f1160c), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
