package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import b.a0.d;
import b.a0.f;
import b.a0.m;
import b.a0.y.s.g;
import b.a0.y.s.h;
import b.a0.y.s.i;
import b.a0.y.s.k;
import b.a0.y.s.l;
import b.a0.y.s.p;
import b.a0.y.s.q;
import b.a0.y.s.r;
import b.a0.y.s.t;
import b.a0.y.s.u;
import b.i.b.e;
import b.s.l.b;
import b.v.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {
    public static final String h = m.e("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String a(k kVar, t tVar, h hVar, List<p> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        for (p pVar : list) {
            g gVarA = ((i) hVar).a(pVar.f588a);
            Integer numValueOf = gVarA != null ? Integer.valueOf(gVarA.f574b) : null;
            String str = pVar.f588a;
            l lVar = (l) kVar;
            Objects.requireNonNull(lVar);
            b.s.h hVarD = b.s.h.d("SELECT name FROM workname WHERE work_spec_id=?", 1);
            if (str == null) {
                hVarD.g(1);
            } else {
                hVarD.h(1, str);
            }
            lVar.f580a.b();
            Cursor cursorA = b.a(lVar.f580a, hVarD, false, null);
            try {
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    arrayList.add(cursorA.getString(0));
                }
                cursorA.close();
                hVarD.i();
                sb.append(String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.f588a, pVar.f590c, numValueOf, pVar.f589b.name(), TextUtils.join(",", arrayList), TextUtils.join(",", ((u) tVar).a(pVar.f588a))));
            } catch (Throwable th) {
                cursorA.close();
                hVarD.i();
                throw th;
            }
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() throws Throwable {
        b.s.h hVar;
        h hVar2;
        k kVar;
        t tVar;
        int i;
        WorkDatabase workDatabase = b.a0.y.l.b(getApplicationContext()).f467c;
        q qVarQ = workDatabase.q();
        k kVarO = workDatabase.o();
        t tVarR = workDatabase.r();
        h hVarN = workDatabase.n();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        r rVar = (r) qVarQ;
        Objects.requireNonNull(rVar);
        b.s.h hVarD = b.s.h.d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        hVarD.f(1, jCurrentTimeMillis);
        rVar.f595a.b();
        Cursor cursorA = b.a(rVar.f595a, hVarD, false, null);
        try {
            int iR = e.r(cursorA, "required_network_type");
            int iR2 = e.r(cursorA, "requires_charging");
            int iR3 = e.r(cursorA, "requires_device_idle");
            int iR4 = e.r(cursorA, "requires_battery_not_low");
            int iR5 = e.r(cursorA, "requires_storage_not_low");
            int iR6 = e.r(cursorA, "trigger_content_update_delay");
            int iR7 = e.r(cursorA, "trigger_max_content_delay");
            int iR8 = e.r(cursorA, "content_uri_triggers");
            int iR9 = e.r(cursorA, "id");
            int iR10 = e.r(cursorA, "state");
            int iR11 = e.r(cursorA, "worker_class_name");
            int iR12 = e.r(cursorA, "input_merger_class_name");
            int iR13 = e.r(cursorA, "input");
            int iR14 = e.r(cursorA, "output");
            hVar = hVarD;
            try {
                int iR15 = e.r(cursorA, "initial_delay");
                int iR16 = e.r(cursorA, "interval_duration");
                int iR17 = e.r(cursorA, "flex_duration");
                int iR18 = e.r(cursorA, "run_attempt_count");
                int iR19 = e.r(cursorA, "backoff_policy");
                int iR20 = e.r(cursorA, "backoff_delay_duration");
                int iR21 = e.r(cursorA, "period_start_time");
                int iR22 = e.r(cursorA, "minimum_retention_duration");
                int iR23 = e.r(cursorA, "schedule_requested_at");
                int iR24 = e.r(cursorA, "run_in_foreground");
                int iR25 = e.r(cursorA, "out_of_quota_policy");
                int i2 = iR14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    String string = cursorA.getString(iR9);
                    int i3 = iR9;
                    String string2 = cursorA.getString(iR11);
                    int i4 = iR11;
                    d dVar = new d();
                    int i5 = iR;
                    dVar.f394a = c.C(cursorA.getInt(iR));
                    dVar.f395b = cursorA.getInt(iR2) != 0;
                    dVar.f396c = cursorA.getInt(iR3) != 0;
                    dVar.f397d = cursorA.getInt(iR4) != 0;
                    dVar.f398e = cursorA.getInt(iR5) != 0;
                    int i6 = iR2;
                    int i7 = iR3;
                    dVar.f = cursorA.getLong(iR6);
                    dVar.g = cursorA.getLong(iR7);
                    dVar.h = c.a(cursorA.getBlob(iR8));
                    p pVar = new p(string, string2);
                    pVar.f589b = c.E(cursorA.getInt(iR10));
                    pVar.f591d = cursorA.getString(iR12);
                    pVar.f592e = f.a(cursorA.getBlob(iR13));
                    int i8 = i2;
                    pVar.f = f.a(cursorA.getBlob(i8));
                    i2 = i8;
                    int i9 = iR12;
                    int i10 = iR15;
                    pVar.g = cursorA.getLong(i10);
                    int i11 = iR13;
                    int i12 = iR16;
                    pVar.h = cursorA.getLong(i12);
                    int i13 = iR10;
                    int i14 = iR17;
                    pVar.i = cursorA.getLong(i14);
                    int i15 = iR18;
                    pVar.k = cursorA.getInt(i15);
                    int i16 = iR19;
                    pVar.l = c.B(cursorA.getInt(i16));
                    iR17 = i14;
                    int i17 = iR20;
                    pVar.m = cursorA.getLong(i17);
                    int i18 = iR21;
                    pVar.n = cursorA.getLong(i18);
                    iR21 = i18;
                    int i19 = iR22;
                    pVar.o = cursorA.getLong(i19);
                    int i20 = iR23;
                    pVar.p = cursorA.getLong(i20);
                    int i21 = iR24;
                    pVar.q = cursorA.getInt(i21) != 0;
                    int i22 = iR25;
                    pVar.r = c.D(cursorA.getInt(i22));
                    pVar.j = dVar;
                    arrayList.add(pVar);
                    iR25 = i22;
                    iR13 = i11;
                    iR2 = i6;
                    iR16 = i12;
                    iR18 = i15;
                    iR23 = i20;
                    iR11 = i4;
                    iR24 = i21;
                    iR22 = i19;
                    iR15 = i10;
                    iR12 = i9;
                    iR9 = i3;
                    iR3 = i7;
                    iR = i5;
                    iR20 = i17;
                    iR10 = i13;
                    iR19 = i16;
                }
                cursorA.close();
                hVar.i();
                r rVar2 = (r) qVarQ;
                List<p> listD = rVar2.d();
                List<p> listB = rVar2.b(200);
                if (arrayList.isEmpty()) {
                    hVar2 = hVarN;
                    kVar = kVarO;
                    tVar = tVarR;
                    i = 0;
                } else {
                    m mVarC = m.c();
                    String str = h;
                    i = 0;
                    mVarC.d(str, "Recently completed work:\n\n", new Throwable[0]);
                    hVar2 = hVarN;
                    kVar = kVarO;
                    tVar = tVarR;
                    m.c().d(str, a(kVar, tVar, hVar2, arrayList), new Throwable[0]);
                }
                if (!((ArrayList) listD).isEmpty()) {
                    m mVarC2 = m.c();
                    String str2 = h;
                    mVarC2.d(str2, "Running work:\n\n", new Throwable[i]);
                    m.c().d(str2, a(kVar, tVar, hVar2, listD), new Throwable[i]);
                }
                if (!((ArrayList) listB).isEmpty()) {
                    m mVarC3 = m.c();
                    String str3 = h;
                    mVarC3.d(str3, "Enqueued work:\n\n", new Throwable[i]);
                    m.c().d(str3, a(kVar, tVar, hVar2, listB), new Throwable[i]);
                }
                return new ListenableWorker.a.c();
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                hVar.i();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            hVar = hVarD;
        }
    }
}
