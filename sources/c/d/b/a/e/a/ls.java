package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(11)
public class ls extends pr {
    public ls(ir irVar, yn2 yn2Var, boolean z) {
        super(irVar, yn2Var, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebResourceResponse K(WebView webView, String str, Map<String, String> map) {
        o2<String> o2Var;
        if (!(webView instanceof ir)) {
            b.v.c.t1("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        ir irVar = (ir) webView;
        yj yjVar = this.u;
        if (yjVar != null) {
            yjVar.a(str, map, 1);
        }
        if (!"mraid.js".equalsIgnoreCase(new File(str).getName())) {
            if (map == null) {
                map = Collections.emptyMap();
            }
            return A(str, map);
        }
        if (irVar.L0() != null) {
            final pr prVar = (pr) irVar.L0();
            synchronized (prVar.f6748e) {
                prVar.l = false;
                prVar.n = true;
                zm.f8795e.execute(new Runnable(prVar) { // from class: c.d.b.a.e.a.kr

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final pr f5702b;

                    {
                        this.f5702b = prVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        pr prVar2 = this.f5702b;
                        prVar2.f6745b.k0();
                        c.d.b.a.a.v.a.o oVarB = prVar2.f6745b.B();
                        if (oVarB != null) {
                            oVarB.m.removeView(oVarB.g);
                            oVarB.H3(true);
                        }
                    }
                });
            }
        }
        if (irVar.q().d()) {
            o2Var = w2.G;
        } else {
            o2Var = irVar.M() ? w2.F : w2.E;
        }
        String str2 = (String) ct2.j.f.a(o2Var);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        Context context = irVar.getContext();
        String str3 = irVar.o().f7519b;
        try {
            HashMap map2 = new HashMap();
            map2.put("User-Agent", uVar.f3184c.B(context, str3));
            map2.put("Cache-Control", "max-stale=3600");
            String str4 = (String) ((dn) new c.d.b.a.a.v.b.d0(context).a(0, str2, map2, null)).get(60L, TimeUnit.SECONDS);
            if (str4 != null) {
                return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str4.getBytes("UTF-8")));
            }
            return null;
        } catch (IOException | InterruptedException | ExecutionException | TimeoutException e2) {
            b.v.c.w1("Could not fetch MRAID JS.", e2);
            return null;
        }
    }
}
