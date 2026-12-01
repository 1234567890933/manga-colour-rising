package c.d.b.a.e.a;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<z22, List<Throwable>> f3403a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReferenceQueue<Throwable> f3404b = new ReferenceQueue<>();

    public final List<Throwable> a(Throwable th, boolean z) {
        while (true) {
            Reference<? extends Throwable> referencePoll = this.f3404b.poll();
            if (referencePoll == null) {
                break;
            }
            this.f3403a.remove(referencePoll);
        }
        List<Throwable> list = this.f3403a.get(new z22(th, null));
        if (!z || list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f3403a.putIfAbsent(new z22(th, this.f3404b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
