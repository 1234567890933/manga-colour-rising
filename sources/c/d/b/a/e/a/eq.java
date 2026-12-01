package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class eq implements f8<so> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4393a;

    public static int b(Context context, Map<String, String> map, String str, int i) {
        String str2 = map.get(str);
        if (str2 == null) {
            return i;
        }
        try {
            im imVar = ct2.j.f3976a;
            return im.d(context.getResources().getDisplayMetrics(), Integer.parseInt(str2));
        } catch (NumberFormatException unused) {
            StringBuilder sb = new StringBuilder(str.length() + 34 + str2.length());
            sb.append("Could not parse ");
            sb.append(str);
            sb.append(" in a video GMSG: ");
            sb.append(str2);
            b.v.c.t1(sb.toString());
            return i;
        }
    }

    public static void c(io ioVar, Map<String, String> map) {
        String str = map.get("minBufferMs");
        String str2 = map.get("maxBufferMs");
        String str3 = map.get("bufferForPlaybackMs");
        String str4 = map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                ioVar.g.x(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                b.v.c.t1(String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2));
                return;
            }
        }
        if (str2 != null) {
            ioVar.g.y(Integer.parseInt(str2));
        }
        if (str3 != null) {
            ioVar.g.z(Integer.parseInt(str3));
        }
        if (str4 != null) {
            ioVar.g.A(Integer.parseInt(str4));
        }
        if (str5 != null) {
            ioVar.g.B(Integer.parseInt(str5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:231:0x0440 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x0443  */
    /* JADX WARN: Code duplicated, block: B:240:0x0465  */
    /* JADX WARN: Code duplicated, block: B:252:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    @Override // c.d.b.a.e.a.f8
    public final void a(so soVar, Map map) {
        int iV;
        int iMin;
        int iB;
        boolean zBooleanValue;
        int iS;
        int i;
        io ioVar;
        boolean z;
        int i2;
        so soVar2 = soVar;
        String str = (String) map.get("action");
        if (str == null) {
            b.v.c.t1("Action missing from video GMSG.");
            return;
        }
        if (b.v.c.A1(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String string = jSONObject.toString();
            StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
            sb.append("Video GMSG: ");
            sb.append(str);
            sb.append(" ");
            sb.append(string);
            b.v.c.h1(sb.toString());
        }
        if ("background".equals(str)) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                b.v.c.t1("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                soVar2.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                b.v.c.t1("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if ("playerBackground".equals(str)) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                b.v.c.t1("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                soVar2.b0(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                b.v.c.t1("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if ("decoderProps".equals(str)) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                b.v.c.t1("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put("error", "missingMimeTypes");
                soVar2.c("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            for (String str5 : str4.split(",")) {
                map3.put(str5, c.d.b.a.a.v.b.r0.a(str5.trim()));
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            soVar2.c("onVideoEvent", map4);
            return;
        }
        jo joVarD = soVar2.d();
        if (joVarD == null) {
            b.v.c.t1("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = "new".equals(str);
        boolean zEquals2 = "position".equals(str);
        if (zEquals || zEquals2) {
            Context context = soVar2.getContext();
            int iB2 = b(context, map, "x", 0);
            int iB3 = b(context, map, "y", 0);
            int iB4 = b(context, map, "w", -1);
            o2<Boolean> o2Var = w2.R1;
            ct2 ct2Var = ct2.j;
            try {
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    if (iB4 == -1) {
                        iMin = soVar2.v();
                    } else {
                        iV = soVar2.v();
                    }
                    iB = b(context, map, "h", -1);
                    zBooleanValue = ((Boolean) ct2Var.f.a(o2Var)).booleanValue();
                    iS = soVar2.s();
                    if (zBooleanValue) {
                        if (iB != -1) {
                        }
                        i = Integer.parseInt((String) map.get("player"));
                        boolean z2 = Boolean.parseBoolean((String) map.get("spherical"));
                        if (zEquals || joVarD.a() != null) {
                            b.v.c.e("The underlay may only be modified from the UI thread.");
                            ioVar = joVarD.f5457d;
                            if (ioVar != null) {
                                ioVar.k(iB2, iB3, iMin, iS);
                                return;
                            }
                            return;
                        }
                        ro roVar = new ro((String) map.get("flags"));
                        if (joVarD.f5457d == null) {
                            b.v.c.A0(joVarD.f5455b.l().f4914b, joVarD.f5455b.i(), "vpr2");
                            Context context2 = joVarD.f5454a;
                            so soVar3 = joVarD.f5455b;
                            io ioVar2 = new io(context2, soVar3, i, z2, soVar3.l().f4914b, roVar);
                            joVarD.f5457d = ioVar2;
                            joVarD.f5456c.addView(ioVar2, 0, new ViewGroup.LayoutParams(-1, -1));
                            joVarD.f5457d.k(iB2, iB3, iMin, iS);
                            joVarD.f5455b.N(false);
                        }
                        io ioVarA = joVarD.a();
                        if (ioVarA != null) {
                            c(ioVarA, map);
                            return;
                        }
                        return;
                    }
                    iS -= iB3;
                    iS = Math.min(iB, iS);
                    i = Integer.parseInt((String) map.get("player"));
                    boolean z3 = Boolean.parseBoolean((String) map.get("spherical"));
                    if (zEquals) {
                    }
                    b.v.c.e("The underlay may only be modified from the UI thread.");
                    ioVar = joVarD.f5457d;
                    if (ioVar != null) {
                        ioVar.k(iB2, iB3, iMin, iS);
                        return;
                    }
                    return;
                }
                iV = soVar2.v() - iB2;
                if (zBooleanValue) {
                    if (iB != -1) {
                    }
                    i = Integer.parseInt((String) map.get("player"));
                    boolean z4 = Boolean.parseBoolean((String) map.get("spherical"));
                    if (zEquals) {
                    }
                    b.v.c.e("The underlay may only be modified from the UI thread.");
                    ioVar = joVarD.f5457d;
                    if (ioVar != null) {
                        ioVar.k(iB2, iB3, iMin, iS);
                        return;
                    }
                    return;
                }
                iS -= iB3;
                i = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
                i = 0;
            }
            iMin = Math.min(iB4, iV);
            iB = b(context, map, "h", -1);
            zBooleanValue = ((Boolean) ct2Var.f.a(o2Var)).booleanValue();
            iS = soVar2.s();
            iS = Math.min(iB, iS);
            boolean z5 = Boolean.parseBoolean((String) map.get("spherical"));
            if (zEquals) {
            }
            b.v.c.e("The underlay may only be modified from the UI thread.");
            ioVar = joVarD.f5457d;
            if (ioVar != null) {
                ioVar.k(iB2, iB3, iMin, iS);
                return;
            }
            return;
        }
        es esVarF = soVar2.f();
        if (esVarF != null) {
            if ("timeupdate".equals(str)) {
                String str6 = (String) map.get("currentTime");
                if (str6 == null) {
                    b.v.c.t1("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    float f = Float.parseFloat(str6);
                    synchronized (esVarF.f4401c) {
                        esVarF.k = f;
                    }
                    return;
                } catch (NumberFormatException unused4) {
                    b.v.c.t1(str6.length() != 0 ? "Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6) : new String("Could not parse currentTime parameter from timeupdate video GMSG: "));
                    return;
                }
            }
            if ("skip".equals(str)) {
                synchronized (esVarF.f4401c) {
                    z = esVarF.i;
                    i2 = esVarF.f;
                    esVarF.f = 3;
                }
                esVarF.H3(i2, 3, z, z);
                return;
            }
        }
        io ioVarA2 = joVarD.a();
        if (ioVarA2 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", "no_video_view");
            soVar2.c("onVideoEvent", map5);
            return;
        }
        if ("click".equals(str)) {
            Context context3 = soVar2.getContext();
            int iB5 = b(context3, map, "x", 0);
            int iB6 = b(context3, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iB5, iB6, 0);
            ao aoVar = ioVarA2.g;
            if (aoVar != null) {
                aoVar.dispatchTouchEvent(motionEventObtain);
            }
            motionEventObtain.recycle();
            return;
        }
        if ("currentTime".equals(str)) {
            String str7 = (String) map.get("time");
            if (str7 == null) {
                b.v.c.t1("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                int i3 = (int) (Float.parseFloat(str7) * 1000.0f);
                ao aoVar2 = ioVarA2.g;
                if (aoVar2 == null) {
                    return;
                }
                aoVar2.o(i3);
                return;
            } catch (NumberFormatException unused5) {
                b.v.c.t1(str7.length() != 0 ? "Could not parse time parameter from currentTime video GMSG: ".concat(str7) : new String("Could not parse time parameter from currentTime video GMSG: "));
                return;
            }
        }
        if ("hide".equals(str)) {
            ioVarA2.setVisibility(4);
            return;
        }
        if ("load".equals(str)) {
            if (ioVarA2.g == null) {
                return;
            }
            if (TextUtils.isEmpty(ioVarA2.n)) {
                ioVarA2.c("no_src", new String[0]);
                return;
            } else {
                ioVarA2.g.w(ioVarA2.n, ioVarA2.o);
                return;
            }
        }
        if ("loadControl".equals(str)) {
            c(ioVarA2, map);
            return;
        }
        if ("muted".equals(str)) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                ao aoVar3 = ioVarA2.g;
                if (aoVar3 == null) {
                    return;
                }
                wo woVar = aoVar3.f3535c;
                woVar.f8205e = true;
                woVar.b();
                aoVar3.l();
                return;
            }
            ao aoVar4 = ioVarA2.g;
            if (aoVar4 == null) {
                return;
            }
            wo woVar2 = aoVar4.f3535c;
            woVar2.f8205e = false;
            woVar2.b();
            aoVar4.l();
            return;
        }
        if ("pause".equals(str)) {
            ao aoVar5 = ioVarA2.g;
            if (aoVar5 == null) {
                return;
            }
            aoVar5.k();
            return;
        }
        if ("play".equals(str)) {
            ao aoVar6 = ioVarA2.g;
            if (aoVar6 == null) {
                return;
            }
            aoVar6.j();
            return;
        }
        if ("show".equals(str)) {
            ioVarA2.setVisibility(0);
            return;
        }
        if ("src".equals(str)) {
            String str8 = (String) map.get("src");
            Integer numValueOf = null;
            if (map.containsKey("periodicReportIntervalMs")) {
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                } catch (NumberFormatException unused6) {
                    String str9 = (String) map.get("periodicReportIntervalMs");
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str9).length() + 65);
                    sb2.append("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ");
                    sb2.append(str9);
                    b.v.c.t1(sb2.toString());
                }
            }
            String[] strArr = {str8};
            String str10 = (String) map.get("demuxed");
            if (str10 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str10);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                        strArr2[i4] = jSONArray.getString(i4);
                    }
                    strArr = strArr2;
                } catch (JSONException unused7) {
                    b.v.c.t1(str10.length() != 0 ? "Malformed demuxed URL list for playback: ".concat(str10) : new String("Malformed demuxed URL list for playback: "));
                    strArr = new String[]{str8};
                }
            }
            if (numValueOf != null) {
                soVar2.r0(numValueOf.intValue());
            }
            ioVarA2.n = str8;
            ioVarA2.o = strArr;
            return;
        }
        if ("touchMove".equals(str)) {
            Context context4 = soVar2.getContext();
            float fB = b(context4, map, "dx", 0);
            float fB2 = b(context4, map, "dy", 0);
            ao aoVar7 = ioVarA2.g;
            if (aoVar7 != null) {
                aoVar7.p(fB, fB2);
            }
            if (this.f4393a) {
                return;
            }
            soVar2.k();
            this.f4393a = true;
            return;
        }
        if (!"volume".equals(str)) {
            if ("watermark".equals(str)) {
                ioVarA2.a();
                return;
            } else {
                b.v.c.t1(str.length() != 0 ? "Unknown video action: ".concat(str) : new String("Unknown video action: "));
                return;
            }
        }
        String str11 = (String) map.get("volume");
        if (str11 == null) {
            b.v.c.t1("Level parameter missing from volume video GMSG.");
            return;
        }
        try {
            float f2 = Float.parseFloat(str11);
            ao aoVar8 = ioVarA2.g;
            if (aoVar8 == null) {
                return;
            }
            wo woVar3 = aoVar8.f3535c;
            woVar3.f = f2;
            woVar3.b();
            aoVar8.l();
        } catch (NumberFormatException unused8) {
            b.v.c.t1(str11.length() != 0 ? "Could not parse volume parameter from volume video GMSG: ".concat(str11) : new String("Could not parse volume parameter from volume video GMSG: "));
        }
    }
}
