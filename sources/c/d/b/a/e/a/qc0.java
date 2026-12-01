package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.lang.reflect.Method;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
public final class qc0 implements r40, da0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gk f6845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f6846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yk f6847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f6848e;
    public String f;
    public final fo2 g;

    public qc0(gk gkVar, Context context, yk ykVar, View view, fo2 fo2Var) {
        this.f6845b = gkVar;
        this.f6846c = context;
        this.f6847d = ykVar;
        this.f6848e = view;
        this.g = fo2Var;
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
        View view = this.f6848e;
        if (view != null && this.f != null) {
            yk ykVar = this.f6847d;
            final Context context = view.getContext();
            final String str = this.f;
            if (ykVar.f(context) && (context instanceof Activity)) {
                if (yk.m(context)) {
                    ykVar.d("setScreenName", new xk(context, str) { // from class: c.d.b.a.e.a.qk

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final Context f6895a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final String f6896b;

                        {
                            this.f6895a = context;
                            this.f6896b = str;
                        }

                        @Override // c.d.b.a.e.a.xk
                        public final void a(ys ysVar) {
                            Context context2 = this.f6895a;
                            ysVar.P2(new c.d.b.a.c.b(context2), this.f6896b, context2.getPackageName());
                        }
                    });
                } else if (ykVar.c(context, "com.google.firebase.analytics.FirebaseAnalytics", ykVar.h, false)) {
                    Method declaredMethod = ykVar.i.get("setCurrentScreen");
                    if (declaredMethod == null) {
                        try {
                            declaredMethod = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                            ykVar.i.put("setCurrentScreen", declaredMethod);
                        } catch (Exception unused) {
                            ykVar.a("setCurrentScreen", false);
                            declaredMethod = null;
                        }
                    }
                    try {
                        declaredMethod.invoke(ykVar.h.get(), (Activity) context, str, context.getPackageName());
                    } catch (Exception unused2) {
                        ykVar.a("setCurrentScreen", false);
                    }
                }
            }
        }
        this.f6845b.a(true);
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
        this.f6845b.a(false);
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
    }

    @Override // c.d.b.a.e.a.da0
    public final void h() {
        yk ykVar = this.f6847d;
        Context context = this.f6846c;
        String str = "";
        if (ykVar.f(context)) {
            if (yk.m(context)) {
                str = (String) ykVar.e("getCurrentScreenNameOrScreenClass", "", pk.f6685a);
            } else if (ykVar.c(context, "com.google.android.gms.measurement.AppMeasurement", ykVar.g, true)) {
                try {
                    String str2 = (String) ykVar.o(context, "getCurrentScreenName").invoke(ykVar.g.get(), new Object[0]);
                    if (str2 == null) {
                        str2 = (String) ykVar.o(context, "getCurrentScreenClass").invoke(ykVar.g.get(), new Object[0]);
                    }
                    if (str2 != null) {
                        str = str2;
                    }
                } catch (Exception unused) {
                    ykVar.a("getCurrentScreenName", false);
                }
            }
        }
        this.f = str;
        String strValueOf = String.valueOf(str);
        String str3 = this.g == fo2.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial";
        this.f = str3.length() != 0 ? strValueOf.concat(str3) : new String(strValueOf);
    }

    @Override // c.d.b.a.e.a.r40
    @ParametersAreNonnullByDefault
    public final void y(mi miVar, String str, String str2) {
        if (this.f6847d.f(this.f6846c)) {
            try {
                yk ykVar = this.f6847d;
                Context context = this.f6846c;
                ykVar.l(context, ykVar.i(context), this.f6845b.f4796d, ((ki) miVar).f5644b, ((ki) miVar).f5645c);
            } catch (RemoteException e2) {
                b.v.c.w1("Remote Exception to get reward item.", e2);
            }
        }
    }

    @Override // c.d.b.a.e.a.da0
    public final void zza() {
    }
}
