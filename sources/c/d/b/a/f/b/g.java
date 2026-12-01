package c.d.b.a.f.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k9 {
    public static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};
    public static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f9418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g9 f9419e;

    public g(m9 m9Var) {
        super(m9Var);
        this.f9419e = new g9(this.f9757a.n);
        this.f9418d = new h(this, this.f9757a.f9794a, "google_app_measurement.db");
    }

    public static void G(ContentValues contentValues, String str, Object obj) {
        b.v.c.f(str);
        Objects.requireNonNull(obj, "null reference");
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    public final Object A(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            l().f.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            l().f.b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        l().f.a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [long] */
    public final String B(long j2) throws Throwable {
        Cursor cursorRawQuery;
        b();
        i();
        ?? r0 = 0;
        try {
            try {
                cursorRawQuery = t().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j2)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    l().n.a("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e2) {
                    e = e2;
                    l().f.b("Error selecting expired configs", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r0 = j2;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00b2: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:37:0x00b2 */
    public final List<x9> C(String str) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        b.v.c.f(str);
        b();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = t().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    do {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str2 = string2;
                        long j2 = cursorQuery.getLong(2);
                        Object objA = A(cursorQuery, 3);
                        if (objA == null) {
                            l().f.b("Read invalid user property value, ignoring it. appId", s3.s(str));
                        } else {
                            arrayList.add(new x9(str, str2, string, j2, objA));
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e2) {
                    e = e2;
                    l().f.c("Error querying user properties. appId", s3.s(str), e);
                    if (!c.d.b.a.e.d.n9.a() || !this.f9757a.g.t(str, r.F0)) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    List<x9> listEmptyList = Collections.emptyList();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return listEmptyList;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final List<Pair<c.d.b.a.e.d.e1, Long>> D(String str, int i2, int i3) {
        u3 u3Var;
        String str2;
        Object objS;
        b();
        i();
        b.v.c.b(i2 > 0);
        b.v.c.b(i3 > 0);
        b.v.c.f(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = t().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i2));
                if (!cursorQuery.moveToFirst()) {
                    List<Pair<c.d.b.a.e.d.e1, Long>> listEmptyList = Collections.emptyList();
                    cursorQuery.close();
                    return listEmptyList;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                do {
                    long j2 = cursorQuery.getLong(0);
                    try {
                        byte[] bArrS = h().S(cursorQuery.getBlob(1));
                        if (!arrayList.isEmpty() && bArrS.length + length > i3) {
                            break;
                        }
                        try {
                            c.d.b.a.e.d.e1.a aVar = (c.d.b.a.e.d.e1.a) s9.x(c.d.b.a.e.d.e1.t0(), bArrS);
                            if (!cursorQuery.isNull(2)) {
                                int i4 = cursorQuery.getInt(2);
                                if (aVar.f9197d) {
                                    aVar.h();
                                    aVar.f9197d = false;
                                }
                                c.d.b.a.e.d.e1.U0((c.d.b.a.e.d.e1) aVar.f9196c, i4);
                            }
                            length += bArrS.length;
                            arrayList.add(Pair.create((c.d.b.a.e.d.e1) ((c.d.b.a.e.d.u4) aVar.j()), Long.valueOf(j2)));
                        } catch (IOException e2) {
                            e = e2;
                            u3Var = l().f;
                            str2 = "Failed to merge queued bundle. appId";
                            objS = s3.s(str);
                            u3Var.c(str2, objS, e);
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        u3Var = l().f;
                        str2 = "Failed to unzip queued bundle. appId";
                        objS = s3.s(str);
                    }
                } while (length <= i3);
                cursorQuery.close();
                return arrayList;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            l().f.c("Error querying bundles. appId", s3.s(str), e4);
            List<Pair<c.d.b.a.e.d.e1, Long>> listEmptyList2 = Collections.emptyList();
            if (0 != 0) {
                cursor.close();
            }
            return listEmptyList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0123  */
    public final List<x9> E(String str, String str2, String str3) throws Throwable {
        String str4;
        Cursor cursorQuery;
        b.v.c.f(str);
        b();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.add(str);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e2) {
                        e = e2;
                        cursorQuery = null;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(String.valueOf(str3).concat("*"));
                    sb.append(" and name glob ?");
                }
                cursorQuery = t().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                try {
                    try {
                        if (!cursorQuery.moveToFirst()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        while (arrayList.size() < 1000) {
                            String string = cursorQuery.getString(0);
                            long j2 = cursorQuery.getLong(1);
                            Object objA = A(cursorQuery, 2);
                            String string2 = cursorQuery.getString(3);
                            if (objA == null) {
                                try {
                                    l().f.d("(2)Read invalid user property value, ignoring it", s3.s(str), string2, str3);
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    str4 = string2;
                                }
                            } else {
                                arrayList.add(new x9(str, string2, string, j2, objA));
                            }
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str4 = string2;
                        }
                        l().f.b("Read more than the max allowed user properties, ignoring excess", 1000);
                        cursorQuery.close();
                        return arrayList;
                    } catch (SQLiteException e4) {
                        e = e4;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e5) {
                e = e5;
                str4 = str2;
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        l().f.d("(2)Error querying user properties", s3.s(str), str4, e);
        if (!c.d.b.a.e.d.n9.a() || !this.f9757a.g.t(str, r.F0)) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
        List<x9> listEmptyList = Collections.emptyList();
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return listEmptyList;
    }

    public final List<na> F(String str, String[] strArr) {
        b();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = t().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objA = A(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    s9 s9VarH = h();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<p> creator = p.CREATOR;
                    p pVar = (p) s9VarH.u(blob, creator);
                    arrayList.add(new na(string, string2, new v9(string3, cursorQuery.getLong(10), objA, string2), cursorQuery.getLong(8), z, string4, pVar, j2, (p) h().u(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (p) h().u(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                l().f.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e2) {
                l().f.b("Error querying conditional user property value", e2);
                List<na> listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void H(l lVar) {
        Objects.requireNonNull(lVar, "null reference");
        b();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", lVar.f9544a);
        contentValues.put("name", lVar.f9545b);
        contentValues.put("lifetime_count", Long.valueOf(lVar.f9546c));
        contentValues.put("current_bundle_count", Long.valueOf(lVar.f9547d));
        contentValues.put("last_fire_timestamp", Long.valueOf(lVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(lVar.g));
        contentValues.put("last_bundled_day", lVar.h);
        contentValues.put("last_sampled_complex_event_id", lVar.i);
        contentValues.put("last_sampling_rate", lVar.j);
        contentValues.put("current_session_count", Long.valueOf(lVar.f9548e));
        Boolean bool = lVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (t().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                l().f.b("Failed to insert/update event aggregates (got -1). appId", s3.s(lVar.f9544a));
            }
        } catch (SQLiteException e2) {
            l().f.c("Error storing event aggregates. appId", s3.s(lVar.f9544a), e2);
        }
    }

    public final void I(c4 c4Var) {
        b();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", c4Var.o());
        contentValues.put("app_instance_id", c4Var.s());
        contentValues.put("gmp_app_id", c4Var.v());
        contentValues.put("resettable_device_id_hash", c4Var.E());
        contentValues.put("last_bundle_index", Long.valueOf(c4Var.U()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c4Var.K()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c4Var.L()));
        contentValues.put("app_version", c4Var.M());
        contentValues.put("app_store", c4Var.O());
        contentValues.put("gmp_version", Long.valueOf(c4Var.P()));
        contentValues.put("dev_cert_hash", Long.valueOf(c4Var.Q()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c4Var.T()));
        c4Var.f9329a.n().b();
        contentValues.put("day", Long.valueOf(c4Var.x));
        c4Var.f9329a.n().b();
        contentValues.put("daily_public_events_count", Long.valueOf(c4Var.y));
        c4Var.f9329a.n().b();
        contentValues.put("daily_events_count", Long.valueOf(c4Var.z));
        c4Var.f9329a.n().b();
        contentValues.put("daily_conversions_count", Long.valueOf(c4Var.A));
        c4Var.f9329a.n().b();
        contentValues.put("config_fetched_time", Long.valueOf(c4Var.F));
        c4Var.f9329a.n().b();
        contentValues.put("failed_config_fetch_time", Long.valueOf(c4Var.G));
        contentValues.put("app_version_int", Long.valueOf(c4Var.N()));
        contentValues.put("firebase_instance_id", c4Var.H());
        c4Var.f9329a.n().b();
        contentValues.put("daily_error_events_count", Long.valueOf(c4Var.B));
        c4Var.f9329a.n().b();
        contentValues.put("daily_realtime_events_count", Long.valueOf(c4Var.C));
        c4Var.f9329a.n().b();
        contentValues.put("health_monitor_sample", c4Var.D);
        contentValues.put("android_id", Long.valueOf(c4Var.g()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c4Var.h()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(c4Var.i()));
        contentValues.put("admob_app_id", c4Var.y());
        contentValues.put("dynamite_version", Long.valueOf(c4Var.S()));
        if (c4Var.k() != null) {
            if (c4Var.k().size() == 0) {
                l().i.b("Safelisted events should not be an empty list. appId", c4Var.o());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", c4Var.k()));
            }
        }
        if (c.d.b.a.e.d.fa.a() && this.f9757a.g.t(c4Var.o(), r.j0)) {
            contentValues.put("ga_app_id", c4Var.B());
        }
        try {
            SQLiteDatabase sQLiteDatabaseT = t();
            if (sQLiteDatabaseT.update("apps", contentValues, "app_id = ?", new String[]{c4Var.o()}) == 0 && sQLiteDatabaseT.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                l().f.b("Failed to insert/update app (got -1). appId", s3.s(c4Var.o()));
            }
        } catch (SQLiteException e2) {
            l().f.c("Error storing app. appId", s3.s(c4Var.o()), e2);
        }
    }

    public final void J(List<Long> list) {
        b();
        i();
        Objects.requireNonNull(list, "null reference");
        if (list.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (R()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 80);
            sb2.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb2.append(string);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (S(sb2.toString(), null) > 0) {
                l().i.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseT = t();
                StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(string);
                sb3.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseT.execSQL(sb3.toString());
            } catch (SQLiteException e2) {
                l().f.b("Error incrementing retry count. error", e2);
            }
        }
    }

    public final boolean K(c.d.b.a.e.d.e1 e1Var, boolean z) {
        u3 u3Var;
        Object objS;
        String str;
        b();
        i();
        b.v.c.f(e1Var.F1());
        b.v.c.j(e1Var.m1());
        i0();
        long jA = this.f9757a.n.a();
        if (e1Var.n1() < jA - c.A() || e1Var.n1() > c.A() + jA) {
            l().i.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", s3.s(e1Var.F1()), Long.valueOf(jA), Long.valueOf(e1Var.n1()));
        }
        try {
            byte[] bArrT = h().T(e1Var.g());
            l().n.b("Saving bundle, size", Integer.valueOf(bArrT.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", e1Var.F1());
            contentValues.put("bundle_end_timestamp", Long.valueOf(e1Var.n1()));
            contentValues.put("data", bArrT);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (e1Var.d0()) {
                contentValues.put("retry_count", Integer.valueOf(e1Var.m0()));
            }
            try {
                if (t().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                l().f.b("Failed to insert bundle (got -1). appId", s3.s(e1Var.F1()));
                return false;
            } catch (SQLiteException e2) {
                e = e2;
                u3Var = l().f;
                objS = s3.s(e1Var.F1());
                str = "Error storing bundle. appId";
                u3Var.c(str, objS, e);
                return false;
            }
        } catch (IOException e3) {
            e = e3;
            u3Var = l().f;
            objS = s3.s(e1Var.F1());
            str = "Data loss. Failed to serialize bundle. appId";
        }
    }

    public final boolean L(m mVar, long j2, boolean z) {
        b();
        i();
        b.v.c.f(mVar.f9576a);
        byte[] bArrG = h().v(mVar).g();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", mVar.f9576a);
        contentValues.put("name", mVar.f9577b);
        contentValues.put("timestamp", Long.valueOf(mVar.f9579d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", bArrG);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (t().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            l().f.b("Failed to insert raw event (got -1). appId", s3.s(mVar.f9576a));
            return false;
        } catch (SQLiteException e2) {
            l().f.c("Error storing raw event. appId", s3.s(mVar.f9576a), e2);
            return false;
        }
    }

    public final boolean M(x9 x9Var) {
        b();
        i();
        if (Y(x9Var.f9833a, x9Var.f9835c) == null) {
            if (w9.X(x9Var.f9835c)) {
                long jS = S("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{x9Var.f9833a});
                c cVar = this.f9757a.g;
                String str = x9Var.f9833a;
                Objects.requireNonNull(cVar);
                int iMax = 25;
                if (c.d.b.a.e.d.q8.a() && cVar.t(null, r.w0)) {
                    iMax = Math.max(Math.min(cVar.q(str, r.G), 100), 25);
                }
                if (jS >= iMax) {
                    return false;
                }
            } else if (!"_npa".equals(x9Var.f9835c) && S("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{x9Var.f9833a, x9Var.f9834b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", x9Var.f9833a);
        contentValues.put("origin", x9Var.f9834b);
        contentValues.put("name", x9Var.f9835c);
        contentValues.put("set_timestamp", Long.valueOf(x9Var.f9836d));
        G(contentValues, "value", x9Var.f9837e);
        try {
            if (t().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                l().f.b("Failed to insert/update user property (got -1). appId", s3.s(x9Var.f9833a));
            }
        } catch (SQLiteException e2) {
            l().f.c("Error storing user property. appId", s3.s(x9Var.f9833a), e2);
        }
        return true;
    }

    public final boolean N(na naVar) {
        b();
        i();
        if (Y(naVar.f9628b, naVar.f9630d.f9783c) == null && S("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{naVar.f9628b}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", naVar.f9628b);
        contentValues.put("origin", naVar.f9629c);
        contentValues.put("name", naVar.f9630d.f9783c);
        G(contentValues, "value", naVar.f9630d.t());
        contentValues.put("active", Boolean.valueOf(naVar.f));
        contentValues.put("trigger_event_name", naVar.g);
        contentValues.put("trigger_timeout", Long.valueOf(naVar.i));
        f();
        contentValues.put("timed_out_event", w9.g0(naVar.h));
        contentValues.put("creation_timestamp", Long.valueOf(naVar.f9631e));
        f();
        contentValues.put("triggered_event", w9.g0(naVar.j));
        contentValues.put("triggered_timestamp", Long.valueOf(naVar.f9630d.f9784d));
        contentValues.put("time_to_live", Long.valueOf(naVar.k));
        f();
        contentValues.put("expired_event", w9.g0(naVar.l));
        try {
            if (t().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                l().f.b("Failed to insert/update conditional user property (got -1)", s3.s(naVar.f9628b));
            }
        } catch (SQLiteException e2) {
            l().f.c("Error storing conditional user property", s3.s(naVar.f9628b), e2);
        }
        return true;
    }

    public final boolean O(String str, int i2, c.d.b.a.e.d.l0 l0Var) {
        i();
        b();
        b.v.c.f(str);
        Objects.requireNonNull(l0Var, "null reference");
        if (TextUtils.isEmpty(l0Var.w())) {
            l().i.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", s3.s(str), Integer.valueOf(i2), String.valueOf(l0Var.u() ? Integer.valueOf(l0Var.v()) : null));
            return false;
        }
        byte[] bArrG = l0Var.g();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", l0Var.u() ? Integer.valueOf(l0Var.v()) : null);
        contentValues.put("event_name", l0Var.w());
        contentValues.put("session_scoped", l0Var.D() ? Boolean.valueOf(l0Var.E()) : null);
        contentValues.put("data", bArrG);
        try {
            if (t().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            l().f.b("Failed to insert event filter (got -1). appId", s3.s(str));
            return true;
        } catch (SQLiteException e2) {
            l().f.c("Error storing event filter. appId", s3.s(str), e2);
            return false;
        }
    }

    public final boolean P(String str, int i2, c.d.b.a.e.d.o0 o0Var) {
        i();
        b();
        b.v.c.f(str);
        Objects.requireNonNull(o0Var, "null reference");
        if (TextUtils.isEmpty(o0Var.u())) {
            l().i.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", s3.s(str), Integer.valueOf(i2), String.valueOf(o0Var.s() ? Integer.valueOf(o0Var.t()) : null));
            return false;
        }
        byte[] bArrG = o0Var.g();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", o0Var.s() ? Integer.valueOf(o0Var.t()) : null);
        contentValues.put("property_name", o0Var.u());
        contentValues.put("session_scoped", o0Var.y() ? Boolean.valueOf(o0Var.z()) : null);
        contentValues.put("data", bArrG);
        try {
            if (t().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            l().f.b("Failed to insert property filter (got -1). appId", s3.s(str));
            return false;
        } catch (SQLiteException e2) {
            l().f.c("Error storing property filter. appId", s3.s(str), e2);
            return false;
        }
    }

    public final boolean Q(String str, Long l2, long j2, c.d.b.a.e.d.a1 a1Var) {
        b();
        i();
        Objects.requireNonNull(a1Var, "null reference");
        b.v.c.f(str);
        Objects.requireNonNull(l2, "null reference");
        byte[] bArrG = a1Var.g();
        l().n.c("Saving complex main event, appId, data size", e().u(str), Integer.valueOf(bArrG.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrG);
        try {
            if (t().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            l().f.b("Failed to insert complex main event (got -1). appId", s3.s(str));
            return false;
        } catch (SQLiteException e2) {
            l().f.c("Error storing complex main event. appId", s3.s(str), e2);
            return false;
        }
    }

    public final boolean R() {
        return this.f9757a.f9794a.getDatabasePath("google_app_measurement.db").exists();
    }

    public final long S(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = t().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                l().f.c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final c4 T(String str) throws Throwable {
        Cursor cursorQuery;
        b.v.c.f(str);
        b();
        i();
        Cursor cursor = null;
        try {
            boolean z = true;
            cursorQuery = t().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "ssaid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    c4 c4Var = new c4(this.f9542b.j, str);
                    c4Var.c(cursorQuery.getString(0));
                    c4Var.m(cursorQuery.getString(1));
                    c4Var.x(cursorQuery.getString(2));
                    c4Var.C(cursorQuery.getLong(3));
                    c4Var.a(cursorQuery.getLong(4));
                    c4Var.l(cursorQuery.getLong(5));
                    c4Var.D(cursorQuery.getString(6));
                    c4Var.G(cursorQuery.getString(7));
                    c4Var.t(cursorQuery.getLong(8));
                    c4Var.w(cursorQuery.getLong(9));
                    c4Var.e(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    long j2 = cursorQuery.getLong(11);
                    c4Var.f9329a.n().b();
                    c4Var.E |= c4Var.x != j2;
                    c4Var.x = j2;
                    long j3 = cursorQuery.getLong(12);
                    c4Var.f9329a.n().b();
                    c4Var.E |= c4Var.y != j3;
                    c4Var.y = j3;
                    long j4 = cursorQuery.getLong(13);
                    c4Var.f9329a.n().b();
                    c4Var.E |= c4Var.z != j4;
                    c4Var.z = j4;
                    long j5 = cursorQuery.getLong(14);
                    c4Var.f9329a.n().b();
                    c4Var.E |= c4Var.A != j5;
                    c4Var.A = j5;
                    c4Var.F(cursorQuery.getLong(15));
                    c4Var.I(cursorQuery.getLong(16));
                    c4Var.p(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    c4Var.A(cursorQuery.getString(18));
                    long j6 = cursorQuery.getLong(19);
                    c4Var.f9329a.n().b();
                    c4Var.E |= c4Var.B != j6;
                    c4Var.B = j6;
                    long j7 = cursorQuery.getLong(20);
                    c4Var.f9329a.n().b();
                    c4Var.E |= c4Var.C != j7;
                    c4Var.C = j7;
                    c4Var.J(cursorQuery.getString(21));
                    long j8 = 0;
                    if (!this.f9757a.g.j(r.y0)) {
                        c4Var.R(cursorQuery.isNull(22) ? 0L : cursorQuery.getLong(22));
                    }
                    c4Var.n(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                    if (!cursorQuery.isNull(24) && cursorQuery.getInt(24) == 0) {
                        z = false;
                    }
                    c4Var.r(z);
                    c4Var.q(cursorQuery.getString(25));
                    if (!cursorQuery.isNull(26)) {
                        j8 = cursorQuery.getLong(26);
                    }
                    c4Var.z(j8);
                    if (!cursorQuery.isNull(27)) {
                        c4Var.d(Arrays.asList(cursorQuery.getString(27).split(",", -1)));
                    }
                    if (c.d.b.a.e.d.fa.a() && this.f9757a.g.t(str, r.j0)) {
                        c4Var.u(cursorQuery.getString(28));
                    }
                    c4Var.f9329a.n().b();
                    c4Var.E = false;
                    if (cursorQuery.moveToNext()) {
                        l().f.b("Got multiple records for app, expected one. appId", s3.s(str));
                    }
                    cursorQuery.close();
                    return c4Var;
                } catch (SQLiteException e2) {
                    e = e2;
                    l().f.c("Error querying app. appId", s3.s(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        th = th;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final List<na> U(String str, String str2, String str3) {
        b.v.c.f(str);
        b();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return F(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void V(String str, String str2) {
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        i();
        try {
            t().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            l().f.d("Error deleting user property. appId", s3.s(str), e().y(str2), e2);
        }
    }

    public final boolean W(String str, List<Integer> list) {
        b.v.c.f(str);
        i();
        b();
        SQLiteDatabase sQLiteDatabaseT = t();
        try {
            long jS = S("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, this.f9757a.g.q(str, r.F)));
            if (jS <= iMax) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Integer num = list.get(i2);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String strJoin = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 140);
            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb2.append(string);
            sb2.append(" order by rowid desc limit -1 offset ?)");
            return sQLiteDatabaseT.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)}) > 0;
        } catch (SQLiteException e2) {
            l().f.c("Database error querying filters. appId", s3.s(str), e2);
            return false;
        }
    }

    public final long X(String str) {
        b.v.c.f(str);
        b();
        i();
        try {
            return t().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, this.f9757a.g.q(str, r.p))))});
        } catch (SQLiteException e2) {
            l().f.c("Error deleting over the limit events. appId", s3.s(str), e2);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    public final x9 Y(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        i();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = t().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    try {
                        x9 x9Var = new x9(str, cursorQuery.getString(2), str2, cursorQuery.getLong(0), A(cursorQuery, 1));
                        if (cursorQuery.moveToNext()) {
                            l().f.b("Got multiple records for user property, expected one. appId", s3.s(str));
                        }
                        cursorQuery.close();
                        return x9Var;
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        l().f.d("Error querying user property. appId", s3.s(str), e().y(str2), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    public final na Z(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        i();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = t().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    try {
                        Object objA = A(cursorQuery, 1);
                        boolean z = cursorQuery.getInt(2) != 0;
                        String string2 = cursorQuery.getString(3);
                        long j2 = cursorQuery.getLong(4);
                        s9 s9VarH = h();
                        byte[] blob = cursorQuery.getBlob(5);
                        Parcelable.Creator<p> creator = p.CREATOR;
                        na naVar = new na(str, string, new v9(str2, cursorQuery.getLong(8), objA, string), cursorQuery.getLong(6), z, string2, (p) s9VarH.u(blob, creator), j2, (p) h().u(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (p) h().u(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            l().f.c("Got multiple records for conditional property, expected one", s3.s(str), e().y(str2));
                        }
                        cursorQuery.close();
                        return naVar;
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        l().f.d("Error querying conditional property", s3.s(str), e().y(str2), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final int a0(String str, String str2) {
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        i();
        try {
            return t().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            l().f.d("Error deleting conditional property", s3.s(str), e().y(str2), e2);
            return 0;
        }
    }

    public final void b0() {
        i();
        t().beginTransaction();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final Map<Integer, List<c.d.b.a.e.d.l0>> c0(String str, String str2) {
        Cursor cursorQuery;
        i();
        b();
        b.v.c.f(str);
        b.v.c.f(str2);
        b.f.a aVar = new b.f.a();
        ?? r9 = 0;
        try {
            try {
                cursorQuery = t().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map<Integer, List<c.d.b.a.e.d.l0>> mapEmptyMap = Collections.emptyMap();
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        try {
                            c.d.b.a.e.d.l0 l0Var = (c.d.b.a.e.d.l0) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.l0.a) s9.x(c.d.b.a.e.d.l0.F(), cursorQuery.getBlob(1))).j());
                            int i2 = cursorQuery.getInt(0);
                            List arrayList = (List) aVar.get(Integer.valueOf(i2));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                aVar.put(Integer.valueOf(i2), arrayList);
                            }
                            arrayList.add(l0Var);
                        } catch (IOException e2) {
                            l().f.c("Failed to merge filter. appId", s3.s(str), e2);
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return aVar;
                } catch (SQLiteException e3) {
                    e = e3;
                    l().f.c("Database error querying filters. appId", s3.s(str), e);
                    if (!c.d.b.a.e.d.n9.a() || !this.f9757a.g.t(str, r.F0)) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    Map<Integer, List<c.d.b.a.e.d.l0>> mapEmptyMap2 = Collections.emptyMap();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return mapEmptyMap2;
                }
            } catch (Throwable th) {
                th = th;
                r9 = str2;
                if (r9 != 0) {
                    r9.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r9 != 0) {
                r9.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final Map<Integer, List<c.d.b.a.e.d.o0>> d0(String str, String str2) {
        Cursor cursorQuery;
        i();
        b();
        b.v.c.f(str);
        b.v.c.f(str2);
        b.f.a aVar = new b.f.a();
        ?? r9 = 0;
        try {
            try {
                cursorQuery = t().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map<Integer, List<c.d.b.a.e.d.o0>> mapEmptyMap = Collections.emptyMap();
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        try {
                            c.d.b.a.e.d.o0 o0Var = (c.d.b.a.e.d.o0) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.o0.a) s9.x(c.d.b.a.e.d.o0.A(), cursorQuery.getBlob(1))).j());
                            int i2 = cursorQuery.getInt(0);
                            List arrayList = (List) aVar.get(Integer.valueOf(i2));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                aVar.put(Integer.valueOf(i2), arrayList);
                            }
                            arrayList.add(o0Var);
                        } catch (IOException e2) {
                            l().f.c("Failed to merge filter", s3.s(str), e2);
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return aVar;
                } catch (SQLiteException e3) {
                    e = e3;
                    l().f.c("Database error querying filters. appId", s3.s(str), e);
                    if (!c.d.b.a.e.d.n9.a() || !this.f9757a.g.t(str, r.F0)) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    Map<Integer, List<c.d.b.a.e.d.o0>> mapEmptyMap2 = Collections.emptyMap();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return mapEmptyMap2;
                }
            } catch (Throwable th) {
                th = th;
                r9 = str2;
                if (r9 != 0) {
                    r9.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r9 != 0) {
                r9.close();
            }
            throw th;
        }
    }

    public final void e0() {
        i();
        t().endTransaction();
    }

    public final long f0(String str) {
        b.v.c.f(str);
        return w("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final long g0(String str, String str2) {
        long jW;
        SQLiteException e2;
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        i();
        SQLiteDatabase sQLiteDatabaseT = t();
        sQLiteDatabaseT.beginTransaction();
        try {
            try {
                StringBuilder sb = new StringBuilder(str2.length() + 32);
                sb.append("select ");
                sb.append(str2);
                sb.append(" from app2 where app_id=?");
                jW = w(sb.toString(), new String[]{str}, -1L);
                try {
                    if (jW == -1) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", str);
                        contentValues.put("first_open_count", (Integer) 0);
                        contentValues.put("previous_install_count", (Integer) 0);
                        if (sQLiteDatabaseT.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                            l().f.c("Failed to insert column (got -1). appId", s3.s(str), str2);
                            return -1L;
                        }
                        jW = 0;
                        l().f.d("Error inserting column. appId", s3.s(str), str2, e2);
                        return jW;
                    }
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put(str2, Long.valueOf(1 + jW));
                    if (sQLiteDatabaseT.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        l().f.c("Failed to update column (got 0). appId", s3.s(str), str2);
                        return -1L;
                    }
                    sQLiteDatabaseT.setTransactionSuccessful();
                    return jW;
                } catch (SQLiteException e3) {
                    e2 = e3;
                    l().f.d("Error inserting column. appId", s3.s(str), str2, e2);
                }
            } catch (SQLiteException e4) {
                jW = 0;
                e2 = e4;
            }
        } finally {
            sQLiteDatabaseT.endTransaction();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00ca: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:44:0x00ca */
    public final Bundle h0(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        b();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = t().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        l().n.a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        c.d.b.a.e.d.a1 a1Var = (c.d.b.a.e.d.a1) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.a1.a) s9.x(c.d.b.a.e.d.a1.J(), cursorRawQuery.getBlob(0))).j());
                        h();
                        List<c.d.b.a.e.d.c1> listS = a1Var.s();
                        Bundle bundle = new Bundle();
                        for (c.d.b.a.e.d.c1 c1Var : listS) {
                            String strY = c1Var.y();
                            if (c1Var.J()) {
                                bundle.putDouble(strY, c1Var.K());
                            } else if (c1Var.H()) {
                                bundle.putFloat(strY, c1Var.I());
                            } else if (c1Var.C()) {
                                bundle.putString(strY, c1Var.D());
                            } else if (c1Var.F()) {
                                bundle.putLong(strY, c1Var.G());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e2) {
                        l().f.c("Failed to retrieve default event parameters. appId", s3.s(str), e2);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    l().f.b("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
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
            e = e4;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final void i0() {
        int iDelete;
        b();
        i();
        if (R()) {
            long jA = g().h.a();
            long jC = this.f9757a.n.c();
            if (Math.abs(jC - jA) > r.y.a(null).longValue()) {
                g().h.b(jC);
                b();
                i();
                if (!R() || (iDelete = t().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.f9757a.n.a()), String.valueOf(c.A())})) <= 0) {
                    return;
                }
                l().n.b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
    }

    public final long j0() {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = t().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                l().f.b("Error querying raw events", e2);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // c.d.b.a.f.b.k9
    public final boolean p() {
        return false;
    }

    public final void s() {
        i();
        t().setTransactionSuccessful();
    }

    public final SQLiteDatabase t() {
        b();
        try {
            return this.f9418d.getWritableDatabase();
        } catch (SQLiteException e2) {
            l().i.b("Error opening database", e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    public final String u() throws Throwable {
        Throwable th;
        Cursor cursorRawQuery;
        ?? T = t();
        try {
            try {
                cursorRawQuery = T.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e2) {
                    e = e2;
                    l().f.b("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (T != 0) {
                    T.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            T = 0;
            if (T != 0) {
                T.close();
            }
            throw th;
        }
    }

    public final long v(c.d.b.a.e.d.e1 e1Var) {
        b();
        i();
        b.v.c.f(e1Var.F1());
        byte[] bArrG = e1Var.g();
        long jT = h().t(bArrG);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", e1Var.F1());
        contentValues.put("metadata_fingerprint", Long.valueOf(jT));
        contentValues.put("metadata", bArrG);
        try {
            t().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jT;
        } catch (SQLiteException e2) {
            l().f.c("Error storing raw event metadata. appId", s3.s(e1Var.F1()), e2);
            throw e2;
        }
    }

    public final long w(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = t().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e2) {
                l().f.c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final f x(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        b.v.c.f(str);
        b();
        i();
        String[] strArr = {str};
        f fVar = new f();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseT = t();
                Cursor cursorQuery = sQLiteDatabaseT.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    l().i.b("Not updating daily counts, app is not known. appId", s3.s(str));
                    cursorQuery.close();
                    return fVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    fVar.f9391b = cursorQuery.getLong(1);
                    fVar.f9390a = cursorQuery.getLong(2);
                    fVar.f9392c = cursorQuery.getLong(3);
                    fVar.f9393d = cursorQuery.getLong(4);
                    fVar.f9394e = cursorQuery.getLong(5);
                }
                if (z) {
                    fVar.f9391b += j3;
                }
                if (z2) {
                    fVar.f9390a += j3;
                }
                if (z3) {
                    fVar.f9392c += j3;
                }
                if (z4) {
                    fVar.f9393d += j3;
                }
                if (z5) {
                    fVar.f9394e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(fVar.f9390a));
                contentValues.put("daily_events_count", Long.valueOf(fVar.f9391b));
                contentValues.put("daily_conversions_count", Long.valueOf(fVar.f9392c));
                contentValues.put("daily_error_events_count", Long.valueOf(fVar.f9393d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(fVar.f9394e));
                sQLiteDatabaseT.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return fVar;
            } catch (SQLiteException e2) {
                l().f.c("Error updating daily counts. appId", s3.s(str), e2);
                if (0 != 0) {
                    cursor.close();
                }
                return fVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final f y(long j2, String str, boolean z, boolean z2) {
        return x(j2, str, 1L, false, false, z, false, z2);
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0143: MOVE (r18 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:64:0x0143 */
    public final l z(String str, String str2) {
        Cursor cursorQuery;
        Cursor cursor;
        Cursor cursor2;
        Boolean boolValueOf;
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        i();
        Cursor cursor3 = null;
        try {
            try {
                cursorQuery = t().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        try {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        } catch (SQLiteException e2) {
                            e = e2;
                        }
                    }
                    cursor2 = cursorQuery;
                    try {
                        l lVar = new l(str, str2, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursor2.moveToNext()) {
                            l().f.b("Got multiple records for event aggregates, expected one. appId", s3.s(str));
                        }
                        cursor2.close();
                        return lVar;
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursorQuery = cursor2;
                    } catch (Throwable th) {
                        th = th;
                        cursor3 = cursor2;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursorQuery;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor3 = cursor;
            }
        } catch (SQLiteException e5) {
            e = e5;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
        }
        l().f.d("Error querying events. appId", s3.s(str), e().u(str2), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }
}
