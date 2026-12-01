package c.d.b.a.e.a;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class da {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f4064c = bb.f3669a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<h9> f4065a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4066b = false;

    public final synchronized void a(String str, long j) {
        if (this.f4066b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.f4065a.add(new h9(str, j, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j;
        this.f4066b = true;
        if (this.f4065a.size() == 0) {
            j = 0;
        } else {
            long j2 = this.f4065a.get(0).f4941c;
            List<h9> list = this.f4065a;
            j = list.get(list.size() - 1).f4941c - j2;
        }
        if (j <= 0) {
            return;
        }
        long j3 = this.f4065a.get(0).f4941c;
        bb.b("(%-4d ms) %s", Long.valueOf(j), str);
        for (h9 h9Var : this.f4065a) {
            long j4 = h9Var.f4941c;
            bb.b("(+%-4d) [%2d] %s", Long.valueOf(j4 - j3), Long.valueOf(h9Var.f4940b), h9Var.f4939a);
            j3 = j4;
        }
    }

    public final void finalize() {
        if (this.f4066b) {
            return;
        }
        b("Request on the loose");
        bb.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
