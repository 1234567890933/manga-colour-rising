package c.b.a.l.u.c0;

import c.b.a.l.u.c0.l;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Queue<T> f2404a;

    public c() {
        char[] cArr = c.b.a.r.j.f2894a;
        this.f2404a = new ArrayDeque(20);
    }

    public abstract T a();

    public T b() {
        T tPoll = this.f2404a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t) {
        if (this.f2404a.size() < 20) {
            this.f2404a.offer(t);
        }
    }
}
