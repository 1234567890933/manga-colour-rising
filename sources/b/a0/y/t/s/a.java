package b.a0.y.t.s;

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

/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements c.d.c.a.a.a<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f664e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger f = Logger.getLogger(a.class.getName());
    public static final b g;
    public static final Object h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile e f666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i f667d;

    public static abstract class b {
        public b(C0007a c0007a) {
        }

        public abstract boolean a(a<?> aVar, e eVar, e eVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, i iVar, i iVar2);

        public abstract void d(i iVar, i iVar2);

        public abstract void e(i iVar, Thread thread);
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f669d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f671b;

        static {
            if (a.f664e) {
                f669d = null;
                f668c = null;
            } else {
                f669d = new c(false, null);
                f668c = new c(true, null);
            }
        }

        public c(boolean z, Throwable th) {
            this.f670a = z;
            this.f671b = th;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f672b = new d(new C0008a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f673a;

        /* JADX INFO: renamed from: b.a0.y.t.s.a$d$a, reason: collision with other inner class name */
        public class C0008a extends Throwable {
            public C0008a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable th) {
            boolean z = a.f664e;
            Objects.requireNonNull(th);
            this.f673a = th;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f674d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f677c;

        public e(Runnable runnable, Executor executor) {
            this.f675a = runnable;
            this.f676b = executor;
        }
    }

    public static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<i, Thread> f678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<i, i> f679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, i> f680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, e> f681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, Object> f682e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super(null);
            this.f678a = atomicReferenceFieldUpdater;
            this.f679b = atomicReferenceFieldUpdater2;
            this.f680c = atomicReferenceFieldUpdater3;
            this.f681d = atomicReferenceFieldUpdater4;
            this.f682e = atomicReferenceFieldUpdater5;
        }

        @Override // b.a0.y.t.s.a.b
        public boolean a(a<?> aVar, e eVar, e eVar2) {
            return this.f681d.compareAndSet(aVar, eVar, eVar2);
        }

        @Override // b.a0.y.t.s.a.b
        public boolean b(a<?> aVar, Object obj, Object obj2) {
            return this.f682e.compareAndSet(aVar, obj, obj2);
        }

        @Override // b.a0.y.t.s.a.b
        public boolean c(a<?> aVar, i iVar, i iVar2) {
            return this.f680c.compareAndSet(aVar, iVar, iVar2);
        }

        @Override // b.a0.y.t.s.a.b
        public void d(i iVar, i iVar2) {
            this.f679b.lazySet(iVar, iVar2);
        }

        @Override // b.a0.y.t.s.a.b
        public void e(i iVar, Thread thread) {
            this.f678a.lazySet(iVar, thread);
        }
    }

    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<V> f683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.d.c.a.a.a<? extends V> f684c;

        public g(a<V> aVar, c.d.c.a.a.a<? extends V> aVar2) {
            this.f683b = aVar;
            this.f684c = aVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f683b.f665b != this) {
                return;
            }
            if (a.g.b(this.f683b, this, a.g(this.f684c))) {
                a.c(this.f683b);
            }
        }
    }

    public static final class h extends b {
        public h() {
            super(null);
        }

        @Override // b.a0.y.t.s.a.b
        public boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                if (aVar.f666c != eVar) {
                    return false;
                }
                aVar.f666c = eVar2;
                return true;
            }
        }

        @Override // b.a0.y.t.s.a.b
        public boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f665b != obj) {
                    return false;
                }
                aVar.f665b = obj2;
                return true;
            }
        }

        @Override // b.a0.y.t.s.a.b
        public boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                if (aVar.f667d != iVar) {
                    return false;
                }
                aVar.f667d = iVar2;
                return true;
            }
        }

        @Override // b.a0.y.t.s.a.b
        public void d(i iVar, i iVar2) {
            iVar.f687b = iVar2;
        }

        @Override // b.a0.y.t.s.a.b
        public void e(i iVar, Thread thread) {
            iVar.f686a = thread;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f685c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile i f687b;

        public i() {
            a.g.e(this, Thread.currentThread());
        }

        public i(boolean z) {
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "d"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        g = hVar;
        if (th != null) {
            f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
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
    public static void c(a<?> aVar) {
        e eVar;
        e eVar2;
        e eVar3 = null;
        while (true) {
            i iVar = aVar.f667d;
            if (g.c(aVar, iVar, i.f685c)) {
                while (iVar != null) {
                    Thread thread = iVar.f686a;
                    if (thread != null) {
                        iVar.f686a = null;
                        LockSupport.unpark(thread);
                    }
                    iVar = iVar.f687b;
                }
                do {
                    eVar = aVar.f666c;
                } while (!g.a(aVar, eVar, e.f674d));
                while (true) {
                    eVar2 = eVar3;
                    eVar3 = eVar;
                    if (eVar3 == null) {
                        break;
                    }
                    eVar = eVar3.f677c;
                    eVar3.f677c = eVar2;
                }
                while (eVar2 != null) {
                    eVar3 = eVar2.f677c;
                    Runnable runnable = eVar2.f675a;
                    if (runnable instanceof g) {
                        g gVar = (g) runnable;
                        aVar = gVar.f683b;
                        if (aVar.f665b == gVar) {
                            if (g.b(aVar, gVar, g(gVar.f684c))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        e(runnable, eVar2.f676b);
                    }
                    eVar2 = eVar3;
                }
                return;
            }
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(c.d.c.a.a.a<?> aVar) {
        if (aVar instanceof a) {
            Object obj = ((a) aVar).f665b;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f670a) {
                return cVar.f671b != null ? new c(false, cVar.f671b) : c.f669d;
            }
            return obj;
        }
        boolean z = ((a) aVar).f665b instanceof c;
        if ((!f664e) && z) {
            return c.f669d;
        }
        try {
            Object objH = h(aVar);
            return objH == null ? h : objH;
        } catch (CancellationException e2) {
            if (z) {
                return new c(false, e2);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e2));
        } catch (ExecutionException e3) {
            return new d(e3.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    public static <V> V h(Future<V> future) {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = (V) ((a) future).get();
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

    public final void a(StringBuilder sb) {
        String str = "]";
        try {
            Object objH = h(this);
            sb.append("SUCCESS, result=[");
            sb.append(objH == this ? "this future" : String.valueOf(objH));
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

    public final void b(Runnable runnable, Executor executor) {
        e eVar = e.f674d;
        Objects.requireNonNull(executor);
        e eVar2 = this.f666c;
        if (eVar2 != eVar) {
            e eVar3 = new e(runnable, executor);
            do {
                eVar3.f677c = eVar2;
                if (g.a(this, eVar2, eVar3)) {
                    return;
                } else {
                    eVar2 = this.f666c;
                }
            } while (eVar2 != eVar);
        }
        e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        c cVar;
        Object obj = this.f665b;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f664e) {
            cVar = new c(z, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z ? c.f668c : c.f669d;
        }
        a<V> aVar = this;
        boolean z2 = false;
        while (true) {
            if (g.b(aVar, obj, cVar)) {
                c(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                c.d.c.a.a.a<? extends V> aVar2 = ((g) obj).f684c;
                if (!(aVar2 instanceof a)) {
                    ((a) aVar2).cancel(z);
                    return true;
                }
                aVar = (a) aVar2;
                obj = aVar.f665b;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = aVar.f665b;
                if (!(obj instanceof g)) {
                    return z2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V f(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            Throwable th = ((c) obj).f671b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f673a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException {
        Object obj;
        i iVar = i.f685c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f665b;
        if ((obj2 != null) && (!(obj2 instanceof g))) {
            return f(obj2);
        }
        i iVar2 = this.f667d;
        if (iVar2 != iVar) {
            i iVar3 = new i();
            do {
                b bVar = g;
                bVar.d(iVar3, iVar2);
                if (bVar.c(this, iVar2, iVar3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            j(iVar3);
                            throw new InterruptedException();
                        }
                        obj = this.f665b;
                    } while (!((obj != null) & (!(obj instanceof g))));
                    return f(obj);
                }
                iVar2 = this.f667d;
            } while (iVar2 != iVar);
        }
        return f(this.f665b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        Object obj = this.f665b;
        if (obj instanceof g) {
            StringBuilder sbJ = c.a.a.a.a.j("setFuture=[");
            c.d.c.a.a.a<? extends V> aVar = ((g) obj).f684c;
            return c.a.a.a.a.f(sbJ, aVar == this ? "this future" : String.valueOf(aVar), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        StringBuilder sbJ2 = c.a.a.a.a.j("remaining delay=[");
        sbJ2.append(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS));
        sbJ2.append(" ms]");
        return sbJ2.toString();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f665b instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f665b;
        return (!(obj instanceof g)) & (obj != null);
    }

    public final void j(i iVar) {
        iVar.f686a = null;
        while (true) {
            i iVar2 = this.f667d;
            if (iVar2 == i.f685c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f687b;
                if (iVar2.f686a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f687b = iVar4;
                    if (iVar3.f686a == null) {
                    }
                } else if (!g.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    public String toString() {
        String string;
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (!(this.f665b instanceof c)) {
            if (isDone()) {
                a(sb);
            } else {
                try {
                    string = i();
                } catch (RuntimeException e2) {
                    StringBuilder sbJ = c.a.a.a.a.j("Exception thrown from implementation: ");
                    sbJ.append(e2.getClass());
                    string = sbJ.toString();
                }
                if (string != null && !string.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(string);
                    sb.append("]");
                } else if (isDone()) {
                    a(sb);
                } else {
                    str = "PENDING";
                }
            }
            sb.append("]");
            return sb.toString();
        }
        str = "CANCELLED";
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab A[EDGE_INSN: B:55:0x00ab->B:56:0x00b1 BREAK  A[LOOP:0: B:21:0x0041->B:85:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:77:0x0154  */
    /* JADX WARN: Code duplicated, block: B:79:0x0160  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00ab -> B:56:0x00b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // java.util.concurrent.Future
    public final V get(long r18, java.util.concurrent.TimeUnit r20) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.a0.y.t.s.a.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
