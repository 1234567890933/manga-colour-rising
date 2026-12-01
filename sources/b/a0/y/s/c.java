package b.a0.y.s;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<b.a0.y.s.a> f568b;

    public class a extends b.s.b<b.a0.y.s.a> {
        public a(c cVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // b.s.b
        public void d(b.u.a.f.f fVar, b.a0.y.s.a aVar) {
            b.a0.y.s.a aVar2 = aVar;
            String str = aVar2.f565a;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            String str2 = aVar2.f566b;
            if (str2 == null) {
                fVar.f2115b.bindNull(2);
            } else {
                fVar.f2115b.bindString(2, str2);
            }
        }
    }

    public c(b.s.f fVar) {
        this.f567a = fVar;
        this.f568b = new a(this, fVar);
    }

    public List<String> a(String str) {
        b.s.h hVarD = b.s.h.d("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f567a.b();
        Cursor cursorA = b.s.l.b.a(this.f567a, hVarD, false, null);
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

    public boolean b(String str) {
        b.s.h hVarD = b.s.h.d("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f567a.b();
        boolean z = false;
        Cursor cursorA = b.s.l.b.a(this.f567a, hVarD, false, null);
        try {
            if (cursorA.moveToFirst()) {
                z = cursorA.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorA.close();
            hVarD.i();
        }
    }
}
