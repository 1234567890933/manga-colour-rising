package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class vp1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f7996d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final up1 f7998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public up1 f7999c;

    public /* synthetic */ vp1(String str) {
        up1 up1Var = new up1();
        this.f7998b = up1Var;
        this.f7999c = up1Var;
        if (!f7996d) {
            synchronized (vp1.class) {
                if (!f7996d) {
                    f7996d = true;
                }
            }
        }
        this.f7997a = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f7997a);
        sb.append('{');
        up1 up1Var = this.f7998b.f7769b;
        String str = "";
        while (up1Var != null) {
            Object obj = up1Var.f7768a;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            up1Var = up1Var.f7769b;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
