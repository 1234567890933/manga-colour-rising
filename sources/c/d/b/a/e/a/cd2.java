package c.d.b.a.e.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class cd2 extends Exception {
    public cd2(Throwable th) {
        super(null, th);
    }

    public static cd2 a(IOException iOException) {
        return new cd2(iOException);
    }

    public static cd2 b(RuntimeException runtimeException) {
        return new cd2(runtimeException);
    }
}
