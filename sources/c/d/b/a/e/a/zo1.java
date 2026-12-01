package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class zo1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f8809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f8810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f8811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nc2 f8812d;

    public zo1(Context context, nc2 nc2Var) {
        this.f8811c = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        wh1.d1(dir, false);
        this.f8809a = dir;
        File dir2 = context.getDir("tmppccache", 0);
        wh1.d1(dir2, true);
        this.f8810b = dir2;
        this.f8812d = nc2Var;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final boolean a(c.d.b.a.e.a.pc2 r8, c.d.b.a.e.a.l32 r9) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.zo1.a(c.d.b.a.e.a.pc2, c.d.b.a.e.a.l32):boolean");
    }

    public final sc2 b(int i) {
        SharedPreferences sharedPreferences;
        String strD;
        if (i == 1) {
            sharedPreferences = this.f8811c;
            strD = e();
        } else {
            sharedPreferences = this.f8811c;
            strD = d();
        }
        String string = sharedPreferences.getString(strD, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] bArrB = c.d.b.a.b.k.e.b(string);
                x32 x32Var = x32.f8300c;
                sc2 sc2VarA = sc2.A(x32.B(bArrB, 0, bArrB.length));
                String strV = sc2VarA.v();
                File fileW = wh1.w(strV, "pcam.jar", c());
                if (!fileW.exists()) {
                    fileW = wh1.w(strV, "pcam", c());
                }
                File fileW2 = wh1.w(strV, "pcbc", c());
                if (fileW.exists() && fileW2.exists()) {
                    return sc2VarA;
                }
            } catch (j52 unused) {
            }
        }
        return null;
    }

    public final File c() {
        File file = new File(this.f8809a, Integer.toString(this.f8812d.f6243b));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public final String d() {
        return c.a.a.a.a.o(17, "FBAMTD", this.f8812d.f6243b);
    }

    public final String e() {
        return c.a.a.a.a.o(17, "LATMTD", this.f8812d.f6243b);
    }
}
