package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class gs1<OutputT> extends rr1<OutputT> {
    public static final cs1 k;
    public static final Logger l = Logger.getLogger(gs1.class.getName());
    private volatile Set<Throwable> i = null;
    private volatile int j;

    static {
        Throwable th;
        cs1 es1Var;
        try {
            es1Var = new ds1(AtomicReferenceFieldUpdater.newUpdater(gs1.class, Set.class, "i"), AtomicIntegerFieldUpdater.newUpdater(gs1.class, "j"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            es1Var = new es1();
        }
        Throwable th3 = th;
        k = es1Var;
        if (th3 != null) {
            l.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
    }

    public gs1(int i) {
        this.j = i;
    }

    public static /* synthetic */ int B(gs1 gs1Var) {
        int i = gs1Var.j - 1;
        gs1Var.j = i;
        return i;
    }

    public abstract void C(Set<Throwable> set);

    public final Set<Throwable> x() {
        Set<Throwable> set = this.i;
        if (set != null) {
            return set;
        }
        Set<Throwable> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C(setNewSetFromMap);
        k.a(this, null, setNewSetFromMap);
        return this.i;
    }

    public final void y() {
        this.i = null;
    }
}
