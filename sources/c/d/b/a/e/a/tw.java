package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class tw implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kp0 f7579a;

    public tw(kp0 kp0Var) {
        this.f7579a = kp0Var;
    }

    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        String str = map.get("test_mode_enabled");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f7579a.b(str.equals("true"));
    }
}
