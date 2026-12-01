package b.a0.y.s;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<s> f603b;

    public class a extends b.s.b<s> {
        public a(u uVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // b.s.b
        public void d(b.u.a.f.f fVar, s sVar) {
            s sVar2 = sVar;
            String str = sVar2.f600a;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            String str2 = sVar2.f601b;
            if (str2 == null) {
                fVar.f2115b.bindNull(2);
            } else {
                fVar.f2115b.bindString(2, str2);
            }
        }
    }

    public u(b.s.f fVar) {
        this.f602a = fVar;
        this.f603b = new a(this, fVar);
    }

    public List<String> a(String str) {
        b.s.h hVarD = b.s.h.d("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            hVarD.g(1);
        } else {
            hVarD.h(1, str);
        }
        this.f602a.b();
        Cursor cursorA = b.s.l.b.a(this.f602a, hVarD, false, null);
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
}
