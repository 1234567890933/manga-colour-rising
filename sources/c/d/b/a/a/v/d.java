package c.d.b.a.a.v;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.e.a.oh;
import c.d.b.a.e.a.yj;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yj f3153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oh f3154d = new oh(false, Collections.emptyList());

    public d(Context context, yj yjVar) {
        this.f3151a = context;
        this.f3153c = yjVar;
    }

    public final boolean a() {
        return !c() || this.f3152b;
    }

    public final void b(String str) {
        List<String> list;
        if (c()) {
            if (str == null) {
                str = "";
            }
            yj yjVar = this.f3153c;
            if (yjVar != null) {
                yjVar.a(str, null, 3);
                return;
            }
            oh ohVar = this.f3154d;
            if (!ohVar.f6481b || (list = ohVar.f6482c) == null) {
                return;
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                    g1 g1Var = u.B.f3184c;
                    g1.j(this.f3151a, "", strReplace);
                }
            }
        }
    }

    public final boolean c() {
        yj yjVar = this.f3153c;
        return (yjVar != null && yjVar.zza().g) || this.f3154d.f6481b;
    }
}
