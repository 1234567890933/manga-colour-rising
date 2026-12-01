package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public final class js1<V> extends bs1 {
    public List<ks1<V>> q;

    public js1(hq1 hq1Var) {
        List<ks1<V>> arrayList;
        super(hq1Var, true, true);
        if (hq1Var.isEmpty()) {
            fq1<Object> fq1Var = kq1.f5701c;
            arrayList = sq1.f;
        } else {
            int size = hq1Var.size();
            wh1.m0(size, "initialArraySize");
            arrayList = new ArrayList(size);
        }
        for (int i = 0; i < hq1Var.size(); i++) {
            arrayList.add(null);
        }
        this.q = arrayList;
        J();
    }

    @Override // c.d.b.a.e.a.bs1
    public final void E(int i) {
        this.m = null;
        this.q = null;
    }

    @Override // c.d.b.a.e.a.bs1
    public final void K(int i, Object obj) {
        List<ks1<V>> list = this.q;
        if (list != null) {
            list.set(i, new ks1<>(obj));
        }
    }

    @Override // c.d.b.a.e.a.bs1
    public final void L() {
        List<ks1<V>> list = this.q;
        if (list != null) {
            int size = list.size();
            wh1.m0(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            Iterator<ks1<V>> it = list.iterator();
            while (it.hasNext()) {
                ks1<V> next = it.next();
                arrayList.add(next != null ? next.f5715a : null);
            }
            k(Collections.unmodifiableList(arrayList));
        }
    }
}
