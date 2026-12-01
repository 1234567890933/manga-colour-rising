package b.a0.y.t.t;

import android.os.Handler;
import android.os.Looper;
import b.a0.y.t.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class b implements b.a0.y.t.t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f691b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f692c = new a();

    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            b.this.f691b.post(runnable);
        }
    }

    public b(Executor executor) {
        this.f690a = new j(executor);
    }
}
