package c.b.a.r;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<T, Y> f2887a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2889c;

    public g(long j) {
        this.f2888b = j;
    }

    public synchronized Y a(T t) {
        return this.f2887a.get(t);
    }

    public int b(Y y) {
        return 1;
    }

    public void c(T t, Y y) {
    }

    public synchronized Y d(T t, Y y) {
        long jB = b(y);
        if (jB >= this.f2888b) {
            c(t, y);
            return null;
        }
        if (y != null) {
            this.f2889c += jB;
        }
        Y yPut = this.f2887a.put(t, y);
        if (yPut != null) {
            this.f2889c -= (long) b(yPut);
            if (!yPut.equals(y)) {
                c(t, yPut);
            }
        }
        e(this.f2888b);
        return yPut;
    }

    public synchronized void e(long j) {
        while (this.f2889c > j) {
            Iterator<Map.Entry<T, Y>> it = this.f2887a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f2889c -= (long) b(value);
            T key = next.getKey();
            it.remove();
            c(key, value);
        }
    }
}
