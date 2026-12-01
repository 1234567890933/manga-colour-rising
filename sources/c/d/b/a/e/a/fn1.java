package c.d.b.a.e.a;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class fn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue<Runnable> f4599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f4600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<en1> f4601c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public en1 f4602d = null;

    public fn1() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f4599a = linkedBlockingQueue;
        this.f4600b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    public final void a(en1 en1Var) {
        en1Var.f4379a = this;
        this.f4601c.add(en1Var);
        if (this.f4602d == null) {
            b();
        }
    }

    public final void b() {
        en1 en1VarPoll = this.f4601c.poll();
        this.f4602d = en1VarPoll;
        if (en1VarPoll != null) {
            en1VarPoll.executeOnExecutor(this.f4600b, new Object[0]);
        }
    }
}
