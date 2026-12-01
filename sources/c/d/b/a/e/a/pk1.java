package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class pk1 implements mk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mk1 f6687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Queue<lk1> f6688b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f6690d;

    public pk1(mk1 mk1Var, ScheduledExecutorService scheduledExecutorService) {
        this.f6687a = mk1Var;
        o2<Integer> o2Var = w2.c5;
        ct2 ct2Var = ct2.j;
        this.f6689c = ((Integer) ct2Var.f.a(o2Var)).intValue();
        this.f6690d = new AtomicBoolean(false);
        long jIntValue = ((Integer) ct2Var.f.a(w2.b5)).intValue();
        scheduledExecutorService.scheduleAtFixedRate(new Runnable(this) { // from class: c.d.b.a.e.a.ok1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final pk1 f6495b;

            {
                this.f6495b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                pk1 pk1Var = this.f6495b;
                while (!pk1Var.f6688b.isEmpty()) {
                    pk1Var.f6687a.b(pk1Var.f6688b.remove());
                }
            }
        }, jIntValue, jIntValue, TimeUnit.MILLISECONDS);
    }

    @Override // c.d.b.a.e.a.mk1
    public final String a(lk1 lk1Var) {
        return this.f6687a.a(lk1Var);
    }

    @Override // c.d.b.a.e.a.mk1
    public final void b(lk1 lk1Var) {
        if (this.f6688b.size() < this.f6689c) {
            this.f6688b.offer(lk1Var);
            return;
        }
        if (this.f6690d.getAndSet(true)) {
            return;
        }
        Queue<lk1> queue = this.f6688b;
        lk1 lk1VarA = lk1.a("dropped_event");
        HashMap map = (HashMap) lk1Var.f();
        if (map.containsKey("action")) {
            lk1VarA.f5877a.put("dropped_action", (String) map.get("action"));
        }
        queue.offer(lk1VarA);
    }
}
