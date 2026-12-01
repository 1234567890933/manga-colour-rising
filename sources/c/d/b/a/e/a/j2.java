package c.d.b.a.e.a;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j2 extends o2<Boolean> {
    public j2(int i, String str, Boolean bool) {
        super(i, str, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Boolean a(Bundle bundle) {
        String str = this.f6394b;
        if (!bundle.containsKey(str.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str) : new String("com.google.android.gms.ads.flag."))) {
            return (Boolean) this.f6395c;
        }
        String str2 = this.f6394b;
        return Boolean.valueOf(bundle.getBoolean(str2.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str2) : new String("com.google.android.gms.ads.flag.")));
    }

    @Override // c.d.b.a.e.a.o2
    public final void b(SharedPreferences.Editor editor, Boolean bool) {
        editor.putBoolean(this.f6394b, bool.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Boolean c(JSONObject jSONObject) {
        return Boolean.valueOf(jSONObject.optBoolean(this.f6394b, ((Boolean) this.f6395c).booleanValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Boolean d(SharedPreferences sharedPreferences) {
        return Boolean.valueOf(sharedPreferences.getBoolean(this.f6394b, ((Boolean) this.f6395c).booleanValue()));
    }
}
