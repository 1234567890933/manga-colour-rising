package c.d.b.a.a.v.a;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.w2;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final boolean a(Context context, Intent intent, y yVar, w wVar, boolean z) {
        int iE;
        if (z) {
            try {
                iE = c.d.b.a.a.v.u.B.f3184c.E(context, intent.getData());
                if (yVar != null) {
                    yVar.d();
                }
            } catch (ActivityNotFoundException e2) {
                b.v.c.t1(e2.getMessage());
                iE = 6;
            }
            if (wVar != null) {
                wVar.c(iE);
            }
            return iE == 5;
        }
        try {
            String strValueOf = String.valueOf(intent.toURI());
            b.v.c.w0(strValueOf.length() != 0 ? "Launching an intent: ".concat(strValueOf) : new String("Launching an intent: "));
            g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            g1.k(context, intent);
            if (yVar != null) {
                yVar.d();
            }
            if (wVar != null) {
                wVar.a(true);
            }
            return true;
        } catch (ActivityNotFoundException e3) {
            b.v.c.t1(e3.getMessage());
            if (wVar != null) {
                wVar.a(false);
            }
            return false;
        }
    }

    public static final boolean b(Context context, f fVar, y yVar, w wVar) {
        String str;
        int i = 0;
        if (fVar != null) {
            w2.a(context);
            Intent intent = fVar.i;
            if (intent == null) {
                intent = new Intent();
                if (TextUtils.isEmpty(fVar.f3016c)) {
                    str = "Open GMSG did not contain a URL.";
                } else {
                    if (TextUtils.isEmpty(fVar.f3017d)) {
                        intent.setData(Uri.parse(fVar.f3016c));
                    } else {
                        intent.setDataAndType(Uri.parse(fVar.f3016c), fVar.f3017d);
                    }
                    intent.setAction("android.intent.action.VIEW");
                    if (!TextUtils.isEmpty(fVar.f3018e)) {
                        intent.setPackage(fVar.f3018e);
                    }
                    if (!TextUtils.isEmpty(fVar.f)) {
                        String[] strArrSplit = fVar.f.split("/", 2);
                        if (strArrSplit.length < 2) {
                            String strValueOf = String.valueOf(fVar.f);
                            b.v.c.t1(strValueOf.length() != 0 ? "Could not parse component name from open GMSG: ".concat(strValueOf) : new String("Could not parse component name from open GMSG: "));
                            return false;
                        }
                        intent.setClassName(strArrSplit[0], strArrSplit[1]);
                    }
                    String str2 = fVar.g;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            i = Integer.parseInt(str2);
                        } catch (NumberFormatException unused) {
                            b.v.c.t1("Could not parse intent flags.");
                        }
                        intent.addFlags(i);
                    }
                    o2<Boolean> o2Var = w2.o2;
                    ct2 ct2Var = ct2.j;
                    if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                        intent.addFlags(268435456);
                        intent.putExtra("android.support.customtabs.extra.user_opt_out", true);
                    } else {
                        if (((Boolean) ct2Var.f.a(w2.n2)).booleanValue()) {
                            g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                            g1.G(context, intent);
                        }
                    }
                }
            }
            return a(context, intent, yVar, wVar, fVar.k);
        }
        str = "No intent data for launcher overlay.";
        b.v.c.t1(str);
        return false;
    }
}
