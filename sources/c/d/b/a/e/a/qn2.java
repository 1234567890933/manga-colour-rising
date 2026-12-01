package c.d.b.a.e.a;

import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class qn2 extends PushbackInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rn2 f6919b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn2(rn2 rn2Var, InputStream inputStream) {
        super(inputStream, 1);
        this.f6919b = rn2Var;
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        un2.a(this.f6919b.f7139c);
        super.close();
    }
}
