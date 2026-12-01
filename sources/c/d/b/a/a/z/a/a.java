package c.d.b.a.a.z.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.RemoteException;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.e.a.ah;
import c.d.b.a.e.a.at2;
import c.d.b.a.e.a.bh;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.gs2;
import c.d.b.a.e.a.h1;
import c.d.b.a.e.a.ll;
import c.d.b.a.e.a.pl;
import c.d.b.a.e.a.ss2;
import c.d.b.a.e.a.uc;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f3202b;

    public a(WebView webView) {
        this.f3202b = webView;
        this.f3201a = webView.getContext();
    }

    @JavascriptInterface
    @TargetApi(21)
    public String getQueryInfo() {
        ll llVar;
        String str;
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        String string = UUID.randomUUID().toString();
        Context context = this.f3201a;
        c.d.b.a.a.b bVar = c.d.b.a.a.b.BANNER;
        c.d.b.a.e.a.g1 g1Var2 = new c.d.b.a.e.a.g1();
        g1Var2.f4679d.add("B3EEABB8EE11C2BE770B684D95219ECB");
        h1 h1Var = new h1(g1Var2);
        d dVar = new d(this, string);
        synchronized (bh.class) {
            if (bh.f3715a == null) {
                at2 at2Var = ct2.j.f3977b;
                uc ucVar = new uc();
                Objects.requireNonNull(at2Var);
                bh.f3715a = new ss2(context, ucVar).d(context, false);
            }
            llVar = bh.f3715a;
        }
        if (llVar != null) {
            try {
                llVar.O1(new c.d.b.a.c.b(context), new pl(null, bVar.name(), null, gs2.f4851a.a(context, h1Var)), new ah(dVar));
            } catch (RemoteException unused) {
                str = "Internal Error.";
                dVar.a(str);
            }
            return string;
        }
        str = "Internal Error, query info generator is null.";
        dVar.a(str);
        return string;
    }
}
