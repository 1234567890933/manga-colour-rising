package c.b.a.m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<c.b.a.p.h.h<?>> f2821b = Collections.newSetFromMap(new WeakHashMap());

    @Override // c.b.a.m.i
    public void d() {
        Iterator it = ((ArrayList) c.b.a.r.j.e(this.f2821b)).iterator();
        while (it.hasNext()) {
            ((c.b.a.p.h.h) it.next()).d();
        }
    }

    @Override // c.b.a.m.i
    public void i() {
        Iterator it = ((ArrayList) c.b.a.r.j.e(this.f2821b)).iterator();
        while (it.hasNext()) {
            ((c.b.a.p.h.h) it.next()).i();
        }
    }

    @Override // c.b.a.m.i
    public void onDestroy() {
        Iterator it = ((ArrayList) c.b.a.r.j.e(this.f2821b)).iterator();
        while (it.hasNext()) {
            ((c.b.a.p.h.h) it.next()).onDestroy();
        }
    }
}
