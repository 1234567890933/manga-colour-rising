package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hk0 f3881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ej0 f3882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewTreeObserver.OnScrollChangedListener f3883c = null;

    public cg0(hk0 hk0Var, ej0 ej0Var) {
        this.f3881a = hk0Var;
        this.f3882b = ej0Var;
    }

    public static final int b(Context context, String str, int i) {
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        im imVar = ct2.j.f3976a;
        return im.d(context.getResources().getDisplayMetrics(), i);
    }

    public final View a(final View view, final WindowManager windowManager) {
        ir irVarA = this.f3881a.a(hs2.t(), null, null);
        irVarA.J().setVisibility(4);
        irVarA.J().setContentDescription("policy_validator");
        irVarA.G("/sendMessageToSdk", new f8(this) { // from class: c.d.b.a.e.a.wf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cg0 f8142a;

            {
                this.f8142a = this;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                this.f8142a.f3882b.d("sendMessageToNativeJs", map);
            }
        });
        irVarA.G("/hideValidatorOverlay", new f8(this, windowManager, view) { // from class: c.d.b.a.e.a.xf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cg0 f8359a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final WindowManager f8360b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final View f8361c;

            {
                this.f8359a = this;
                this.f8360b = windowManager;
                this.f8361c = view;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                cg0 cg0Var = this.f8359a;
                WindowManager windowManager2 = this.f8360b;
                View view2 = this.f8361c;
                ir irVar = (ir) obj;
                Objects.requireNonNull(cg0Var);
                b.v.c.h1("Hide native ad policy validator overlay.");
                irVar.J().setVisibility(8);
                if (irVar.J().getWindowToken() != null) {
                    windowManager2.removeView(irVar.J());
                }
                irVar.destroy();
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                if (cg0Var.f3883c == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                    return;
                }
                viewTreeObserver.removeOnScrollChangedListener(cg0Var.f3883c);
            }
        });
        irVarA.G("/open", new p8(null, null, null, null, null));
        ej0 ej0Var = this.f3882b;
        ej0Var.b("/loadNativeAdPolicyViolations", new dj0(ej0Var, new WeakReference(irVarA), "/loadNativeAdPolicyViolations", new f8(this, view, windowManager) { // from class: c.d.b.a.e.a.yf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cg0 f8547a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final View f8548b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final WindowManager f8549c;

            {
                this.f8547a = this;
                this.f8548b = view;
                this.f8549c = windowManager;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                cg0 cg0Var = this.f8547a;
                View view2 = this.f8548b;
                WindowManager windowManager2 = this.f8549c;
                ir irVar = (ir) obj;
                Objects.requireNonNull(cg0Var);
                ((pr) irVar.L0()).h = new ss(cg0Var, map) { // from class: c.d.b.a.e.a.bg0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final cg0 f3704b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final Map f3705c;

                    {
                        this.f3704b = cg0Var;
                        this.f3705c = map;
                    }

                    @Override // c.d.b.a.e.a.ss
                    public final void a(boolean z) {
                        cg0 cg0Var2 = this.f3704b;
                        Map map2 = this.f3705c;
                        Objects.requireNonNull(cg0Var2);
                        HashMap map3 = new HashMap();
                        map3.put("messageType", "validatorHtmlLoaded");
                        map3.put("id", (String) map2.get("id"));
                        cg0Var2.f3882b.d("sendMessageToNativeJs", map3);
                    }
                };
                if (map == null) {
                    return;
                }
                Context context = view2.getContext();
                String str = (String) map.get("validator_width");
                o2<Integer> o2Var = w2.B4;
                ct2 ct2Var = ct2.j;
                int iB = cg0.b(context, str, ((Integer) ct2Var.f.a(o2Var)).intValue());
                int iB2 = cg0.b(context, (String) map.get("validator_height"), ((Integer) ct2Var.f.a(w2.C4)).intValue());
                int iB3 = cg0.b(context, (String) map.get("validator_x"), 0);
                int iB4 = cg0.b(context, (String) map.get("validator_y"), 0);
                irVar.a0(ws.c(iB, iB2));
                try {
                    irVar.c0().getSettings().setUseWideViewPort(((Boolean) ct2Var.f.a(w2.D4)).booleanValue());
                    irVar.c0().getSettings().setLoadWithOverviewMode(((Boolean) ct2Var.f.a(w2.E4)).booleanValue());
                } catch (NullPointerException unused) {
                }
                WindowManager.LayoutParams layoutParamsV1 = b.v.c.v1();
                layoutParamsV1.x = iB3;
                layoutParamsV1.y = iB4;
                windowManager2.updateViewLayout(irVar.J(), layoutParamsV1);
                String str2 = (String) map.get("orientation");
                Rect rect = new Rect();
                if (view2.getGlobalVisibleRect(rect)) {
                    cg0Var.f3883c = new ViewTreeObserver.OnScrollChangedListener(view2, irVar, str2, layoutParamsV1, (("1".equals(str2) || "2".equals(str2)) ? rect.bottom : rect.top) - iB4, windowManager2) { // from class: c.d.b.a.e.a.ag0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final View f3479b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final ir f3480c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final String f3481d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final WindowManager.LayoutParams f3482e;
                        public final int f;
                        public final WindowManager g;

                        {
                            this.f3479b = view2;
                            this.f3480c = irVar;
                            this.f3481d = str2;
                            this.f3482e = layoutParamsV1;
                            this.f = i;
                            this.g = windowManager2;
                        }

                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            View view3 = this.f3479b;
                            ir irVar2 = this.f3480c;
                            String str3 = this.f3481d;
                            WindowManager.LayoutParams layoutParams = this.f3482e;
                            int i = this.f;
                            WindowManager windowManager3 = this.g;
                            Rect rect2 = new Rect();
                            if (!view3.getGlobalVisibleRect(rect2) || irVar2.J().getWindowToken() == null) {
                                return;
                            }
                            layoutParams.y = (("1".equals(str3) || "2".equals(str3)) ? rect2.bottom : rect2.top) - i;
                            windowManager3.updateViewLayout(irVar2.J(), layoutParams);
                        }
                    };
                    ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                    if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnScrollChangedListener(cg0Var.f3883c);
                    }
                }
                String str3 = (String) map.get("overlay_url");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                irVar.loadUrl(str3);
            }
        }));
        ej0 ej0Var2 = this.f3882b;
        ej0Var2.b("/showValidatorOverlay", new dj0(ej0Var2, new WeakReference(irVarA), "/showValidatorOverlay", zf0.f8744a));
        return irVarA.J();
    }
}
