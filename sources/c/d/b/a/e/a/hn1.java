package c.d.b.a.e.a;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hn1 extends dn1 {
    public hn1(wm1 wm1Var, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(wm1Var, hashSet, jSONObject, j);
    }

    @Override // c.d.b.a.e.a.en1
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        b(str);
        fn1 fn1Var = this.f4379a;
        if (fn1Var != null) {
            fn1Var.f4602d = null;
            fn1Var.b();
        }
    }

    public final void b(String str) {
        bm1 bm1Var = bm1.f3751c;
        if (bm1Var != null) {
            for (ql1 ql1Var : bm1Var.a()) {
                if (this.f4150c.contains(ql1Var.g)) {
                    pm1 pm1Var = ql1Var.f6910d;
                    if (this.f4152e >= pm1Var.f6709b && pm1Var.f6710c != 3) {
                        pm1Var.f6710c = 3;
                        hm1.a(pm1Var.c(), "setNativeViewHierarchy", str);
                    }
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ String doInBackground(Object[] objArr) {
        return this.f4151d.toString();
    }

    @Override // c.d.b.a.e.a.dn1, c.d.b.a.e.a.en1, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(String str) {
        String str2 = str;
        b(str2);
        super.onPostExecute(str2);
    }
}
