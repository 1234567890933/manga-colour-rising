package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5136a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5137b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5138c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f5139d = new AtomicBoolean(false);

    public final synchronized boolean a(boolean z) {
        if (!this.f5139d.get()) {
            return z;
        }
        return this.f5136a;
    }

    public final synchronized boolean b() {
        return this.f5137b;
    }

    public final synchronized float c() {
        return this.f5138c;
    }
}
