package c.d.b.a.e.a;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends o2<Long> {
    public l2(String str, Long l) {
        super(1, str, l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Long a(Bundle bundle) {
        String str = this.f6394b;
        if (!bundle.containsKey(str.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str) : new String("com.google.android.gms.ads.flag."))) {
            return (Long) this.f6395c;
        }
        String str2 = this.f6394b;
        return Long.valueOf(bundle.getLong(str2.length() != 0 ? "com.google.android.gms.ads.flag.".concat(str2) : new String("com.google.android.gms.ads.flag.")));
    }

    @Override // c.d.b.a.e.a.o2
    public final void b(SharedPreferences.Editor editor, Long l) {
        editor.putLong(this.f6394b, l.longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Long c(JSONObject jSONObject) {
        return Long.valueOf(jSONObject.optLong(this.f6394b, ((Long) this.f6395c).longValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.o2
    public final Long d(SharedPreferences sharedPreferences) {
        return Long.valueOf(sharedPreferences.getLong(this.f6394b, ((Long) this.f6395c).longValue()));
    }
}
