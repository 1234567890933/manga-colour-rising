package c.d.b.a.a;

import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.ms2;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f2977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<i> f2978b = new ArrayList();

    public p(x0 x0Var) {
        this.f2977a = x0Var;
        if (!((Boolean) ct2.j.f.a(w2.O4)).booleanValue() || x0Var == null) {
            return;
        }
        try {
            List<ms2> listG = x0Var.g();
            if (listG != null) {
                Iterator<ms2> it = listG.iterator();
                while (it.hasNext()) {
                    ms2 next = it.next();
                    i iVar = next != null ? new i(next) : null;
                    if (iVar != null) {
                        this.f2978b.add(iVar);
                    }
                }
            }
        } catch (RemoteException e2) {
            b.v.c.p1("Could not forward getAdapterResponseInfo to ResponseInfo.", e2);
        }
    }

    @RecentlyNonNull
    public final JSONObject a() throws JSONException {
        String strD;
        JSONObject jSONObject = new JSONObject();
        String strC = null;
        try {
            x0 x0Var = this.f2977a;
            strD = x0Var != null ? x0Var.d() : null;
        } catch (RemoteException e2) {
            b.v.c.p1("Could not forward getResponseId to ResponseInfo.", e2);
        }
        if (strD == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", strD);
        }
        try {
            x0 x0Var2 = this.f2977a;
            if (x0Var2 != null) {
                strC = x0Var2.c();
            }
        } catch (RemoteException e3) {
            b.v.c.p1("Could not forward getMediationAdapterClassName to ResponseInfo.", e3);
        }
        if (strC == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", strC);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<i> it = this.f2978b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        return jSONObject;
    }

    @RecentlyNonNull
    public String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
