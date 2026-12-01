package c.d.b.a.e.d;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h3 extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8989a;

    public h3(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        Objects.requireNonNull(th, "The referent cannot be null");
        this.f8989a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == h3.class) {
            if (this == obj) {
                return true;
            }
            h3 h3Var = (h3) obj;
            if (this.f8989a == h3Var.f8989a && get() == h3Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8989a;
    }
}
