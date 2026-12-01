package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class va2 extends kk1<Integer, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f7884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f7885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f7886d;

    public va2(String str) {
        HashMap mapB = kk1.b(str);
        if (mapB != null) {
            this.f7884b = (Long) mapB.get(0);
            this.f7885c = (Boolean) mapB.get(1);
            this.f7886d = (Boolean) mapB.get(2);
        }
    }

    @Override // c.d.b.a.e.a.kk1
    public final HashMap<Integer, Object> a() {
        HashMap<Integer, Object> map = new HashMap<>();
        map.put(0, this.f7884b);
        map.put(1, this.f7885c);
        map.put(2, this.f7886d);
        return map;
    }
}
