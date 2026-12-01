package c.d.b.a.e.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class tj2 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public tj2(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        super(c.a.a.a.a.h(new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length()), "Unexpected ", simpleName, ": ", message), th);
    }
}
