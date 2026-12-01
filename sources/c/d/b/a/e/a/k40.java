package c.d.b.a.e.a;

import android.os.Parcel;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class k40 extends uc2 implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<ms2> f5549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5550e;

    public k40(wf1 wf1Var, String str, mv0 mv0Var) {
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
        String string = null;
        this.f5548c = wf1Var == null ? null : wf1Var.V;
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
            try {
                string = wf1Var.u.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.f5547b = string != null ? string : str;
        this.f5549d = mv0Var.f6153a;
        this.f5550e = c.d.b.a.a.v.u.B.j.a() / 1000;
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        if (i == 1) {
            str = this.f5547b;
        } else {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                List<ms2> listG = g();
                parcel2.writeNoException();
                parcel2.writeTypedList(listG);
                return true;
            }
            str = this.f5548c;
        }
        parcel2.writeNoException();
        parcel2.writeString(str);
        return true;
    }

    @Override // c.d.b.a.e.a.x0
    public final String c() {
        return this.f5547b;
    }

    @Override // c.d.b.a.e.a.x0
    public final String d() {
        return this.f5548c;
    }

    @Override // c.d.b.a.e.a.x0
    public final List<ms2> g() {
        if (((Boolean) ct2.j.f.a(w2.O4)).booleanValue()) {
            return this.f5549d;
        }
        return null;
    }
}
