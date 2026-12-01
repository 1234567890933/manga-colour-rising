package b.a0.y.s;

import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<g> f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.s.j f577c;

    public class a extends b.s.b<g> {
        public a(i iVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // b.s.b
        public void d(b.u.a.f.f fVar, g gVar) {
            g gVar2 = gVar;
            String str = gVar2.f573a;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            fVar.f2115b.bindLong(2, gVar2.f574b);
        }
    }

    public class b extends b.s.j {
        public b(i iVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(b.s.f fVar) {
        this.f575a = fVar;
        this.f576b = new a(this, fVar);
        this.f577c = new b(this, fVar);
    }

    public g a(String str) {
        b.s.h hVarD = b.s.h.d("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f575a.b();
        Cursor cursorA = b.s.l.b.a(this.f575a, hVarD, false, null);
        try {
            return cursorA.moveToFirst() ? new g(cursorA.getString(b.i.b.e.r(cursorA, "work_spec_id")), cursorA.getInt(b.i.b.e.r(cursorA, "system_id"))) : null;
        } finally {
            cursorA.close();
            hVarD.i();
        }
    }

    public void b(g gVar) {
        this.f575a.b();
        this.f575a.c();
        try {
            this.f576b.e(gVar);
            this.f575a.k();
        } finally {
            this.f575a.g();
        }
    }

    public void c(String str) {
        this.f575a.b();
        b.u.a.f.f fVarA = this.f577c.a();
        if (str == null) {
            fVarA.f2115b.bindNull(1);
        } else {
            fVarA.f2115b.bindString(1, str);
        }
        this.f575a.c();
        try {
            fVarA.a();
            this.f575a.k();
            this.f575a.g();
            b.s.j jVar = this.f577c;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        } catch (Throwable th) {
            this.f575a.g();
            this.f577c.c(fVarA);
            throw th;
        }
    }
}
