package c.d.b.a.e.a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class su0 implements gj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uu0 f7362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xu0 f7363b;

    public su0(uu0 uu0Var, xu0 xu0Var) {
        this.f7362a = uu0Var;
        this.f7363b = xu0Var;
    }

    @Override // c.d.b.a.e.a.gj1
    public final Object a(Object obj) {
        uu0 uu0Var = this.f7362a;
        xu0 xu0Var = this.f7363b;
        Objects.requireNonNull(uu0Var);
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(xu0Var.f8441a));
        contentValues.put("gws_query_id", xu0Var.f8442b);
        contentValues.put("url", xu0Var.f8443c);
        contentValues.put("event_state", Integer.valueOf(xu0Var.f8444d - 1));
        ((SQLiteDatabase) obj).insert("offline_buffered_pings", null, contentValues);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        c.d.b.a.a.v.b.g0 g0VarB = c.d.b.a.a.v.b.g1.b(uu0Var.f7792b);
        if (g0VarB != null) {
            try {
                g0VarB.zzf(new c.d.b.a.c.b(uu0Var.f7792b));
            } catch (RemoteException e2) {
                b.v.c.O0("Failed to schedule offline ping sender.", e2);
            }
        }
        return null;
    }
}
