package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class gp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uo0 f4833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rk0 f4834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4835c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<fp0> f4836d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4837e;

    public gp0(uo0 uo0Var, rk0 rk0Var) {
        this.f4833a = uo0Var;
        this.f4834b = rk0Var;
    }

    public final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f4835c) {
            if (!this.f4837e) {
                uo0 uo0Var = this.f4833a;
                if (!uo0Var.f7756b) {
                    ep0 ep0Var = new ep0(this);
                    dn<Boolean> dnVar = uo0Var.f7759e;
                    dnVar.f4147b.d(new io0(uo0Var, ep0Var), uo0Var.j);
                    return jSONArray;
                }
                b(uo0Var.b());
            }
            Iterator<fp0> it = this.f4836d.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            return jSONArray;
        }
    }

    public final void b(List<m9> list) {
        qk0 qk0Var;
        gf gfVar;
        synchronized (this.f4835c) {
            if (this.f4837e) {
                return;
            }
            for (m9 m9Var : list) {
                List<fp0> list2 = this.f4836d;
                String str = m9Var.f6003b;
                rk0 rk0Var = this.f4834b;
                synchronized (rk0Var) {
                    qk0Var = rk0Var.f7111a.get(str);
                }
                list2.add(new fp0(str, (qk0Var == null || (gfVar = qk0Var.f6898b) == null) ? "" : gfVar.toString(), m9Var.f6004c ? 1 : 0, m9Var.f6006e, m9Var.f6005d));
            }
            this.f4837e = true;
        }
    }
}
