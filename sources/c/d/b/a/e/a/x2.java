package c.d.b.a.e.a;

import android.content.Context;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8281a = b4.f3628b.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f8282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8284d;

    /* JADX WARN: Multi-variable type inference failed */
    public x2(Context context, String str) {
        this.f8283c = context;
        this.f8284d = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f8282b = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        linkedHashMap.put("device", c.d.b.a.a.v.b.g1.J());
        linkedHashMap.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        c.d.b.a.a.v.b.g1 g1Var2 = uVar.f3184c;
        linkedHashMap.put("is_lite_sdk", true != c.d.b.a.a.v.b.g1.e(context) ? "0" : "1");
        fi fiVar = uVar.n;
        Objects.requireNonNull(fiVar);
        ct1 ct1VarD = zm.f8791a.d(new di(fiVar, context));
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((ci) ct1VarD.get()).j));
            linkedHashMap.put("network_fine", Integer.toString(((ci) ct1VarD.get()).k));
        } catch (Exception e2) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "CsiConfiguration.CsiConfiguration");
        }
    }
}
