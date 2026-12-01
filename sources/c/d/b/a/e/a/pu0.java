package c.d.b.a.e.a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pu0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteDatabase f6759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sm f6761d;

    public pu0(SQLiteDatabase sQLiteDatabase, String str, sm smVar) {
        this.f6759b = sQLiteDatabase;
        this.f6760c = str;
        this.f6761d = smVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase = this.f6759b;
        String str = this.f6760c;
        sm smVar = this.f6761d;
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_state", (Integer) 1);
        sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str});
        uu0.f(sQLiteDatabase, smVar);
    }
}
