package c.d.b.a.e.a;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class n2 extends o2<String> {
    public n2(String str, String str2) {
        super(1, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final String a(Bundle bundle) {
        String str = this.f6394b;
        if (!bundle.containsKey(str.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str) : new String("com.google.android.gms.ads.flag."))) {
            return (String) this.f6395c;
        }
        String str2 = this.f6394b;
        return bundle.getString(str2.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str2) : new String("com.google.android.gms.ads.flag."));
    }

    @Override // c.d.b.a.e.a.o2
    public final void b(SharedPreferences.Editor editor, String str) {
        editor.putString(this.f6394b, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final String c(JSONObject jSONObject) {
        return jSONObject.optString(this.f6394b, (String) this.f6395c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final String d(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString(this.f6394b, (String) this.f6395c);
    }
}
