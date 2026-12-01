package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class gv0 implements ig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ig f4872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ig f4873b;

    public gv0(ig igVar, ig igVar2) {
        this.f4872a = igVar;
        this.f4873b = igVar2;
    }

    @Override // c.d.b.a.e.a.ig
    public final void D(c.d.b.a.c.a aVar) {
        a().D(aVar);
    }

    @Override // c.d.b.a.e.a.ig
    public final void Z(c.d.b.a.c.a aVar) {
        a().Z(aVar);
    }

    public final ig a() {
        return ((Boolean) ct2.j.f.a(w2.V2)).booleanValue() ? this.f4872a : this.f4873b;
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a a0(String str, WebView webView, String str2, String str3, String str4, kg kgVar, jg jgVar, String str5) {
        return a().a0(str, webView, "", "javascript", str4, kgVar, jgVar, str5);
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a b0(String str, WebView webView, String str2, String str3, String str4, String str5, kg kgVar, jg jgVar, String str6) {
        return a().b0(str, webView, "", "javascript", str4, str5, kgVar, jgVar, str6);
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a c0(String str, WebView webView, String str2, String str3, String str4) {
        return a().c0(str, webView, "", "javascript", str4);
    }

    @Override // c.d.b.a.e.a.ig
    public final String d0(Context context) {
        return a().d0(context);
    }

    @Override // c.d.b.a.e.a.ig
    public final void e0(c.d.b.a.c.a aVar, View view) {
        a().e0(aVar, view);
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a f0(String str, WebView webView, String str2, String str3, String str4, String str5) {
        return a().f0(str, webView, "", "javascript", str4, str5);
    }

    @Override // c.d.b.a.e.a.ig
    public final void g0(c.d.b.a.c.a aVar, View view) {
        a().g0(aVar, view);
    }

    @Override // c.d.b.a.e.a.ig
    public final boolean h0(Context context) {
        return a().h0(context);
    }
}
