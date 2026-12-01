package c.d.b.a.e.a;

import android.util.JsonReader;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class wf1 {
    public final String A;
    public final JSONObject B;
    public final JSONObject C;
    public final String D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final int L;
    public final int M;
    public final boolean N;
    public final String O;
    public final pg1 P;
    public final boolean Q;
    public final boolean R;
    public final int S;
    public final String T;
    public final int U;
    public final String V;
    public final boolean W;
    public final sg X;
    public final boolean Y;
    public final js2 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f8143a;
    public final String a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8144b;
    public final boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f8145c;
    public final JSONObject c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<String> f8146d;
    public final boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8147e;
    public final JSONObject e0;
    public final List<String> f;
    public final boolean f0;
    public final List<String> g;
    public final String g0;
    public final List<String> h;
    public final List<String> i;
    public final String j;
    public final String k;
    public final wi l;
    public final List<String> m;
    public final List<String> n;
    public final List<String> o;
    public final int p;
    public final List<xf1> q;
    public final bg1 r;
    public final List<String> s;
    public final List<xf1> t;
    public final JSONObject u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final wj z;

    /* JADX WARN: Code duplicated, block: B:12:0x00f8 A[PHI: r62 r70
      0x00f8: PHI (r62v65 java.util.List<java.lang.String>) = 
      (r62v4 java.util.List<java.lang.String>)
      (r62v5 java.util.List<java.lang.String>)
      (r62v6 java.util.List<java.lang.String>)
      (r62v7 java.util.List<java.lang.String>)
      (r62v8 java.util.List<java.lang.String>)
      (r62v9 java.util.List<java.lang.String>)
      (r62v10 java.util.List<java.lang.String>)
      (r62v11 java.util.List<java.lang.String>)
      (r62v12 java.util.List<java.lang.String>)
      (r62v13 java.util.List<java.lang.String>)
      (r62v14 java.util.List<java.lang.String>)
      (r62v15 java.util.List<java.lang.String>)
      (r62v16 java.util.List<java.lang.String>)
      (r62v17 java.util.List<java.lang.String>)
      (r62v18 java.util.List<java.lang.String>)
      (r62v19 java.util.List<java.lang.String>)
      (r62v20 java.util.List<java.lang.String>)
      (r62v21 java.util.List<java.lang.String>)
      (r62v22 java.util.List<java.lang.String>)
      (r62v23 java.util.List<java.lang.String>)
      (r62v24 java.util.List<java.lang.String>)
      (r62v25 java.util.List<java.lang.String>)
      (r62v26 java.util.List<java.lang.String>)
      (r62v27 java.util.List<java.lang.String>)
      (r62v28 java.util.List<java.lang.String>)
      (r62v29 java.util.List<java.lang.String>)
      (r62v30 java.util.List<java.lang.String>)
      (r62v31 java.util.List<java.lang.String>)
      (r62v32 java.util.List<java.lang.String>)
      (r62v33 java.util.List<java.lang.String>)
      (r62v34 java.util.List<java.lang.String>)
      (r62v35 java.util.List<java.lang.String>)
      (r62v36 java.util.List<java.lang.String>)
      (r62v37 java.util.List<java.lang.String>)
      (r62v38 java.util.List<java.lang.String>)
      (r62v39 java.util.List<java.lang.String>)
      (r62v40 java.util.List<java.lang.String>)
      (r62v41 java.util.List<java.lang.String>)
      (r62v42 java.util.List<java.lang.String>)
      (r62v43 java.util.List<java.lang.String>)
      (r62v44 java.util.List<java.lang.String>)
      (r62v45 java.util.List<java.lang.String>)
      (r62v46 java.util.List<java.lang.String>)
      (r62v47 java.util.List<java.lang.String>)
      (r62v48 java.util.List<java.lang.String>)
      (r62v49 java.util.List<java.lang.String>)
      (r62v50 java.util.List<java.lang.String>)
      (r62v51 java.util.List<java.lang.String>)
      (r62v52 java.util.List<java.lang.String>)
      (r62v53 java.util.List<java.lang.String>)
      (r62v54 java.util.List<java.lang.String>)
      (r62v55 java.util.List<java.lang.String>)
      (r62v56 java.util.List<java.lang.String>)
      (r62v57 java.util.List<java.lang.String>)
      (r62v58 java.util.List<java.lang.String>)
      (r62v59 java.util.List<java.lang.String>)
      (r62v60 java.util.List<java.lang.String>)
      (r62v61 java.util.List<java.lang.String>)
      (r62v62 java.util.List<java.lang.String>)
      (r62v63 java.util.List<java.lang.String>)
      (r62v66 java.util.List<java.lang.String>)
     binds: [B:250:0x059b, B:246:0x058a, B:242:0x0578, B:238:0x0566, B:234:0x0554, B:230:0x0540, B:226:0x052c, B:222:0x0518, B:218:0x0504, B:214:0x04f0, B:210:0x04dc, B:206:0x04c8, B:202:0x04b4, B:198:0x04a0, B:194:0x048c, B:190:0x0478, B:186:0x0464, B:182:0x0450, B:178:0x043c, B:174:0x0428, B:170:0x0414, B:166:0x0400, B:162:0x03ec, B:158:0x03d8, B:154:0x03c4, B:150:0x03b0, B:146:0x039c, B:142:0x0388, B:138:0x0374, B:134:0x0360, B:130:0x034c, B:126:0x0338, B:122:0x0324, B:118:0x0310, B:114:0x02fc, B:110:0x02e8, B:106:0x02d4, B:102:0x02c0, B:98:0x02ac, B:94:0x0298, B:90:0x0284, B:86:0x0270, B:82:0x025c, B:78:0x0248, B:74:0x0234, B:70:0x0220, B:66:0x020c, B:62:0x01f8, B:58:0x01e4, B:54:0x01d0, B:50:0x01bc, B:46:0x01a8, B:42:0x0194, B:38:0x0180, B:34:0x016c, B:30:0x0158, B:26:0x0144, B:22:0x0130, B:18:0x011c, B:14:0x0108, B:11:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r70v62 java.util.List<java.lang.String>) = 
      (r70v1 java.util.List<java.lang.String>)
      (r70v2 java.util.List<java.lang.String>)
      (r70v3 java.util.List<java.lang.String>)
      (r70v4 java.util.List<java.lang.String>)
      (r70v5 java.util.List<java.lang.String>)
      (r70v6 java.util.List<java.lang.String>)
      (r70v7 java.util.List<java.lang.String>)
      (r70v8 java.util.List<java.lang.String>)
      (r70v9 java.util.List<java.lang.String>)
      (r70v10 java.util.List<java.lang.String>)
      (r70v11 java.util.List<java.lang.String>)
      (r70v12 java.util.List<java.lang.String>)
      (r70v13 java.util.List<java.lang.String>)
      (r70v14 java.util.List<java.lang.String>)
      (r70v15 java.util.List<java.lang.String>)
      (r70v16 java.util.List<java.lang.String>)
      (r70v17 java.util.List<java.lang.String>)
      (r70v18 java.util.List<java.lang.String>)
      (r70v19 java.util.List<java.lang.String>)
      (r70v20 java.util.List<java.lang.String>)
      (r70v21 java.util.List<java.lang.String>)
      (r70v22 java.util.List<java.lang.String>)
      (r70v23 java.util.List<java.lang.String>)
      (r70v24 java.util.List<java.lang.String>)
      (r70v25 java.util.List<java.lang.String>)
      (r70v26 java.util.List<java.lang.String>)
      (r70v27 java.util.List<java.lang.String>)
      (r70v28 java.util.List<java.lang.String>)
      (r70v29 java.util.List<java.lang.String>)
      (r70v30 java.util.List<java.lang.String>)
      (r70v31 java.util.List<java.lang.String>)
      (r70v32 java.util.List<java.lang.String>)
      (r70v33 java.util.List<java.lang.String>)
      (r70v34 java.util.List<java.lang.String>)
      (r70v35 java.util.List<java.lang.String>)
      (r70v36 java.util.List<java.lang.String>)
      (r70v37 java.util.List<java.lang.String>)
      (r70v38 java.util.List<java.lang.String>)
      (r70v39 java.util.List<java.lang.String>)
      (r70v40 java.util.List<java.lang.String>)
      (r70v41 java.util.List<java.lang.String>)
      (r70v42 java.util.List<java.lang.String>)
      (r70v43 java.util.List<java.lang.String>)
      (r70v44 java.util.List<java.lang.String>)
      (r70v45 java.util.List<java.lang.String>)
      (r70v46 java.util.List<java.lang.String>)
      (r70v47 java.util.List<java.lang.String>)
      (r70v48 java.util.List<java.lang.String>)
      (r70v49 java.util.List<java.lang.String>)
      (r70v50 java.util.List<java.lang.String>)
      (r70v51 java.util.List<java.lang.String>)
      (r70v52 java.util.List<java.lang.String>)
      (r70v53 java.util.List<java.lang.String>)
      (r70v54 java.util.List<java.lang.String>)
      (r70v55 java.util.List<java.lang.String>)
      (r70v56 java.util.List<java.lang.String>)
      (r70v57 java.util.List<java.lang.String>)
      (r70v58 java.util.List<java.lang.String>)
      (r70v59 java.util.List<java.lang.String>)
      (r70v60 java.util.List<java.lang.String>)
      (r70v63 java.util.List<java.lang.String>)
     binds: [B:250:0x059b, B:246:0x058a, B:242:0x0578, B:238:0x0566, B:234:0x0554, B:230:0x0540, B:226:0x052c, B:222:0x0518, B:218:0x0504, B:214:0x04f0, B:210:0x04dc, B:206:0x04c8, B:202:0x04b4, B:198:0x04a0, B:194:0x048c, B:190:0x0478, B:186:0x0464, B:182:0x0450, B:178:0x043c, B:174:0x0428, B:170:0x0414, B:166:0x0400, B:162:0x03ec, B:158:0x03d8, B:154:0x03c4, B:150:0x03b0, B:146:0x039c, B:142:0x0388, B:138:0x0374, B:134:0x0360, B:130:0x034c, B:126:0x0338, B:122:0x0324, B:118:0x0310, B:114:0x02fc, B:110:0x02e8, B:106:0x02d4, B:102:0x02c0, B:98:0x02ac, B:94:0x0298, B:90:0x0284, B:86:0x0270, B:82:0x025c, B:78:0x0248, B:74:0x0234, B:70:0x0220, B:66:0x020c, B:62:0x01f8, B:58:0x01e4, B:54:0x01d0, B:50:0x01bc, B:46:0x01a8, B:42:0x0194, B:38:0x0180, B:34:0x016c, B:30:0x0158, B:26:0x0144, B:22:0x0130, B:18:0x011c, B:14:0x0108, B:11:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:253:0x05a0. Please report as an issue. */
    public wf1(JsonReader jsonReader) throws IOException {
        List<String> list;
        byte b2;
        int i;
        List<xf1> listA;
        String strNextString;
        List<String> listEmptyList = Collections.emptyList();
        List<String> listEmptyList2 = Collections.emptyList();
        List<String> listEmptyList3 = Collections.emptyList();
        List<String> listEmptyList4 = Collections.emptyList();
        List<String> listEmptyList5 = Collections.emptyList();
        Collections.emptyList();
        List<String> listEmptyList6 = Collections.emptyList();
        List<String> listEmptyList7 = Collections.emptyList();
        List<String> listEmptyList8 = Collections.emptyList();
        List<String> listEmptyList9 = Collections.emptyList();
        List<String> listEmptyList10 = Collections.emptyList();
        List<xf1> listEmptyList11 = Collections.emptyList();
        List<String> listEmptyList12 = Collections.emptyList();
        List<xf1> listEmptyList13 = Collections.emptyList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        jsonReader.beginObject();
        String strNextString2 = "";
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String string = strNextString4;
        String strNextString5 = string;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        JSONObject jSONObjectC = jSONObject2;
        JSONObject jSONObjectC2 = jSONObject3;
        JSONObject jSONObjectC3 = jSONObject4;
        JSONObject jSONObjectC4 = jSONObject5;
        JSONObject jSONObjectC5 = jSONObject6;
        int i2 = -1;
        int iNextInt = -1;
        int i3 = 0;
        int iNextInt2 = 0;
        bg1 bg1Var = null;
        wj wjVar = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        int iNextInt3 = 0;
        boolean zNextBoolean8 = false;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        int iNextInt4 = 0;
        boolean zNextBoolean11 = false;
        sg sgVar = null;
        boolean zNextBoolean12 = true;
        js2 js2Var = null;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        boolean zNextBoolean15 = false;
        String strNextString11 = null;
        List<xf1> list2 = listEmptyList11;
        List<String> listB = listEmptyList12;
        List<xf1> listA2 = listEmptyList13;
        JSONObject jSONObjectC6 = jSONObject;
        wi wiVarT = null;
        int i4 = 0;
        String str = strNextString10;
        String strNextString12 = str;
        List<String> listB2 = listEmptyList2;
        List<String> listB3 = listEmptyList;
        List<String> listB4 = listEmptyList10;
        List<String> listB5 = listEmptyList9;
        List<String> listB6 = listEmptyList8;
        List<String> listB7 = listEmptyList7;
        List<String> listB8 = listEmptyList6;
        List<String> listB9 = listEmptyList5;
        List<String> listB10 = listEmptyList4;
        List<String> listB11 = listEmptyList3;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str2 = strNextName == null ? "" : strNextName;
            i3 = 7;
            switch (str2.hashCode()) {
                case -1980587809:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("debug_signals")) {
                        b2 = -1;
                    } else {
                        b2 = 0;
                    }
                    break;
                case -1965512151:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("omid_settings")) {
                        b2 = -1;
                    } else {
                        b2 = 1;
                    }
                    break;
                case -1812055556:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("play_prewarm_options")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case -1662989631:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_interscroller")) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case -1620470467:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("backend_query_id")) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case -1440104884:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_custom_close_blocked")) {
                        b2 = -1;
                    } else {
                        b2 = 5;
                    }
                    break;
                case -1439500848:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("orientation")) {
                        b2 = -1;
                    } else {
                        b2 = 6;
                    }
                    break;
                case -1428969291:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("enable_omid")) {
                        b2 = -1;
                    } else {
                        b2 = 7;
                    }
                    break;
                case -1403779768:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("showable_impression_type")) {
                        b2 = -1;
                    } else {
                        b2 = 8;
                    }
                    break;
                case -1375413093:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_cover")) {
                        b2 = -1;
                    } else {
                        b2 = 9;
                    }
                    break;
                case -1360811658:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_sizes")) {
                        b2 = -1;
                    } else {
                        b2 = 10;
                    }
                    break;
                case -1306015996:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("adapters")) {
                        b2 = -1;
                    } else {
                        b2 = 11;
                    }
                    break;
                case -1303332046:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("test_mode_enabled")) {
                        b2 = -1;
                    } else {
                        b2 = 12;
                    }
                    break;
                case -1289032093:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("extras")) {
                        b2 = -1;
                    } else {
                        b2 = 13;
                    }
                    break;
                case -1240082064:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_event_value")) {
                        b2 = -1;
                    } else {
                        b2 = 14;
                    }
                    break;
                case -1234181075:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("allow_pub_rendered_attribution")) {
                        b2 = -1;
                    } else {
                        b2 = 15;
                    }
                    break;
                case -1168140544:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("presentation_error_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 16;
                    }
                    break;
                case -1152230954:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_type")) {
                        b2 = -1;
                    } else {
                        b2 = 17;
                    }
                    break;
                case -1146534047:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_scroll_aware")) {
                        b2 = -1;
                    } else {
                        b2 = 18;
                    }
                    break;
                case -1115838944:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("fill_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 19;
                    }
                    break;
                case -1081936678:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("allocation_id")) {
                        b2 = -1;
                    } else {
                        b2 = 20;
                    }
                    break;
                case -1078050970:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("video_complete_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 21;
                    }
                    break;
                case -1051269058:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("active_view")) {
                        b2 = -1;
                    } else {
                        b2 = 22;
                    }
                    break;
                case -982608540:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("valid_from_timestamp")) {
                        b2 = -1;
                    } else {
                        b2 = 23;
                    }
                    break;
                case -776859333:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("click_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 24;
                    }
                    break;
                case -544216775:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("safe_browsing")) {
                        b2 = -1;
                    } else {
                        b2 = 25;
                    }
                    break;
                case -437057161:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("imp_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 26;
                    }
                    break;
                case -404433734:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("rtb_native_required_assets")) {
                        b2 = -1;
                    } else {
                        b2 = 27;
                    }
                    break;
                case -404326515:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("render_timeout_ms")) {
                        b2 = -1;
                    } else {
                        b2 = 28;
                    }
                    break;
                case -397704715:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_close_time_ms")) {
                        b2 = -1;
                    } else {
                        b2 = 29;
                    }
                    break;
                case -388807511:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("content_url")) {
                        b2 = -1;
                    } else {
                        b2 = 30;
                    }
                    break;
                case -369773488:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_close_button_enabled")) {
                        b2 = -1;
                    } else {
                        b2 = 31;
                    }
                    break;
                case -213424028:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("watermark")) {
                        b2 = -1;
                    } else {
                        b2 = 32;
                    }
                    break;
                case -180214626:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("native_required_asset_viewability")) {
                        b2 = -1;
                    } else {
                        b2 = 33;
                    }
                    break;
                case -154616268:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_offline_ad")) {
                        b2 = -1;
                    } else {
                        b2 = 34;
                    }
                    break;
                case -29338502:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("allow_custom_click_gesture")) {
                        b2 = -1;
                    } else {
                        b2 = 35;
                    }
                    break;
                case 3107:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad")) {
                        b2 = -1;
                    } else {
                        b2 = 36;
                    }
                    break;
                case 3355:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("id")) {
                        b2 = -1;
                    } else {
                        b2 = 37;
                    }
                    break;
                case 3076010:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("data")) {
                        b2 = -1;
                    } else {
                        b2 = 38;
                    }
                    break;
                case 63195984:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("render_test_label")) {
                        b2 = -1;
                    } else {
                        b2 = 39;
                    }
                    break;
                case 107433883:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("qdata")) {
                        b2 = -1;
                    } else {
                        b2 = 40;
                    }
                    break;
                case 230323073:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_load_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 41;
                    }
                    break;
                case 418392395:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_closable_area_disabled")) {
                        b2 = -1;
                    } else {
                        b2 = 42;
                    }
                    break;
                case 549176928:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("presentation_error_timeout_ms")) {
                        b2 = -1;
                    } else {
                        b2 = 43;
                    }
                    break;
                case 597473788:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("debug_dialog_string")) {
                        b2 = -1;
                    } else {
                        b2 = 44;
                    }
                    break;
                case 673261304:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("reward_granted_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 45;
                    }
                    break;
                case 754887508:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("container_sizes")) {
                        b2 = -1;
                    } else {
                        b2 = 46;
                    }
                    break;
                case 791122864:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("impression_type")) {
                        b2 = -1;
                    } else {
                        b2 = 47;
                    }
                    break;
                case 1010584092:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("transaction_id")) {
                        b2 = -1;
                    } else {
                        b2 = 48;
                    }
                    break;
                case 1100650276:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("rewards")) {
                        b2 = -1;
                    } else {
                        b2 = 49;
                    }
                    break;
                case 1321720943:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("allow_pub_owned_ad_view")) {
                        b2 = -1;
                    } else {
                        b2 = 50;
                    }
                    break;
                case 1637553475:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("bid_response")) {
                        b2 = -1;
                    } else {
                        b2 = 51;
                    }
                    break;
                case 1638957285:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("video_start_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 52;
                    }
                    break;
                case 1686319423:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("ad_network_class_name")) {
                        b2 = -1;
                    } else {
                        b2 = 53;
                    }
                    break;
                case 1688341040:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("video_reward_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 54;
                    }
                    break;
                case 1799285870:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("use_third_party_container_height")) {
                        b2 = -1;
                    } else {
                        b2 = 55;
                    }
                    break;
                case 1839650832:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("renderers")) {
                        b2 = -1;
                    } else {
                        b2 = 56;
                    }
                    break;
                case 1875425491:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("is_analytics_logging_enabled")) {
                        b2 = -1;
                    } else {
                        b2 = 57;
                    }
                    break;
                case 2068142375:
                    list = listB6;
                    listB5 = listB5;
                    if (!str2.equals("rule_line_external_id")) {
                        b2 = -1;
                    } else {
                        b2 = 58;
                    }
                    break;
                case 2072888499:
                    listB5 = listB5;
                    list = listB6;
                    if (!str2.equals("manual_tracking_urls")) {
                        b2 = -1;
                    } else {
                        b2 = 59;
                    }
                    break;
                default:
                    list = listB6;
                    listB5 = listB5;
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    wiVarT = wiVarT;
                    jSONObjectC = c.d.b.a.a.v.b.h0.c(jsonReader);
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 1:
                    wiVarT = wiVarT;
                    jSONObjectC3 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 2:
                    JSONObject jSONObjectC7 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    sgVar = new sg(jSONObjectC7.optBoolean("enable_prewarming", false), jSONObjectC7.optString("prefetch_url", ""));
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 3:
                    zNextBoolean13 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 4:
                    wiVarT = wiVarT;
                    strNextString8 = jsonReader.nextString();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 5:
                    wiVarT = wiVarT;
                    zNextBoolean6 = jsonReader.nextBoolean();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 6:
                    wiVarT = wiVarT;
                    String strNextString13 = jsonReader.nextString();
                    i2 = "landscape".equalsIgnoreCase(strNextString13) ? 6 : "portrait".equalsIgnoreCase(strNextString13) ? 7 : -1;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 7:
                    wiVarT = wiVarT;
                    zNextBoolean8 = jsonReader.nextBoolean();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 8:
                    wiVarT = wiVarT;
                    iNextInt4 = jsonReader.nextInt();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 9:
                    jSONObjectC4 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 10:
                    listA2 = xf1.a(jsonReader);
                    listB6 = list;
                    break;
                case 11:
                    wiVarT = wiVarT;
                    listB = c.d.b.a.a.v.b.h0.b(jsonReader);
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 12:
                    wiVarT = wiVarT;
                    zNextBoolean5 = jsonReader.nextBoolean();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 13:
                    wiVarT = wiVarT;
                    jSONObjectC2 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 14:
                    JSONObject jSONObjectC8 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    js2Var = new js2(jSONObjectC8.getInt("type_num"), jSONObjectC8.getInt("precision_num"), jSONObjectC8.getString("currency"), jSONObjectC8.getLong("value"));
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 15:
                    wiVarT = wiVarT;
                    zNextBoolean = jsonReader.nextBoolean();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 16:
                    wiVarT = wiVarT;
                    listB5 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 17:
                    wiVarT = wiVarT;
                    String strNextString14 = jsonReader.nextString();
                    if ("banner".equals(strNextString14)) {
                        i = i4;
                        listB4 = listB4;
                        listB5 = listB5;
                        listB6 = list;
                        i3 = 1;
                    } else {
                        if ("interstitial".equals(strNextString14)) {
                            i = i4;
                            listB4 = listB4;
                            listB5 = listB5;
                            i3 = 2;
                        } else if ("native_express".equals(strNextString14)) {
                            i = i4;
                            listB4 = listB4;
                            listB5 = listB5;
                            i3 = 3;
                        } else if ("native".equals(strNextString14)) {
                            i = i4;
                            listB4 = listB4;
                            listB5 = listB5;
                            i3 = 4;
                        } else if ("rewarded".equals(strNextString14)) {
                            i = i4;
                            listB4 = listB4;
                            listB5 = listB5;
                            i3 = 5;
                        } else if ("app_open_ad".equals(strNextString14)) {
                            i = i4;
                            listB4 = listB4;
                            listB5 = listB5;
                            i3 = 6;
                        } else {
                            i = i4;
                            listB4 = listB4;
                            listB5 = listB5;
                            if (!"rewarded_interstitial".equals(strNextString14)) {
                                listB6 = list;
                                i3 = 0;
                            }
                        }
                        listB6 = list;
                    }
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 18:
                    wiVarT = wiVarT;
                    zNextBoolean10 = jsonReader.nextBoolean();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 19:
                    wiVarT = wiVarT;
                    listB6 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    i3 = i3;
                    listB4 = listB4;
                    listB5 = listB5;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    wiVarT = wiVarT;
                    strNextString2 = jsonReader.nextString();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 21:
                    wiVarT = wiVarT;
                    listB7 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 22:
                    wiVarT = wiVarT;
                    string = c.d.b.a.a.v.b.h0.c(jsonReader).toString();
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 23:
                    listA = list2;
                    i = i4;
                    strNextString12 = strNextString12;
                    strNextString = jsonReader.nextString();
                    listB6 = list;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 24:
                    wiVarT = wiVarT;
                    listB2 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 25:
                    JSONObject jSONObjectC9 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    wiVarT = wiVarT;
                    wjVar = new wj(jSONObjectC9.optString("click_string", ""), jSONObjectC9.optString("report_url", ""), jSONObjectC9.optBoolean("rendered_ad_enabled", false), jSONObjectC9.optBoolean("non_malicious_reporting_enabled", false), c.d.b.a.a.v.b.h0.a(jSONObjectC9.optJSONArray("allowed_headers"), null), jSONObjectC9.optBoolean("protection_enabled", false), jSONObjectC9.optBoolean("malicious_reporting_enabled", false), c.d.b.a.a.v.b.h0.a(jSONObjectC9.optJSONArray("webview_permissions"), null));
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 26:
                    listB11 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 27:
                    jSONObjectC5 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 28:
                    iNextInt3 = jsonReader.nextInt();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 29:
                    iNextInt = jsonReader.nextInt();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 30:
                    strNextString11 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 31:
                    zNextBoolean12 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 32:
                    strNextString7 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 33:
                    zNextBoolean15 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 34:
                    zNextBoolean14 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 35:
                    zNextBoolean3 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 36:
                    bg1Var = new bg1(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 37:
                    strNextString3 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 38:
                    jSONObjectC6 = c.d.b.a.a.v.b.h0.c(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 39:
                    zNextBoolean4 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 40:
                    strNextString4 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 41:
                    listB10 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 42:
                    zNextBoolean7 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 43:
                    iNextInt2 = jsonReader.nextInt();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 44:
                    strNextString5 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 45:
                    c.d.b.a.a.v.b.h0.b(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 46:
                    i = i4;
                    strNextString12 = strNextString12;
                    strNextString = str;
                    listA = xf1.a(jsonReader);
                    listB6 = list;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 47:
                    int iNextInt5 = jsonReader.nextInt();
                    if (iNextInt5 == 0 || iNextInt5 == 1) {
                        strNextString12 = strNextString12;
                        i = iNextInt5;
                        strNextString = str;
                        listA = list2;
                        listB6 = list;
                        listB4 = listB4;
                        list2 = listA;
                        str = strNextString;
                        strNextString12 = strNextString12;
                        i4 = i;
                        wiVarT = wiVarT;
                        i3 = i3;
                    } else {
                        wiVarT = wiVarT;
                        i3 = i3;
                        listB4 = listB4;
                        listB5 = listB5;
                        listB6 = list;
                        i = 0;
                        strNextString = str;
                        listA = list2;
                        listB4 = listB4;
                        list2 = listA;
                        str = strNextString;
                        strNextString12 = strNextString12;
                        i4 = i;
                        wiVarT = wiVarT;
                        i3 = i3;
                    }
                    break;
                case 48:
                    strNextString = str;
                    listA = list2;
                    i = i4;
                    strNextString12 = jsonReader.nextString();
                    listB6 = list;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 49:
                    wiVarT = wi.t(c.d.b.a.a.v.b.h0.d(jsonReader));
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 50:
                    zNextBoolean2 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 51:
                    strNextString6 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 52:
                    listB9 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 53:
                    strNextString10 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 54:
                    listB8 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 55:
                    zNextBoolean11 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 56:
                    listB3 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 57:
                    zNextBoolean9 = jsonReader.nextBoolean();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                case 58:
                    strNextString9 = jsonReader.nextString();
                    wiVarT = wiVarT;
                    listB6 = list;
                    break;
                case 59:
                    wiVarT = wiVarT;
                    i3 = i3;
                    listB5 = listB5;
                    listB4 = c.d.b.a.a.v.b.h0.b(jsonReader);
                    i = i4;
                    listB6 = list;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
                default:
                    jsonReader.skipValue();
                    wiVarT = wiVarT;
                    listB5 = listB5;
                    listB6 = list;
                    i = i4;
                    strNextString = str;
                    listA = list2;
                    listB4 = listB4;
                    list2 = listA;
                    str = strNextString;
                    strNextString12 = strNextString12;
                    i4 = i;
                    wiVarT = wiVarT;
                    i3 = i3;
                    break;
            }
        }
        jsonReader.endObject();
        this.f8143a = listB3;
        this.f8144b = i3;
        this.f8145c = listB2;
        this.f8146d = listB11;
        this.f = listB10;
        this.f8147e = i4;
        this.g = listB9;
        this.h = listB8;
        this.i = listB7;
        this.j = strNextString12;
        this.k = str;
        this.l = wiVarT;
        this.m = listB6;
        this.n = listB5;
        this.o = listB4;
        this.p = iNextInt2;
        this.q = list2;
        this.r = bg1Var;
        this.s = listB;
        this.t = listA2;
        this.v = strNextString2;
        this.u = jSONObjectC6;
        this.w = strNextString3;
        this.x = strNextString4;
        this.y = string;
        this.z = wjVar;
        this.A = strNextString5;
        this.B = jSONObjectC;
        this.C = jSONObjectC2;
        this.E = zNextBoolean;
        this.F = zNextBoolean2;
        this.G = zNextBoolean3;
        this.H = zNextBoolean4;
        this.I = zNextBoolean5;
        this.J = zNextBoolean6;
        this.K = zNextBoolean7;
        this.L = i2;
        this.M = iNextInt3;
        this.N = zNextBoolean8;
        this.O = strNextString6;
        this.P = new pg1(jSONObjectC3);
        this.Q = zNextBoolean9;
        this.R = zNextBoolean10;
        this.S = iNextInt4;
        this.T = strNextString7;
        this.U = iNextInt;
        this.V = strNextString8;
        this.W = zNextBoolean11;
        this.X = sgVar;
        this.Y = zNextBoolean12;
        this.Z = js2Var;
        this.a0 = strNextString9;
        this.b0 = zNextBoolean13;
        this.c0 = jSONObjectC4;
        this.D = strNextString10;
        this.d0 = zNextBoolean14;
        this.e0 = jSONObjectC5;
        this.f0 = zNextBoolean15;
        this.g0 = strNextString11;
    }
}
