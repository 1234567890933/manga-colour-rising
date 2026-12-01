package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum cr2 implements z42 {
    VIDEO_ERROR_CODE_UNSPECIFIED(0),
    OPENGL_RENDERING_FAILED(1),
    CACHE_LOAD_FAILED(2),
    ANDROID_TARGET_API_TOO_LOW(3);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3967b;

    cr2(int i) {
        this.f3967b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + cr2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f3967b + " name=" + name() + '>';
    }
}
