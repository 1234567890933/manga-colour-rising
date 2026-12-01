package c.d.b.a.e.a;

import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class uf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hk0 f7675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ej0 f7676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ux f7677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final se0 f7678d;

    public uf0(hk0 hk0Var, ej0 ej0Var, ux uxVar, se0 se0Var) {
        this.f7675a = hk0Var;
        this.f7676b = ej0Var;
        this.f7677c = uxVar;
        this.f7678d = se0Var;
    }

    public final View a() {
        ir irVarA = this.f7675a.a(hs2.t(), null, null);
        irVarA.J().setVisibility(8);
        irVarA.G("/sendMessageToSdk", new f8(this) { // from class: c.d.b.a.e.a.of0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final uf0 f6466a;

            {
                this.f6466a = this;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                this.f6466a.f7676b.d("sendMessageToNativeJs", map);
            }
        });
        irVarA.G("/adMuted", new f8(this) { // from class: c.d.b.a.e.a.pf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final uf0 f6659a;

            {
                this.f6659a = this;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                this.f6659a.f7678d.r();
            }
        });
        ej0 ej0Var = this.f7676b;
        ej0Var.b("/loadHtml", new dj0(ej0Var, new WeakReference(irVarA), "/loadHtml", new f8(this) { // from class: c.d.b.a.e.a.qf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final uf0 f6864a;

            {
                this.f6864a = this;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, final Map map) {
                final uf0 uf0Var = this.f6864a;
                ir irVar = (ir) obj;
                ((pr) irVar.L0()).h = new ss(uf0Var, map) { // from class: c.d.b.a.e.a.tf0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final uf0 f7478b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final Map f7479c;

                    {
                        this.f7478b = uf0Var;
                        this.f7479c = map;
                    }

                    @Override // c.d.b.a.e.a.ss
                    public final void a(boolean z) {
                        uf0 uf0Var2 = this.f7478b;
                        Map map2 = this.f7479c;
                        Objects.requireNonNull(uf0Var2);
                        HashMap map3 = new HashMap();
                        map3.put("messageType", "htmlLoaded");
                        map3.put("id", (String) map2.get("id"));
                        uf0Var2.f7676b.d("sendMessageToNativeJs", map3);
                    }
                };
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    irVar.loadData(str, "text/html", "UTF-8");
                } else {
                    irVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                }
            }
        }));
        ej0 ej0Var2 = this.f7676b;
        ej0Var2.b("/showOverlay", new dj0(ej0Var2, new WeakReference(irVarA), "/showOverlay", new f8(this) { // from class: c.d.b.a.e.a.rf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final uf0 f7086a;

            {
                this.f7086a = this;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                uf0 uf0Var = this.f7086a;
                Objects.requireNonNull(uf0Var);
                b.v.c.s1("Showing native ads overlay.");
                ((ir) obj).J().setVisibility(0);
                uf0Var.f7677c.g = true;
            }
        }));
        ej0 ej0Var3 = this.f7676b;
        ej0Var3.b("/hideOverlay", new dj0(ej0Var3, new WeakReference(irVarA), "/hideOverlay", new f8(this) { // from class: c.d.b.a.e.a.sf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final uf0 f7264a;

            {
                this.f7264a = this;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                uf0 uf0Var = this.f7264a;
                Objects.requireNonNull(uf0Var);
                b.v.c.s1("Hiding native ads overlay.");
                ((ir) obj).J().setVisibility(8);
                uf0Var.f7677c.g = false;
            }
        }));
        return irVarA.J();
    }
}
