package c.d.b.a.e.a;

import android.os.RemoteException;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class n11 extends we {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ue f6175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dn<JSONObject> f6176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f6177e;

    @GuardedBy("this")
    public boolean f;

    public n11(String str, ue ueVar, dn<JSONObject> dnVar) {
        JSONObject jSONObject = new JSONObject();
        this.f6177e = jSONObject;
        this.f = false;
        this.f6176d = dnVar;
        this.f6174b = str;
        this.f6175c = ueVar;
        try {
            jSONObject.put("adapter_version", ueVar.d().toString());
            jSONObject.put("sdk_version", ueVar.g().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    public final synchronized void E(String str) {
        if (this.f) {
            return;
        }
        try {
            this.f6177e.put("signal_error", str);
        } catch (JSONException unused) {
        }
        this.f6176d.a(this.f6177e);
        this.f = true;
    }
}
