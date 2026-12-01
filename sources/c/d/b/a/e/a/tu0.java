package c.d.b.a.e.a;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class tu0 implements us1<SQLiteDatabase> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj1 f7572a;

    public tu0(gj1 gj1Var) {
        this.f7572a = gj1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        String strValueOf = String.valueOf(th.getMessage());
        b.v.c.n1(strValueOf.length() != 0 ? "Failed to get offline buffered ping database: ".concat(strValueOf) : new String("Failed to get offline buffered ping database: "));
    }

    @Override // c.d.b.a.e.a.us1
    public final /* bridge */ /* synthetic */ void b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f7572a.a(sQLiteDatabase);
        } catch (Exception e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            b.v.c.n1(strValueOf.length() != 0 ? "Error executing function on offline buffered ping database: ".concat(strValueOf) : new String("Error executing function on offline buffered ping database: "));
        }
    }
}
