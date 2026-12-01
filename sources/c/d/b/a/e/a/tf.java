package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class tf extends uf implements f8<ir> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ir f7475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f7476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowManager f7477e;
    public final h2 f;
    public DisplayMetrics g;
    public float h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;

    public tf(ir irVar, Context context, h2 h2Var) {
        super(irVar, "");
        this.i = -1;
        this.j = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.f7475c = irVar;
        this.f7476d = context;
        this.f = h2Var;
        this.f7477e = (WindowManager) context.getSystemService("window");
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(ir irVar, Map map) {
        int i;
        JSONObject jSONObjectPut;
        this.g = new DisplayMetrics();
        Display defaultDisplay = this.f7477e.getDefaultDisplay();
        defaultDisplay.getMetrics(this.g);
        this.h = this.g.density;
        this.k = defaultDisplay.getRotation();
        ct2 ct2Var = ct2.j;
        im imVar = ct2Var.f3976a;
        DisplayMetrics displayMetrics = this.g;
        this.i = Math.round(displayMetrics.widthPixels / displayMetrics.density);
        im imVar2 = ct2Var.f3976a;
        DisplayMetrics displayMetrics2 = this.g;
        this.j = Math.round(displayMetrics2.heightPixels / displayMetrics2.density);
        Activity activityH = this.f7475c.h();
        if (activityH == null || activityH.getWindow() == null) {
            this.l = this.i;
            i = this.j;
        } else {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            int[] iArrO = c.d.b.a.a.v.b.g1.o(activityH);
            im imVar3 = ct2Var.f3976a;
            this.l = im.i(this.g, iArrO[0]);
            im imVar4 = ct2Var.f3976a;
            i = im.i(this.g, iArrO[1]);
        }
        this.m = i;
        if (this.f7475c.q().d()) {
            this.n = this.i;
            this.o = this.j;
        } else {
            this.f7475c.measure(0, 0);
        }
        e(this.i, this.j, this.l, this.m, this.h, this.k);
        h2 h2Var = this.f;
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        boolean zC = h2Var.c(intent);
        h2 h2Var2 = this.f;
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        boolean zC2 = h2Var2.c(intent2);
        boolean zB = this.f.b();
        boolean zA = this.f.a();
        ir irVar2 = this.f7475c;
        try {
            jSONObjectPut = new JSONObject().put("sms", zC2).put("tel", zC).put("calendar", zB).put("storePicture", zA).put("inlineVideo", true);
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while obtaining the MRAID capabilities.", e2);
            jSONObjectPut = null;
        }
        irVar2.h0("onDeviceFeaturesReceived", jSONObjectPut);
        int[] iArr = new int[2];
        this.f7475c.getLocationOnScreen(iArr);
        ct2 ct2Var2 = ct2.j;
        f(ct2Var2.f3976a.a(this.f7476d, iArr[0]), ct2Var2.f3976a.a(this.f7476d, iArr[1]));
        if (b.v.c.A1(2)) {
            b.v.c.s1("Dispatching Ready Event.");
        }
        try {
            this.f7673a.h0("onReadyEventReceived", new JSONObject().put("js", this.f7475c.o().f7519b));
        } catch (JSONException e3) {
            b.v.c.p1("Error occurred while dispatching ready Event.", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e A[PHI: r1
      0x006e: PHI (r1v5 int) = (r1v4 int), (r1v10 int) binds: [B:11:0x0045, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void f(int i, int i2) {
        int i3;
        Context context = this.f7476d;
        int i4 = 0;
        if (context instanceof Activity) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            i3 = c.d.b.a.a.v.b.g1.p((Activity) context)[0];
        } else {
            i3 = 0;
        }
        if (this.f7475c.q() == null || !this.f7475c.q().d()) {
            int width = this.f7475c.getWidth();
            int height = this.f7475c.getHeight();
            o2<Boolean> o2Var = w2.J;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                if (width == 0) {
                    width = this.f7475c.q() != null ? this.f7475c.q().f8228c : 0;
                }
                if (height != 0) {
                    i4 = height;
                } else if (this.f7475c.q() != null) {
                    i4 = this.f7475c.q().f8227b;
                }
            } else {
                i4 = height;
            }
            this.n = ct2Var.f3976a.a(this.f7476d, width);
            this.o = ct2Var.f3976a.a(this.f7476d, i4);
        }
        try {
            this.f7673a.h0("onDefaultPositionReceived", new JSONObject().put("x", i).put("y", i2 - i3).put("width", this.n).put("height", this.o));
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while dispatching default position.", e2);
        }
        of ofVar = ((pr) this.f7475c.L0()).t;
        if (ofVar != null) {
            ofVar.f6465e = i;
            ofVar.f = i2;
        }
    }
}
