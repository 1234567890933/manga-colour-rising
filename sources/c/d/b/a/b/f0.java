package c.d.b.a.b;

import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public class f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f3272d = new f0(true, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f3274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Throwable f3275c;

    public f0(boolean z, @Nullable String str, @Nullable Throwable th) {
        this.f3273a = z;
        this.f3274b = str;
        this.f3275c = th;
    }

    public static f0 b(String str) {
        return new f0(false, str, null);
    }

    public static f0 c(String str, Throwable th) {
        return new f0(false, str, th);
    }

    @Nullable
    public String a() {
        return this.f3274b;
    }
}
