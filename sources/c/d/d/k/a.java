package c.d.d.k;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileChannel f10412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileLock f10413b;

    public a(FileChannel fileChannel, FileLock fileLock) {
        this.f10412a = fileChannel;
        this.f10413b = fileLock;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static a a(Context context, String str) {
        Throwable e2;
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), str), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new a(channel, fileLockLock);
                } catch (IOException e3) {
                    e2 = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e2);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e4) {
                    e2 = e4;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e2);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error e5) {
                e2 = e5;
                fileLockLock = null;
            }
        } catch (IOException | Error e6) {
            e2 = e6;
            channel = null;
            fileLockLock = null;
        }
    }

    public void b() {
        try {
            this.f10413b.release();
            this.f10412a.close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }
}
