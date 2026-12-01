package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import c.d.b.a.e.a.op1;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public class pr extends WebViewClient implements us {
    public static final /* synthetic */ int B = 0;
    public View.OnAttachStateChangeListener A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ir f6745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yn2 f6746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, List<f8<? super ir>>> f6747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6748e;
    public tr2 f;
    public c.d.b.a.a.v.a.r g;
    public ss h;
    public ts i;
    public j7 j;
    public l7 k;
    public boolean l;
    public boolean m;

    @GuardedBy("lock")
    public boolean n;

    @GuardedBy("lock")
    public boolean o;

    @GuardedBy("lock")
    public boolean p;
    public c.d.b.a.a.v.a.y q;
    public final tf r;
    public c.d.b.a.a.v.d s;
    public of t;
    public yj u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public final HashSet<String> z;

    public pr(ir irVar, yn2 yn2Var, boolean z) {
        tf tfVar = new tf(irVar, irVar.g0(), new h2(irVar.getContext()));
        this.f6747d = new HashMap<>();
        this.f6748e = new Object();
        this.f6746c = yn2Var;
        this.f6745b = irVar;
        this.n = z;
        this.r = tfVar;
        this.t = null;
        this.z = new HashSet<>(Arrays.asList(((String) ct2.j.f.a(w2.j3)).split(",")));
    }

    public static WebResourceResponse d() {
        if (((Boolean) ct2.j.f.a(w2.r0)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    public final WebResourceResponse A(String str, Map<String, String> map) {
        gn2 gn2VarB;
        try {
            String strQ0 = b.v.c.q0(str, this.f6745b.getContext(), this.y);
            if (!strQ0.equals(str)) {
                return e(strQ0, map);
            }
            jn2 jn2VarT = jn2.t(Uri.parse(str));
            if (jn2VarT != null && (gn2VarB = c.d.b.a.a.v.u.B.i.b(jn2VarT)) != null && gn2VarB.zza()) {
                return new WebResourceResponse("", "", gn2VarB.t());
            }
            if (pm.d() && d4.f4029b.d().booleanValue()) {
                return e(str, map);
            }
            return null;
        } catch (Exception e2) {
            e = e2;
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e, "AdWebViewClient.interceptRequest");
            return d();
        } catch (NoClassDefFoundError e3) {
            e = e3;
            am amVar2 = c.d.b.a.a.v.u.B.g;
            ih.c(amVar2.f3527e, amVar2.f).a(e, "AdWebViewClient.interceptRequest");
            return d();
        }
    }

    public final void a(final Uri uri) {
        String path = uri.getPath();
        List<f8<? super ir>> list = this.f6747d.get(path);
        if (path == null || list == null) {
            String strValueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("No GMSG handler found for GMSG: ");
            sb.append(strValueOf);
            b.v.c.w0(sb.toString());
            if (!((Boolean) ct2.j.f.a(w2.h4)).booleanValue() || c.d.b.a.a.v.u.B.g.a() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zm.f8791a.execute(new Runnable(strSubstring) { // from class: c.d.b.a.e.a.lr

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f5910b;

                {
                    this.f5910b = strSubstring;
                }

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String str = this.f5910b;
                    int i = pr.B;
                    z2 z2VarA = c.d.b.a.a.v.u.B.g.a();
                    if (z2VarA.g.contains(str)) {
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("sdkVersion", z2VarA.f);
                    linkedHashMap.put("ue", str);
                    z2VarA.b(z2VarA.a(z2VarA.f8671b, linkedHashMap), null);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        o2<Boolean> o2Var = w2.i3;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && this.z.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) ct2Var.f.a(w2.k3)).intValue()) {
                b.v.c.w0(path.length() != 0 ? "Parsing gmsg query params on BG thread: ".concat(path) : new String("Parsing gmsg query params on BG thread: "));
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                Callable callable = new Callable(uri) { // from class: c.d.b.a.a.v.b.z0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final Uri f3148a;

                    {
                        this.f3148a = uri;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Uri uri2 = this.f3148a;
                        op1 op1Var = g1.i;
                        g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
                        return g1.m(uri2);
                    }
                };
                Executor executor = g1Var.h;
                pt1 pt1Var = new pt1(callable);
                executor.execute(pt1Var);
                pt1Var.d(new vs1(pt1Var, new nr(this, list, path, uri)), zm.f8795e);
                return;
            }
        }
        c.d.b.a.a.v.b.g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
        g(c.d.b.a.a.v.b.g1.m(uri), list, path);
    }

    public final void b(tr2 tr2Var, j7 j7Var, c.d.b.a.a.v.a.r rVar, l7 l7Var, c.d.b.a.a.v.a.y yVar, boolean z, i8 i8Var, c.d.b.a.a.v.d dVar, fk0 fk0Var, yj yjVar, final uu0 uu0Var, final el1 el1Var, xm0 xm0Var, mk1 mk1Var, g8 g8Var) {
        f8<? super ir> f8Var;
        c.d.b.a.a.v.d dVar2 = dVar == null ? new c.d.b.a.a.v.d(this.f6745b.getContext(), yjVar) : dVar;
        this.t = new of(this.f6745b, fk0Var);
        this.u = yjVar;
        o2<Boolean> o2Var = w2.x0;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            v("/adMetadata", new i7(j7Var));
        }
        if (l7Var != null) {
            v("/appEvent", new k7(l7Var));
        }
        v("/backButton", e8.k);
        v("/refresh", e8.l);
        f8<ir> f8Var2 = e8.f4270a;
        v("/canOpenApp", o7.f6420a);
        v("/canOpenURLs", n7.f6206a);
        v("/canOpenIntents", p7.f6617a);
        v("/close", e8.f4274e);
        v("/customClose", e8.f);
        v("/instrument", e8.o);
        v("/delayPageLoaded", e8.q);
        v("/delayPageClosed", e8.r);
        v("/getLocationInfo", e8.s);
        v("/log", e8.h);
        v("/mraid", new m8(dVar2, this.t, fk0Var));
        v("/mraidLoaded", this.r);
        v("/open", new p8(dVar2, this.t, uu0Var, xm0Var, mk1Var));
        v("/precache", new rq());
        v("/touch", s7.f7222a);
        v("/video", e8.m);
        v("/videoMeta", e8.n);
        if (uu0Var == null || el1Var == null) {
            v("/click", q7.f6823a);
            f8Var = r7.f7021a;
        } else {
            v("/click", new f8(el1Var, uu0Var) { // from class: c.d.b.a.e.a.sg1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final el1 f7279a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final uu0 f7280b;

                {
                    this.f7279a = el1Var;
                    this.f7280b = uu0Var;
                }

                /* JADX WARN: Type inference failed for: r9v1, types: [c.d.b.a.e.a.ks, c.d.b.a.e.a.zq] */
                @Override // c.d.b.a.e.a.f8
                public final void a(Object obj, Map map) {
                    el1 el1Var2 = this.f7279a;
                    uu0 uu0Var2 = this.f7280b;
                    ?? r9 = (zq) obj;
                    String str = (String) map.get("u");
                    if (str == null) {
                        b.v.c.t1("URL missing from click GMSG.");
                        return;
                    }
                    String strA = e8.a(r9, str);
                    if (!r9.x().d0) {
                        el1Var2.b(strA);
                        return;
                    }
                    c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                    long jA = uVar.j.a();
                    String str2 = ((fs) r9).r().f8746b;
                    c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
                    uu0Var2.a(new su0(uu0Var2, new xu0(jA, str2, strA, true != c.d.b.a.a.v.b.g1.f(((ks) r9).getContext()) ? 1 : 2)));
                }
            });
            f8Var = new f8(el1Var, uu0Var) { // from class: c.d.b.a.e.a.tg1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final el1 f7482a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final uu0 f7483b;

                {
                    this.f7482a = el1Var;
                    this.f7483b = uu0Var;
                }

                @Override // c.d.b.a.e.a.f8
                public final void a(Object obj, Map map) {
                    el1 el1Var2 = this.f7482a;
                    uu0 uu0Var2 = this.f7483b;
                    zq zqVar = (zq) obj;
                    String str = (String) map.get("u");
                    if (str == null) {
                        b.v.c.t1("URL missing from httpTrack GMSG.");
                    } else if (zqVar.x().d0) {
                        uu0Var2.a(new su0(uu0Var2, new xu0(c.d.b.a.a.v.u.B.j.a(), ((fs) zqVar).r().f8746b, str, 2)));
                    } else {
                        el1Var2.f4355a.execute(new dl1(el1Var2, str));
                    }
                }
            };
        }
        v("/httpTrack", f8Var);
        if (c.d.b.a.a.v.u.B.x.f(this.f6745b.getContext())) {
            v("/logScionEvent", new l8(this.f6745b.getContext()));
        }
        if (i8Var != null) {
            v("/setInterstitialProperties", new h8(i8Var));
        }
        if (g8Var != null) {
            if (((Boolean) ct2Var.f.a(w2.g5)).booleanValue()) {
                v("/inspectorNetworkExtras", g8Var);
            }
        }
        this.f = tr2Var;
        this.g = rVar;
        this.j = j7Var;
        this.k = l7Var;
        this.q = yVar;
        this.s = dVar2;
        this.l = z;
    }

    public final void c(final View view, final yj yjVar, final int i) {
        if (!yjVar.b() || i <= 0) {
            return;
        }
        yjVar.c(view);
        if (yjVar.b()) {
            c.d.b.a.a.v.b.g1.i.postDelayed(new Runnable(this, view, yjVar, i) { // from class: c.d.b.a.e.a.jr

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final pr f5467b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final View f5468c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final yj f5469d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final int f5470e;

                {
                    this.f5467b = this;
                    this.f5468c = view;
                    this.f5469d = yjVar;
                    this.f5470e = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f5467b.c(this.f5468c, this.f5469d, this.f5470e - 1);
                }
            }, 100L);
        }
    }

    public final WebResourceResponse e(String str, Map<String, String> map) throws IOException {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i = 0;
            while (true) {
                i++;
                if (i > 20) {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                uVar.f3184c.A(this.f6745b.getContext(), this.f6745b.o().f7519b, false, httpURLConnection, false, 60000);
                pm pmVar = new pm(null);
                pmVar.a(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                pmVar.b(httpURLConnection, responseCode);
                if (responseCode < 300 || responseCode >= 400) {
                    c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
                    WebResourceResponse webResourceResponseN = c.d.b.a.a.v.b.g1.n(httpURLConnection);
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseN;
                }
                String headerField = httpURLConnection.getHeaderField("Location");
                if (headerField == null) {
                    throw new IOException("Missing Location header in redirect");
                }
                if (headerField.startsWith("tel:")) {
                    TrafficStats.clearThreadStatsTag();
                    return null;
                }
                URL url2 = new URL(url, headerField);
                String protocol = url2.getProtocol();
                if (protocol == null) {
                    b.v.c.t1("Protocol is null");
                    WebResourceResponse webResourceResponseD = d();
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseD;
                }
                if (!protocol.equals("http") && !protocol.equals("https")) {
                    b.v.c.t1(protocol.length() != 0 ? "Unsupported scheme: ".concat(protocol) : new String("Unsupported scheme: "));
                    WebResourceResponse webResourceResponseD2 = d();
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseD2;
                }
                b.v.c.h1(headerField.length() != 0 ? "Redirecting to ".concat(headerField) : new String("Redirecting to "));
                httpURLConnection.disconnect();
                url = url2;
            }
        } catch (Throwable th) {
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    public final void g(Map<String, String> map, List<f8<? super ir>> list, String str) {
        if (b.v.c.a1()) {
            b.v.c.w0(str.length() != 0 ? "Received GMSG: ".concat(str) : new String("Received GMSG: "));
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                b.v.c.w0(sb.toString());
            }
        }
        Iterator<f8<? super ir>> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(this.f6745b, map);
        }
    }

    public final void i(int i, int i2, boolean z) {
        this.r.f(i, i2);
        of ofVar = this.t;
        if (ofVar != null) {
            synchronized (ofVar.k) {
                ofVar.f6465e = i;
                ofVar.f = i2;
            }
        }
    }

    public final boolean k() {
        boolean z;
        synchronized (this.f6748e) {
            z = this.n;
        }
        return z;
    }

    public final boolean m() {
        boolean z;
        synchronized (this.f6748e) {
            z = this.o;
        }
        return z;
    }

    public final void n() {
        yj yjVar = this.u;
        if (yjVar != null) {
            WebView webViewC0 = this.f6745b.c0();
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (webViewC0.isAttachedToWindow()) {
                c(webViewC0, yjVar, 10);
                return;
            }
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.A;
            if (onAttachStateChangeListener != null) {
                ((View) this.f6745b).removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            mr mrVar = new mr(this, yjVar);
            this.A = mrVar;
            ((View) this.f6745b).addOnAttachStateChangeListener(mrVar);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        String strValueOf = String.valueOf(str);
        b.v.c.w0(strValueOf.length() != 0 ? "Loading resource: ".concat(strValueOf) : new String("Loading resource: "));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            a(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.f6748e) {
            if (this.f6745b.f0()) {
                b.v.c.w0("Blank page loaded, 1...");
                this.f6745b.u0();
                return;
            }
            this.v = true;
            ts tsVar = this.i;
            if (tsVar != null) {
                tsVar.a();
                this.i = null;
            }
            p();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.m = true;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.f6745b.D0(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    public final void p() {
        if (this.h != null && ((this.v && this.x <= 0) || this.w || this.m)) {
            if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue() && this.f6745b.l() != null) {
                b.v.c.A0(this.f6745b.l().f4914b, this.f6745b.i(), "awfllc");
            }
            ss ssVar = this.h;
            boolean z = false;
            if (!this.w && !this.m) {
                z = true;
            }
            ssVar.a(z);
            this.h = null;
        }
        this.f6745b.E();
    }

    public final void s(c.d.b.a.a.v.a.f fVar) {
        boolean zM = this.f6745b.M();
        t(new AdOverlayInfoParcel(fVar, (!zM || this.f6745b.q().d()) ? this.f : null, zM ? null : this.g, this.q, this.f6745b.o(), this.f6745b));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return A(str, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String strValueOf = String.valueOf(str);
        b.v.c.w0(strValueOf.length() != 0 ? "AdWebView shouldOverrideUrlLoading: ".concat(strValueOf) : new String("AdWebView shouldOverrideUrlLoading: "));
        Uri uriB = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriB.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriB.getHost())) {
            a(uriB);
            return true;
        }
        if (this.l && webView == this.f6745b.c0()) {
            String scheme = uriB.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                tr2 tr2Var = this.f;
                if (tr2Var != null) {
                    tr2Var.z();
                    yj yjVar = this.u;
                    if (yjVar != null) {
                        yjVar.t(str);
                    }
                    this.f = null;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        if (this.f6745b.c0().willNotDraw()) {
            String strValueOf2 = String.valueOf(str);
            b.v.c.t1(strValueOf2.length() != 0 ? "AdWebView unable to handle URL: ".concat(strValueOf2) : new String("AdWebView unable to handle URL: "));
            return true;
        }
        try {
            ga2 ga2VarD = this.f6745b.D();
            if (ga2VarD != null && ga2VarD.a(uriB)) {
                Context context = this.f6745b.getContext();
                ir irVar = this.f6745b;
                uriB = ga2VarD.b(uriB, context, (View) irVar, irVar.h());
            }
        } catch (ha2 unused) {
            String strValueOf3 = String.valueOf(str);
            b.v.c.t1(strValueOf3.length() != 0 ? "Unable to append parameter to URL: ".concat(strValueOf3) : new String("Unable to append parameter to URL: "));
        }
        c.d.b.a.a.v.d dVar = this.s;
        if (dVar == null || dVar.a()) {
            s(new c.d.b.a.a.v.a.f("android.intent.action.VIEW", uriB.toString(), null, null, null, null, null, null));
            return true;
        }
        this.s.b(str);
        return true;
    }

    public final void t(AdOverlayInfoParcel adOverlayInfoParcel) {
        c.d.b.a.a.v.a.f fVar;
        of ofVar = this.t;
        boolean z = false;
        if (ofVar != null) {
            synchronized (ofVar.k) {
                z = ofVar.r != null;
            }
        }
        c.d.b.a.a.v.a.p pVar = c.d.b.a.a.v.u.B.f3183b;
        c.d.b.a.a.v.a.p.a(this.f6745b.getContext(), adOverlayInfoParcel, true ^ z);
        yj yjVar = this.u;
        if (yjVar != null) {
            String str = adOverlayInfoParcel.m;
            if (str == null && (fVar = adOverlayInfoParcel.f10632b) != null) {
                str = fVar.f3016c;
            }
            yjVar.t(str);
        }
    }

    public final void v(String str, f8<? super ir> f8Var) {
        synchronized (this.f6748e) {
            List<f8<? super ir>> copyOnWriteArrayList = this.f6747d.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.f6747d.put(str, copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(f8Var);
        }
    }

    public final void y() {
        yj yjVar = this.u;
        if (yjVar != null) {
            yjVar.d();
            this.u = null;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.A;
        if (onAttachStateChangeListener != null) {
            ((View) this.f6745b).removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        synchronized (this.f6748e) {
            this.f6747d.clear();
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = false;
            this.n = false;
            this.o = false;
            this.q = null;
            this.s = null;
            of ofVar = this.t;
            if (ofVar != null) {
                ofVar.f(true);
                this.t = null;
            }
        }
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        tr2 tr2Var = this.f;
        if (tr2Var != null) {
            tr2Var.z();
        }
    }
}
