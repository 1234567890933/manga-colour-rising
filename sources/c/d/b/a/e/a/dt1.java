package c.d.b.a.e.a;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface dt1 extends ExecutorService {
    <T> ct1<T> d(Callable<T> callable);

    ct1<?> f(Runnable runnable);
}
