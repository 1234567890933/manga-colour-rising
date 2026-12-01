package b.u.a.f;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
public class e implements b.u.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteProgram f2115b;

    public e(SQLiteProgram sQLiteProgram) {
        this.f2115b = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2115b.close();
    }
}
