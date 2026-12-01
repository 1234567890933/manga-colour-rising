package b.a0.y;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import b.a0.y.s.p;
import b.a0.y.s.q;
import b.a0.y.s.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f449a = b.a0.m.e("Schedulers");

    public static void a(b.a0.c cVar, WorkDatabase workDatabase, List<e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q qVarQ = workDatabase.q();
        workDatabase.c();
        try {
            r rVar = (r) qVarQ;
            List<p> listC = rVar.c(Build.VERSION.SDK_INT == 23 ? cVar.h / 2 : cVar.h);
            List<p> listB = rVar.b(200);
            ArrayList arrayList = (ArrayList) listC;
            if (arrayList.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    rVar.l(((p) it.next()).f588a, jCurrentTimeMillis);
                }
            }
            workDatabase.k();
            workDatabase.g();
            if (arrayList.size() > 0) {
                p[] pVarArr = (p[]) arrayList.toArray(new p[arrayList.size()]);
                for (e eVar : list) {
                    if (eVar.f()) {
                        eVar.c(pVarArr);
                    }
                }
            }
            ArrayList arrayList2 = (ArrayList) listB;
            if (arrayList2.size() > 0) {
                p[] pVarArr2 = (p[]) arrayList2.toArray(new p[arrayList2.size()]);
                for (e eVar2 : list) {
                    if (!eVar2.f()) {
                        eVar2.c(pVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
