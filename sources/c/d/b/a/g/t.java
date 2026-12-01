package c.d.b.a.g;

import java.util.concurrent.CancellationException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class t<TResult> extends f<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9897a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q<TResult> f9898b = new q<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public boolean f9899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f9900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("mLock")
    public TResult f9901e;

    @GuardedBy("mLock")
    public Exception f;

    @Override // c.d.b.a.g.f
    public final Exception a() {
        Exception exc;
        synchronized (this.f9897a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // c.d.b.a.g.f
    public final TResult b() {
        TResult tresult;
        synchronized (this.f9897a) {
            b.v.c.k(this.f9899c, "Task is not yet complete");
            if (this.f9900d) {
                throw new CancellationException("Task is already canceled.");
            }
            if (this.f != null) {
                throw new e(this.f);
            }
            tresult = this.f9901e;
        }
        return tresult;
    }

    @Override // c.d.b.a.g.f
    public final boolean c() {
        boolean z;
        synchronized (this.f9897a) {
            z = this.f9899c && !this.f9900d && this.f == null;
        }
        return z;
    }

    public final void d(Exception exc) {
        b.v.c.h(exc, "Exception must not be null");
        synchronized (this.f9897a) {
            f();
            this.f9899c = true;
            this.f = exc;
        }
        this.f9898b.a(this);
    }

    public final void e(TResult tresult) {
        synchronized (this.f9897a) {
            f();
            this.f9899c = true;
            this.f9901e = tresult;
        }
        this.f9898b.a(this);
    }

    @GuardedBy("mLock")
    public final void f() {
        boolean z;
        String string;
        if (this.f9899c) {
            int i = a.f9872b;
            synchronized (this.f9897a) {
                z = this.f9899c;
            }
            if (!z) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excA = a();
            if (excA != null) {
                string = "failure";
            } else if (c()) {
                String strValueOf = String.valueOf(b());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 7);
                sb.append("result ");
                sb.append(strValueOf);
                string = sb.toString();
            } else {
                string = this.f9900d ? "cancellation" : "unknown issue";
            }
            String strValueOf2 = String.valueOf(string);
        }
    }

    public final void g() {
        synchronized (this.f9897a) {
            if (this.f9899c) {
                this.f9898b.a(this);
            }
        }
    }
}
