package b.a0.y;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public class i extends b.s.f.b {
    @Override // b.s.f.b
    public void a(b.u.a.b bVar) {
        ((b.u.a.f.a) bVar).f2103b.beginTransaction();
        try {
            int i = WorkDatabase.k;
            ((b.u.a.f.a) bVar).f2103b.execSQL("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + (System.currentTimeMillis() - WorkDatabase.j) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            ((b.u.a.f.a) bVar).f2103b.setTransactionSuccessful();
        } finally {
            ((b.u.a.f.a) bVar).f2103b.endTransaction();
        }
    }
}
