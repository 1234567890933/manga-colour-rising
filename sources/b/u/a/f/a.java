package b.u.a.f;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.u.a.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f2102c = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteDatabase f2103b;

    /* JADX INFO: renamed from: b.u.a.f.a$a, reason: collision with other inner class name */
    public class C0046a implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b.u.a.e f2104a;

        public C0046a(a aVar, b.u.a.e eVar) {
            this.f2104a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f2104a.c(new e(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this.f2103b = sQLiteDatabase;
    }

    public String a() {
        return this.f2103b.getPath();
    }

    public Cursor c(b.u.a.e eVar) {
        return this.f2103b.rawQueryWithFactory(new C0046a(this, eVar), eVar.a(), f2102c, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2103b.close();
    }

    public Cursor d(String str) {
        return c(new b.u.a.a(str));
    }
}
