package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ka2 extends kk1<Integer, Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5584c;

    public ka2(String str) {
        this.f5583b = -1L;
        this.f5584c = -1L;
        HashMap mapB = kk1.b(str);
        if (mapB != null) {
            this.f5583b = ((Long) mapB.get(0)).longValue();
            this.f5584c = ((Long) mapB.get(1)).longValue();
        }
    }

    @Override // c.d.b.a.e.a.kk1
    public final HashMap<Integer, Long> a() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, Long.valueOf(this.f5583b));
        map.put(1, Long.valueOf(this.f5584c));
        return map;
    }
}
