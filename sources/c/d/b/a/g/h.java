package c.d.b.a.g;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class h implements b, c, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f9874a = new CountDownLatch(1);

    public h() {
    }

    public h(v vVar) {
    }

    @Override // c.d.b.a.g.c
    public final void a(Exception exc) {
        this.f9874a.countDown();
    }
}
