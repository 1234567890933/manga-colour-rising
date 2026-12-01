package c.b.a.l.u.d0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, a> f2437a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2438b = new b();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lock f2439a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2440b;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Queue<a> f2441a = new ArrayDeque();
    }

    public void a(String str) {
        a aVar;
        synchronized (this) {
            a aVar2 = this.f2437a.get(str);
            Objects.requireNonNull(aVar2, "Argument must not be null");
            aVar = aVar2;
            int i = aVar.f2440b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f2440b);
            }
            int i2 = i - 1;
            aVar.f2440b = i2;
            if (i2 == 0) {
                a aVarRemove = this.f2437a.remove(str);
                if (!aVarRemove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                }
                b bVar = this.f2438b;
                synchronized (bVar.f2441a) {
                    if (bVar.f2441a.size() < 10) {
                        bVar.f2441a.offer(aVarRemove);
                    }
                }
            }
        }
        aVar.f2439a.unlock();
    }
}
