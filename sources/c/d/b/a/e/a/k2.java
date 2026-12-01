package c.d.b.a.e.a;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends o2<Integer> {
    public k2(String str, Integer num) {
        super(1, str, num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Integer a(Bundle bundle) {
        String str = this.f6394b;
        if (!bundle.containsKey(str.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str) : new String("com.google.android.gms.ads.flag."))) {
            return (Integer) this.f6395c;
        }
        String str2 = this.f6394b;
        return Integer.valueOf(bundle.getInt(str2.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str2) : new String("com.google.android.gms.ads.flag.")));
    }

    @Override // c.d.b.a.e.a.o2
    public final void b(SharedPreferences.Editor editor, Integer num) {
        editor.putInt(this.f6394b, num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Integer c(JSONObject jSONObject) {
        return Integer.valueOf(jSONObject.optInt(this.f6394b, ((Integer) this.f6395c).intValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Integer d(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt(this.f6394b, ((Integer) this.f6395c).intValue()));
    }
}
