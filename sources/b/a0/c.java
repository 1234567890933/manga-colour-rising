package b.a0;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f389a = a(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f390b = a(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.a0.y.a f393e;
    public final int f;
    public final int g;
    public final int h;

    public static final class a {
    }

    public interface b {
        c a();
    }

    public c(a aVar) {
        String str = x.f438a;
        this.f391c = new w();
        this.f392d = new k();
        this.f393e = new b.a0.y.a();
        this.f = 4;
        this.g = Integer.MAX_VALUE;
        this.h = 20;
    }

    public final Executor a(boolean z) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new b.a0.b(this, z));
    }
}
