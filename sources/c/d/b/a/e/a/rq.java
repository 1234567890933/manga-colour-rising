package c.d.b.a.e.a;

import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class rq implements f8<so> {
    public static final Integer b(Map<String, String> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = map.get(str);
            StringBuilder sb = new StringBuilder(str.length() + 39 + String.valueOf(str2).length());
            sb.append("Precache invalid numeric parameter '");
            sb.append(str);
            sb.append("': ");
            sb.append(str2);
            b.v.c.t1(sb.toString());
            return null;
        }
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(so soVar, Map map) {
        qq tqVar;
        so soVar2 = soVar;
        if (b.v.c.A1(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String strValueOf = String.valueOf(jSONObject);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 15);
            sb.append("Precache GMSG: ");
            sb.append(strValueOf);
            b.v.c.h1(sb.toString());
        }
        jq jqVar = c.d.b.a.a.v.u.B.z;
        if (map.containsKey("abort")) {
            if (jq.g(soVar2)) {
                return;
            }
            b.v.c.t1("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numB = b(map, "periodicReportIntervalMs");
        Integer numB2 = b(map, "exoPlayerRenderingIntervalMs");
        Integer numB3 = b(map, "exoPlayerIdleIntervalMs");
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strArr2[i] = jSONArray.getString(i);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    b.v.c.t1(str2.length() != 0 ? "Malformed demuxed URL list for precache: ".concat(str2) : new String("Malformed demuxed URL list for precache: "));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (jq.d(soVar2) != null) {
                b.v.c.t1("Precache task is already running.");
                return;
            }
            if (soVar2.j() == null) {
                b.v.c.t1("Precache requires a dependency provider.");
                return;
            }
            ro roVar = new ro((String) map.get("flags"));
            Integer numB4 = b(map, "player");
            if (numB4 == null) {
                numB4 = 0;
            }
            if (numB != null) {
                soVar2.r0(numB.intValue());
            }
            if (numB2 != null) {
                soVar2.y(numB2.intValue());
            }
            if (numB3 != null) {
                soVar2.R(numB3.intValue());
            }
            int iIntValue = numB4.intValue();
            cq cqVar = soVar2.j().f3150b;
            if (iIntValue > 0) {
                int i2 = yp.v;
                tqVar = i2 < roVar.g ? new yq(soVar2, roVar) : i2 < roVar.f7141b ? new wq(soVar2, roVar) : new uq(soVar2);
            } else {
                tqVar = new tq(soVar2);
            }
            new iq(soVar2, tqVar, str, strArr).b();
        } else {
            iq iqVarD = jq.d(soVar2);
            if (iqVarD == null) {
                b.v.c.t1("Precache must specify a source.");
                return;
            }
            tqVar = iqVarD.f5249c;
        }
        Integer numB5 = b(map, "minBufferMs");
        if (numB5 != null) {
            tqVar.l(numB5.intValue());
        }
        Integer numB6 = b(map, "maxBufferMs");
        if (numB6 != null) {
            tqVar.k(numB6.intValue());
        }
        Integer numB7 = b(map, "bufferForPlaybackMs");
        if (numB7 != null) {
            tqVar.m(numB7.intValue());
        }
        Integer numB8 = b(map, "bufferForPlaybackAfterRebufferMs");
        if (numB8 != null) {
            tqVar.n(numB8.intValue());
        }
    }
}
