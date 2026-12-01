package c.d.b.a.a.v.b;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.dt1;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.zm;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3086e;
    public int g;
    public PointF h;
    public PointF i;
    public Handler j;
    public int f = 0;
    public Runnable k = new Runnable(this) { // from class: c.d.b.a.a.v.b.f

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f3057b;

        {
            this.f3057b = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = this.f3057b;
            lVar.f = 4;
            lVar.b();
        }
    };

    public l(Context context) {
        this.f3082a = context;
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        uVar.q.a();
        this.j = uVar.q.f3074b;
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.f = 0;
            this.h = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i = this.f;
        if (i == -1) {
            return;
        }
        if (i == 0) {
            if (actionMasked == 5) {
                this.f = 5;
                this.i = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                this.j.postDelayed(this.k, ((Long) ct2.j.f.a(w2.w2)).longValue());
                return;
            }
            return;
        }
        if (i == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z = false;
                for (int i2 = 0; i2 < historySize; i2++) {
                    z |= !c(motionEvent.getHistoricalX(0, i2), motionEvent.getHistoricalY(0, i2), motionEvent.getHistoricalX(1, i2), motionEvent.getHistoricalY(1, i2));
                }
                if (c(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z) {
                    return;
                }
            }
            this.f = -1;
            this.j.removeCallbacks(this.k);
        }
    }

    public final void b() {
        String str;
        try {
            if (!(this.f3082a instanceof Activity)) {
                b.v.c.s1("Can not create dialog without Activity Context");
                return;
            }
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            o oVar = uVar.m;
            synchronized (oVar.f3098a) {
                str = oVar.f3100c;
            }
            String str2 = "Creative Preview (Enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative Preview";
            }
            String str3 = true != uVar.m.c() ? "Troubleshooting" : "Troubleshooting (Enabled)";
            ArrayList arrayList = new ArrayList();
            arrayList.add("Ad Information");
            final int size = arrayList.size() - 1;
            arrayList.add(str2);
            final int size2 = arrayList.size() - 1;
            arrayList.add(str3);
            final int size3 = arrayList.size() - 1;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f3082a, uVar.f3186e.m());
            builder.setTitle("Select a Debug Mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener(this, size, size2, size3) { // from class: c.d.b.a.a.v.b.g

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final l f3059b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final int f3060c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final int f3061d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final int f3062e;

                {
                    this.f3059b = this;
                    this.f3060c = size;
                    this.f3061d = size2;
                    this.f3062e = size3;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x007e  */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dt1 dt1Var;
                    Runnable runnable;
                    final String strTrim;
                    final l lVar = this.f3059b;
                    int i2 = this.f3060c;
                    int i3 = this.f3061d;
                    int i4 = this.f3062e;
                    Objects.requireNonNull(lVar);
                    if (i != i2) {
                        if (i == i3) {
                            b.v.c.h1("Debug mode [Creative Preview] selected.");
                            dt1Var = zm.f8791a;
                            runnable = new Runnable(lVar) { // from class: c.d.b.a.a.v.b.j

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final l f3077b;

                                {
                                    this.f3077b = lVar;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    l lVar2 = this.f3077b;
                                    Objects.requireNonNull(lVar2);
                                    o oVar2 = c.d.b.a.a.v.u.B.m;
                                    Context context = lVar2.f3082a;
                                    String str4 = lVar2.f3084c;
                                    String str5 = lVar2.f3085d;
                                    Objects.requireNonNull(oVar2);
                                    String strE = o.e(context, oVar2.g(context, (String) ct2.j.f.a(w2.y2), str4, str5).toString(), str5);
                                    if (TextUtils.isEmpty(strE)) {
                                        b.v.c.h1("Not linked for in app preview.");
                                    } else {
                                        try {
                                            JSONObject jSONObject = new JSONObject(strE.trim());
                                            String strOptString = jSONObject.optString("gct");
                                            oVar2.f3102e = jSONObject.optString("status");
                                            synchronized (oVar2.f3098a) {
                                                oVar2.f3100c = strOptString;
                                            }
                                            if ("2".equals(oVar2.f3102e)) {
                                                b.v.c.h1("Creative is not pushed for this device.");
                                                oVar2.d(context, "There was no creative pushed from DFP to the device.", false, false);
                                                return;
                                            } else if ("1".equals(oVar2.f3102e)) {
                                                b.v.c.h1("The app is not linked for creative preview.");
                                                oVar2.f(context, str4, str5);
                                                return;
                                            } else {
                                                if ("0".equals(oVar2.f3102e)) {
                                                    b.v.c.h1("Device is linked for in app preview.");
                                                    oVar2.d(context, "The device is successfully linked for creative preview.", false, true);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (JSONException e2) {
                                            b.v.c.w1("Fail to get in app preview response json.", e2);
                                        }
                                    }
                                    oVar2.d(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
                                }
                            };
                        } else {
                            if (i != i4) {
                                return;
                            }
                            b.v.c.h1("Debug mode [Troubleshooting] selected.");
                            dt1Var = zm.f8791a;
                            runnable = new Runnable(lVar) { // from class: c.d.b.a.a.v.b.k

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final l f3079b;

                                {
                                    this.f3079b = lVar;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    l lVar2 = this.f3079b;
                                    Objects.requireNonNull(lVar2);
                                    o oVar2 = c.d.b.a.a.v.u.B.m;
                                    Context context = lVar2.f3082a;
                                    String str4 = lVar2.f3084c;
                                    String str5 = lVar2.f3085d;
                                    String str6 = lVar2.f3086e;
                                    boolean zC = oVar2.c();
                                    String strE = o.e(context, oVar2.g(context, (String) ct2.j.f.a(w2.z2), str4, str5).toString(), str5);
                                    if (TextUtils.isEmpty(strE)) {
                                        b.v.c.h1("Not linked for debug signals.");
                                    } else {
                                        try {
                                            boolean zEquals = "1".equals(new JSONObject(strE.trim()).optString("debug_mode"));
                                            synchronized (oVar2.f3098a) {
                                                oVar2.f3101d = zEquals;
                                            }
                                            if (zEquals) {
                                                if (!zC && !TextUtils.isEmpty(str6)) {
                                                    oVar2.b(context, str5, str6, str4);
                                                }
                                                b.v.c.h1("Device is linked for debug signals.");
                                                oVar2.d(context, "The device is successfully linked for troubleshooting.", false, true);
                                                return;
                                            }
                                        } catch (JSONException e2) {
                                            b.v.c.w1("Fail to get debug mode response json.", e2);
                                        }
                                    }
                                    oVar2.f(context, str4, str5);
                                }
                            };
                        }
                        dt1Var.execute(runnable);
                        return;
                    }
                    if (!(lVar.f3082a instanceof Activity)) {
                        b.v.c.s1("Can not create dialog without Activity Context");
                        return;
                    }
                    String str4 = lVar.f3083b;
                    if (TextUtils.isEmpty(str4)) {
                        strTrim = "No debug information";
                    } else {
                        Uri uriBuild = new Uri.Builder().encodedQuery(str4.replaceAll("\\+", "%20")).build();
                        StringBuilder sb = new StringBuilder();
                        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                        Map<String, String> mapM = g1.m(uriBuild);
                        for (String str5 : mapM.keySet()) {
                            sb.append(str5);
                            sb.append(" = ");
                            sb.append(mapM.get(str5));
                            sb.append("\n\n");
                        }
                        strTrim = sb.toString().trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            strTrim = "No debug information";
                        }
                    }
                    AlertDialog.Builder builder2 = new AlertDialog.Builder(lVar.f3082a);
                    builder2.setMessage(strTrim);
                    builder2.setTitle("Ad Information");
                    builder2.setPositiveButton("Share", new DialogInterface.OnClickListener(lVar, strTrim) { // from class: c.d.b.a.a.v.b.h

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final l f3068b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final String f3069c;

                        {
                            this.f3068b = lVar;
                            this.f3069c = strTrim;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i5) {
                            l lVar2 = this.f3068b;
                            String str6 = this.f3069c;
                            Objects.requireNonNull(lVar2);
                            g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
                            g1.k(lVar2.f3082a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str6), "Share via"));
                        }
                    });
                    builder2.setNegativeButton("Close", i.f3072b);
                    builder2.create().show();
                }
            });
            builder.create().show();
        } catch (WindowManager.BadTokenException e2) {
            b.v.c.O0("", e2);
        }
    }

    public final boolean c(float f, float f2, float f3, float f4) {
        return Math.abs(this.h.x - f) < ((float) this.g) && Math.abs(this.h.y - f2) < ((float) this.g) && Math.abs(this.i.x - f3) < ((float) this.g) && Math.abs(this.i.y - f4) < ((float) this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("{Dialog: ");
        sb.append(this.f3083b);
        sb.append(",DebugSignal: ");
        sb.append(this.f3086e);
        sb.append(",AFMA Version: ");
        sb.append(this.f3085d);
        sb.append(",Ad Unit ID: ");
        return c.a.a.a.a.f(sb, this.f3084c, "}");
    }
}
