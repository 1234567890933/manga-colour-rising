package b.a0.y;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b.s.k.a f456a = new a(1, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b.s.k.a f457b = new b(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b.s.k.a f458c = new c(4, 5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b.s.k.a f459d = new d(6, 7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b.s.k.a f460e = new e(7, 8);
    public static b.s.k.a f = new f(8, 9);
    public static b.s.k.a g = new g(11, 12);

    public class a extends b.s.k.a {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            b.u.a.f.a aVar = (b.u.a.f.a) bVar;
            aVar.f2103b.execSQL("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            aVar.f2103b.execSQL("DROP TABLE IF EXISTS alarmInfo");
            aVar.f2103b.execSQL("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    public class b extends b.s.k.a {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    public class c extends b.s.k.a {
        public c(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            ((b.u.a.f.a) bVar).f2103b.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    public class d extends b.s.k.a {
        public d(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    public class e extends b.s.k.a {
        public e(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    public class f extends b.s.k.a {
        public f(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public class g extends b.s.k.a {
        public g(int i, int i2) {
            super(i, i2);
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static class h extends b.s.k.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f461c;

        public h(Context context, int i, int i2) {
            super(i, i2);
            this.f461c = context;
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            if (this.f2062b >= 10) {
                ((b.u.a.f.a) bVar).f2103b.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f461c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    public static class i extends b.s.k.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f462c;

        public i(Context context) {
            super(9, 10);
            this.f462c = context;
        }

        @Override // b.s.k.a
        public void a(b.u.a.b bVar) {
            ((b.u.a.f.a) bVar).f2103b.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            SharedPreferences sharedPreferences = this.f462c.getSharedPreferences("androidx.work.util.preferences", 0);
            if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                b.u.a.f.a aVar = (b.u.a.f.a) bVar;
                aVar.f2103b.beginTransaction();
                try {
                    ((b.u.a.f.a) bVar).f2103b.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                    ((b.u.a.f.a) bVar).f2103b.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j2)});
                    sharedPreferences.edit().clear().apply();
                    ((b.u.a.f.a) bVar).f2103b.setTransactionSuccessful();
                    aVar.f2103b.endTransaction();
                } catch (Throwable th) {
                    aVar.f2103b.endTransaction();
                    throw th;
                }
            }
            SharedPreferences sharedPreferences2 = this.f462c.getSharedPreferences("androidx.work.util.id", 0);
            if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                b.u.a.f.a aVar2 = (b.u.a.f.a) bVar;
                aVar2.f2103b.beginTransaction();
                try {
                    ((b.u.a.f.a) bVar).f2103b.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                    ((b.u.a.f.a) bVar).f2103b.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                    sharedPreferences2.edit().clear().apply();
                    ((b.u.a.f.a) bVar).f2103b.setTransactionSuccessful();
                } finally {
                    aVar2.f2103b.endTransaction();
                }
            }
        }
    }
}
