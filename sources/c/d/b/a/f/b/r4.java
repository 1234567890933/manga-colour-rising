package c.d.b.a.f.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import c.d.b.a.e.a.wh1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r4 extends k9 implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, Map<String, String>> f9698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, Map<String, Boolean>> f9699e;
    public final Map<String, Map<String, Boolean>> f;
    public final Map<String, c.d.b.a.e.d.u0> g;
    public final Map<String, Map<String, Integer>> h;
    public final Map<String, String> i;

    public r4(m9 m9Var) {
        super(m9Var);
        this.f9698d = new b.f.a();
        this.f9699e = new b.f.a();
        this.f = new b.f.a();
        this.g = new b.f.a();
        this.i = new b.f.a();
        this.h = new b.f.a();
    }

    public static Map<String, String> u(c.d.b.a.e.d.u0 u0Var) {
        b.f.a aVar = new b.f.a();
        for (c.d.b.a.e.d.v0 v0Var : u0Var.y()) {
            aVar.put(v0Var.r(), v0Var.s());
        }
        return aVar;
    }

    public final boolean A(String str) throws Throwable {
        b();
        c.d.b.a.e.d.u0 u0VarS = s(str);
        if (u0VarS == null) {
            return false;
        }
        return u0VarS.B();
    }

    public final long B(String str) throws Throwable {
        String strD = d(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strD)) {
            return 0L;
        }
        try {
            return Long.parseLong(strD);
        } catch (NumberFormatException e2) {
            l().i.c("Unable to parse timezone offset. appId", s3.s(str), e2);
            return 0L;
        }
    }

    public final boolean C(String str) {
        return "1".equals(d(str, "measurement.upload.blacklist_internal"));
    }

    public final boolean D(String str) {
        return "1".equals(d(str, "measurement.upload.blacklist_public"));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00d1: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x00d1 */
    public final void E(String str) throws Throwable {
        SQLiteException e2;
        Cursor cursorQuery;
        Cursor cursor;
        byte[] blob;
        i();
        b();
        b.v.c.f(str);
        if (this.g.get(str) == null) {
            g gVarQ = q();
            Objects.requireNonNull(gVarQ);
            b.v.c.f(str);
            gVarQ.b();
            gVarQ.i();
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = gVarQ.t().query("apps", new String[]{"remote_config"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            blob = cursorQuery.getBlob(0);
                            if (cursorQuery.moveToNext()) {
                                gVarQ.l().f.b("Got multiple records for app config, expected one. appId", s3.s(str));
                            }
                            cursorQuery.close();
                        } else {
                            cursorQuery.close();
                            blob = null;
                        }
                    } catch (SQLiteException e3) {
                        e2 = e3;
                        gVarQ.l().f.c("Error querying remote config. appId", s3.s(str), e2);
                        if (cursorQuery != null) {
                        }
                        blob = null;
                        if (blob == null) {
                            c.d.b.a.e.d.u0.a aVarQ = t(str, blob).q();
                            v(str, aVarQ);
                            this.f9698d.put(str, u((c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVarQ.j())));
                            this.g.put(str, (c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVarQ.j()));
                            this.i.put(str, null);
                            return;
                        }
                        this.f9698d.put(str, null);
                        this.f9699e.put(str, null);
                        this.f.put(str, null);
                        this.g.put(str, null);
                        this.i.put(str, null);
                        this.h.put(str, null);
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e4) {
                e2 = e4;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
            if (blob == null) {
                c.d.b.a.e.d.u0.a aVarQ2 = t(str, blob).q();
                v(str, aVarQ2);
                this.f9698d.put(str, u((c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVarQ2.j())));
                this.g.put(str, (c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVarQ2.j()));
                this.i.put(str, null);
                return;
            }
            this.f9698d.put(str, null);
            this.f9699e.put(str, null);
            this.f.put(str, null);
            this.g.put(str, null);
            this.i.put(str, null);
            this.h.put(str, null);
        }
    }

    @Override // c.d.b.a.f.b.e
    public final String d(String str, String str2) throws Throwable {
        b();
        E(str);
        Map<String, String> map = this.f9698d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Override // c.d.b.a.f.b.k9
    public final boolean p() {
        return false;
    }

    public final c.d.b.a.e.d.u0 s(String str) throws Throwable {
        i();
        b();
        b.v.c.f(str);
        E(str);
        return this.g.get(str);
    }

    public final c.d.b.a.e.d.u0 t(String str, byte[] bArr) {
        s3 s3VarL;
        if (bArr == null) {
            return c.d.b.a.e.d.u0.D();
        }
        try {
            c.d.b.a.e.d.u0 u0Var = (c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.u0.a) s9.x(c.d.b.a.e.d.u0.C(), bArr)).j());
            l().n.c("Parsed config. version, gmp_app_id", u0Var.u() ? Long.valueOf(u0Var.v()) : null, u0Var.w() ? u0Var.x() : null);
            return u0Var;
        } catch (c.d.b.a.e.d.e5 e2) {
            e = e2;
            s3VarL = l();
            s3VarL.i.c("Unable to merge remote config. appId", s3.s(str), e);
            return c.d.b.a.e.d.u0.D();
        } catch (RuntimeException e3) {
            e = e3;
            s3VarL = l();
            s3VarL.i.c("Unable to merge remote config. appId", s3.s(str), e);
            return c.d.b.a.e.d.u0.D();
        }
    }

    public final void v(String str, c.d.b.a.e.d.u0.a aVar) {
        b.f.a aVar2 = new b.f.a();
        b.f.a aVar3 = new b.f.a();
        b.f.a aVar4 = new b.f.a();
        for (int i = 0; i < ((c.d.b.a.e.d.u0) aVar.f9196c).z(); i++) {
            c.d.b.a.e.d.t0.a aVarQ = ((c.d.b.a.e.d.u0) aVar.f9196c).r(i).q();
            if (TextUtils.isEmpty(aVarQ.k())) {
                l().i.a("EventConfig contained null event name");
            } else {
                String strK = aVarQ.k();
                String strG = wh1.G(aVarQ.k(), x5.f9822a, x5.f9824c);
                if (!TextUtils.isEmpty(strG)) {
                    if (aVarQ.f9197d) {
                        aVarQ.h();
                        aVarQ.f9197d = false;
                    }
                    c.d.b.a.e.d.t0.s((c.d.b.a.e.d.t0) aVarQ.f9196c, strG);
                    if (aVar.f9197d) {
                        aVar.h();
                        aVar.f9197d = false;
                    }
                    c.d.b.a.e.d.u0.t((c.d.b.a.e.d.u0) aVar.f9196c, i, (c.d.b.a.e.d.t0) ((c.d.b.a.e.d.u4) aVarQ.j()));
                }
                if (!c.d.b.a.e.d.z7.a() || !this.f9757a.g.j(r.N0)) {
                    strK = aVarQ.k();
                }
                aVar2.put(strK, Boolean.valueOf(((c.d.b.a.e.d.t0) aVarQ.f9196c).t()));
                aVar3.put(aVarQ.k(), Boolean.valueOf(((c.d.b.a.e.d.t0) aVarQ.f9196c).u()));
                if (((c.d.b.a.e.d.t0) aVarQ.f9196c).v()) {
                    if (aVarQ.l() < 2 || aVarQ.l() > 65535) {
                        l().i.c("Invalid sampling rate. Event name, sample rate", aVarQ.k(), Integer.valueOf(aVarQ.l()));
                    } else {
                        aVar4.put(aVarQ.k(), Integer.valueOf(aVarQ.l()));
                    }
                }
            }
        }
        this.f9699e.put(str, aVar2);
        this.f.put(str, aVar3);
        this.h.put(str, aVar4);
    }

    public final boolean w(String str, byte[] bArr, String str2) {
        byte[] bArrG;
        boolean z;
        String str3;
        u3 u3Var;
        String str4;
        Object objS;
        boolean z2;
        boolean z3;
        i();
        b();
        b.v.c.f(str);
        c.d.b.a.e.d.u0.a aVarQ = t(str, bArr).q();
        v(str, aVarQ);
        this.g.put(str, (c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVarQ.j()));
        this.i.put(str, str2);
        this.f9698d.put(str, u((c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVarQ.j())));
        g gVarQ = q();
        ArrayList<c.d.b.a.e.d.k0> arrayList = new ArrayList(Collections.unmodifiableList(((c.d.b.a.e.d.u0) aVarQ.f9196c).A()));
        Objects.requireNonNull(gVarQ);
        String str5 = "app_id=? and audience_id=?";
        String str6 = "null reference";
        int i = 0;
        while (i < arrayList.size()) {
            c.d.b.a.e.d.k0.a aVarQ2 = ((c.d.b.a.e.d.k0) arrayList.get(i)).q();
            if (((c.d.b.a.e.d.k0) aVarQ2.f9196c).A() != 0) {
                int i2 = 0;
                while (i2 < ((c.d.b.a.e.d.k0) aVarQ2.f9196c).A()) {
                    c.d.b.a.e.d.l0.a aVarQ3 = ((c.d.b.a.e.d.k0) aVarQ2.f9196c).w(i2).q();
                    c.d.b.a.e.d.l0.a aVar = (c.d.b.a.e.d.l0.a) ((c.d.b.a.e.d.u4.b) aVarQ3.clone());
                    c.d.b.a.e.d.u0.a aVar2 = aVarQ;
                    String strG = wh1.G(((c.d.b.a.e.d.l0) aVarQ3.f9196c).w(), x5.f9822a, x5.f9824c);
                    if (strG != null) {
                        if (aVar.f9197d) {
                            aVar.h();
                            aVar.f9197d = false;
                        }
                        c.d.b.a.e.d.l0.t((c.d.b.a.e.d.l0) aVar.f9196c, strG);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i3 = 0;
                    while (i3 < ((c.d.b.a.e.d.l0) aVarQ3.f9196c).y()) {
                        c.d.b.a.e.d.m0 m0VarR = ((c.d.b.a.e.d.l0) aVarQ3.f9196c).r(i3);
                        c.d.b.a.e.d.l0.a aVar3 = aVarQ3;
                        String str7 = str5;
                        String str8 = str6;
                        String strG2 = wh1.G(m0VarR.z(), w5.f9799a, w5.f9800b);
                        if (strG2 != null) {
                            c.d.b.a.e.d.m0.a aVarQ4 = m0VarR.q();
                            if (aVarQ4.f9197d) {
                                aVarQ4.h();
                                aVarQ4.f9197d = false;
                            }
                            c.d.b.a.e.d.m0.r((c.d.b.a.e.d.m0) aVarQ4.f9196c, strG2);
                            c.d.b.a.e.d.m0 m0Var = (c.d.b.a.e.d.m0) ((c.d.b.a.e.d.u4) aVarQ4.j());
                            if (aVar.f9197d) {
                                aVar.h();
                                aVar.f9197d = false;
                            }
                            c.d.b.a.e.d.l0.s((c.d.b.a.e.d.l0) aVar.f9196c, i3, m0Var);
                            z3 = true;
                        }
                        i3++;
                        aVarQ3 = aVar3;
                        str5 = str7;
                        str6 = str8;
                    }
                    String str9 = str5;
                    String str10 = str6;
                    if (z3) {
                        if (aVarQ2.f9197d) {
                            aVarQ2.h();
                            aVarQ2.f9197d = false;
                        }
                        c.d.b.a.e.d.k0.s((c.d.b.a.e.d.k0) aVarQ2.f9196c, i2, (c.d.b.a.e.d.l0) ((c.d.b.a.e.d.u4) aVar.j()));
                        arrayList.set(i, (c.d.b.a.e.d.k0) ((c.d.b.a.e.d.u4) aVarQ2.j()));
                    }
                    i2++;
                    aVarQ = aVar2;
                    str5 = str9;
                    str6 = str10;
                }
            }
            c.d.b.a.e.d.u0.a aVar4 = aVarQ;
            String str11 = str5;
            String str12 = str6;
            if (((c.d.b.a.e.d.k0) aVarQ2.f9196c).y() != 0) {
                for (int i4 = 0; i4 < ((c.d.b.a.e.d.k0) aVarQ2.f9196c).y(); i4++) {
                    c.d.b.a.e.d.o0 o0VarR = ((c.d.b.a.e.d.k0) aVarQ2.f9196c).r(i4);
                    String strG3 = wh1.G(o0VarR.u(), z5.f9860a, z5.f9861b);
                    if (strG3 != null) {
                        c.d.b.a.e.d.o0.a aVarQ5 = o0VarR.q();
                        if (aVarQ5.f9197d) {
                            aVarQ5.h();
                            z2 = false;
                            aVarQ5.f9197d = false;
                        } else {
                            z2 = false;
                        }
                        c.d.b.a.e.d.o0.r((c.d.b.a.e.d.o0) aVarQ5.f9196c, strG3);
                        if (aVarQ2.f9197d) {
                            aVarQ2.h();
                            aVarQ2.f9197d = z2;
                        }
                        c.d.b.a.e.d.k0.t((c.d.b.a.e.d.k0) aVarQ2.f9196c, i4, (c.d.b.a.e.d.o0) ((c.d.b.a.e.d.u4) aVarQ5.j()));
                        arrayList.set(i, (c.d.b.a.e.d.k0) ((c.d.b.a.e.d.u4) aVarQ2.j()));
                    }
                }
            }
            i++;
            aVarQ = aVar4;
            str5 = str11;
            str6 = str12;
        }
        c.d.b.a.e.d.u0.a aVar5 = aVarQ;
        String str13 = str5;
        String str14 = str6;
        gVarQ.i();
        gVarQ.b();
        b.v.c.f(str);
        SQLiteDatabase sQLiteDatabaseT = gVarQ.t();
        sQLiteDatabaseT.beginTransaction();
        try {
            gVarQ.i();
            gVarQ.b();
            b.v.c.f(str);
            SQLiteDatabase sQLiteDatabaseT2 = gVarQ.t();
            sQLiteDatabaseT2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseT2.delete("event_filters", "app_id=?", new String[]{str});
            for (c.d.b.a.e.d.k0 k0Var : arrayList) {
                gVarQ.i();
                gVarQ.b();
                b.v.c.f(str);
                str14 = str14;
                Objects.requireNonNull(k0Var, str14);
                if (k0Var.u()) {
                    int iV = k0Var.v();
                    Iterator<c.d.b.a.e.d.l0> it = k0Var.z().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            Iterator<c.d.b.a.e.d.o0> it2 = k0Var.x().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator<c.d.b.a.e.d.l0> it3 = k0Var.z().iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            z = true;
                                            break;
                                        }
                                        if (!gVarQ.O(str, iV, it3.next())) {
                                            z = false;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<c.d.b.a.e.d.o0> it4 = k0Var.x().iterator();
                                        while (it4.hasNext()) {
                                            if (!gVarQ.P(str, iV, it4.next())) {
                                                z = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (z) {
                                        str3 = str13;
                                    } else {
                                        gVarQ.i();
                                        gVarQ.b();
                                        b.v.c.f(str);
                                        SQLiteDatabase sQLiteDatabaseT3 = gVarQ.t();
                                        str3 = str13;
                                        sQLiteDatabaseT3.delete("property_filters", str3, new String[]{str, String.valueOf(iV)});
                                        sQLiteDatabaseT3.delete("event_filters", str3, new String[]{str, String.valueOf(iV)});
                                    }
                                    str13 = str3;
                                } else if (!it2.next().s()) {
                                    u3Var = gVarQ.l().i;
                                    str4 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
                                    objS = s3.s(str);
                                }
                            }
                        } else if (!it.next().u()) {
                            u3Var = gVarQ.l().i;
                            str4 = "Event filter with no ID. Audience definition ignored. appId, audienceId";
                            objS = s3.s(str);
                        }
                        u3Var.c(str4, objS, Integer.valueOf(iV));
                    }
                } else {
                    gVarQ.l().i.b("Audience with no ID. appId", s3.s(str));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (c.d.b.a.e.d.k0 k0Var2 : arrayList) {
                arrayList2.add(k0Var2.u() ? Integer.valueOf(k0Var2.v()) : null);
            }
            gVarQ.W(str, arrayList2);
            sQLiteDatabaseT.setTransactionSuccessful();
            sQLiteDatabaseT.endTransaction();
            try {
                if (aVar5.f9197d) {
                    aVar5.h();
                    aVar5.f9197d = false;
                }
                c.d.b.a.e.d.u0.s((c.d.b.a.e.d.u0) aVar5.f9196c);
                bArrG = ((c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVar5.j())).g();
            } catch (RuntimeException e2) {
                l().i.c("Unable to serialize reduced-size config. Storing full config instead. appId", s3.s(str), e2);
                bArrG = bArr;
            }
            g gVarQ2 = q();
            b.v.c.f(str);
            gVarQ2.b();
            gVarQ2.i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrG);
            try {
                if (gVarQ2.t().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    gVarQ2.l().f.b("Failed to update remote config (got 0). appId", s3.s(str));
                }
            } catch (SQLiteException e3) {
                gVarQ2.l().f.c("Error storing remote config. appId", s3.s(str), e3);
            }
            this.g.put(str, (c.d.b.a.e.d.u0) ((c.d.b.a.e.d.u4) aVar5.j()));
            return true;
        } catch (Throwable th) {
            sQLiteDatabaseT.endTransaction();
            throw th;
        }
    }

    public final boolean x(String str, String str2) throws Throwable {
        Boolean bool;
        b();
        E(str);
        if ("1".equals(d(str, "measurement.upload.blacklist_internal")) && w9.r0(str2)) {
            return true;
        }
        if ("1".equals(d(str, "measurement.upload.blacklist_public")) && w9.X(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f9699e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean y(String str, String str2) throws Throwable {
        Boolean bool;
        b();
        E(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int z(String str, String str2) throws Throwable {
        Integer num;
        b();
        E(str);
        Map<String, Integer> map = this.h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }
}
