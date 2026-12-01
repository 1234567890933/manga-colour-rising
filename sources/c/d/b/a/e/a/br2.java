package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class br2 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f3783a = new br2();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        cr2 cr2Var;
        if (i == 0) {
            cr2Var = cr2.VIDEO_ERROR_CODE_UNSPECIFIED;
        } else if (i == 1) {
            cr2Var = cr2.OPENGL_RENDERING_FAILED;
        } else if (i != 2) {
            cr2Var = i != 3 ? null : cr2.ANDROID_TARGET_API_TOO_LOW;
        } else {
            cr2Var = cr2.CACHE_LOAD_FAILED;
        }
        return cr2Var != null;
    }
}
