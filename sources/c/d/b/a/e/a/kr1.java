package c.d.b.a.e.a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class kr1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final kr1 f5704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kr1 f5705d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    public final Throwable f5707b;

    static {
        if (ur1.f7775e) {
            f5705d = null;
            f5704c = null;
        } else {
            f5705d = new kr1(false, null);
            f5704c = new kr1(true, null);
        }
    }

    public kr1(boolean z, @NullableDecl Throwable th) {
        this.f5706a = z;
        this.f5707b = th;
    }
}
