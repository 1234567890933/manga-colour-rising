package c.d.b.a.a.v;

import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.ha2;
import c.d.b.a.e.a.im;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f3169a;

    public o(t tVar) {
        this.f3169a = tVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        c.d.b.a.e.a.g gVar = this.f3169a.h;
        if (gVar != null) {
            try {
                gVar.a0(b.v.c.d1(1, null, null));
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
        c.d.b.a.e.a.g gVar2 = this.f3169a.h;
        if (gVar2 != null) {
            try {
                gVar2.L(0);
            } catch (RemoteException e3) {
                b.v.c.z1("#007 Could not call remote method.", e3);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int iK = 0;
        if (str.startsWith(this.f3169a.E3())) {
            return false;
        }
        if (str.startsWith("gmsg://noAdLoaded")) {
            c.d.b.a.e.a.g gVar = this.f3169a.h;
            if (gVar != null) {
                try {
                    gVar.a0(b.v.c.d1(3, null, null));
                } catch (RemoteException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
            c.d.b.a.e.a.g gVar2 = this.f3169a.h;
            if (gVar2 != null) {
                try {
                    gVar2.L(3);
                } catch (RemoteException e3) {
                    e = e3;
                    b.v.c.z1("#007 Could not call remote method.", e);
                }
            }
        } else if (str.startsWith("gmsg://scriptLoadFailed")) {
            c.d.b.a.e.a.g gVar3 = this.f3169a.h;
            if (gVar3 != null) {
                try {
                    gVar3.a0(b.v.c.d1(1, null, null));
                } catch (RemoteException e4) {
                    b.v.c.z1("#007 Could not call remote method.", e4);
                }
            }
            c.d.b.a.e.a.g gVar4 = this.f3169a.h;
            if (gVar4 != null) {
                try {
                    gVar4.L(0);
                } catch (RemoteException e5) {
                    e = e5;
                    b.v.c.z1("#007 Could not call remote method.", e);
                }
            }
        } else {
            if (!str.startsWith("gmsg://adResized")) {
                if (str.startsWith("gmsg://")) {
                    return true;
                }
                c.d.b.a.e.a.g gVar5 = this.f3169a.h;
                if (gVar5 != null) {
                    try {
                        gVar5.c();
                    } catch (RemoteException e6) {
                        b.v.c.z1("#007 Could not call remote method.", e6);
                    }
                }
                t tVar = this.f3169a;
                if (tVar.i != null) {
                    Uri uriB = Uri.parse(str);
                    try {
                        uriB = tVar.i.b(uriB, tVar.f3181e, null, null);
                    } catch (ha2 e7) {
                        b.v.c.w1("Unable to process ad data", e7);
                    }
                    str = uriB.toString();
                }
                t tVar2 = this.f3169a;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                tVar2.f3181e.startActivity(intent);
                return true;
            }
            c.d.b.a.e.a.g gVar6 = this.f3169a.h;
            if (gVar6 != null) {
                try {
                    gVar6.d();
                } catch (RemoteException e8) {
                    b.v.c.z1("#007 Could not call remote method.", e8);
                }
            }
            t tVar3 = this.f3169a;
            Objects.requireNonNull(tVar3);
            String queryParameter = Uri.parse(str).getQueryParameter("height");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    im imVar = ct2.j.f3976a;
                    iK = im.k(tVar3.f3181e, Integer.parseInt(queryParameter));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.f3169a.D3(iK);
        return true;
    }
}
