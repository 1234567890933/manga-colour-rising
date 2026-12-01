package b.a0.y.s;

import android.database.Cursor;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<p> f596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.s.j f597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.s.j f598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.s.j f599e;
    public final b.s.j f;
    public final b.s.j g;
    public final b.s.j h;
    public final b.s.j i;

    public class a extends b.s.b<p> {
        public a(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v32 */
        /* JADX WARN: Type inference failed for: r2v33 */
        /* JADX WARN: Type inference failed for: r2v34 */
        /* JADX WARN: Type inference failed for: r2v35 */
        /* JADX WARN: Type inference failed for: r2v36, types: [java.io.ByteArrayOutputStream] */
        /* JADX WARN: Type inference failed for: r2v38, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r2v46 */
        /* JADX WARN: Type inference failed for: r2v47 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.io.ObjectOutputStream] */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x01ef -> B:103:0x01f3). Please report as a decompilation issue!!! */
        @Override // b.s.b
        public void d(b.u.a.f.f fVar, p pVar) throws Throwable {
            int i;
            int i2;
            ?? byteArrayOutputStream;
            Throwable th;
            ?? r4;
            ?? r2;
            p pVar2 = pVar;
            String str = pVar2.f588a;
            int i3 = 1;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            fVar.f2115b.bindLong(2, b.v.c.V(pVar2.f589b));
            String str2 = pVar2.f590c;
            if (str2 == null) {
                fVar.f2115b.bindNull(3);
            } else {
                fVar.f2115b.bindString(3, str2);
            }
            String str3 = pVar2.f591d;
            if (str3 == null) {
                fVar.f2115b.bindNull(4);
            } else {
                fVar.f2115b.bindString(4, str3);
            }
            byte[] bArrC = b.a0.f.c(pVar2.f592e);
            if (bArrC == null) {
                fVar.f2115b.bindNull(5);
            } else {
                fVar.f2115b.bindBlob(5, bArrC);
            }
            byte[] bArrC2 = b.a0.f.c(pVar2.f);
            if (bArrC2 == null) {
                fVar.f2115b.bindNull(6);
            } else {
                fVar.f2115b.bindBlob(6, bArrC2);
            }
            fVar.f2115b.bindLong(7, pVar2.g);
            fVar.f2115b.bindLong(8, pVar2.h);
            fVar.f2115b.bindLong(9, pVar2.i);
            fVar.f2115b.bindLong(10, pVar2.k);
            b.a0.a aVar = pVar2.l;
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                i = 0;
            } else {
                if (iOrdinal != 1) {
                    throw new IllegalArgumentException("Could not convert " + aVar + " to int");
                }
                i = 1;
            }
            fVar.f2115b.bindLong(11, i);
            fVar.f2115b.bindLong(12, pVar2.m);
            fVar.f2115b.bindLong(13, pVar2.n);
            fVar.f2115b.bindLong(14, pVar2.o);
            fVar.f2115b.bindLong(15, pVar2.p);
            fVar.f2115b.bindLong(16, pVar2.q ? 1L : 0L);
            b.a0.q qVar = pVar2.r;
            int iOrdinal2 = qVar.ordinal();
            if (iOrdinal2 == 0) {
                i2 = 0;
            } else {
                if (iOrdinal2 != 1) {
                    throw new IllegalArgumentException("Could not convert " + qVar + " to int");
                }
                i2 = 1;
            }
            fVar.f2115b.bindLong(17, i2);
            b.a0.d dVar = pVar2.j;
            if (dVar == null) {
                fVar.f2115b.bindNull(18);
                fVar.f2115b.bindNull(19);
                fVar.f2115b.bindNull(20);
                fVar.f2115b.bindNull(21);
                fVar.f2115b.bindNull(22);
                fVar.f2115b.bindNull(23);
                fVar.f2115b.bindNull(24);
                fVar.f2115b.bindNull(25);
                return;
            }
            b.a0.n nVar = dVar.f394a;
            int iOrdinal3 = nVar.ordinal();
            if (iOrdinal3 == 0) {
                i3 = 0;
            } else if (iOrdinal3 != 1) {
                if (iOrdinal3 == 2) {
                    i3 = 2;
                } else if (iOrdinal3 == 3) {
                    i3 = 3;
                } else if (iOrdinal3 == 4) {
                    i3 = 4;
                } else {
                    if (Build.VERSION.SDK_INT < 30 || nVar != b.a0.n.TEMPORARILY_UNMETERED) {
                        throw new IllegalArgumentException("Could not convert " + nVar + " to int");
                    }
                    i3 = 5;
                }
            }
            fVar.f2115b.bindLong(18, i3);
            fVar.f2115b.bindLong(19, dVar.f395b ? 1L : 0L);
            fVar.f2115b.bindLong(20, dVar.f396c ? 1L : 0L);
            fVar.f2115b.bindLong(21, dVar.f397d ? 1L : 0L);
            fVar.f2115b.bindLong(22, dVar.f398e ? 1L : 0L);
            fVar.f2115b.bindLong(23, dVar.f);
            fVar.f2115b.bindLong(24, dVar.g);
            b.a0.e eVar = dVar.h;
            byte[] byteArray = null;
            ObjectOutputStream objectOutputStream = null;
            byteArray = null;
            if (eVar.a() != 0) {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        try {
                            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                objectOutputStream2.writeInt(eVar.a());
                                for (b.a0.e.a aVar2 : eVar.f401a) {
                                    objectOutputStream2.writeUTF(aVar2.f402a.toString());
                                    objectOutputStream2.writeBoolean(aVar2.f403b);
                                }
                                objectOutputStream2.close();
                            } catch (IOException e2) {
                                e = e2;
                                objectOutputStream = objectOutputStream2;
                                e.printStackTrace();
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r2 = byteArrayOutputStream;
                                r4 = objectOutputStream2;
                                if (r4 != 0) {
                                    try {
                                        r4.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                try {
                                    r2.close();
                                    throw th;
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r4 = byteArray;
                            r2 = byteArrayOutputStream;
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                byteArray = byteArrayOutputStream.toByteArray();
            }
            if (byteArray == null) {
                byteArrayOutputStream = 25;
                fVar.f2115b.bindNull(25);
            } else {
                byteArrayOutputStream = 25;
                fVar.f2115b.bindBlob(25, byteArray);
            }
        }
    }

    public class b extends b.s.j {
        public b(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    public class c extends b.s.j {
        public c(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    public class d extends b.s.j {
        public d(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    public class e extends b.s.j {
        public e(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public class f extends b.s.j {
        public f(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public class g extends b.s.j {
        public g(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    public class h extends b.s.j {
        public h(r rVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    public r(b.s.f fVar) {
        this.f595a = fVar;
        this.f596b = new a(this, fVar);
        this.f597c = new b(this, fVar);
        this.f598d = new c(this, fVar);
        this.f599e = new d(this, fVar);
        this.f = new e(this, fVar);
        this.g = new f(this, fVar);
        this.h = new g(this, fVar);
        this.i = new h(this, fVar);
        new AtomicBoolean(false);
    }

    public void a(String str) {
        this.f595a.b();
        b.u.a.f.f fVarA = this.f597c.a();
        if (str == null) {
            fVarA.f2115b.bindNull(1);
        } else {
            fVarA.f2115b.bindString(1, str);
        }
        this.f595a.c();
        try {
            fVarA.a();
            this.f595a.k();
            this.f595a.g();
            b.s.j jVar = this.f597c;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        } catch (Throwable th) {
            this.f595a.g();
            this.f597c.c(fVarA);
            throw th;
        }
    }

    public List<p> b(int i) throws Throwable {
        b.s.h hVar;
        b.s.h hVarD = b.s.h.d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        hVarD.f(1, i);
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            int iR = b.i.b.e.r(cursorA, "required_network_type");
            int iR2 = b.i.b.e.r(cursorA, "requires_charging");
            int iR3 = b.i.b.e.r(cursorA, "requires_device_idle");
            int iR4 = b.i.b.e.r(cursorA, "requires_battery_not_low");
            int iR5 = b.i.b.e.r(cursorA, "requires_storage_not_low");
            int iR6 = b.i.b.e.r(cursorA, "trigger_content_update_delay");
            int iR7 = b.i.b.e.r(cursorA, "trigger_max_content_delay");
            int iR8 = b.i.b.e.r(cursorA, "content_uri_triggers");
            int iR9 = b.i.b.e.r(cursorA, "id");
            int iR10 = b.i.b.e.r(cursorA, "state");
            int iR11 = b.i.b.e.r(cursorA, "worker_class_name");
            int iR12 = b.i.b.e.r(cursorA, "input_merger_class_name");
            int iR13 = b.i.b.e.r(cursorA, "input");
            int iR14 = b.i.b.e.r(cursorA, "output");
            hVar = hVarD;
            try {
                int iR15 = b.i.b.e.r(cursorA, "initial_delay");
                int iR16 = b.i.b.e.r(cursorA, "interval_duration");
                int iR17 = b.i.b.e.r(cursorA, "flex_duration");
                int iR18 = b.i.b.e.r(cursorA, "run_attempt_count");
                int iR19 = b.i.b.e.r(cursorA, "backoff_policy");
                int iR20 = b.i.b.e.r(cursorA, "backoff_delay_duration");
                int iR21 = b.i.b.e.r(cursorA, "period_start_time");
                int iR22 = b.i.b.e.r(cursorA, "minimum_retention_duration");
                int iR23 = b.i.b.e.r(cursorA, "schedule_requested_at");
                int iR24 = b.i.b.e.r(cursorA, "run_in_foreground");
                int iR25 = b.i.b.e.r(cursorA, "out_of_quota_policy");
                int i2 = iR14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    String string = cursorA.getString(iR9);
                    int i3 = iR9;
                    String string2 = cursorA.getString(iR11);
                    int i4 = iR11;
                    b.a0.d dVar = new b.a0.d();
                    int i5 = iR;
                    dVar.f394a = b.v.c.C(cursorA.getInt(iR));
                    dVar.f395b = cursorA.getInt(iR2) != 0;
                    dVar.f396c = cursorA.getInt(iR3) != 0;
                    dVar.f397d = cursorA.getInt(iR4) != 0;
                    dVar.f398e = cursorA.getInt(iR5) != 0;
                    int i6 = iR2;
                    int i7 = iR3;
                    dVar.f = cursorA.getLong(iR6);
                    dVar.g = cursorA.getLong(iR7);
                    dVar.h = b.v.c.a(cursorA.getBlob(iR8));
                    p pVar = new p(string, string2);
                    pVar.f589b = b.v.c.E(cursorA.getInt(iR10));
                    pVar.f591d = cursorA.getString(iR12);
                    pVar.f592e = b.a0.f.a(cursorA.getBlob(iR13));
                    int i8 = i2;
                    pVar.f = b.a0.f.a(cursorA.getBlob(i8));
                    i2 = i8;
                    int i9 = iR15;
                    pVar.g = cursorA.getLong(i9);
                    int i10 = iR12;
                    int i11 = iR16;
                    pVar.h = cursorA.getLong(i11);
                    int i12 = iR4;
                    int i13 = iR17;
                    pVar.i = cursorA.getLong(i13);
                    int i14 = iR18;
                    pVar.k = cursorA.getInt(i14);
                    int i15 = iR19;
                    pVar.l = b.v.c.B(cursorA.getInt(i15));
                    iR17 = i13;
                    int i16 = iR20;
                    pVar.m = cursorA.getLong(i16);
                    int i17 = iR21;
                    pVar.n = cursorA.getLong(i17);
                    iR21 = i17;
                    int i18 = iR22;
                    pVar.o = cursorA.getLong(i18);
                    int i19 = iR23;
                    pVar.p = cursorA.getLong(i19);
                    int i20 = iR24;
                    pVar.q = cursorA.getInt(i20) != 0;
                    int i21 = iR25;
                    pVar.r = b.v.c.D(cursorA.getInt(i21));
                    pVar.j = dVar;
                    arrayList.add(pVar);
                    iR25 = i21;
                    iR2 = i6;
                    iR12 = i10;
                    iR15 = i9;
                    iR16 = i11;
                    iR18 = i14;
                    iR23 = i19;
                    iR9 = i3;
                    iR11 = i4;
                    iR = i5;
                    iR24 = i20;
                    iR22 = i18;
                    iR3 = i7;
                    iR20 = i16;
                    iR4 = i12;
                    iR19 = i15;
                }
                cursorA.close();
                hVar.i();
                return arrayList;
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

    public List<p> c(int i) throws Throwable {
        b.s.h hVar;
        b.s.h hVarD = b.s.h.d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        hVarD.f(1, i);
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            int iR = b.i.b.e.r(cursorA, "required_network_type");
            int iR2 = b.i.b.e.r(cursorA, "requires_charging");
            int iR3 = b.i.b.e.r(cursorA, "requires_device_idle");
            int iR4 = b.i.b.e.r(cursorA, "requires_battery_not_low");
            int iR5 = b.i.b.e.r(cursorA, "requires_storage_not_low");
            int iR6 = b.i.b.e.r(cursorA, "trigger_content_update_delay");
            int iR7 = b.i.b.e.r(cursorA, "trigger_max_content_delay");
            int iR8 = b.i.b.e.r(cursorA, "content_uri_triggers");
            int iR9 = b.i.b.e.r(cursorA, "id");
            int iR10 = b.i.b.e.r(cursorA, "state");
            int iR11 = b.i.b.e.r(cursorA, "worker_class_name");
            int iR12 = b.i.b.e.r(cursorA, "input_merger_class_name");
            int iR13 = b.i.b.e.r(cursorA, "input");
            int iR14 = b.i.b.e.r(cursorA, "output");
            hVar = hVarD;
            try {
                int iR15 = b.i.b.e.r(cursorA, "initial_delay");
                int iR16 = b.i.b.e.r(cursorA, "interval_duration");
                int iR17 = b.i.b.e.r(cursorA, "flex_duration");
                int iR18 = b.i.b.e.r(cursorA, "run_attempt_count");
                int iR19 = b.i.b.e.r(cursorA, "backoff_policy");
                int iR20 = b.i.b.e.r(cursorA, "backoff_delay_duration");
                int iR21 = b.i.b.e.r(cursorA, "period_start_time");
                int iR22 = b.i.b.e.r(cursorA, "minimum_retention_duration");
                int iR23 = b.i.b.e.r(cursorA, "schedule_requested_at");
                int iR24 = b.i.b.e.r(cursorA, "run_in_foreground");
                int iR25 = b.i.b.e.r(cursorA, "out_of_quota_policy");
                int i2 = iR14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    String string = cursorA.getString(iR9);
                    int i3 = iR9;
                    String string2 = cursorA.getString(iR11);
                    int i4 = iR11;
                    b.a0.d dVar = new b.a0.d();
                    int i5 = iR;
                    dVar.f394a = b.v.c.C(cursorA.getInt(iR));
                    dVar.f395b = cursorA.getInt(iR2) != 0;
                    dVar.f396c = cursorA.getInt(iR3) != 0;
                    dVar.f397d = cursorA.getInt(iR4) != 0;
                    dVar.f398e = cursorA.getInt(iR5) != 0;
                    int i6 = iR2;
                    int i7 = iR3;
                    dVar.f = cursorA.getLong(iR6);
                    dVar.g = cursorA.getLong(iR7);
                    dVar.h = b.v.c.a(cursorA.getBlob(iR8));
                    p pVar = new p(string, string2);
                    pVar.f589b = b.v.c.E(cursorA.getInt(iR10));
                    pVar.f591d = cursorA.getString(iR12);
                    pVar.f592e = b.a0.f.a(cursorA.getBlob(iR13));
                    int i8 = i2;
                    pVar.f = b.a0.f.a(cursorA.getBlob(i8));
                    i2 = i8;
                    int i9 = iR15;
                    pVar.g = cursorA.getLong(i9);
                    int i10 = iR12;
                    int i11 = iR16;
                    pVar.h = cursorA.getLong(i11);
                    int i12 = iR4;
                    int i13 = iR17;
                    pVar.i = cursorA.getLong(i13);
                    int i14 = iR18;
                    pVar.k = cursorA.getInt(i14);
                    int i15 = iR19;
                    pVar.l = b.v.c.B(cursorA.getInt(i15));
                    iR17 = i13;
                    int i16 = iR20;
                    pVar.m = cursorA.getLong(i16);
                    int i17 = iR21;
                    pVar.n = cursorA.getLong(i17);
                    iR21 = i17;
                    int i18 = iR22;
                    pVar.o = cursorA.getLong(i18);
                    int i19 = iR23;
                    pVar.p = cursorA.getLong(i19);
                    int i20 = iR24;
                    pVar.q = cursorA.getInt(i20) != 0;
                    int i21 = iR25;
                    pVar.r = b.v.c.D(cursorA.getInt(i21));
                    pVar.j = dVar;
                    arrayList.add(pVar);
                    iR25 = i21;
                    iR2 = i6;
                    iR12 = i10;
                    iR15 = i9;
                    iR16 = i11;
                    iR18 = i14;
                    iR23 = i19;
                    iR9 = i3;
                    iR11 = i4;
                    iR = i5;
                    iR24 = i20;
                    iR22 = i18;
                    iR3 = i7;
                    iR20 = i16;
                    iR4 = i12;
                    iR19 = i15;
                }
                cursorA.close();
                hVar.i();
                return arrayList;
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

    public List<p> d() throws Throwable {
        b.s.h hVar;
        b.s.h hVarD = b.s.h.d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            int iR = b.i.b.e.r(cursorA, "required_network_type");
            int iR2 = b.i.b.e.r(cursorA, "requires_charging");
            int iR3 = b.i.b.e.r(cursorA, "requires_device_idle");
            int iR4 = b.i.b.e.r(cursorA, "requires_battery_not_low");
            int iR5 = b.i.b.e.r(cursorA, "requires_storage_not_low");
            int iR6 = b.i.b.e.r(cursorA, "trigger_content_update_delay");
            int iR7 = b.i.b.e.r(cursorA, "trigger_max_content_delay");
            int iR8 = b.i.b.e.r(cursorA, "content_uri_triggers");
            int iR9 = b.i.b.e.r(cursorA, "id");
            int iR10 = b.i.b.e.r(cursorA, "state");
            int iR11 = b.i.b.e.r(cursorA, "worker_class_name");
            int iR12 = b.i.b.e.r(cursorA, "input_merger_class_name");
            int iR13 = b.i.b.e.r(cursorA, "input");
            int iR14 = b.i.b.e.r(cursorA, "output");
            hVar = hVarD;
            try {
                int iR15 = b.i.b.e.r(cursorA, "initial_delay");
                int iR16 = b.i.b.e.r(cursorA, "interval_duration");
                int iR17 = b.i.b.e.r(cursorA, "flex_duration");
                int iR18 = b.i.b.e.r(cursorA, "run_attempt_count");
                int iR19 = b.i.b.e.r(cursorA, "backoff_policy");
                int iR20 = b.i.b.e.r(cursorA, "backoff_delay_duration");
                int iR21 = b.i.b.e.r(cursorA, "period_start_time");
                int iR22 = b.i.b.e.r(cursorA, "minimum_retention_duration");
                int iR23 = b.i.b.e.r(cursorA, "schedule_requested_at");
                int iR24 = b.i.b.e.r(cursorA, "run_in_foreground");
                int iR25 = b.i.b.e.r(cursorA, "out_of_quota_policy");
                int i = iR14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    String string = cursorA.getString(iR9);
                    int i2 = iR9;
                    String string2 = cursorA.getString(iR11);
                    int i3 = iR11;
                    b.a0.d dVar = new b.a0.d();
                    int i4 = iR;
                    dVar.f394a = b.v.c.C(cursorA.getInt(iR));
                    dVar.f395b = cursorA.getInt(iR2) != 0;
                    dVar.f396c = cursorA.getInt(iR3) != 0;
                    dVar.f397d = cursorA.getInt(iR4) != 0;
                    dVar.f398e = cursorA.getInt(iR5) != 0;
                    int i5 = iR2;
                    int i6 = iR3;
                    dVar.f = cursorA.getLong(iR6);
                    dVar.g = cursorA.getLong(iR7);
                    dVar.h = b.v.c.a(cursorA.getBlob(iR8));
                    p pVar = new p(string, string2);
                    pVar.f589b = b.v.c.E(cursorA.getInt(iR10));
                    pVar.f591d = cursorA.getString(iR12);
                    pVar.f592e = b.a0.f.a(cursorA.getBlob(iR13));
                    int i7 = i;
                    pVar.f = b.a0.f.a(cursorA.getBlob(i7));
                    i = i7;
                    int i8 = iR15;
                    pVar.g = cursorA.getLong(i8);
                    int i9 = iR13;
                    int i10 = iR16;
                    pVar.h = cursorA.getLong(i10);
                    int i11 = iR4;
                    int i12 = iR17;
                    pVar.i = cursorA.getLong(i12);
                    int i13 = iR18;
                    pVar.k = cursorA.getInt(i13);
                    int i14 = iR19;
                    pVar.l = b.v.c.B(cursorA.getInt(i14));
                    iR17 = i12;
                    int i15 = iR20;
                    pVar.m = cursorA.getLong(i15);
                    int i16 = iR21;
                    pVar.n = cursorA.getLong(i16);
                    iR21 = i16;
                    int i17 = iR22;
                    pVar.o = cursorA.getLong(i17);
                    int i18 = iR23;
                    pVar.p = cursorA.getLong(i18);
                    int i19 = iR24;
                    pVar.q = cursorA.getInt(i19) != 0;
                    int i20 = iR25;
                    pVar.r = b.v.c.D(cursorA.getInt(i20));
                    pVar.j = dVar;
                    arrayList.add(pVar);
                    iR25 = i20;
                    iR2 = i5;
                    iR13 = i9;
                    iR15 = i8;
                    iR16 = i10;
                    iR18 = i13;
                    iR23 = i18;
                    iR9 = i2;
                    iR11 = i3;
                    iR = i4;
                    iR24 = i19;
                    iR22 = i17;
                    iR3 = i6;
                    iR20 = i15;
                    iR4 = i11;
                    iR19 = i14;
                }
                cursorA.close();
                hVar.i();
                return arrayList;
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

    public List<p> e() {
        b.s.h hVar;
        b.s.h hVarD = b.s.h.d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            int iR = b.i.b.e.r(cursorA, "required_network_type");
            int iR2 = b.i.b.e.r(cursorA, "requires_charging");
            int iR3 = b.i.b.e.r(cursorA, "requires_device_idle");
            int iR4 = b.i.b.e.r(cursorA, "requires_battery_not_low");
            int iR5 = b.i.b.e.r(cursorA, "requires_storage_not_low");
            int iR6 = b.i.b.e.r(cursorA, "trigger_content_update_delay");
            int iR7 = b.i.b.e.r(cursorA, "trigger_max_content_delay");
            int iR8 = b.i.b.e.r(cursorA, "content_uri_triggers");
            int iR9 = b.i.b.e.r(cursorA, "id");
            int iR10 = b.i.b.e.r(cursorA, "state");
            int iR11 = b.i.b.e.r(cursorA, "worker_class_name");
            int iR12 = b.i.b.e.r(cursorA, "input_merger_class_name");
            int iR13 = b.i.b.e.r(cursorA, "input");
            int iR14 = b.i.b.e.r(cursorA, "output");
            hVar = hVarD;
            try {
                int iR15 = b.i.b.e.r(cursorA, "initial_delay");
                int iR16 = b.i.b.e.r(cursorA, "interval_duration");
                int iR17 = b.i.b.e.r(cursorA, "flex_duration");
                int iR18 = b.i.b.e.r(cursorA, "run_attempt_count");
                int iR19 = b.i.b.e.r(cursorA, "backoff_policy");
                int iR20 = b.i.b.e.r(cursorA, "backoff_delay_duration");
                int iR21 = b.i.b.e.r(cursorA, "period_start_time");
                int iR22 = b.i.b.e.r(cursorA, "minimum_retention_duration");
                int iR23 = b.i.b.e.r(cursorA, "schedule_requested_at");
                int iR24 = b.i.b.e.r(cursorA, "run_in_foreground");
                int iR25 = b.i.b.e.r(cursorA, "out_of_quota_policy");
                int i = iR14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    String string = cursorA.getString(iR9);
                    int i2 = iR9;
                    String string2 = cursorA.getString(iR11);
                    int i3 = iR11;
                    b.a0.d dVar = new b.a0.d();
                    int i4 = iR;
                    dVar.f394a = b.v.c.C(cursorA.getInt(iR));
                    dVar.f395b = cursorA.getInt(iR2) != 0;
                    dVar.f396c = cursorA.getInt(iR3) != 0;
                    dVar.f397d = cursorA.getInt(iR4) != 0;
                    dVar.f398e = cursorA.getInt(iR5) != 0;
                    int i5 = iR2;
                    int i6 = iR3;
                    dVar.f = cursorA.getLong(iR6);
                    dVar.g = cursorA.getLong(iR7);
                    dVar.h = b.v.c.a(cursorA.getBlob(iR8));
                    p pVar = new p(string, string2);
                    pVar.f589b = b.v.c.E(cursorA.getInt(iR10));
                    pVar.f591d = cursorA.getString(iR12);
                    pVar.f592e = b.a0.f.a(cursorA.getBlob(iR13));
                    int i7 = i;
                    pVar.f = b.a0.f.a(cursorA.getBlob(i7));
                    i = i7;
                    int i8 = iR15;
                    pVar.g = cursorA.getLong(i8);
                    int i9 = iR13;
                    int i10 = iR16;
                    pVar.h = cursorA.getLong(i10);
                    int i11 = iR4;
                    int i12 = iR17;
                    pVar.i = cursorA.getLong(i12);
                    int i13 = iR18;
                    pVar.k = cursorA.getInt(i13);
                    int i14 = iR19;
                    pVar.l = b.v.c.B(cursorA.getInt(i14));
                    iR17 = i12;
                    int i15 = iR20;
                    pVar.m = cursorA.getLong(i15);
                    int i16 = iR21;
                    pVar.n = cursorA.getLong(i16);
                    iR21 = i16;
                    int i17 = iR22;
                    pVar.o = cursorA.getLong(i17);
                    int i18 = iR23;
                    pVar.p = cursorA.getLong(i18);
                    int i19 = iR24;
                    pVar.q = cursorA.getInt(i19) != 0;
                    int i20 = iR25;
                    pVar.r = b.v.c.D(cursorA.getInt(i20));
                    pVar.j = dVar;
                    arrayList.add(pVar);
                    iR25 = i20;
                    iR2 = i5;
                    iR13 = i9;
                    iR15 = i8;
                    iR16 = i10;
                    iR18 = i13;
                    iR23 = i18;
                    iR9 = i2;
                    iR11 = i3;
                    iR = i4;
                    iR24 = i19;
                    iR22 = i17;
                    iR3 = i6;
                    iR20 = i15;
                    iR4 = i11;
                    iR19 = i14;
                }
                cursorA.close();
                hVar.i();
                return arrayList;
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

    public b.a0.t f(String str) {
        b.s.h hVarD = b.s.h.d("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            return cursorA.moveToFirst() ? b.v.c.E(cursorA.getInt(0)) : null;
        } finally {
            cursorA.close();
            hVarD.i();
        }
    }

    public List<String> g(String str) {
        b.s.h hVarD = b.s.h.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.getString(0));
            }
            cursorA.close();
            hVarD.i();
            return arrayList;
        } catch (Throwable th) {
            cursorA.close();
            hVarD.i();
            throw th;
        }
    }

    public List<String> h(String str) {
        b.s.h hVarD = b.s.h.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.getString(0));
            }
            cursorA.close();
            hVarD.i();
            return arrayList;
        } catch (Throwable th) {
            cursorA.close();
            hVarD.i();
            throw th;
        }
    }

    public p i(String str) {
        b.s.h hVar;
        p pVar;
        b.s.h hVarD = b.s.h.d("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            int iR = b.i.b.e.r(cursorA, "required_network_type");
            int iR2 = b.i.b.e.r(cursorA, "requires_charging");
            int iR3 = b.i.b.e.r(cursorA, "requires_device_idle");
            int iR4 = b.i.b.e.r(cursorA, "requires_battery_not_low");
            int iR5 = b.i.b.e.r(cursorA, "requires_storage_not_low");
            int iR6 = b.i.b.e.r(cursorA, "trigger_content_update_delay");
            int iR7 = b.i.b.e.r(cursorA, "trigger_max_content_delay");
            int iR8 = b.i.b.e.r(cursorA, "content_uri_triggers");
            int iR9 = b.i.b.e.r(cursorA, "id");
            int iR10 = b.i.b.e.r(cursorA, "state");
            int iR11 = b.i.b.e.r(cursorA, "worker_class_name");
            int iR12 = b.i.b.e.r(cursorA, "input_merger_class_name");
            int iR13 = b.i.b.e.r(cursorA, "input");
            int iR14 = b.i.b.e.r(cursorA, "output");
            hVar = hVarD;
            try {
                int iR15 = b.i.b.e.r(cursorA, "initial_delay");
                int iR16 = b.i.b.e.r(cursorA, "interval_duration");
                int iR17 = b.i.b.e.r(cursorA, "flex_duration");
                int iR18 = b.i.b.e.r(cursorA, "run_attempt_count");
                int iR19 = b.i.b.e.r(cursorA, "backoff_policy");
                int iR20 = b.i.b.e.r(cursorA, "backoff_delay_duration");
                int iR21 = b.i.b.e.r(cursorA, "period_start_time");
                int iR22 = b.i.b.e.r(cursorA, "minimum_retention_duration");
                int iR23 = b.i.b.e.r(cursorA, "schedule_requested_at");
                int iR24 = b.i.b.e.r(cursorA, "run_in_foreground");
                int iR25 = b.i.b.e.r(cursorA, "out_of_quota_policy");
                if (cursorA.moveToFirst()) {
                    String string = cursorA.getString(iR9);
                    String string2 = cursorA.getString(iR11);
                    b.a0.d dVar = new b.a0.d();
                    dVar.f394a = b.v.c.C(cursorA.getInt(iR));
                    dVar.f395b = cursorA.getInt(iR2) != 0;
                    dVar.f396c = cursorA.getInt(iR3) != 0;
                    dVar.f397d = cursorA.getInt(iR4) != 0;
                    dVar.f398e = cursorA.getInt(iR5) != 0;
                    dVar.f = cursorA.getLong(iR6);
                    dVar.g = cursorA.getLong(iR7);
                    dVar.h = b.v.c.a(cursorA.getBlob(iR8));
                    p pVar2 = new p(string, string2);
                    pVar2.f589b = b.v.c.E(cursorA.getInt(iR10));
                    pVar2.f591d = cursorA.getString(iR12);
                    pVar2.f592e = b.a0.f.a(cursorA.getBlob(iR13));
                    pVar2.f = b.a0.f.a(cursorA.getBlob(iR14));
                    pVar2.g = cursorA.getLong(iR15);
                    pVar2.h = cursorA.getLong(iR16);
                    pVar2.i = cursorA.getLong(iR17);
                    pVar2.k = cursorA.getInt(iR18);
                    pVar2.l = b.v.c.B(cursorA.getInt(iR19));
                    pVar2.m = cursorA.getLong(iR20);
                    pVar2.n = cursorA.getLong(iR21);
                    pVar2.o = cursorA.getLong(iR22);
                    pVar2.p = cursorA.getLong(iR23);
                    pVar2.q = cursorA.getInt(iR24) != 0;
                    pVar2.r = b.v.c.D(cursorA.getInt(iR25));
                    pVar2.j = dVar;
                    pVar = pVar2;
                } else {
                    pVar = null;
                }
                cursorA.close();
                hVar.i();
                return pVar;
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

    public List<p.a> j(String str) {
        b.s.h hVarD = b.s.h.d("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f595a.b();
        Cursor cursorA = b.s.l.b.a(this.f595a, hVarD, false, null);
        try {
            int iR = b.i.b.e.r(cursorA, "id");
            int iR2 = b.i.b.e.r(cursorA, "state");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                p.a aVar = new p.a();
                aVar.f593a = cursorA.getString(iR);
                aVar.f594b = b.v.c.E(cursorA.getInt(iR2));
                arrayList.add(aVar);
            }
            cursorA.close();
            hVarD.i();
            return arrayList;
        } catch (Throwable th) {
            cursorA.close();
            hVarD.i();
            throw th;
        }
    }

    public int k(String str) {
        this.f595a.b();
        b.u.a.f.f fVarA = this.f.a();
        if (str == null) {
            fVarA.f2115b.bindNull(1);
        } else {
            fVarA.f2115b.bindString(1, str);
        }
        this.f595a.c();
        try {
            int iA = fVarA.a();
            this.f595a.k();
            this.f595a.g();
            b.s.j jVar = this.f;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
            return iA;
        } catch (Throwable th) {
            this.f595a.g();
            this.f.c(fVarA);
            throw th;
        }
    }

    public int l(String str, long j) {
        this.f595a.b();
        b.u.a.f.f fVarA = this.h.a();
        fVarA.f2115b.bindLong(1, j);
        if (str == null) {
            fVarA.f2115b.bindNull(2);
        } else {
            fVarA.f2115b.bindString(2, str);
        }
        this.f595a.c();
        try {
            int iA = fVarA.a();
            this.f595a.k();
            return iA;
        } finally {
            this.f595a.g();
            b.s.j jVar = this.h;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        }
    }

    public int m(String str) {
        this.f595a.b();
        b.u.a.f.f fVarA = this.g.a();
        if (str == null) {
            fVarA.f2115b.bindNull(1);
        } else {
            fVarA.f2115b.bindString(1, str);
        }
        this.f595a.c();
        try {
            int iA = fVarA.a();
            this.f595a.k();
            this.f595a.g();
            b.s.j jVar = this.g;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
            return iA;
        } catch (Throwable th) {
            this.f595a.g();
            this.g.c(fVarA);
            throw th;
        }
    }

    public void n(String str, b.a0.f fVar) throws Throwable {
        this.f595a.b();
        b.u.a.f.f fVarA = this.f598d.a();
        byte[] bArrC = b.a0.f.c(fVar);
        if (bArrC == null) {
            fVarA.f2115b.bindNull(1);
        } else {
            fVarA.f2115b.bindBlob(1, bArrC);
        }
        if (str == null) {
            fVarA.f2115b.bindNull(2);
        } else {
            fVarA.f2115b.bindString(2, str);
        }
        this.f595a.c();
        try {
            fVarA.a();
            this.f595a.k();
            this.f595a.g();
            b.s.j jVar = this.f598d;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        } catch (Throwable th) {
            this.f595a.g();
            this.f598d.c(fVarA);
            throw th;
        }
    }

    public void o(String str, long j) {
        this.f595a.b();
        b.u.a.f.f fVarA = this.f599e.a();
        fVarA.f2115b.bindLong(1, j);
        if (str == null) {
            fVarA.f2115b.bindNull(2);
        } else {
            fVarA.f2115b.bindString(2, str);
        }
        this.f595a.c();
        try {
            fVarA.a();
            this.f595a.k();
        } finally {
            this.f595a.g();
            b.s.j jVar = this.f599e;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        }
    }

    public int p(b.a0.t tVar, String... strArr) {
        this.f595a.b();
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE workspec SET state=");
        sb.append("?");
        sb.append(" WHERE id IN (");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append("?");
            if (i < length - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        b.u.a.f.f fVarD = this.f595a.d(sb.toString());
        fVarD.f2115b.bindLong(1, b.v.c.V(tVar));
        int i2 = 2;
        for (String str : strArr) {
            if (str == null) {
                fVarD.f2115b.bindNull(i2);
            } else {
                fVarD.f2115b.bindString(i2, str);
            }
            i2++;
        }
        this.f595a.c();
        try {
            int iA = fVarD.a();
            this.f595a.k();
            return iA;
        } finally {
            this.f595a.g();
        }
    }
}
