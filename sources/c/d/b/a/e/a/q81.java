package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q81 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6834b;

    public q81(List list, Object obj) {
        this.f6833a = list;
        this.f6834b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        List list = this.f6833a;
        Object obj = this.f6834b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n81 n81Var = (n81) ((ct1) it.next()).get();
            if (n81Var != null) {
                n81Var.c(obj);
            }
        }
        return obj;
    }
}
