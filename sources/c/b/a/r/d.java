package c.b.a.r;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class d extends InputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Queue<d> f2879d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputStream f2880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f2881c;

    static {
        char[] cArr = j.f2894a;
        f2879d = new ArrayDeque(0);
    }

    public void a() {
        this.f2881c = null;
        this.f2880b = null;
        Queue<d> queue = f2879d;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f2880b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2880b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f2880b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f2880b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f2880b.read();
        } catch (IOException e2) {
            this.f2881c = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f2880b.read(bArr);
        } catch (IOException e2) {
            this.f2881c = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f2880b.read(bArr, i, i2);
        } catch (IOException e2) {
            this.f2881c = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f2880b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f2880b.skip(j);
        } catch (IOException e2) {
            this.f2881c = e2;
            return 0L;
        }
    }
}
