package c.d.b.a.e.d;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class r5 implements r6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b6 f9142b = new u5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b6 f9143a;

    public r5() {
        b6 b6Var;
        b6[] b6VarArr = new b6[2];
        b6VarArr[0] = v4.f9212a;
        try {
            b6Var = (b6) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            b6Var = f9142b;
        }
        b6VarArr[1] = b6Var;
        t5 t5Var = new t5(b6VarArr);
        Charset charset = w4.f9221a;
        this.f9143a = t5Var;
    }
}
