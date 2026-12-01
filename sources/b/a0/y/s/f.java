package b.a0.y.s;

import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<d> f572b;

    public class a extends b.s.b<d> {
        public a(f fVar, b.s.f fVar2) {
            super(fVar2);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // b.s.b
        public void d(b.u.a.f.f fVar, d dVar) {
            d dVar2 = dVar;
            String str = dVar2.f569a;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            Long l = dVar2.f570b;
            if (l == null) {
                fVar.f2115b.bindNull(2);
            } else {
                fVar.f2115b.bindLong(2, l.longValue());
            }
        }
    }

    public f(b.s.f fVar) {
        this.f571a = fVar;
        this.f572b = new a(this, fVar);
    }

    public Long a(String str) {
        b.s.h hVarD = b.s.h.d("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f571a.b();
        Long lValueOf = null;
        Cursor cursorA = b.s.l.b.a(this.f571a, hVarD, false, null);
        try {
            if (cursorA.moveToFirst() && !cursorA.isNull(0)) {
                lValueOf = Long.valueOf(cursorA.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorA.close();
            hVarD.i();
        }
    }

    public void b(d dVar) {
        this.f571a.b();
        this.f571a.c();
        try {
            this.f572b.e(dVar);
            this.f571a.k();
        } finally {
            this.f571a.g();
        }
    }
}
