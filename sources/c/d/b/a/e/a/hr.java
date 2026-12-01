package c.d.b.a.e.a;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(11)
public final class hr extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ir f5067a;

    public hr(ir irVar) {
        this.f5067a = irVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Context b(WebView webView) {
        if (!(webView instanceof ir)) {
            return webView.getContext();
        }
        ir irVar = (ir) webView;
        Activity activityH = irVar.h();
        return activityH != null ? activityH : irVar.getContext();
    }

    public final boolean a(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z) {
        AlertDialog.Builder onCancelListener;
        c.d.b.a.a.v.d dVar;
        try {
            ir irVar = this.f5067a;
            if (irVar != null && irVar.L0() != null && ((pr) this.f5067a.L0()).s != null && (dVar = ((pr) this.f5067a.L0()).s) != null && !dVar.a()) {
                StringBuilder sb = new StringBuilder(str.length() + 11 + String.valueOf(str3).length());
                sb.append("window.");
                sb.append(str);
                sb.append("('");
                sb.append(str3);
                sb.append("')");
                dVar.b(sb.toString());
                return false;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(str2);
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                textView.setText(str3);
                EditText editText = new EditText(context);
                editText.setText(str4);
                linearLayout.addView(textView);
                linearLayout.addView(editText);
                onCancelListener = builder.setView(linearLayout).setPositiveButton(R.string.ok, new fr(jsPromptResult, editText)).setNegativeButton(R.string.cancel, new er(jsPromptResult)).setOnCancelListener(new dr(jsPromptResult));
            } else {
                onCancelListener = builder.setMessage(str3).setPositiveButton(R.string.ok, new cr(jsResult)).setNegativeButton(R.string.cancel, new br(jsResult)).setOnCancelListener(new ar(jsResult));
            }
            onCancelListener.create().show();
            return true;
        } catch (WindowManager.BadTokenException e2) {
            b.v.c.w1("Fail to display Dialog.", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        String str;
        if (webView instanceof ir) {
            c.d.b.a.a.v.a.o oVarB = ((ir) webView).B();
            if (oVarB != null) {
                oVarB.a();
                return;
            }
            str = "Tried to close an AdWebView not associated with an overlay.";
        } else {
            str = "Tried to close a WebView that wasn't an AdWebView.";
        }
        b.v.c.t1(str);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        String strSourceId = consoleMessage.sourceId();
        int iLineNumber = consoleMessage.lineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(strMessage).length() + 19 + String.valueOf(strSourceId).length());
        c.a.a.a.a.k(sb, "JS: ", strMessage, " (", strSourceId);
        sb.append(":");
        sb.append(iLineNumber);
        sb.append(")");
        String string = sb.toString();
        if (string.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i = gr.f4848a[consoleMessage.messageLevel().ordinal()];
        if (i == 1) {
            b.v.c.n1(string);
        } else if (i == 2) {
            b.v.c.t1(string);
        } else if (i == 3 || i == 4 || i != 5) {
            b.v.c.s1(string);
        } else {
            b.v.c.h1(string);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        if (this.f5067a.S() != null) {
            webView2.setWebViewClient(this.f5067a.S());
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        long j4 = 5242880 - j3;
        if (j4 <= 0) {
            quotaUpdater.updateQuota(j);
            return;
        }
        if (j == 0) {
            if (j2 > j4 || j2 > 1048576) {
                j2 = 0;
            }
        } else if (j2 == 0) {
            j2 = Math.min(Math.min(131072L, j4) + j, 1048576L);
        } else {
            if (j2 <= Math.min(1048576 - j, j4)) {
                j += j2;
            }
            j2 = j;
        }
        quotaUpdater.updateQuota(j2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        boolean z;
        if (callback != null) {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
            if (c.d.b.a.a.v.b.g1.c(this.f5067a.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                z = true;
            } else {
                c.d.b.a.a.v.b.g1 g1Var2 = uVar.f3184c;
                if (c.d.b.a.a.v.b.g1.c(this.f5067a.getContext(), "android.permission.ACCESS_COARSE_LOCATION")) {
                    z = true;
                } else {
                    z = false;
                }
            }
            callback.invoke(str, z, true);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        c.d.b.a.a.v.a.o oVarB = this.f5067a.B();
        if (oVarB == null) {
            b.v.c.t1("Could not get ad overlay when hiding custom view.");
        } else {
            oVarB.b();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return a(b(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        c.d.b.a.a.v.a.o oVarB = this.f5067a.B();
        if (oVarB == null) {
            b.v.c.t1("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
            return;
        }
        FrameLayout frameLayout = new FrameLayout(oVarB.f3031c);
        oVarB.i = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        oVarB.i.addView(view, -1, -1);
        oVarB.f3031c.setContentView(oVarB.i);
        oVarB.t = true;
        oVarB.j = customViewCallback;
        oVarB.h = true;
        oVarB.J3(i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
