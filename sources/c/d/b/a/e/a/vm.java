package c.d.b.a.e.a;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class vm extends ScheduledThreadPoolExecutor {
    public vm(ThreadFactory threadFactory) {
        super(3, threadFactory);
    }
}
