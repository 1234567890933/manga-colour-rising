package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fb2 extends kk1<Integer, Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f4520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f4521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f4522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f4523e;
    public Long f;
    public Long g;
    public Long h;
    public Long i;
    public Long j;
    public Long k;
    public Long l;

    public fb2(String str) {
        HashMap mapB = kk1.b(str);
        if (mapB != null) {
            this.f4520b = (Long) mapB.get(0);
            this.f4521c = (Long) mapB.get(1);
            this.f4522d = (Long) mapB.get(2);
            this.f4523e = (Long) mapB.get(3);
            this.f = (Long) mapB.get(4);
            this.g = (Long) mapB.get(5);
            this.h = (Long) mapB.get(6);
            this.i = (Long) mapB.get(7);
            this.j = (Long) mapB.get(8);
            this.k = (Long) mapB.get(9);
            this.l = (Long) mapB.get(10);
        }
    }

    @Override // c.d.b.a.e.a.kk1
    public final HashMap<Integer, Long> a() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, this.f4520b);
        map.put(1, this.f4521c);
        map.put(2, this.f4522d);
        map.put(3, this.f4523e);
        map.put(4, this.f);
        map.put(5, this.g);
        map.put(6, this.h);
        map.put(7, this.i);
        map.put(8, this.j);
        map.put(9, this.k);
        map.put(10, this.l);
        return map;
    }
}
