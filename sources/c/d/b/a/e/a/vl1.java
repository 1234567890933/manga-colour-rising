package c.d.b.a.e.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class vl1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7967b;

    public vl1(String str, String str2) {
        this.f7966a = str;
        this.f7967b = str2;
    }

    public static vl1 a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        return new vl1(str, str2);
    }
}
