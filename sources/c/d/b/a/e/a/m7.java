package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m7 implements f8<ir> {
    @Override // c.d.b.a.e.a.f8
    public final void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        String str = (String) map.get("action");
        if (!"tick".equals(str)) {
            if ("experiment".equals(str)) {
                String str2 = (String) map.get("value");
                if (TextUtils.isEmpty(str2)) {
                    b.v.c.t1("No value given for CSI experiment.");
                    return;
                } else {
                    irVar2.l().f4914b.c("e", str2);
                    return;
                }
            }
            if ("extra".equals(str)) {
                String str3 = (String) map.get("name");
                String str4 = (String) map.get("value");
                if (TextUtils.isEmpty(str4)) {
                    b.v.c.t1("No value given for CSI extra.");
                    return;
                } else if (TextUtils.isEmpty(str3)) {
                    b.v.c.t1("No name given for CSI extra.");
                    return;
                } else {
                    irVar2.l().f4914b.c(str3, str4);
                    return;
                }
            }
            return;
        }
        String str5 = (String) map.get("label");
        String str6 = (String) map.get("start_label");
        String str7 = (String) map.get("timestamp");
        if (TextUtils.isEmpty(str5)) {
            b.v.c.t1("No label given for CSI tick.");
            return;
        }
        if (TextUtils.isEmpty(str7)) {
            b.v.c.t1("No timestamp given for CSI tick.");
            return;
        }
        try {
            long j = Long.parseLong(str7);
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            long jA = (j - uVar.j.a()) + uVar.j.c();
            if (true == TextUtils.isEmpty(str6)) {
                str6 = "native:view_load";
            }
            h3 h3VarL = irVar2.l();
            j3 j3Var = h3VarL.f4914b;
            g3 g3Var = h3VarL.f4913a.get(str6);
            String[] strArr = {str5};
            if (g3Var != null) {
                j3Var.a(g3Var, jA, strArr);
            }
            h3VarL.f4913a.put(str5, new g3(jA, null, null));
        } catch (NumberFormatException e2) {
            b.v.c.w1("Malformed timestamp for CSI tick.", e2);
        }
    }
}
