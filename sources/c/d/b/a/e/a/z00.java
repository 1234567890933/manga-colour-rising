package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z00<AdT> implements a10<AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, hv0<AdT>> f8666a;

    public z00(Map<String, hv0<AdT>> map) {
        this.f8666a = map;
    }

    @Override // c.d.b.a.e.a.a10
    public final hv0<AdT> a(int i, String str) {
        return this.f8666a.get(str);
    }
}
