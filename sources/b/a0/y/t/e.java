package b.a0.y.t;

import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import b.a0.t;
import b.a0.v;
import b.a0.y.s.s;
import b.a0.y.s.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f612d = b.a0.m.e("EnqueueRunnable");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a0.y.g f613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.a0.y.c f614c = new b.a0.y.c();

    public e(b.a0.y.g gVar) {
        this.f613b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0207  */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(b.a0.y.g gVar) {
        int i;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        int i3;
        boolean z5;
        int i4;
        List<b.a0.y.g> list = gVar.g;
        if (list != null) {
            i = 0;
            for (b.a0.y.g gVar2 : list) {
                if (gVar2.h) {
                    b.a0.m.c().f(f612d, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.f454e)), new Throwable[0]);
                } else {
                    i |= a(gVar2) ? 1 : 0;
                }
            }
        } else {
            i = 0;
        }
        Set<String> setB = b.a0.y.g.b(gVar);
        b.a0.y.l lVar = gVar.f450a;
        List<? extends v> list2 = gVar.f453d;
        String[] strArr = (String[]) setB.toArray(new String[0]);
        String str = gVar.f451b;
        b.a0.g gVar3 = gVar.f452c;
        t tVar = t.ENQUEUED;
        b.a0.g gVar4 = b.a0.g.APPEND_OR_REPLACE;
        t tVar2 = t.SUCCEEDED;
        t tVar3 = t.CANCELLED;
        t tVar4 = t.FAILED;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase = lVar.f467c;
        boolean z6 = strArr != null && strArr.length > 0;
        int i5 = i;
        if (z6) {
            int length = strArr.length;
            int i6 = 0;
            z = false;
            z2 = false;
            z3 = true;
            while (true) {
                if (i6 < length) {
                    int i7 = length;
                    String str2 = strArr[i6];
                    long j2 = jCurrentTimeMillis;
                    b.a0.y.s.p pVarI = ((b.a0.y.s.r) workDatabase.q()).i(str2);
                    if (pVarI == null) {
                        b.a0.m.c().b(f612d, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    } else {
                        t tVar5 = pVarI.f589b;
                        z3 &= tVar5 == tVar2;
                        if (tVar5 == tVar4) {
                            z2 = true;
                        } else if (tVar5 == tVar3) {
                            z = true;
                        }
                        i6++;
                        length = i7;
                        jCurrentTimeMillis = j2;
                    }
                } else {
                    j = jCurrentTimeMillis;
                }
                z5 = true;
                i4 = 0;
                gVar.h = z5;
                return i5 | i4;
            }
        }
        j = jCurrentTimeMillis;
        z = false;
        z2 = false;
        z3 = true;
        boolean z7 = !TextUtils.isEmpty(str);
        if (z7 && !z6) {
            ArrayList arrayList = (ArrayList) ((b.a0.y.s.r) workDatabase.q()).j(str);
            if (arrayList.isEmpty()) {
                z4 = z7;
                i2 = 0;
            } else if (gVar3 == b.a0.g.APPEND || gVar3 == gVar4) {
                b.a0.y.s.b bVarL = workDatabase.l();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b.a0.y.s.p.a aVar = (b.a0.y.s.p.a) it.next();
                    String str3 = aVar.f593a;
                    Iterator it2 = it;
                    b.a0.y.s.c cVar = (b.a0.y.s.c) bVarL;
                    Objects.requireNonNull(cVar);
                    b.a0.y.s.b bVar = bVarL;
                    boolean z8 = z7;
                    b.s.h hVarD = b.s.h.d("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
                    if (str3 == null) {
                        hVarD.g(1);
                    } else {
                        hVarD.h(1, str3);
                    }
                    cVar.f567a.b();
                    Cursor cursorA = b.s.l.b.a(cVar.f567a, hVarD, false, null);
                    try {
                        boolean z9 = cursorA.moveToFirst() && cursorA.getInt(0) != 0;
                        cursorA.close();
                        hVarD.i();
                        if (!z9) {
                            t tVar6 = aVar.f594b;
                            boolean z10 = z3 & (tVar6 == tVar2);
                            if (tVar6 == tVar4) {
                                z2 = true;
                            } else if (tVar6 == tVar3) {
                                z = true;
                            }
                            arrayList2.add(aVar.f593a);
                            z3 = z10;
                        }
                        it = it2;
                        bVarL = bVar;
                        z7 = z8;
                    } catch (Throwable th) {
                        cursorA.close();
                        hVarD.i();
                        throw th;
                    }
                }
                z4 = z7;
                i2 = 0;
                List listEmptyList = arrayList2;
                listEmptyList = arrayList2;
                if (gVar3 == gVar4 && (z || z2)) {
                    b.a0.y.s.r rVar = (b.a0.y.s.r) workDatabase.q();
                    Iterator it3 = ((ArrayList) rVar.j(str)).iterator();
                    while (it3.hasNext()) {
                        rVar.a(((b.a0.y.s.p.a) it3.next()).f593a);
                    }
                    z = false;
                    z2 = false;
                    listEmptyList = Collections.emptyList();
                }
                strArr = (String[]) listEmptyList.toArray(strArr);
                z6 = strArr.length > 0;
            } else {
                if (gVar3 == b.a0.g.KEEP) {
                    Iterator it4 = arrayList.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            t tVar7 = ((b.a0.y.s.p.a) it4.next()).f594b;
                            if (tVar7 == tVar || tVar7 == t.RUNNING) {
                                z5 = true;
                                i4 = 0;
                                gVar.h = z5;
                                return i5 | i4;
                            }
                        }
                    }
                }
                new c(lVar, str, false).run();
                b.a0.y.s.q qVarQ = workDatabase.q();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((b.a0.y.s.r) qVarQ).a(((b.a0.y.s.p.a) it5.next()).f593a);
                }
                z4 = z7;
                i3 = 1;
                i2 = 0;
            }
            i3 = i2;
        } else {
            z4 = z7;
            i2 = 0;
            i3 = i2;
        }
        for (v vVar : list2) {
            b.a0.y.s.p pVar = vVar.f433b;
            if (!z6 || z3) {
                pVar.n = !pVar.c() ? j : 0L;
            } else if (z2) {
                pVar.f589b = tVar4;
            } else if (z) {
                pVar.f589b = tVar3;
            } else {
                pVar.f589b = t.BLOCKED;
            }
            if (Build.VERSION.SDK_INT <= 25) {
                b(pVar);
            }
            if (pVar.f589b == tVar) {
                i3 = 1;
            }
            b.a0.y.s.r rVar2 = (b.a0.y.s.r) workDatabase.q();
            rVar2.f595a.b();
            rVar2.f595a.c();
            try {
                rVar2.f596b.e(pVar);
                rVar2.f595a.k();
                rVar2.f595a.g();
                if (z6) {
                    int length2 = strArr.length;
                    for (int i8 = i2; i8 < length2; i8++) {
                        b.a0.y.s.a aVar2 = new b.a0.y.s.a(vVar.a(), strArr[i8]);
                        b.a0.y.s.c cVar2 = (b.a0.y.s.c) workDatabase.l();
                        cVar2.f567a.b();
                        cVar2.f567a.c();
                        try {
                            cVar2.f568b.e(aVar2);
                            cVar2.f567a.k();
                            cVar2.f567a.g();
                        } catch (Throwable th2) {
                            cVar2.f567a.g();
                            throw th2;
                        }
                    }
                }
                for (String str4 : vVar.f434c) {
                    b.a0.y.s.t tVarR = workDatabase.r();
                    s sVar = new s(str4, vVar.a());
                    u uVar = (u) tVarR;
                    uVar.f602a.b();
                    uVar.f602a.c();
                    try {
                        uVar.f603b.e(sVar);
                        uVar.f602a.k();
                        uVar.f602a.g();
                    } catch (Throwable th3) {
                        uVar.f602a.g();
                        throw th3;
                    }
                }
                if (z4) {
                    b.a0.y.s.k kVarO = workDatabase.o();
                    b.a0.y.s.j jVar = new b.a0.y.s.j(str, vVar.a());
                    b.a0.y.s.l lVar2 = (b.a0.y.s.l) kVarO;
                    lVar2.f580a.b();
                    lVar2.f580a.c();
                    try {
                        lVar2.f581b.e(jVar);
                        lVar2.f580a.k();
                        lVar2.f580a.g();
                    } catch (Throwable th4) {
                        lVar2.f580a.g();
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                rVar2.f595a.g();
                throw th5;
            }
        }
        z5 = true;
        i4 = i3;
        gVar.h = z5;
        return i5 | i4;
    }

    public static void b(b.a0.y.s.p pVar) {
        b.a0.d dVar = pVar.j;
        String str = pVar.f590c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (dVar.f397d || dVar.f398e) {
            b.a0.f.a aVar = new b.a0.f.a();
            aVar.b(pVar.f592e.f406a);
            aVar.f407a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            pVar.f590c = ConstraintTrackingWorker.class.getName();
            pVar.f592e = aVar.a();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            b.a0.y.g gVar = this.f613b;
            Objects.requireNonNull(gVar);
            if (b.a0.y.g.a(gVar, new HashSet())) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f613b));
            }
            WorkDatabase workDatabase = this.f613b.f450a.f467c;
            workDatabase.c();
            try {
                boolean zA = a(this.f613b);
                workDatabase.k();
                workDatabase.g();
                if (zA) {
                    g.a(this.f613b.f450a.f465a, RescheduleReceiver.class, true);
                    b.a0.y.l lVar = this.f613b.f450a;
                    b.a0.y.f.a(lVar.f466b, lVar.f467c, lVar.f469e);
                }
                this.f614c.a(b.a0.p.f422a);
            } catch (Throwable th) {
                workDatabase.g();
                throw th;
            }
        } catch (Throwable th2) {
            this.f614c.a(new b.a0.p.b.a(th2));
        }
    }
}
