package c.b.a.m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<c.b.a.p.b> f2817a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c.b.a.p.b> f2818b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2819c;

    public boolean a(c.b.a.p.b bVar) {
        boolean z = true;
        if (bVar == null) {
            return true;
        }
        boolean zRemove = this.f2817a.remove(bVar);
        if (!this.f2818b.remove(bVar) && !zRemove) {
            z = false;
        }
        if (z) {
            bVar.clear();
        }
        return z;
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f2817a.size() + ", isPaused=" + this.f2819c + "}";
    }
}
