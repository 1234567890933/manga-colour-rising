package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class an0 implements ck1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm0 f3531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.b.a.b.k.b f3532d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<vj1, Long> f3530b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<vj1, zm0> f3533e = new HashMap();

    public an0(tm0 tm0Var, Set<zm0> set, c.d.b.a.b.k.b bVar) {
        this.f3531c = tm0Var;
        for (zm0 zm0Var : set) {
            this.f3533e.put(zm0Var.f8797b, zm0Var);
        }
        this.f3532d = bVar;
    }

    @Override // c.d.b.a.e.a.ck1
    public final void a(vj1 vj1Var, String str) {
        if (this.f3530b.containsKey(vj1Var)) {
            long jC = this.f3532d.c() - this.f3530b.get(vj1Var).longValue();
            ConcurrentHashMap<String, String> concurrentHashMap = this.f3531c.f7523a;
            String strValueOf = String.valueOf(str);
            String strConcat = strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task.");
            String strValueOf2 = String.valueOf(Long.toString(jC));
            concurrentHashMap.put(strConcat, strValueOf2.length() != 0 ? "s.".concat(strValueOf2) : new String("s."));
        }
        if (this.f3533e.containsKey(vj1Var)) {
            b(vj1Var, true);
        }
    }

    public final void b(vj1 vj1Var, boolean z) {
        vj1 vj1Var2 = this.f3533e.get(vj1Var).f8796a;
        String str = true != z ? "f." : "s.";
        if (this.f3530b.containsKey(vj1Var2)) {
            long jC = this.f3532d.c() - this.f3530b.get(vj1Var2).longValue();
            ConcurrentHashMap<String, String> concurrentHashMap = this.f3531c.f7523a;
            Objects.requireNonNull(this.f3533e.get(vj1Var));
            String strConcat = "label.".concat("ttc");
            String strValueOf = String.valueOf(Long.toString(jC));
            concurrentHashMap.put(strConcat, strValueOf.length() != 0 ? str.concat(strValueOf) : new String(str));
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void p(vj1 vj1Var, String str) {
    }

    @Override // c.d.b.a.e.a.ck1
    public final void t(vj1 vj1Var, String str) {
        this.f3530b.put(vj1Var, Long.valueOf(this.f3532d.c()));
    }

    @Override // c.d.b.a.e.a.ck1
    public final void v(vj1 vj1Var, String str, Throwable th) {
        if (this.f3530b.containsKey(vj1Var)) {
            long jC = this.f3532d.c() - this.f3530b.get(vj1Var).longValue();
            ConcurrentHashMap<String, String> concurrentHashMap = this.f3531c.f7523a;
            String strValueOf = String.valueOf(str);
            String strConcat = strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task.");
            String strValueOf2 = String.valueOf(Long.toString(jC));
            concurrentHashMap.put(strConcat, strValueOf2.length() != 0 ? "f.".concat(strValueOf2) : new String("f."));
        }
        if (this.f3533e.containsKey(vj1Var)) {
            b(vj1Var, false);
        }
    }
}
