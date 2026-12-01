package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class lm1 extends kk1<Integer, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5893e;
    public String f;

    public lm1() {
        this.f5890b = "E";
        this.f5891c = -1L;
        this.f5892d = "E";
        this.f5893e = "E";
        this.f = "E";
    }

    public lm1(String str) {
        this.f5890b = "E";
        this.f5891c = -1L;
        this.f5892d = "E";
        this.f5893e = "E";
        this.f = "E";
        HashMap mapB = kk1.b(str);
        if (mapB != null) {
            this.f5890b = mapB.get(0) == null ? "E" : (String) mapB.get(0);
            this.f5891c = mapB.get(1) != null ? ((Long) mapB.get(1)).longValue() : -1L;
            this.f5892d = mapB.get(2) == null ? "E" : (String) mapB.get(2);
            this.f5893e = mapB.get(3) == null ? "E" : (String) mapB.get(3);
            this.f = mapB.get(4) != null ? (String) mapB.get(4) : "E";
        }
    }

    @Override // c.d.b.a.e.a.kk1
    public final HashMap<Integer, Object> a() {
        HashMap<Integer, Object> map = new HashMap<>();
        map.put(0, this.f5890b);
        map.put(4, this.f);
        map.put(3, this.f5893e);
        map.put(2, this.f5892d);
        map.put(1, Long.valueOf(this.f5891c));
        return map;
    }
}
