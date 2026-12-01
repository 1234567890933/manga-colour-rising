package b.a0.y.t;

import androidx.work.impl.WorkDatabase;
import b.a0.t;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a0.y.c f611b = new b.a0.y.c();

    public void a(b.a0.y.l lVar, String str) {
        WorkDatabase workDatabase = lVar.f467c;
        b.a0.y.s.q qVarQ = workDatabase.q();
        b.a0.y.s.b bVarL = workDatabase.l();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (true) {
            if (linkedList.isEmpty()) {
                break;
            }
            String str2 = (String) linkedList.remove();
            b.a0.y.s.r rVar = (b.a0.y.s.r) qVarQ;
            t tVarF = rVar.f(str2);
            if (tVarF != t.SUCCEEDED && tVarF != t.FAILED) {
                rVar.p(t.CANCELLED, str2);
            }
            linkedList.addAll(((b.a0.y.s.c) bVarL).a(str2));
        }
        b.a0.y.d dVar = lVar.f;
        synchronized (dVar.l) {
            b.a0.m.c().a(b.a0.y.d.m, String.format("Processor cancelling %s", str), new Throwable[0]);
            dVar.j.add(str);
            b.a0.y.o oVarRemove = dVar.g.remove(str);
            boolean z = oVarRemove != null;
            if (oVarRemove == null) {
                oVarRemove = dVar.h.remove(str);
            }
            b.a0.y.d.c(str, oVarRemove);
            if (z) {
                dVar.h();
            }
        }
        Iterator<b.a0.y.e> it = lVar.f469e.iterator();
        while (it.hasNext()) {
            it.next().b(str);
        }
    }

    public void b(b.a0.y.l lVar) {
        b.a0.y.f.a(lVar.f466b, lVar.f467c, lVar.f469e);
    }

    public abstract void c();

    @Override // java.lang.Runnable
    public void run() {
        try {
            c();
            this.f611b.a(b.a0.p.f422a);
        } catch (Throwable th) {
            this.f611b.a(new b.a0.p.b.a(th));
        }
    }
}
