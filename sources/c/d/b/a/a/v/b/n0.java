package c.d.b.a.a.v.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f3096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3097b;

    public n0(Context context, Context context2) {
        this.f3096a = context;
        this.f3097b = context2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ String call() {
        SharedPreferences sharedPreferences;
        boolean z = false;
        if (this.f3096a != null) {
            b.v.c.w0("Attempting to read user agent from Google Play Services.");
            sharedPreferences = this.f3096a.getSharedPreferences("admob_user_agent", 0);
        } else {
            b.v.c.w0("Attempting to read user agent from local cache.");
            sharedPreferences = this.f3097b.getSharedPreferences("admob_user_agent", 0);
            z = true;
        }
        String string = sharedPreferences.getString("user_agent", "");
        if (TextUtils.isEmpty(string)) {
            b.v.c.w0("Reading user agent from WebSettings");
            string = WebSettings.getDefaultUserAgent(this.f3097b);
            if (z) {
                sharedPreferences.edit().putString("user_agent", string).apply();
                b.v.c.w0("Persisting user agent.");
            }
        }
        return string;
    }
}
