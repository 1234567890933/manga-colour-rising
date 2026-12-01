package b.a0.y.t;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class a extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a0.y.l f604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f605d;

    public a(b.a0.y.l lVar, UUID uuid) {
        this.f604c = lVar;
        this.f605d = uuid;
    }

    @Override // b.a0.y.t.d
    public void c() {
        WorkDatabase workDatabase = this.f604c.f467c;
        workDatabase.c();
        try {
            a(this.f604c, this.f605d.toString());
            workDatabase.k();
            workDatabase.g();
            b(this.f604c);
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
