package c.d.b.a.e.a;

import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ut0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qt0 f7784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f7785b;

    public ut0(qt0 qt0Var, dt1 dt1Var) {
        this.f7784a = qt0Var;
        this.f7785b = dt1Var;
    }

    public final void a(gj1<SQLiteDatabase, Void> gj1Var) {
        dt1 dt1Var = this.f7785b;
        final qt0 qt0Var = this.f7784a;
        ct1 ct1VarD = dt1Var.d(new Callable(qt0Var) { // from class: c.d.b.a.e.a.st0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final qt0 f7358a;

            {
                this.f7358a = qt0Var;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7358a.getWritableDatabase();
            }
        });
        tt0 tt0Var = new tt0(gj1Var);
        ct1VarD.d(new vs1(ct1VarD, tt0Var), this.f7785b);
    }
}
