package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class s8 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7225a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public final Map<String, r8> f7226b = new HashMap();

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        String strConcat;
        String str = map.get("id");
        String str2 = map.get("fail");
        String str3 = map.get("fail_reason");
        String str4 = map.get("fail_stack");
        String str5 = map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        if (TextUtils.isEmpty(str4)) {
            strConcat = "";
        } else {
            String strValueOf = String.valueOf(str4);
            strConcat = strValueOf.length() != 0 ? "\n".concat(strValueOf) : new String("\n");
        }
        synchronized (this.f7225a) {
            r8 r8VarRemove = this.f7226b.remove(str);
            if (r8VarRemove == null) {
                String strValueOf2 = String.valueOf(str);
                b.v.c.t1(strValueOf2.length() != 0 ? "Received result for unexpected method invocation: ".concat(strValueOf2) : new String("Received result for unexpected method invocation: "));
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                String strValueOf3 = String.valueOf(str3);
                String strValueOf4 = String.valueOf(strConcat);
                r8VarRemove.t(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3));
            } else {
                if (str5 == null) {
                    r8VarRemove.u(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (b.v.c.a1()) {
                        String strValueOf5 = String.valueOf(jSONObject.toString(2));
                        b.v.c.w0(strValueOf5.length() != 0 ? "Result GMSG: ".concat(strValueOf5) : new String("Result GMSG: "));
                    }
                    r8VarRemove.u(jSONObject);
                } catch (JSONException e2) {
                    r8VarRemove.t(e2.getMessage());
                }
            }
        }
    }

    public final void b(String str, r8 r8Var) {
        synchronized (this.f7225a) {
            this.f7226b.put(str, r8Var);
        }
    }
}
