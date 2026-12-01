package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pw implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f6768b = c.d.b.a.a.v.u.B.g.e();

    public pw(Context context) {
        this.f6767a = context;
    }

    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        if (map.isEmpty()) {
            return;
        }
        String str = map.get("gad_idless");
        if (str != null) {
            boolean z = Boolean.parseBoolean(str);
            map.remove("gad_idless");
            o2<Boolean> o2Var = w2.k0;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                this.f6768b.k0(z);
                if (((Boolean) ct2Var.f.a(w2.I3)).booleanValue() && z) {
                    this.f6767a.deleteDatabase("OfflineUpload.db");
                }
            }
        }
        final Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        if (((Boolean) ct2.j.f.a(w2.g0)).booleanValue()) {
            c.d.b.a.a.v.u.B.x.d("setConsent", new xk(bundle) { // from class: c.d.b.a.e.a.hk

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Bundle f5017a;

                {
                    this.f5017a = bundle;
                }

                @Override // c.d.b.a.e.a.xk
                public final void a(ys ysVar) {
                    ysVar.U0(this.f5017a);
                }
            });
        }
    }
}
