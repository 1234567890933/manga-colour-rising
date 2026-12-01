package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ui1 implements q92<dt1> {
    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 it1Var;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
        if (executorServiceUnconfigurableExecutorService instanceof dt1) {
            it1Var = (dt1) executorServiceUnconfigurableExecutorService;
        } else {
            it1Var = executorServiceUnconfigurableExecutorService instanceof ScheduledExecutorService ? new it1((ScheduledExecutorService) executorServiceUnconfigurableExecutorService) : new ft1(executorServiceUnconfigurableExecutorService);
        }
        Objects.requireNonNull(it1Var, "Cannot return null from a non-@Nullable @Provides method");
        return it1Var;
    }
}
