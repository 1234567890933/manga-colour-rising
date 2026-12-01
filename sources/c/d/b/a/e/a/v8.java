package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v8 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t8 f7867a;

    public v8(t8 t8Var) {
        this.f7867a = t8Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        String str = map.get("action");
        if (!"grant".equals(str)) {
            if ("video_start".equals(str)) {
                this.f7867a.zza();
                return;
            } else {
                if ("video_complete".equals(str)) {
                    this.f7867a.b();
                    return;
                }
                return;
            }
        }
        wi wiVar = null;
        try {
            int i = Integer.parseInt(map.get("amount"));
            String str2 = map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                wiVar = new wi(str2, i);
            }
        } catch (NumberFormatException e2) {
            b.v.c.w1("Unable to parse reward amount.", e2);
        }
        this.f7867a.r0(wiVar);
    }
}
