package c.d.b.a.b;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends f0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Callable<String> f3268e;

    public /* synthetic */ e0(Callable callable) {
        super(false, null, null);
        this.f3268e = callable;
    }

    @Override // c.d.b.a.b.f0
    public final String a() {
        try {
            return this.f3268e.call();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
