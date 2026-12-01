package b.u.a.f;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import androidx.work.impl.WorkDatabase_Impl;
import b.s.g;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c implements b.u.a.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.u.a.c.a f2108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2109e;
    public final Object f = new Object();
    public a g;
    public boolean h;

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.u.a.f.a[] f2110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b.u.a.c.a f2111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2112d;

        /* JADX INFO: renamed from: b.u.a.f.c$a$a, reason: collision with other inner class name */
        public class C0047a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b.u.a.c.a f2113a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b.u.a.f.a[] f2114b;

            public C0047a(b.u.a.c.a aVar, b.u.a.f.a[] aVarArr) {
                this.f2113a = aVar;
                this.f2114b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                b.u.a.c.a aVar = this.f2113a;
                b.u.a.f.a aVarC = a.c(this.f2114b, sQLiteDatabase);
                Objects.requireNonNull(aVar);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + aVarC.a());
                if (aVarC.f2103b.isOpen()) {
                    List<Pair<String, String>> attachedDbs = null;
                    try {
                        try {
                            attachedDbs = aVarC.f2103b.getAttachedDbs();
                        } catch (SQLiteException unused) {
                        }
                        try {
                            aVarC.f2103b.close();
                        } catch (IOException unused2) {
                        }
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<Pair<String, String>> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                aVar.a((String) it.next().second);
                            }
                        } else {
                            aVar.a(aVarC.a());
                        }
                    }
                }
            }
        }

        public a(Context context, String str, b.u.a.f.a[] aVarArr, b.u.a.c.a aVar) {
            super(context, str, null, aVar.f2097a, new C0047a(aVar, aVarArr));
            this.f2111c = aVar;
            this.f2110b = aVarArr;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x000e  */
        public static b.u.a.f.a c(b.u.a.f.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            b.u.a.f.a aVar = aVarArr[0];
            if (aVar == null) {
                aVarArr[0] = new b.u.a.f.a(sQLiteDatabase);
            } else {
                if (!(aVar.f2103b == sQLiteDatabase)) {
                    aVarArr[0] = new b.u.a.f.a(sQLiteDatabase);
                }
            }
            return aVarArr[0];
        }

        public b.u.a.f.a a(SQLiteDatabase sQLiteDatabase) {
            return c(this.f2110b, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f2110b[0] = null;
        }

        public synchronized b.u.a.b d() {
            this.f2112d = false;
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!this.f2112d) {
                return a(writableDatabase);
            }
            close();
            return d();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            b.u.a.c.a aVar = this.f2111c;
            c(this.f2110b, sQLiteDatabase);
            Objects.requireNonNull((g) aVar);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            b.u.a.c.a aVar = this.f2111c;
            b.u.a.f.a aVarC = c(this.f2110b, sQLiteDatabase);
            g gVar = (g) aVar;
            Objects.requireNonNull(gVar);
            Cursor cursorC = aVarC.c(new b.u.a.a("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"));
            try {
                boolean z = cursorC.moveToFirst() && cursorC.getInt(0) == 0;
                cursorC.close();
                gVar.f2046c.a(aVarC);
                if (!z) {
                    g.b bVarB = gVar.f2046c.b(aVarC);
                    if (!bVarB.f2048a) {
                        StringBuilder sbJ = c.a.a.a.a.j("Pre-packaged database has an invalid schema: ");
                        sbJ.append(bVarB.f2049b);
                        throw new IllegalStateException(sbJ.toString());
                    }
                }
                gVar.c(aVarC);
                WorkDatabase_Impl.a aVar2 = (WorkDatabase_Impl.a) gVar.f2046c;
                WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
                int i = WorkDatabase_Impl.s;
                List<b.s.f.b> list = workDatabase_Impl.g;
                if (list != null) {
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Objects.requireNonNull(WorkDatabase_Impl.this.g.get(i2));
                    }
                }
            } catch (Throwable th) {
                cursorC.close();
                throw th;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f2112d = true;
            ((g) this.f2111c).b(c(this.f2110b, sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f2112d) {
                return;
            }
            b.u.a.c.a aVar = this.f2111c;
            b.u.a.f.a aVarC = c(this.f2110b, sQLiteDatabase);
            g gVar = (g) aVar;
            Objects.requireNonNull(gVar);
            Cursor cursorC = aVarC.c(new b.u.a.a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
            try {
                boolean z = cursorC.moveToFirst() && cursorC.getInt(0) != 0;
                cursorC.close();
                if (z) {
                    Cursor cursorC2 = aVarC.c(new b.u.a.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                    try {
                        String string = cursorC2.moveToFirst() ? cursorC2.getString(0) : null;
                        cursorC2.close();
                        if (!"c103703e120ae8cc73c9248622f3cd1e".equals(string) && !"49f946663a8deb7054212b8adda248c6".equals(string)) {
                            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                        }
                    } catch (Throwable th) {
                        cursorC2.close();
                        throw th;
                    }
                } else {
                    g.b bVarB = gVar.f2046c.b(aVarC);
                    if (!bVarB.f2048a) {
                        StringBuilder sbJ = c.a.a.a.a.j("Pre-packaged database has an invalid schema: ");
                        sbJ.append(bVarB.f2049b);
                        throw new IllegalStateException(sbJ.toString());
                    }
                    Objects.requireNonNull((WorkDatabase_Impl.a) gVar.f2046c);
                    gVar.c(aVarC);
                }
                WorkDatabase_Impl.a aVar2 = (WorkDatabase_Impl.a) gVar.f2046c;
                WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
                int i = WorkDatabase_Impl.s;
                workDatabase_Impl.f2030a = aVarC;
                aVarC.f2103b.execSQL("PRAGMA foreign_keys = ON");
                b.s.e eVar = WorkDatabase_Impl.this.f2033d;
                synchronized (eVar) {
                    if (eVar.f) {
                        Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    } else {
                        aVarC.f2103b.execSQL("PRAGMA temp_store = MEMORY;");
                        aVarC.f2103b.execSQL("PRAGMA recursive_triggers='ON';");
                        aVarC.f2103b.execSQL("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                        eVar.d(aVarC);
                        eVar.g = new f(aVarC.f2103b.compileStatement("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 "));
                        eVar.f = true;
                    }
                }
                List<b.s.f.b> list = WorkDatabase_Impl.this.g;
                if (list != null) {
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        WorkDatabase_Impl.this.g.get(i2).a(aVarC);
                    }
                }
                gVar.f2045b = null;
            } catch (Throwable th2) {
                cursorC.close();
                throw th2;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f2112d = true;
            this.f2111c.b(c(this.f2110b, sQLiteDatabase), i, i2);
        }
    }

    public c(Context context, String str, b.u.a.c.a aVar, boolean z) {
        this.f2106b = context;
        this.f2107c = str;
        this.f2108d = aVar;
        this.f2109e = z;
    }

    public final a a() {
        a aVar;
        synchronized (this.f) {
            if (this.g == null) {
                b.u.a.f.a[] aVarArr = new b.u.a.f.a[1];
                if (this.f2107c == null || !this.f2109e) {
                    this.g = new a(this.f2106b, this.f2107c, aVarArr, this.f2108d);
                } else {
                    this.g = new a(this.f2106b, new File(this.f2106b.getNoBackupFilesDir(), this.f2107c).getAbsolutePath(), aVarArr, this.f2108d);
                }
                this.g.setWriteAheadLoggingEnabled(this.h);
            }
            aVar = this.g;
        }
        return aVar;
    }

    @Override // b.u.a.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // b.u.a.c
    public b.u.a.b e() {
        return a().d();
    }

    @Override // b.u.a.c
    public String getDatabaseName() {
        return this.f2107c;
    }

    @Override // b.u.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.f) {
            a aVar = this.g;
            if (aVar != null) {
                aVar.setWriteAheadLoggingEnabled(z);
            }
            this.h = z;
        }
    }
}
