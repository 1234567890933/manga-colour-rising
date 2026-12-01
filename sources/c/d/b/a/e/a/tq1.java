package c.d.b.a.e.a;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class tq1 extends kq1<Map.Entry> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uq1 f7559d;

    public tq1(uq1 uq1Var) {
        this.f7559d = uq1Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        wh1.Y0(i, this.f7559d.g, "index");
        Object[] objArr = this.f7559d.f;
        int i2 = i + i;
        return new AbstractMap.SimpleImmutableEntry(objArr[i2], objArr[i2 + 1]);
    }

    @Override // c.d.b.a.e.a.hq1
    public final boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7559d.g;
    }
}
