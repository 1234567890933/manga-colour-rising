package c.d.b.a.e.a;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dt1 f8791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final dt1 f8792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final dt1 f8793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f8794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final dt1 f8795e;
    public static final dt1 f;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f8791a = new ym(new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new SynchronousQueue(), new wm("Default")));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 10L, timeUnit, new LinkedBlockingQueue(), new wm("Loader"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f8792b = new ym(threadPoolExecutor);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new wm("Activeview"));
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        f8793c = new ym(threadPoolExecutor2);
        f8794d = new vm(new wm("Schedule"));
        f8795e = new ym(new xm());
        f = new ym(ns1.INSTANCE);
    }
}
