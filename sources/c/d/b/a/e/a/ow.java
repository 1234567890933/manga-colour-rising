package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ow implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kp0 f6556a;

    public ow(kp0 kp0Var) {
        this.f6556a = kp0Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        byte b2;
        kp0 kp0Var;
        hp0 hp0Var;
        String str = map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals("shake")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
        } else if (str.equals("flick")) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            kp0Var = this.f6556a;
            hp0Var = hp0.SHAKE;
        } else if (b2 != 1) {
            kp0Var = this.f6556a;
            hp0Var = hp0.NONE;
        } else {
            kp0Var = this.f6556a;
            hp0Var = hp0.FLICK;
        }
        kp0Var.e(hp0Var, true);
    }
}
