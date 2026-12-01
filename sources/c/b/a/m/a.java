package c.b.a.m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<i> f2800a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2802c;

    @Override // c.b.a.m.h
    public void a(i iVar) {
        this.f2800a.add(iVar);
        if (this.f2802c) {
            iVar.onDestroy();
        } else if (this.f2801b) {
            iVar.i();
        } else {
            iVar.d();
        }
    }

    @Override // c.b.a.m.h
    public void b(i iVar) {
        this.f2800a.remove(iVar);
    }

    public void c() {
        this.f2802c = true;
        Iterator it = ((ArrayList) c.b.a.r.j.e(this.f2800a)).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onDestroy();
        }
    }

    public void d() {
        this.f2801b = true;
        Iterator it = ((ArrayList) c.b.a.r.j.e(this.f2800a)).iterator();
        while (it.hasNext()) {
            ((i) it.next()).i();
        }
    }

    public void e() {
        this.f2801b = false;
        Iterator it = ((ArrayList) c.b.a.r.j.e(this.f2800a)).iterator();
        while (it.hasNext()) {
            ((i) it.next()).d();
        }
    }
}
