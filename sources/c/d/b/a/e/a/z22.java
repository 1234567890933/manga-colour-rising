package c.d.b.a.e.a;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class z22 extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8679a;

    public z22(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        Objects.requireNonNull(th, "The referent cannot be null");
        this.f8679a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == z22.class) {
            if (this == obj) {
                return true;
            }
            z22 z22Var = (z22) obj;
            if (this.f8679a == z22Var.f8679a && get() == z22Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8679a;
    }
}
