package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class ur1<V> extends rt1 implements ct1<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f7775e;
    public static final Logger f;
    public static final jr1 g;
    public static final Object h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    private volatile Object f7776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NullableDecl
    private volatile mr1 f7777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NullableDecl
    private volatile tr1 f7778d;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        jr1 pr1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f7775e = z;
        f = Logger.getLogger(ur1.class.getName());
        try {
            pr1Var = new sr1();
            th2 = null;
            th = null;
        } catch (Throwable th3) {
            try {
                th = null;
                th2 = th3;
                pr1Var = new nr1(AtomicReferenceFieldUpdater.newUpdater(tr1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(tr1.class, tr1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ur1.class, tr1.class, "d"), AtomicReferenceFieldUpdater.newUpdater(ur1.class, mr1.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ur1.class, Object.class, "b"));
            } catch (Throwable th4) {
                th = th4;
                th2 = th3;
                pr1Var = new pr1();
            }
        }
        g = pr1Var;
        if (th != null) {
            Logger logger = f;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Logger logger = f;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", c.a.a.a.a.h(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final V c(Object obj) throws ExecutionException {
        if (obj instanceof kr1) {
            Throwable th = ((kr1) obj).f5707b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof lr1) {
            throw new ExecutionException(((lr1) obj).f5912a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object f(ct1<?> ct1Var) {
        Throwable thA;
        if (ct1Var instanceof qr1) {
            Object obj = ((ur1) ct1Var).f7776b;
            if (!(obj instanceof kr1)) {
                return obj;
            }
            kr1 kr1Var = (kr1) obj;
            if (!kr1Var.f5706a) {
                return obj;
            }
            Throwable th = kr1Var.f5707b;
            return th != null ? new kr1(false, th) : kr1.f5705d;
        }
        if ((ct1Var instanceof rt1) && (thA = ((rt1) ct1Var).a()) != null) {
            return new lr1(thA);
        }
        boolean zIsCancelled = ct1Var.isCancelled();
        if ((!f7775e) && zIsCancelled) {
            return kr1.f5705d;
        }
        try {
            Object objU = u(ct1Var);
            if (!zIsCancelled) {
                return objU == null ? h : objU;
            }
            String strValueOf = String.valueOf(ct1Var);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 84);
            sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb.append(strValueOf);
            return new kr1(false, new IllegalArgumentException(sb.toString()));
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new kr1(false, e2);
            }
            String strValueOf2 = String.valueOf(ct1Var);
            return new lr1(new IllegalArgumentException(c.a.a.a.a.f(new StringBuilder(strValueOf2.length() + 77), "get() threw CancellationException, despite reporting isCancelled() == false: ", strValueOf2), e2));
        } catch (ExecutionException e3) {
            if (!zIsCancelled) {
                return new lr1(e3.getCause());
            }
            String strValueOf3 = String.valueOf(ct1Var);
            return new kr1(false, new IllegalArgumentException(c.a.a.a.a.f(new StringBuilder(strValueOf3.length() + 84), "get() did not throw CancellationException, despite reporting isCancelled() == true: ", strValueOf3), e3));
        } catch (Throwable th2) {
            return new lr1(th2);
        }
    }

    public static <V> V u(Future<V> future) {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void v(ur1<?> ur1Var) {
        mr1 mr1Var;
        mr1 mr1Var2;
        mr1 mr1Var3 = null;
        while (true) {
            tr1 tr1Var = ((ur1) ur1Var).f7778d;
            if (g.c(ur1Var, tr1Var, tr1.f7561c)) {
                while (tr1Var != null) {
                    Thread thread = tr1Var.f7562a;
                    if (thread != null) {
                        tr1Var.f7562a = null;
                        LockSupport.unpark(thread);
                    }
                    tr1Var = tr1Var.f7563b;
                }
                ur1Var.h();
                do {
                    mr1Var = ((ur1) ur1Var).f7777c;
                } while (!g.d(ur1Var, mr1Var, mr1.f6131d));
                while (true) {
                    mr1Var2 = mr1Var3;
                    mr1Var3 = mr1Var;
                    if (mr1Var3 == null) {
                        break;
                    }
                    mr1Var = mr1Var3.f6134c;
                    mr1Var3.f6134c = mr1Var2;
                }
                while (mr1Var2 != null) {
                    mr1Var3 = mr1Var2.f6134c;
                    Runnable runnable = mr1Var2.f6132a;
                    if (runnable instanceof or1) {
                        or1 or1Var = (or1) runnable;
                        ur1Var = or1Var.f6538b;
                        if (((ur1) ur1Var).f7776b == or1Var) {
                            if (g.e(ur1Var, or1Var, f(or1Var.f6539c))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        b(runnable, mr1Var2.f6133b);
                    }
                    mr1Var2 = mr1Var3;
                }
                return;
            }
        }
    }

    @Override // c.d.b.a.e.a.rt1
    @NullableDecl
    public final Throwable a() {
        if (!(this instanceof qr1)) {
            return null;
        }
        Object obj = this.f7776b;
        if (obj instanceof lr1) {
            return ((lr1) obj).f5912a;
        }
        return null;
    }

    public boolean cancel(boolean z) {
        kr1 kr1Var;
        Object obj = this.f7776b;
        if (!(obj == null) && !(obj instanceof or1)) {
            return false;
        }
        if (f7775e) {
            kr1Var = new kr1(z, new CancellationException("Future.cancel() was called."));
        } else {
            kr1Var = z ? kr1.f5704c : kr1.f5705d;
        }
        ur1<V> ur1Var = this;
        boolean z2 = false;
        while (true) {
            if (g.e(ur1Var, obj, kr1Var)) {
                if (z) {
                    ur1Var.i();
                }
                v(ur1Var);
                if (obj instanceof or1) {
                    ct1<? extends V> ct1Var = ((or1) obj).f6539c;
                    if (ct1Var instanceof qr1) {
                        ur1Var = (ur1) ct1Var;
                        obj = ur1Var.f7776b;
                        if ((obj == null) | (obj instanceof or1)) {
                            z2 = true;
                        }
                    } else {
                        ct1Var.cancel(z);
                    }
                }
                return true;
            }
            obj = ur1Var.f7776b;
            if (!(obj instanceof or1)) {
                return z2;
            }
        }
    }

    public void d(Runnable runnable, Executor executor) {
        mr1 mr1Var;
        mr1 mr1Var2 = mr1.f6131d;
        wh1.s0(runnable, "Runnable was null.");
        wh1.s0(executor, "Executor was null.");
        if (!isDone() && (mr1Var = this.f7777c) != mr1Var2) {
            mr1 mr1Var3 = new mr1(runnable, executor);
            do {
                mr1Var3.f6134c = mr1Var;
                if (g.d(this, mr1Var, mr1Var3)) {
                    return;
                } else {
                    mr1Var = this.f7777c;
                }
            } while (mr1Var != mr1Var2);
        }
        b(runnable, executor);
    }

    public final void e(tr1 tr1Var) {
        tr1Var.f7562a = null;
        while (true) {
            tr1 tr1Var2 = this.f7778d;
            if (tr1Var2 != tr1.f7561c) {
                tr1 tr1Var3 = null;
                while (tr1Var2 != null) {
                    tr1 tr1Var4 = tr1Var2.f7563b;
                    if (tr1Var2.f7562a != null) {
                        tr1Var3 = tr1Var2;
                    } else if (tr1Var3 != null) {
                        tr1Var3.f7563b = tr1Var4;
                        if (tr1Var3.f7562a == null) {
                        }
                    } else if (!g.c(this, tr1Var2, tr1Var4)) {
                    }
                    tr1Var2 = tr1Var4;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NullableDecl
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(41);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    public V get() throws InterruptedException {
        Object obj;
        tr1 tr1Var = tr1.f7561c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f7776b;
        if ((obj2 != null) && (!(obj2 instanceof or1))) {
            return (V) c(obj2);
        }
        tr1 tr1Var2 = this.f7778d;
        if (tr1Var2 != tr1Var) {
            tr1 tr1Var3 = new tr1();
            do {
                jr1 jr1Var = g;
                jr1Var.b(tr1Var3, tr1Var2);
                if (jr1Var.c(this, tr1Var2, tr1Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            e(tr1Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f7776b;
                    } while (!((obj != null) & (!(obj instanceof or1))));
                    return (V) c(obj);
                }
                tr1Var2 = this.f7778d;
            } while (tr1Var2 != tr1Var);
        }
        return (V) c(this.f7776b);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6 A[EDGE_INSN: B:55:0x00b6->B:56:0x00bc BREAK  A[LOOP:0: B:21:0x0041->B:85:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0129  */
    /* JADX WARN: Code duplicated, block: B:70:0x0153  */
    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x0195  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00b6 -> B:56:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public V get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.ur1.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public void h() {
    }

    public void i() {
    }

    public boolean isCancelled() {
        return this.f7776b instanceof kr1;
    }

    public boolean isDone() {
        Object obj = this.f7776b;
        return (!(obj instanceof or1)) & (obj != null);
    }

    public final boolean j() {
        Object obj = this.f7776b;
        return (obj instanceof kr1) && ((kr1) obj).f5706a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean k(@NullableDecl V v) {
        if (v == null) {
            v = (V) h;
        }
        if (!g.e(this, null, v)) {
            return false;
        }
        v(this);
        return true;
    }

    public boolean l(Throwable th) {
        Objects.requireNonNull(th);
        if (!g.e(this, null, new lr1(th))) {
            return false;
        }
        v(this);
        return true;
    }

    public final boolean m(ct1<? extends V> ct1Var) {
        lr1 lr1Var;
        Objects.requireNonNull(ct1Var);
        Object obj = this.f7776b;
        if (obj == null) {
            if (ct1Var.isDone()) {
                if (!g.e(this, null, f(ct1Var))) {
                    return false;
                }
                v(this);
                return true;
            }
            or1 or1Var = new or1(this, ct1Var);
            if (g.e(this, null, or1Var)) {
                try {
                    ct1Var.d(or1Var, ns1.INSTANCE);
                } catch (Throwable th) {
                    try {
                        lr1Var = new lr1(th);
                    } catch (Throwable unused) {
                        lr1Var = lr1.f5911b;
                    }
                    g.e(this, or1Var, lr1Var);
                }
                return true;
            }
            obj = this.f7776b;
        }
        if (obj instanceof kr1) {
            ct1Var.cancel(((kr1) obj).f5706a);
        }
        return false;
    }

    public final void n(@NullableDecl Future<?> future) {
        if ((future != null) && (this.f7776b instanceof kr1)) {
            future.cancel(j());
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    public String toString() {
        String strF;
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName().startsWith("com.google.common.util.concurrent.") ? getClass().getSimpleName() : getClass().getName());
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            w(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f7776b;
            if (obj instanceof or1) {
                sb.append(", setFuture=[");
                ct1<? extends V> ct1Var = ((or1) obj).f6539c;
                try {
                    if (ct1Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(ct1Var);
                    }
                } catch (RuntimeException | StackOverflowError e2) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e2.getClass());
                }
            } else {
                try {
                    strF = g();
                    int i = wp1.f8213a;
                    if (strF == null || strF.isEmpty()) {
                        strF = null;
                    }
                } catch (RuntimeException | StackOverflowError e3) {
                    String strValueOf = String.valueOf(e3.getClass());
                    strF = c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 38), "Exception thrown from implementation: ", strValueOf);
                }
                if (strF != null) {
                    sb.append(", info=[");
                    sb.append(strF);
                } else if (isDone()) {
                    sb.delete(length, sb.length());
                    w(sb);
                }
            }
            sb.append("]");
            if (isDone()) {
                sb.delete(length, sb.length());
                w(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final void w(StringBuilder sb) {
        String hexString;
        String str = "]";
        try {
            Object objU = u(this);
            sb.append("SUCCESS, result=[");
            if (objU == null) {
                hexString = "null";
            } else if (objU == this) {
                hexString = "this future";
            } else {
                sb.append(objU.getClass().getName());
                sb.append("@");
                hexString = Integer.toHexString(System.identityHashCode(objU));
            }
            sb.append(hexString);
            sb.append("]");
        } catch (CancellationException unused) {
            str = "CANCELLED";
            sb.append(str);
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            str = " thrown from get()]";
            sb.append(str);
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append(str);
        }
    }
}
