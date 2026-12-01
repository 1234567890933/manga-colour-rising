package c.d.b.a.e.a;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes.dex */
public final class e32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y22 f4247a;

    static {
        y22 c32Var;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e2) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e2.printStackTrace(System.err);
            }
            if (num == null || num.intValue() < 19) {
                c32Var = !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new b32() : new c32();
            } else {
                c32Var = new d32();
            }
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = c32.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 133);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            c32Var = new c32();
        }
        f4247a = c32Var;
        if (num == null) {
            return;
        }
        num.intValue();
    }
}
