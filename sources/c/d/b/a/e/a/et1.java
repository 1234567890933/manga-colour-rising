package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class et1 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f4411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ur1 f4412c;

    public et1(Executor executor, ur1 ur1Var) {
        this.f4411b = executor;
        this.f4412c = ur1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f4411b.execute(runnable);
        } catch (RejectedExecutionException e2) {
            this.f4412c.l(e2);
        }
    }
}
