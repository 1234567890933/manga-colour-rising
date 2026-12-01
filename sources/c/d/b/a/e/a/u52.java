package c.d.b.a.e.a;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class u52 implements s62 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a62 f7630b = new s52();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a62 f7631a;

    public u52() {
        a62 a62Var;
        a62[] a62VarArr = new a62[2];
        a62VarArr[0] = t42.f7410a;
        try {
            a62Var = (a62) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            a62Var = f7630b;
        }
        a62VarArr[1] = a62Var;
        t52 t52Var = new t52(a62VarArr);
        Charset charset = h52.f4926a;
        this.f7631a = t52Var;
    }
}
