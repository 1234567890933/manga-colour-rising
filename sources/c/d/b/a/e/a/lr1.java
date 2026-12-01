package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lr1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lr1 f5911b = new lr1(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f5912a;

    public class a extends Throwable {
        public a() {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public lr1(Throwable th) {
        Objects.requireNonNull(th);
        this.f5912a = th;
    }
}
