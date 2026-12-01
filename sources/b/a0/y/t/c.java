package b.a0.y.t;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a0.y.l f608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f610e;

    public c(b.a0.y.l lVar, String str, boolean z) {
        this.f608c = lVar;
        this.f609d = str;
        this.f610e = z;
    }

    @Override // b.a0.y.t.d
    public void c() {
        WorkDatabase workDatabase = this.f608c.f467c;
        workDatabase.c();
        try {
            Iterator it = ((ArrayList) ((b.a0.y.s.r) workDatabase.q()).g(this.f609d)).iterator();
            while (it.hasNext()) {
                a(this.f608c, (String) it.next());
            }
            workDatabase.k();
            workDatabase.g();
            if (this.f610e) {
                b(this.f608c);
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
