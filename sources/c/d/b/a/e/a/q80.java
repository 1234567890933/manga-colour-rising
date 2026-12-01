package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public class q80<ListenerT> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final Map<ListenerT, Executor> f6832b = new HashMap();

    public q80(Set<la0<ListenerT>> set) {
        synchronized (this) {
            for (la0<ListenerT> la0Var : set) {
                synchronized (this) {
                    E0(la0Var.f5798a, la0Var.f5799b);
                }
            }
        }
    }

    public final synchronized void E0(ListenerT listenert, Executor executor) {
        this.f6832b.put(listenert, executor);
    }

    public final synchronized void K0(final p80<ListenerT> p80Var) {
        for (Map.Entry<ListenerT, Executor> entry : this.f6832b.entrySet()) {
            final ListenerT key = entry.getKey();
            entry.getValue().execute(new Runnable(p80Var, key) { // from class: c.d.b.a.e.a.o80

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final p80 f6427b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Object f6428c;

                {
                    this.f6427b = p80Var;
                    this.f6428c = key;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f6427b.a(this.f6428c);
                    } catch (Throwable th) {
                        c.d.b.a.a.v.u.B.g.d(th, "EventEmitter.notify");
                        b.v.c.O0("Event emitter exception.", th);
                    }
                }
            });
        }
    }
}
