package b.s;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class h implements b.u.a.e, b.u.a.d {
    public static final TreeMap<Integer, h> j = new TreeMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f2050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f2051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f2052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f2053e;
    public final byte[][] f;
    public final int[] g;
    public final int h;
    public int i;

    public h(int i) {
        this.h = i;
        int i2 = i + 1;
        this.g = new int[i2];
        this.f2051c = new long[i2];
        this.f2052d = new double[i2];
        this.f2053e = new String[i2];
        this.f = new byte[i2][];
    }

    public static h d(String str, int i) {
        TreeMap<Integer, h> treeMap = j;
        synchronized (treeMap) {
            Map.Entry<Integer, h> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                h hVar = new h(i);
                hVar.f2050b = str;
                hVar.i = i;
                return hVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            h value = entryCeilingEntry.getValue();
            value.f2050b = str;
            value.i = i;
            return value;
        }
    }

    @Override // b.u.a.e
    public String a() {
        return this.f2050b;
    }

    @Override // b.u.a.e
    public void c(b.u.a.d dVar) {
        for (int i = 1; i <= this.i; i++) {
            int i2 = this.g[i];
            if (i2 == 1) {
                ((b.u.a.f.e) dVar).f2115b.bindNull(i);
            } else if (i2 == 2) {
                ((b.u.a.f.e) dVar).f2115b.bindLong(i, this.f2051c[i]);
            } else if (i2 == 3) {
                ((b.u.a.f.e) dVar).f2115b.bindDouble(i, this.f2052d[i]);
            } else if (i2 == 4) {
                ((b.u.a.f.e) dVar).f2115b.bindString(i, this.f2053e[i]);
            } else if (i2 == 5) {
                ((b.u.a.f.e) dVar).f2115b.bindBlob(i, this.f[i]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void f(int i, long j2) {
        this.g[i] = 2;
        this.f2051c[i] = j2;
    }

    public void g(int i) {
        this.g[i] = 1;
    }

    public void h(int i, String str) {
        this.g[i] = 4;
        this.f2053e[i] = str;
    }

    public void i() {
        TreeMap<Integer, h> treeMap = j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.h), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }
}
