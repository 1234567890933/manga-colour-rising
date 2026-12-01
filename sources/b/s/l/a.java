package b.s.l;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<String, Lock> f2063e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f2064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f2065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f2067d;

    public a(String str, File file, boolean z) {
        Lock reentrantLock;
        File file2 = new File(file, c.a.a.a.a.d(str, ".lck"));
        this.f2064a = file2;
        String absolutePath = file2.getAbsolutePath();
        Map<String, Lock> map = f2063e;
        synchronized (map) {
            reentrantLock = map.get(absolutePath);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(absolutePath, reentrantLock);
            }
        }
        this.f2065b = reentrantLock;
        this.f2066c = z;
    }

    public void a() {
        FileChannel fileChannel = this.f2067d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f2065b.unlock();
    }
}
