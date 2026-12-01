package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import c.d.b.a.e.a.ir;
import c.d.b.a.e.a.kp2;
import c.d.b.a.e.a.pr;
import c.d.b.a.e.a.yn2;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public class d {
    public /* synthetic */ d(i1 i1Var) {
    }

    public static final boolean r() {
        int iMyUid = Process.myUid();
        return iMyUid == 0 || iMyUid == 1000;
    }

    public boolean a(Context context, WebSettings webSettings) {
        throw null;
    }

    public String b(Context context) {
        throw null;
    }

    public void c(Context context) {
        throw null;
    }

    public Drawable d(Context context, Bitmap bitmap, boolean z, float f) {
        throw null;
    }

    public int e(ContentResolver contentResolver) {
        throw null;
    }

    public int f(ContentResolver contentResolver) {
        throw null;
    }

    public boolean g(View view) {
        throw null;
    }

    public int h() {
        throw null;
    }

    public long i() {
        throw null;
    }

    public ViewGroup.LayoutParams j() {
        throw null;
    }

    public CookieManager k(Context context) {
        throw null;
    }

    public pr l(ir irVar, yn2 yn2Var, boolean z) {
        throw null;
    }

    public int m() {
        throw null;
    }

    public WebResourceResponse n(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) {
        throw null;
    }

    public boolean o(Activity activity, Configuration configuration) {
        return false;
    }

    public kp2 p(Context context, TelephonyManager telephonyManager) {
        return kp2.ENUM_UNKNOWN;
    }

    public void q(Activity activity) {
    }
}
