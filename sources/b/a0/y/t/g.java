package b.a0.y.t;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f616a = b.a0.m.e("PackageManagerHelper");

    public static void a(Context context, Class<?> cls, boolean z) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            b.a0.m mVarC = b.a0.m.c();
            String str = f616a;
            Object[] objArr = new Object[2];
            objArr[0] = cls.getName();
            objArr[1] = z ? "enabled" : "disabled";
            mVarC.a(str, String.format("%s %s", objArr), new Throwable[0]);
        } catch (Exception e2) {
            b.a0.m mVarC2 = b.a0.m.c();
            String str2 = f616a;
            Object[] objArr2 = new Object[2];
            objArr2[0] = cls.getName();
            objArr2[1] = z ? "enabled" : "disabled";
            mVarC2.a(str2, String.format("%s could not be %s", objArr2), e2);
        }
    }
}
