package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qw implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vf1 f6965a;

    public qw(vf1 vf1Var) {
        this.f6965a = vf1Var;
    }

    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        String str = map.get("render_in_browser");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            vf1 vf1Var = this.f6965a;
            if (Boolean.parseBoolean(str)) {
                vf1Var.b(1, 2);
            } else {
                vf1Var.b(2, 1);
            }
        } catch (Exception unused) {
            throw new IllegalStateException("Invalid render_in_browser state");
        }
    }
}
