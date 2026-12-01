package c.d.b.a.e.a;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends o2<Float> {
    public m2(String str, Float f) {
        super(1, str, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Float a(Bundle bundle) {
        String str = this.f6394b;
        if (!bundle.containsKey(str.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str) : new String("com.google.android.gms.ads.flag."))) {
            return (Float) this.f6395c;
        }
        String str2 = this.f6394b;
        return Float.valueOf(bundle.getFloat(str2.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str2) : new String("com.google.android.gms.ads.flag.")));
    }

    @Override // c.d.b.a.e.a.o2
    public final void b(SharedPreferences.Editor editor, Float f) {
        editor.putFloat(this.f6394b, f.floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Float c(JSONObject jSONObject) {
        return Float.valueOf((float) jSONObject.optDouble(this.f6394b, ((Float) this.f6395c).floatValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Float d(SharedPreferences sharedPreferences) {
        return Float.valueOf(sharedPreferences.getFloat(this.f6394b, ((Float) this.f6395c).floatValue()));
    }
}
