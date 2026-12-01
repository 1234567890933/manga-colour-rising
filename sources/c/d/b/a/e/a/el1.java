package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class el1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f4355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sm f4356b;

    public el1(Executor executor, sm smVar) {
        this.f4355a = executor;
        this.f4356b = smVar;
    }

    public final void a(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public final void b(String str) {
        this.f4355a.execute(new dl1(this, str));
    }
}
