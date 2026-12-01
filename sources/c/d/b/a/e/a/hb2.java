package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hb2 extends kk1<Integer, Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f4952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f4953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f4954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f4955e;

    public hb2(String str) {
        HashMap mapB = kk1.b(str);
        if (mapB != null) {
            this.f4952b = (Long) mapB.get(0);
            this.f4953c = (Long) mapB.get(1);
            this.f4954d = (Long) mapB.get(2);
            this.f4955e = (Long) mapB.get(3);
        }
    }

    @Override // c.d.b.a.e.a.kk1
    public final HashMap<Integer, Long> a() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, this.f4952b);
        map.put(1, this.f4953c);
        map.put(2, this.f4954d);
        map.put(3, this.f4955e);
        return map;
    }
}
