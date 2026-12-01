package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class fv0 implements ig {
    public static ul1 a(String str) {
        if ("native".equals(str)) {
            return ul1.NATIVE;
        }
        return "javascript".equals(str) ? ul1.JAVASCRIPT : ul1.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public static tl1 b(String str) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("definedByJavascript")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("beginToRender")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            return tl1.BEGIN_TO_RENDER;
        }
        if (b2 != 1) {
            return b2 != 2 ? tl1.UNSPECIFIED : tl1.ONE_PIXEL;
        }
        return tl1.DEFINED_BY_JAVASCRIPT;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public static rl1 c(String str) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -382745961) {
            if (iHashCode != 112202875) {
                if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("video")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
        } else if (str.equals("htmlDisplay")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            return rl1.HTML_DISPLAY;
        }
        if (b2 == 1) {
            return rl1.NATIVE_DISPLAY;
        }
        if (b2 != 2) {
            return null;
        }
        return rl1.VIDEO;
    }

    @Override // c.d.b.a.e.a.ig
    public final void D(c.d.b.a.c.a aVar) {
        if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && kl1.f5669a.f5883a) {
            Object objJ1 = c.d.b.a.c.b.J1(aVar);
            if (objJ1 instanceof ml1) {
                ((ml1) objJ1).c();
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final void Z(c.d.b.a.c.a aVar) {
        if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && kl1.f5669a.f5883a) {
            Object objJ1 = c.d.b.a.c.b.J1(aVar);
            if (objJ1 instanceof ml1) {
                ((ml1) objJ1).a();
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a a0(String str, WebView webView, String str2, String str3, String str4, kg kgVar, jg jgVar, String str5) {
        String strConcat;
        if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && kl1.f5669a.f5883a) {
            vl1 vl1VarA = vl1.a("Google", str);
            ul1 ul1VarA = a("javascript");
            rl1 rl1VarC = c(jgVar.f5398b);
            ul1 ul1Var = ul1.NONE;
            if (ul1VarA == ul1Var) {
                strConcat = "Omid html session error; Unable to parse impression owner: javascript";
            } else if (rl1VarC == null) {
                String strValueOf = String.valueOf(jgVar);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 56);
                sb.append("Omid html session error; Unable to parse creative type: ");
                sb.append(strValueOf);
                strConcat = sb.toString();
            } else {
                ul1 ul1VarA2 = a(str4);
                if (rl1VarC != rl1.VIDEO || ul1VarA2 != ul1Var) {
                    ol1 ol1Var = new ol1(vl1VarA, webView, null, str5, pl1.HTML);
                    tl1 tl1VarB = b(kgVar.f5637b);
                    wh1.T(tl1VarB, "ImpressionType is null");
                    wh1.T(ul1VarA, "Impression owner is null");
                    wh1.R0(ul1VarA, rl1VarC, tl1VarB);
                    return new c.d.b.a.c.b(ml1.f(new nl1(rl1VarC, tl1VarB, ul1VarA, ul1VarA2), ol1Var));
                }
                String strValueOf2 = String.valueOf(str4);
                strConcat = strValueOf2.length() != 0 ? "Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf2) : new String("Omid html session error; Video events owner unknown for video creative: ");
            }
            b.v.c.t1(strConcat);
        }
        return null;
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a b0(String str, WebView webView, String str2, String str3, String str4, String str5, kg kgVar, jg jgVar, String str6) {
        String string;
        if (!((Boolean) ct2.j.f.a(w2.O2)).booleanValue() || !kl1.f5669a.f5883a) {
            return null;
        }
        vl1 vl1VarA = vl1.a(str5, str);
        ul1 ul1VarA = a("javascript");
        ul1 ul1VarA2 = a(str4);
        rl1 rl1VarC = c(jgVar.f5398b);
        ul1 ul1Var = ul1.NONE;
        if (ul1VarA == ul1Var) {
            string = "Omid js session error; Unable to parse impression owner: javascript";
        } else {
            if (rl1VarC != null) {
                if (rl1VarC == rl1.VIDEO && ul1VarA2 == ul1Var) {
                    String strValueOf = String.valueOf(str4);
                    b.v.c.t1(strValueOf.length() != 0 ? "Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf) : new String("Omid js session error; Video events owner unknown for video creative: "));
                    return null;
                }
                ol1 ol1Var = new ol1(vl1VarA, webView, null, str6, pl1.JAVASCRIPT);
                tl1 tl1VarB = b(kgVar.f5637b);
                wh1.T(tl1VarB, "ImpressionType is null");
                wh1.T(ul1VarA, "Impression owner is null");
                wh1.R0(ul1VarA, rl1VarC, tl1VarB);
                return new c.d.b.a.c.b(ml1.f(new nl1(rl1VarC, tl1VarB, ul1VarA, ul1VarA2), ol1Var));
            }
            String strValueOf2 = String.valueOf(jgVar);
            StringBuilder sb = new StringBuilder(strValueOf2.length() + 54);
            sb.append("Omid js session error; Unable to parse creative type: ");
            sb.append(strValueOf2);
            string = sb.toString();
        }
        b.v.c.t1(string);
        return null;
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a c0(String str, WebView webView, String str2, String str3, String str4) {
        return f0(str, webView, "", "javascript", str4, "Google");
    }

    @Override // c.d.b.a.e.a.ig
    public final String d0(Context context) {
        if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue()) {
            return "a.1.3.3-google_20200416";
        }
        return null;
    }

    @Override // c.d.b.a.e.a.ig
    public final void e0(c.d.b.a.c.a aVar, View view) {
        o2<Boolean> o2Var = w2.O2;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && kl1.f5669a.f5883a) {
            Object objJ1 = c.d.b.a.c.b.J1(aVar);
            if (objJ1 instanceof ml1) {
                ml1 ml1Var = (ml1) objJ1;
                if (((Boolean) ct2Var.f.a(w2.T2)).booleanValue()) {
                    ml1Var.d(view, sl1.NOT_VISIBLE, "Ad overlay");
                } else {
                    ml1Var.e(view);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a f0(String str, WebView webView, String str2, String str3, String str4, String str5) {
        if (!((Boolean) ct2.j.f.a(w2.O2)).booleanValue() || !kl1.f5669a.f5883a) {
            return null;
        }
        vl1 vl1VarA = vl1.a(str5, str);
        ul1 ul1VarA = a("javascript");
        ul1 ul1VarA2 = a(str4);
        if (ul1VarA == ul1.NONE) {
            return null;
        }
        ol1 ol1Var = new ol1(vl1VarA, webView, null, null, pl1.HTML);
        wh1.T(ul1VarA, "Impression owner is null");
        wh1.R0(ul1VarA, null, null);
        return new c.d.b.a.c.b(ml1.f(new nl1(null, null, ul1VarA, ul1VarA2), ol1Var));
    }

    @Override // c.d.b.a.e.a.ig
    public final void g0(c.d.b.a.c.a aVar, View view) {
        if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && kl1.f5669a.f5883a) {
            Object objJ1 = c.d.b.a.c.b.J1(aVar);
            if (objJ1 instanceof ml1) {
                ((ml1) objJ1).b(view);
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final boolean h0(Context context) {
        o2<Boolean> o2Var = w2.O2;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            b.v.c.t1("Omid flag is disabled");
            return false;
        }
        ll1 ll1Var = kl1.f5669a;
        if (ll1Var.f5883a) {
            return true;
        }
        if (((Boolean) ct2Var.f.a(w2.Q2)).booleanValue()) {
            ll1Var.a(context.getApplicationContext());
            return ll1Var.f5883a;
        }
        ll1Var.a(context.getApplicationContext());
        return true;
    }
}
