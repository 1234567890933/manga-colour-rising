package c.d.b.a.e.a;

import android.os.Process;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class ji2 extends Thread {
    public static final boolean h = bb.f3669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue<s0<?>> f5416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BlockingQueue<s0<?>> f5417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kg2 f5418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f5419e = false;
    public final ac f;
    public final um2 g;

    public ji2(BlockingQueue<s0<?>> blockingQueue, BlockingQueue<s0<?>> blockingQueue2, kg2 kg2Var, um2 um2Var) {
        this.f5416b = blockingQueue;
        this.f5417c = blockingQueue2;
        this.f5418d = kg2Var;
        this.g = um2Var;
        this.f = new ac(this, blockingQueue2, um2Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e2 A[Catch: all -> 0x00eb, TRY_LEAVE, TryCatch #1 {all -> 0x00eb, blocks: (B:3:0x0012, B:5:0x001d, B:7:0x0023, B:9:0x0030, B:12:0x0039, B:17:0x0049, B:19:0x0058, B:22:0x0061, B:27:0x0088, B:28:0x0095, B:32:0x00a5, B:33:0x00a6, B:35:0x00b0, B:39:0x00ba, B:40:0x00bb, B:41:0x00bc, B:43:0x00c6, B:45:0x00d7, B:46:0x00e2, B:29:0x0096, B:31:0x009c), top: B:54:0x0012, inners: #0 }] */
    public final void a() throws InterruptedException {
        s0<?> s0VarTake = this.f5416b.take();
        s0VarTake.d("cache-queue-take");
        s0VarTake.g(1);
        try {
            s0VarTake.k();
            of2 of2VarA = ((nj) this.f5418d).a(s0VarTake.j());
            if (of2VarA == null) {
                s0VarTake.d("cache-miss");
                if (!this.f.b(s0VarTake)) {
                    this.f5417c.put(s0VarTake);
                }
                s0VarTake.g(2);
                return;
            }
            if (of2VarA.f6475e < System.currentTimeMillis()) {
                s0VarTake.d("cache-hit-expired");
                s0VarTake.k = of2VarA;
                if (!this.f.b(s0VarTake)) {
                    this.f5417c.put(s0VarTake);
                }
                s0VarTake.g(2);
                return;
            }
            s0VarTake.d("cache-hit");
            byte[] bArr = of2VarA.f6471a;
            Map<String, String> map = of2VarA.g;
            a6<?> a6VarP = s0VarTake.p(new kr2(200, bArr, (Map) map, (List) kr2.a(map), false));
            s0VarTake.d("cache-hit-parsed");
            if (a6VarP.f3420c == null) {
                if (of2VarA.f < System.currentTimeMillis()) {
                    s0VarTake.d("cache-hit-refresh-needed");
                    s0VarTake.k = of2VarA;
                    a6VarP.f3421d = true;
                    if (this.f.b(s0VarTake)) {
                        this.g.a(s0VarTake, a6VarP, null);
                    } else {
                        this.g.a(s0VarTake, a6VarP, new jh2(this, s0VarTake));
                    }
                } else {
                    this.g.a(s0VarTake, a6VarP, null);
                }
                s0VarTake.g(2);
                return;
            }
            s0VarTake.d("cache-parsing-failed");
            kg2 kg2Var = this.f5418d;
            String strJ = s0VarTake.j();
            nj njVar = (nj) kg2Var;
            synchronized (njVar) {
                of2 of2VarA2 = njVar.a(strJ);
                if (of2VarA2 != null) {
                    of2VarA2.f = 0L;
                    of2VarA2.f6475e = 0L;
                    njVar.b(strJ, of2VarA2);
                }
            }
            s0VarTake.k = null;
            if (!this.f.b(s0VarTake)) {
                this.f5417c.put(s0VarTake);
            }
            s0VarTake.g(2);
        } catch (Throwable th) {
            s0VarTake.g(2);
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (h) {
            bb.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        ((nj) this.f5418d).c();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f5419e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                bb.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
