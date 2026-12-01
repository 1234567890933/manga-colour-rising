package c.d.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public class h extends x<AtomicLongArray> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f10614a;

    public h(x xVar) {
        this.f10614a = xVar;
    }

    @Override // c.d.e.x
    public AtomicLongArray a(c.d.e.c0.a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.k()) {
            arrayList.add(Long.valueOf(((Number) this.f10614a.a(aVar)).longValue()));
        }
        aVar.g();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, AtomicLongArray atomicLongArray) throws IOException {
        AtomicLongArray atomicLongArray2 = atomicLongArray;
        cVar.c();
        int length = atomicLongArray2.length();
        for (int i = 0; i < length; i++) {
            this.f10614a.b(cVar, Long.valueOf(atomicLongArray2.get(i)));
        }
        cVar.g();
    }
}
