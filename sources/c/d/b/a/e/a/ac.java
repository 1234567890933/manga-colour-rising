package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, List<s0<?>>> f3451a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ji2 f3452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BlockingQueue<s0<?>> f3453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final um2 f3454d;

    /* JADX WARN: Multi-variable type inference failed */
    public ac(ji2 ji2Var, ji2 ji2Var2, BlockingQueue<s0<?>> blockingQueue, um2 um2Var) {
        this.f3454d = blockingQueue;
        this.f3452b = ji2Var;
        this.f3453c = ji2Var2;
    }

    public final synchronized void a(s0<?> s0Var) {
        String strJ = s0Var.j();
        List<s0<?>> listRemove = this.f3451a.remove(strJ);
        if (listRemove == null || listRemove.isEmpty()) {
            return;
        }
        if (bb.f3669a) {
            bb.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), strJ);
        }
        s0<?> s0VarRemove = listRemove.remove(0);
        this.f3451a.put(strJ, listRemove);
        synchronized (s0VarRemove.f) {
            s0VarRemove.l = this;
        }
        try {
            this.f3453c.put(s0VarRemove);
        } catch (InterruptedException e2) {
            bb.c("Couldn't add request to queue. %s", e2.toString());
            Thread.currentThread().interrupt();
            ji2 ji2Var = this.f3452b;
            ji2Var.f5419e = true;
            ji2Var.interrupt();
        }
    }

    public final synchronized boolean b(s0<?> s0Var) {
        String strJ = s0Var.j();
        if (!this.f3451a.containsKey(strJ)) {
            this.f3451a.put(strJ, null);
            synchronized (s0Var.f) {
                s0Var.l = this;
            }
            if (bb.f3669a) {
                bb.b("new request, sending to network %s", strJ);
            }
            return false;
        }
        List<s0<?>> arrayList = this.f3451a.get(strJ);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        s0Var.d("waiting-for-response");
        arrayList.add(s0Var);
        this.f3451a.put(strJ, arrayList);
        if (bb.f3669a) {
            bb.b("Request for cacheKey=%s is in flight, putting on hold.", strJ);
        }
        return true;
    }
}
