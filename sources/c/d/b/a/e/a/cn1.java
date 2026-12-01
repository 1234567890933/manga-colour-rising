package c.d.b.a.e.a;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class cn1 implements jm1 {
    public static final cn1 g = new cn1();
    public static final Handler h = new Handler(Looper.getMainLooper());
    public static Handler i = null;
    public static final Runnable j = new ym1();
    public static final Runnable k = new zm1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3942b;
    public long f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<bn1> f3941a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vm1 f3944d = new vm1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mm1 f3943c = new mm1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wm1 f3945e = new wm1(new fn1());

    public final void a(View view, km1 km1Var, JSONObject jSONObject) {
        Object obj;
        if (wh1.t0(view) == null) {
            vm1 vm1Var = this.f3944d;
            char c2 = vm1Var.f7977d.contains(view) ? (char) 1 : vm1Var.h ? (char) 2 : (char) 3;
            if (c2 == 3) {
                return;
            }
            JSONObject jSONObjectC = km1Var.c(view);
            tm1.c(jSONObject, jSONObjectC);
            vm1 vm1Var2 = this.f3944d;
            if (vm1Var2.f7974a.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) vm1Var2.f7974a.get(view);
                if (obj2 != null) {
                    vm1Var2.f7974a.remove(view);
                }
                obj = obj2;
            }
            if (obj != null) {
                try {
                    jSONObjectC.put("adSessionId", obj);
                } catch (JSONException e2) {
                    wh1.V("Error with setting ad session id", e2);
                }
                this.f3944d.h = true;
            } else {
                vm1 vm1Var3 = this.f3944d;
                um1 um1Var = vm1Var3.f7975b.get(view);
                if (um1Var != null) {
                    vm1Var3.f7975b.remove(view);
                }
                if (um1Var != null) {
                    em1 em1Var = um1Var.f7739a;
                    JSONArray jSONArray = new JSONArray();
                    ArrayList<String> arrayList = um1Var.f7740b;
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        jSONArray.put(arrayList.get(i2));
                    }
                    try {
                        jSONObjectC.put("isFriendlyObstructionFor", jSONArray);
                        jSONObjectC.put("friendlyObstructionClass", em1Var.f4367b);
                        jSONObjectC.put("friendlyObstructionPurpose", em1Var.f4368c);
                        jSONObjectC.put("friendlyObstructionReason", em1Var.f4369d);
                    } catch (JSONException e3) {
                        wh1.V("Error with setting friendly obstruction", e3);
                    }
                }
                km1Var.a(view, jSONObjectC, this, c2 == 1);
            }
            this.f3942b++;
        }
    }

    public final void b() {
        if (i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            i = handler;
            handler.post(j);
            i.postDelayed(k, 200L);
        }
    }
}
