package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zr implements f8<ir> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bs f8825a;

    public zr(bs bsVar) {
        this.f8825a = bsVar;
    }

    @Override // c.d.b.a.e.a.f8
    public final /* synthetic */ void a(ir irVar, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int i = Integer.parseInt(str);
                synchronized (this.f8825a) {
                    try {
                        bs bsVar = this.f8825a;
                        if (bsVar.G != i) {
                            bsVar.G = i;
                            bsVar.requestLayout();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e2) {
                b.v.c.w1("Exception occurred while getting webview content height", e2);
            }
        }
    }
}
