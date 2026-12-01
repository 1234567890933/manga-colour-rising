package c.d.b.a.e.a;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8174a = b4.f3628b.d();

    public final String a(Map<String, String> map) {
        Uri.Builder builderBuildUpon = Uri.parse(this.f8174a).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }
}
