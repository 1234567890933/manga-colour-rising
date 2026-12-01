package c.d.b.a.e.a;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l8 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5785a;

    public l8(Context context) {
        this.f5785a = context;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        byte b2;
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        if (uVar.x.f(this.f5785a)) {
            String str = map.get("eventName");
            String str2 = map.get("eventId");
            int iHashCode = str.hashCode();
            if (iHashCode != 94399) {
                if (iHashCode != 94401) {
                    if (iHashCode == 94407 && str.equals("_ai")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (str.equals("_ac")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("_aa")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                uVar.x.j(this.f5785a, str2);
                return;
            }
            if (b2 == 1) {
                uVar.x.k(this.f5785a, str2);
            } else if (b2 != 2) {
                b.v.c.n1("logScionEvent gmsg contained unsupported eventName");
            } else {
                uVar.x.n(this.f5785a, "_aa", str2, null);
            }
        }
    }
}
