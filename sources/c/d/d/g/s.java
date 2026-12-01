package c.d.d.g;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class s implements c.d.d.h.d, c.d.d.h.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, ConcurrentHashMap<c.d.d.h.b<Object>, Executor>> f10392a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Queue<c.d.d.h.a<?>> f10393b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f10394c;

    public s(Executor executor) {
        this.f10394c = executor;
    }

    @Override // c.d.d.h.d
    public synchronized <T> void a(Class<T> cls, Executor executor, c.d.d.h.b<? super T> bVar) {
        if (!this.f10392a.containsKey(cls)) {
            this.f10392a.put(cls, new ConcurrentHashMap<>());
        }
        this.f10392a.get(cls).put(bVar, executor);
    }
}
