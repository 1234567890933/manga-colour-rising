package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.webkit.WebSettings;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.w2;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(17)
public class j1 extends d {
    public j1() {
        super(null);
    }

    @Override // c.d.b.a.a.v.b.d
    public final boolean a(final Context context, final WebSettings webSettings) {
        b.v.c.o0(context, new Callable(context, webSettings) { // from class: c.d.b.a.a.v.b.h1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Context f3070a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final WebSettings f3071b;

            {
                this.f3070a = context;
                this.f3071b = webSettings;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context context2 = this.f3070a;
                WebSettings webSettings2 = this.f3071b;
                if (context2.getCacheDir() != null) {
                    webSettings2.setAppCachePath(context2.getCacheDir().getAbsolutePath());
                    webSettings2.setAppCacheMaxSize(0L);
                    webSettings2.setAppCacheEnabled(true);
                }
                webSettings2.setDatabasePath(context2.getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath());
                webSettings2.setDatabaseEnabled(true);
                webSettings2.setDomStorageEnabled(true);
                webSettings2.setDisplayZoomControls(false);
                webSettings2.setBuiltInZoomControls(true);
                webSettings2.setSupportZoom(true);
                if (((Boolean) ct2.j.f.a(w2.s0)).booleanValue()) {
                    webSettings2.setTextZoom(100);
                }
                webSettings2.setAllowContentAccess(false);
                return Boolean.TRUE;
            }
        });
        webSettings.setAllowFileAccessFromFileURLs(false);
        webSettings.setAllowUniversalAccessFromFileURLs(false);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        return true;
    }

    @Override // c.d.b.a.a.v.b.d
    public final String b(Context context) {
        if (o0.f3103b == null) {
            o0.f3103b = new o0();
        }
        o0 o0Var = o0.f3103b;
        if (TextUtils.isEmpty(o0Var.f3104a)) {
            o0Var.f3104a = (String) b.v.c.o0(context, new n0(c.d.b.a.b.f.a(context), context));
        }
        return o0Var.f3104a;
    }

    @Override // c.d.b.a.a.v.b.d
    public final void c(Context context) {
        if (o0.f3103b == null) {
            o0.f3103b = new o0();
        }
        o0 o0Var = o0.f3103b;
        b.v.c.w0("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        if (!defaultUserAgent.equals(o0Var.f3104a)) {
            if (c.d.b.a.b.f.a(context) == null) {
                context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context)).apply();
            }
            o0Var.f3104a = defaultUserAgent;
        }
        b.v.c.w0("User agent is updated.");
    }

    @Override // c.d.b.a.a.v.b.d
    public final Drawable d(Context context, Bitmap bitmap, boolean z, float f) {
        if (!z || f <= 0.0f || f > 25.0f) {
            return new BitmapDrawable(context.getResources(), bitmap);
        }
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
            RenderScript renderScriptCreate = RenderScript.create(context);
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        } catch (RuntimeException unused) {
            return new BitmapDrawable(context.getResources(), bitmap);
        }
    }

    @Override // c.d.b.a.a.v.b.d
    public final int e(ContentResolver contentResolver) {
        return Settings.Global.getInt(contentResolver, "wifi_on", 0);
    }

    @Override // c.d.b.a.a.v.b.d
    public final int f(ContentResolver contentResolver) {
        return Settings.Global.getInt(contentResolver, "airplane_mode_on", 0);
    }
}
