package b.a0.y.t;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class b extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a0.y.l f606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f607d;

    public b(b.a0.y.l lVar, String str) {
        this.f606c = lVar;
        this.f607d = str;
    }

    @Override // b.a0.y.t.d
    public void c() {
        WorkDatabase workDatabase = this.f606c.f467c;
        workDatabase.c();
        try {
            Iterator it = ((ArrayList) ((b.a0.y.s.r) workDatabase.q()).h(this.f607d)).iterator();
            while (it.hasNext()) {
                a(this.f606c, (String) it.next());
            }
            workDatabase.k();
            workDatabase.g();
            b(this.f606c);
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
