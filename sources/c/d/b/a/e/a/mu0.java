package c.d.b.a.e.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class mu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yn2 f6148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ut0 f6150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final tm f6151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6152e;
    public final mk1 f;
    public final c.d.b.a.a.v.b.v0 g = c.d.b.a.a.v.u.B.g.e();

    public mu0(Context context, tm tmVar, yn2 yn2Var, ut0 ut0Var, String str, mk1 mk1Var) {
        this.f6149b = context;
        this.f6151d = tmVar;
        this.f6148a = yn2Var;
        this.f6150c = ut0Var;
        this.f6152e = str;
        this.f = mk1Var;
    }

    public static final void a(SQLiteDatabase sQLiteDatabase, ArrayList<eq2> arrayList) {
        int size = arrayList.size();
        long jX = 0;
        for (int i = 0; i < size; i++) {
            eq2 eq2Var = arrayList.get(i);
            if (eq2Var.y() == kp2.ENUM_TRUE && eq2Var.x() > jX) {
                jX = eq2Var.x();
            }
        }
        if (jX != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", Long.valueOf(jX));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
        }
    }
}
