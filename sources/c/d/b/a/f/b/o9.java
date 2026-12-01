package c.d.b.a.f.b;

import android.database.sqlite.SQLiteException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o9 implements b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m9 f9648b;

    public o9(m9 m9Var, String str) {
        this.f9648b = m9Var;
        this.f9647a = str;
    }

    @Override // c.d.b.a.f.b.b4
    public final void a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        m9 m9Var = this.f9648b;
        m9Var.U();
        m9Var.P();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                m9Var.r = false;
                m9Var.x();
                throw th2;
            }
        }
        List<Long> list = m9Var.v;
        m9Var.v = null;
        boolean z = true;
        if ((i == 200 || i == 204) && th == null) {
            try {
                m9Var.j.j().f9401e.b(m9Var.j.n.a());
                m9Var.j.j().f.b(0L);
                m9Var.w();
                m9Var.j.l().n.c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                m9Var.K().b0();
                try {
                    for (Long l : list) {
                        try {
                            g gVarK = m9Var.K();
                            long jLongValue = l.longValue();
                            gVarK.b();
                            gVarK.i();
                            try {
                                if (gVarK.t().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                    throw new SQLiteException("Deleted fewer rows from queue than expected");
                                }
                            } catch (SQLiteException e2) {
                                gVarK.l().f.b("Failed to delete a bundle in a queue table", e2);
                                throw e2;
                            }
                        } catch (SQLiteException e3) {
                            List<Long> list2 = m9Var.w;
                            if (list2 == null || !list2.contains(l)) {
                                throw e3;
                            }
                        }
                    }
                    m9Var.K().s();
                    m9Var.K().e0();
                    m9Var.w = null;
                    if (m9Var.J().u() && m9Var.v()) {
                        m9Var.Q();
                    } else {
                        m9Var.x = -1L;
                        m9Var.w();
                    }
                    m9Var.m = 0L;
                } catch (Throwable th3) {
                    m9Var.K().e0();
                    throw th3;
                }
            } catch (SQLiteException e4) {
                m9Var.j.l().f.b("Database error while trying to delete uploaded bundles", e4);
                m9Var.m = m9Var.j.n.c();
                m9Var.j.l().n.b("Disable upload, time", Long.valueOf(m9Var.m));
            }
        } else {
            m9Var.j.l().n.c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            m9Var.j.j().f.b(m9Var.j.n.a());
            if (i != 503 && i != 429) {
                z = false;
            }
            if (z) {
                m9Var.j.j().g.b(m9Var.j.n.a());
            }
            m9Var.K().J(list);
            m9Var.w();
        }
        m9Var.r = false;
        m9Var.x();
    }
}
