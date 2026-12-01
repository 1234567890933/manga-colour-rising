package c.d.b.a.f.b;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ga {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c.d.b.a.e.d.a1 f9437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f9438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fa f9440d;

    public ga(fa faVar, ea eaVar) {
        this.f9440d = faVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0093 A[Catch: SQLiteException -> 0x00dd, all -> 0x01ba, TRY_LEAVE, TryCatch #3 {all -> 0x01ba, blocks: (B:25:0x008d, B:27:0x0093, B:29:0x00a3, B:30:0x00af, B:31:0x00c1, B:34:0x00ca, B:42:0x00e5), top: B:98:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3 A[Catch: SQLiteException -> 0x00dd, all -> 0x01ba, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01ba, blocks: (B:25:0x008d, B:27:0x0093, B:29:0x00a3, B:30:0x00af, B:31:0x00c1, B:34:0x00ca, B:42:0x00e5), top: B:98:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v7, types: [long] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final c.d.b.a.e.d.a1 a(String str, c.d.b.a.e.d.a1 a1Var) {
        g gVarQ;
        ?? r6;
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        ?? LongValue;
        String strC = a1Var.C();
        List<c.d.b.a.e.d.c1> listS = a1Var.s();
        this.f9440d.h();
        Long l = (Long) s9.R(a1Var, "_eid");
        boolean z = l != null;
        if (z && strC.equals("_ep")) {
            this.f9440d.h();
            String str2 = (String) s9.R(a1Var, "_en");
            if (TextUtils.isEmpty(str2)) {
                this.f9440d.l().g.b("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.f9437a == null || this.f9438b == null) {
                gVarQ = this.f9440d.q();
                gVarQ.b();
                gVarQ.i();
                try {
                    try {
                        cursorRawQuery = gVarQ.t().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                try {
                                    pairCreate = Pair.create((c.d.b.a.e.d.a1) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.a1.a) s9.x(c.d.b.a.e.d.a1.J(), cursorRawQuery.getBlob(0))).j()), Long.valueOf(cursorRawQuery.getLong(1)));
                                    cursorRawQuery.close();
                                } catch (IOException e2) {
                                    gVarQ.l().f.d("Failed to merge main event. appId, eventId", s3.s(str), l, e2);
                                    cursorRawQuery.close();
                                    pairCreate = null;
                                }
                            } else {
                                gVarQ.l().n.a("Main event not found");
                                cursorRawQuery.close();
                                pairCreate = null;
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            gVarQ.l().f.b("Error selecting main event", e);
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            pairCreate = null;
                            if (pairCreate != null) {
                            }
                            this.f9440d.l().g.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r6 = LongValue;
                        if (r6 != 0) {
                            r6.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                    cursorRawQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    r6 = 0;
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
                if (pairCreate != null || (obj = pairCreate.first) == null) {
                    this.f9440d.l().g.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                    return null;
                }
                this.f9437a = (c.d.b.a.e.d.a1) obj;
                this.f9439c = ((Long) pairCreate.second).longValue();
                this.f9440d.h();
                this.f9438b = (Long) s9.R(this.f9437a, "_eid");
            } else {
                LongValue = l.longValue();
                if (LongValue != this.f9438b.longValue()) {
                    gVarQ = this.f9440d.q();
                    gVarQ.b();
                    gVarQ.i();
                    cursorRawQuery = gVarQ.t().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                    if (cursorRawQuery.moveToFirst()) {
                        gVarQ.l().n.a("Main event not found");
                        cursorRawQuery.close();
                        pairCreate = null;
                    } else {
                        pairCreate = Pair.create((c.d.b.a.e.d.a1) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.a1.a) s9.x(c.d.b.a.e.d.a1.J(), cursorRawQuery.getBlob(0))).j()), Long.valueOf(cursorRawQuery.getLong(1)));
                        cursorRawQuery.close();
                    }
                    if (pairCreate != null) {
                    }
                    this.f9440d.l().g.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                    return null;
                }
            }
            long j = this.f9439c - 1;
            this.f9439c = j;
            if (j <= 0) {
                g gVarQ2 = this.f9440d.q();
                gVarQ2.b();
                gVarQ2.l().n.b("Clearing complex main event info. appId", str);
                try {
                    gVarQ2.t().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e5) {
                    gVarQ2.l().f.b("Error clearing complex main event", e5);
                }
            } else {
                this.f9440d.q().Q(str, l, this.f9439c, this.f9437a);
            }
            ArrayList arrayList = new ArrayList();
            for (c.d.b.a.e.d.c1 c1Var : this.f9437a.s()) {
                this.f9440d.h();
                if (s9.w(a1Var, c1Var.y()) == null) {
                    arrayList.add(c1Var);
                }
            }
            if (arrayList.isEmpty()) {
                this.f9440d.l().g.b("No unique parameters in main event. eventName", str2);
            } else {
                arrayList.addAll(listS);
                listS = arrayList;
            }
            strC = str2;
        } else if (z) {
            this.f9438b = l;
            this.f9437a = a1Var;
            this.f9440d.h();
            Object objR = s9.R(a1Var, "_epc");
            long jLongValue = ((Long) (objR != null ? objR : 0L)).longValue();
            this.f9439c = jLongValue;
            if (jLongValue <= 0) {
                this.f9440d.l().g.b("Complex event with zero extra param count. eventName", strC);
            } else {
                this.f9440d.q().Q(str, l, this.f9439c, a1Var);
            }
        }
        c.d.b.a.e.d.a1.a aVarQ = a1Var.q();
        aVarQ.n(strC);
        if (aVarQ.f9197d) {
            aVarQ.h();
            aVarQ.f9197d = false;
        }
        c.d.b.a.e.d.a1.t((c.d.b.a.e.d.a1) aVarQ.f9196c);
        if (aVarQ.f9197d) {
            aVarQ.h();
            aVarQ.f9197d = false;
        }
        c.d.b.a.e.d.a1.y((c.d.b.a.e.d.a1) aVarQ.f9196c, listS);
        return (c.d.b.a.e.d.a1) ((c.d.b.a.e.d.u4) aVarQ.j());
    }
}
