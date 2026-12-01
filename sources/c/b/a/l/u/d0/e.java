package c.b.a.l.u.d0;

import android.util.Log;
import c.b.a.l.m;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f2445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2446c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c.b.a.j.a f2448e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2447d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2444a = new k();

    @Deprecated
    public e(File file, long j) {
        this.f2445b = file;
        this.f2446c = j;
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
    @Override // c.b.a.l.u.d0.a
    public void a(m mVar, a.b bVar) {
        c.a aVarPoll;
        String strA = this.f2444a.a(mVar);
        c cVar = this.f2447d;
        synchronized (cVar) {
            aVarPoll = cVar.f2437a.get(strA);
            if (aVarPoll == null) {
                c.b bVar2 = cVar.f2438b;
                synchronized (bVar2.f2441a) {
                    aVarPoll = bVar2.f2441a.poll();
                }
                if (aVarPoll == null) {
                    aVarPoll = new c.a();
                }
                cVar.f2437a.put(strA, aVarPoll);
            }
            aVarPoll.f2440b++;
        }
        aVarPoll.f2439a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strA + " for for Key: " + mVar);
            }
            try {
                c.b.a.j.a aVarC = c();
                if (aVarC.i(strA) == null) {
                    c.b.a.j.a.c cVarG = aVarC.g(strA);
                    if (cVarG == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strA);
                    }
                    try {
                        c.b.a.l.u.f fVar = (c.b.a.l.u.f) bVar;
                        if (fVar.f2477a.a(fVar.f2478b, cVarG.b(0), fVar.f2479c)) {
                            c.b.a.j.a.a(c.b.a.j.a.this, cVarG, true);
                            cVarG.f2288c = true;
                        }
                        if (!cVarG.f2288c) {
                            try {
                                cVarG.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!cVarG.f2288c) {
                            try {
                                cVarG.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
            this.f2447d.a(strA);
        } catch (Throwable th2) {
            this.f2447d.a(strA);
            throw th2;
        }
    }

    @Override // c.b.a.l.u.d0.a
    public File b(m mVar) {
        String strA = this.f2444a.a(mVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strA + " for for Key: " + mVar);
        }
        try {
            c.b.a.j.a.e eVarI = c().i(strA);
            if (eVarI != null) {
                return eVarI.f2295a[0];
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    public final synchronized c.b.a.j.a c() {
        if (this.f2448e == null) {
            this.f2448e = c.b.a.j.a.k(this.f2445b, 1, 1, this.f2446c);
        }
        return this.f2448e;
    }
}
