package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class wl2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8185b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8184a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<vl2> f8186c = new LinkedList();

    public final boolean a(vl2 vl2Var) {
        synchronized (this.f8184a) {
            Iterator<vl2> it = this.f8186c.iterator();
            while (it.hasNext()) {
                vl2 next = it.next();
                c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                if (((c.d.b.a.a.v.b.y0) uVar.g.e()).e()) {
                    if (!((c.d.b.a.a.v.b.y0) uVar.g.e()).g() && vl2Var != next && next.q.equals(vl2Var.q)) {
                        it.remove();
                        return true;
                    }
                } else if (vl2Var != next && next.o.equals(vl2Var.o)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }
    }

    public final void b(vl2 vl2Var) {
        synchronized (this.f8184a) {
            if (this.f8186c.size() >= 10) {
                int size = this.f8186c.size();
                StringBuilder sb = new StringBuilder(41);
                sb.append("Queue is full, current size = ");
                sb.append(size);
                b.v.c.h1(sb.toString());
                this.f8186c.remove(0);
            }
            int i = this.f8185b;
            this.f8185b = i + 1;
            vl2Var.l = i;
            synchronized (vl2Var.g) {
                int i2 = vl2Var.f7971d ? vl2Var.f7969b : (vl2Var.k * vl2Var.f7968a) + (vl2Var.l * vl2Var.f7969b);
                if (i2 > vl2Var.n) {
                    vl2Var.n = i2;
                }
            }
            this.f8186c.add(vl2Var);
        }
    }
}
