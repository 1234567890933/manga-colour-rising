package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public enum ns1 implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
