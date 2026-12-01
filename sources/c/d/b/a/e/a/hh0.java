package c.d.b.a.e.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sg0 f4997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ga2 f4998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final tm f4999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.d.b.a.a.v.c f5000e;
    public final yn2 f;
    public final Executor g;
    public final b5 h;
    public final ai0 i;
    public final ScheduledExecutorService j;

    public hh0(Context context, sg0 sg0Var, ga2 ga2Var, tm tmVar, c.d.b.a.a.v.c cVar, yn2 yn2Var, Executor executor, mg1 mg1Var, ai0 ai0Var, ScheduledExecutorService scheduledExecutorService) {
        this.f4996a = context;
        this.f4997b = sg0Var;
        this.f4998c = ga2Var;
        this.f4999d = tmVar;
        this.f5000e = cVar;
        this.f = yn2Var;
        this.g = executor;
        this.h = mg1Var.i;
        this.i = ai0Var;
        this.j = scheduledExecutorService;
    }

    public static Integer c(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static ct1 d(boolean z, final ct1 ct1Var) {
        return z ? hu0.s(ct1Var, new is1(ct1Var) { // from class: c.d.b.a.e.a.fh0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ct1 f4557a;

            {
                this.f4557a = ct1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                return obj != null ? this.f4557a : new xs1(new yy0(1, "Retrieve required value in native ad response failed."));
            }
        }, zm.f) : hu0.q(ct1Var, Exception.class, new eh0(), zm.f);
    }

    public static final m1 e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new m1(strOptString, strOptString2);
    }

    public final ct1<List<y4>> a(JSONArray jSONArray, boolean z, boolean z2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return hu0.a(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        for (int i = 0; i < length; i++) {
            arrayList.add(b(jSONArray.optJSONObject(i), z));
        }
        fq1<Object> fq1Var = kq1.f5701c;
        return hu0.t(new js1(kq1.s(arrayList)), zg0.f8750a, this.g);
    }

    public final ct1<y4> b(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return hu0.a(null);
        }
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            return hu0.a(null);
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z) {
            return hu0.a(new y4(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2));
        }
        sg0 sg0Var = this.f4997b;
        Objects.requireNonNull(sg0Var.f7276a);
        dn dnVar = new dn();
        c.d.b.a.a.v.b.d0.f3053a.b(new c.d.b.a.a.v.b.c0(strOptString, null, dnVar));
        return d(jSONObject.optBoolean("require"), hu0.t(hu0.t(dnVar, new rg0(sg0Var, dOptDouble, zOptBoolean), sg0Var.f7278c), new tp1(strOptString, dOptDouble, iOptInt, iOptInt2) { // from class: c.d.b.a.e.a.ah0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f3484a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final double f3485b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f3486c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f3487d;

            {
                this.f3484a = strOptString;
                this.f3485b = dOptDouble;
                this.f3486c = iOptInt;
                this.f3487d = iOptInt2;
            }

            @Override // c.d.b.a.e.a.tp1
            public final Object a(Object obj) {
                String str = this.f3484a;
                return new y4(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(str), this.f3485b, this.f3486c, this.f3487d);
            }
        }, this.g));
    }
}
