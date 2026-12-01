package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ww0 implements hv0<hb0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dc0 f8258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f8259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf1 f8260d;

    public ww0(Context context, Executor executor, dc0 dc0Var, vf1 vf1Var) {
        this.f8257a = context;
        this.f8258b = dc0Var;
        this.f8259c = executor;
        this.f8260d = vf1Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        String string;
        Context context = this.f8257a;
        if (!(context instanceof Activity) || !q3.a(context)) {
            return false;
        }
        try {
            string = wf1Var.u.getString("tab_url");
        } catch (Exception unused) {
            string = null;
        }
        return !TextUtils.isEmpty(string);
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<hb0> b(final hg1 hg1Var, final wf1 wf1Var) {
        String string;
        try {
            string = wf1Var.u.getString("tab_url");
        } catch (Exception unused) {
            string = null;
        }
        final Uri uri = string != null ? Uri.parse(string) : null;
        return hu0.s(hu0.a(null), new is1(this, uri, hg1Var, wf1Var) { // from class: c.d.b.a.e.a.uw0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ww0 f7806a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Uri f7807b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final hg1 f7808c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final wf1 f7809d;

            {
                this.f7806a = this;
                this.f7807b = uri;
                this.f7808c = hg1Var;
                this.f7809d = wf1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                ww0 ww0Var = this.f7806a;
                Uri uri2 = this.f7807b;
                hg1 hg1Var2 = this.f7808c;
                wf1 wf1Var2 = this.f7809d;
                Objects.requireNonNull(ww0Var);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    Bundle bundle = new Bundle();
                    bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent.putExtras(bundle);
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    intent.setData(uri2);
                    c.d.b.a.a.v.a.f fVar = new c.d.b.a.a.v.a.f(intent, null);
                    final dn dnVar = new dn();
                    ib0 ib0VarC = ww0Var.f8258b.c(new m10(hg1Var2, wf1Var2, null), new lb0(new lc0(dnVar) { // from class: c.d.b.a.e.a.vw0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final dn f8048a;

                        {
                            this.f8048a = dnVar;
                        }

                        @Override // c.d.b.a.e.a.lc0
                        public final void a(boolean z, Context context) {
                            dn dnVar2 = this.f8048a;
                            try {
                                c.d.b.a.a.v.a.p pVar = c.d.b.a.a.v.u.B.f3183b;
                                c.d.b.a.a.v.a.p.a(context, (AdOverlayInfoParcel) dnVar2.get(), true);
                            } catch (Exception unused2) {
                            }
                        }
                    }, null));
                    dnVar.a(new AdOverlayInfoParcel(fVar, null, ib0VarC.i(), null, new tm(0, 0, false, false, false), null));
                    ww0Var.f8260d.b(2, 3);
                    return hu0.a(ib0VarC.h());
                } catch (Throwable th) {
                    b.v.c.p1("Error in CustomTabsAdRenderer", th);
                    throw th;
                }
            }
        }, this.f8259c);
    }
}
