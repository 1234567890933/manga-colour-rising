package b.u.a.f;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public class f extends e implements b.u.a.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f2116c;

    public f(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f2116c = sQLiteStatement;
    }

    public int a() {
        return this.f2116c.executeUpdateDelete();
    }
}
