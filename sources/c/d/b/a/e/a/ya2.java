package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ya2 extends kk1<Integer, Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f8525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f8526c;

    public ya2(String str) {
        HashMap mapB = kk1.b(str);
        if (mapB != null) {
            this.f8525b = (Long) mapB.get(0);
            this.f8526c = (Long) mapB.get(1);
        }
    }

    @Override // c.d.b.a.e.a.kk1
    public final HashMap<Integer, Long> a() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, this.f8525b);
        map.put(1, this.f8526c);
        return map;
    }
}
