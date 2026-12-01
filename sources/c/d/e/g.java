package c.d.e;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class g extends x<AtomicLong> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f10613a;

    public g(x xVar) {
        this.f10613a = xVar;
    }

    @Override // c.d.e.x
    public AtomicLong a(c.d.e.c0.a aVar) {
        return new AtomicLong(((Number) this.f10613a.a(aVar)).longValue());
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, AtomicLong atomicLong) {
        this.f10613a.b(cVar, Long.valueOf(atomicLong.get()));
    }
}
