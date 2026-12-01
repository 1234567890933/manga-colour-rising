package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sw implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CookieManager f7366a;

    public sw(Context context) {
        this.f7366a = c.d.b.a.a.v.u.B.f3186e.k(context);
    }

    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        if (this.f7366a == null) {
            return;
        }
        if (map.get("clear") == null) {
            String str = map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f7366a.setCookie((String) ct2.j.f.a(w2.v0), str);
            return;
        }
        String str2 = (String) ct2.j.f.a(w2.v0);
        String cookie = this.f7366a.getCookie(str2);
        if (cookie == null) {
            return;
        }
        bq1 bq1VarA = bq1.a(new rp1(';'));
        xp1 xp1Var = new xp1(bq1VarA.f3776a, bq1VarA, cookie);
        ArrayList arrayList = new ArrayList();
        while (xp1Var.hasNext()) {
            arrayList.add((String) xp1Var.next());
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        for (int i = 0; i < listUnmodifiableList.size(); i++) {
            CookieManager cookieManager = this.f7366a;
            aq1 aq1Var = (aq1) ((zp1) bq1.a(new rp1('=')).b((String) listUnmodifiableList.get(i))).iterator();
            if (!aq1Var.hasNext()) {
                StringBuilder sb = new StringBuilder(91);
                sb.append("position (0) must be less than the number of elements that remained (");
                sb.append(0);
                sb.append(")");
                throw new IndexOutOfBoundsException(sb.toString());
            }
            String strValueOf = String.valueOf((String) aq1Var.next());
            String strValueOf2 = String.valueOf((String) ct2.j.f.a(w2.m0));
            cookieManager.setCookie(str2, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        }
    }
}
