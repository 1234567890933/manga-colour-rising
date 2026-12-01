package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class in1 extends dn1 {
    public in1(wm1 wm1Var, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(wm1Var, hashSet, jSONObject, j);
    }

    @Override // c.d.b.a.e.a.en1
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        bm1 bm1Var;
        if (!TextUtils.isEmpty(str) && (bm1Var = bm1.f3751c) != null) {
            for (ql1 ql1Var : bm1Var.a()) {
                if (this.f4150c.contains(ql1Var.g)) {
                    pm1 pm1Var = ql1Var.f6910d;
                    if (this.f4152e >= pm1Var.f6709b) {
                        pm1Var.f6710c = 2;
                        hm1.a(pm1Var.c(), "setNativeViewHierarchy", str);
                    }
                }
            }
        }
        fn1 fn1Var = this.f4379a;
        if (fn1Var != null) {
            fn1Var.f4602d = null;
            fn1Var.b();
        }
    }

    @Override // android.os.AsyncTask
    public final String doInBackground(Object[] objArr) {
        if (tm1.e(this.f4151d, this.f4380b.f8191a)) {
            return null;
        }
        wm1 wm1Var = this.f4380b;
        JSONObject jSONObject = this.f4151d;
        wm1Var.f8191a = jSONObject;
        return jSONObject.toString();
    }
}
