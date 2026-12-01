package c.d.b.a.e.a;

import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class lt1 extends TimeoutException {
    public /* synthetic */ lt1(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
