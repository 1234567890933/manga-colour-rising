package c.d.b.a.f.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class o3 extends c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r3 f9636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9637d;

    public o3(w4 w4Var) {
        super(w4Var);
        this.f9636c = new r3(this, this.f9757a.f9794a, "google_app_measurement_local.db");
    }

    public static long w(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j = cursorQuery.getLong(0);
            cursorQuery.close();
            return j;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final SQLiteDatabase A() {
        if (this.f9637d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f9636c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f9637d = true;
        return null;
    }

    @Override // c.d.b.a.f.b.c5
    public final boolean v() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x010e A[PHI: r6 r9
      0x010e: PHI (r6v3 int) = (r6v1 int), (r6v4 int) binds: [B:74:0x010c, B:67:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r9v6 android.database.sqlite.SQLiteDatabase) = (r9v5 android.database.sqlite.SQLiteDatabase), (r9v7 android.database.sqlite.SQLiteDatabase) binds: [B:74:0x010c, B:67:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0119  */
    /* JADX WARN: Code duplicated, block: B:80:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean x(int i, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseA;
        ?? r2;
        b();
        ?? r3 = 0;
        if (this.f9637d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            ?? r7 = 0;
             = 0;
            r7 = 0;
            ?? r8 = 0;
            ?? r9 = 0;
            r7 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseA = A();
                try {
                    if (sQLiteDatabaseA == null) {
                        this.f9637d = true;
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.close();
                        }
                        return r3;
                    }
                    sQLiteDatabaseA.beginTransaction();
                    long j = 0;
                    ?? RawQuery = sQLiteDatabaseA.rawQuery("select count(1) from messages", null);
                    if (RawQuery != 0) {
                        try {
                            if (RawQuery.moveToFirst()) {
                                j = RawQuery.getLong(r3);
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            r9 = RawQuery;
                            SystemClock.sleep(i3);
                            i3 += 20;
                            if (r9 != 0) {
                                r9.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.close();
                            }
                            i2++;
                            r3 = 0;
                        } catch (SQLiteFullException e2) {
                            e = e2;
                            r7 = RawQuery;
                            try {
                                l().f.b("Error writing entry; local database full", e);
                                this.f9637d = true;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                if (sQLiteDatabaseA != null) {
                                    sQLiteDatabaseA.close();
                                }
                                i2++;
                                r3 = 0;
                            } catch (Throwable th) {
                                th = th;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                if (sQLiteDatabaseA != null) {
                                    sQLiteDatabaseA.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            r8 = RawQuery;
                            r2 = r8;
                            sQLiteDatabase = sQLiteDatabaseA;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabaseA = sQLiteDatabase;
                                    r7 = r2;
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                        sQLiteDatabaseA.close();
                                    }
                                    throw th;
                                }
                            }
                            l().f.b("Error writing entry to local database", e);
                            this.f9637d = true;
                            if (r2 != 0) {
                                r2.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i2++;
                            r3 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            r7 = RawQuery;
                            if (r7 != 0) {
                                r7.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.close();
                            }
                            throw th;
                        }
                    }
                    if (j >= 100000) {
                        l().f.a("Data loss, local db full");
                        long j2 = (100000 - j) + 1;
                        String[] strArr = new String[1];
                        strArr[r3] = Long.toString(j2);
                        long jDelete = sQLiteDatabaseA.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                        if (jDelete != j2) {
                            l().f.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                        }
                    }
                    sQLiteDatabaseA.insertOrThrow("messages", null, contentValues);
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    sQLiteDatabaseA.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                } catch (SQLiteFullException e4) {
                    e = e4;
                } catch (SQLiteException e5) {
                    e = e5;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                sQLiteDatabaseA = null;
            } catch (SQLiteFullException e6) {
                e = e6;
                sQLiteDatabaseA = null;
            } catch (SQLiteException e7) {
                e = e7;
                r2 = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseA = null;
            }
        }
        l().n.a("Failed to write entry to local database");
        return false;
    }

    public final void y() {
        b();
        try {
            int iDelete = A().delete("messages", null, null) + 0;
            if (iDelete > 0) {
                l().n.b("Reset local analytics data. records", Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e2) {
            l().f.b("Error resetting local analytics data. error", e2);
        }
    }

    public final boolean z() {
        b();
        if (this.f9637d || !this.f9757a.f9794a.getDatabasePath("google_app_measurement_local.db").exists()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase sQLiteDatabaseA = A();
                if (sQLiteDatabaseA == null) {
                    this.f9637d = true;
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.close();
                    }
                    return false;
                }
                sQLiteDatabaseA.beginTransaction();
                sQLiteDatabaseA.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                sQLiteDatabaseA.setTransactionSuccessful();
                sQLiteDatabaseA.endTransaction();
                sQLiteDatabaseA.close();
                return true;
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i);
                i += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteFullException e2) {
                l().f.b("Error deleting app launch break from local database", e2);
                this.f9637d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e3) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                l().f.b("Error deleting app launch break from local database", e3);
                this.f9637d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        l().i.a("Error deleting app launch break from local database in reasonable time");
        return false;
    }
}
