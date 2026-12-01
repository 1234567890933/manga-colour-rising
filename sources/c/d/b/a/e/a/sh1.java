package c.d.b.a.e.a;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class sh1 implements rh1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final ConcurrentHashMap<ai1, qh1> f7289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xh1 f7290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uh1 f7291c = new uh1();

    public sh1(xh1 xh1Var) {
        this.f7289a = new ConcurrentHashMap<>(xh1Var.g);
        this.f7290b = xh1Var;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final synchronized boolean a(c.d.b.a.e.a.ai1 r10, c.d.b.a.e.a.zh1<?> r11) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.sh1.a(c.d.b.a.e.a.ai1, c.d.b.a.e.a.zh1):boolean");
    }

    public final void b() {
        if (((Boolean) ct2.j.f.a(w2.N3)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f7290b.f8382e);
            sb.append(" PoolCollection");
            uh1 uh1Var = this.f7291c;
            Objects.requireNonNull(uh1Var);
            sb.append("\n\tPool does not exist: " + uh1Var.f7699d + "\n\tNew pools created: " + uh1Var.f7697b + "\n\tPools removed: " + uh1Var.f7698c + "\n\tEntries added: " + uh1Var.f + "\n\tNo entries retrieved: " + uh1Var.f7700e + "\n");
            int i = 0;
            for (Map.Entry<ai1, qh1> entry : this.f7289a.entrySet()) {
                i++;
                sb.append(i);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(entry.getKey().hashCode());
                sb.append("    ");
                for (int i2 = 0; i2 < entry.getValue().b(); i2++) {
                    sb.append("[O]");
                }
                for (int iB = entry.getValue().b(); iB < this.f7290b.g; iB++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                pi1 pi1Var = entry.getValue().f6878d;
                Objects.requireNonNull(pi1Var);
                sb.append("Created: " + pi1Var.f6676a + " Last accessed: " + pi1Var.f6678c + " Accesses: " + pi1Var.f6679d + "\nEntries retrieved: Valid: " + pi1Var.f6680e + " Stale: " + pi1Var.f);
                sb.append("\n");
            }
            while (i < this.f7290b.f) {
                i++;
                sb.append(i);
                sb.append(".\n");
            }
            b.v.c.h1(sb.toString());
        }
    }
}
