package b.s;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public class i implements b.u.a.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f2056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2057e;
    public final b.u.a.c f;
    public a g;
    public boolean h;

    public final void a(File file) throws IOException {
        ReadableByteChannel channel;
        if (this.f2055c != null) {
            channel = Channels.newChannel(this.f2054b.getAssets().open(this.f2055c));
        } else {
            if (this.f2056d == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f2056d).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f2054b.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel2 = new FileOutputStream(fileCreateTempFile).getChannel();
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                InputStream inputStreamNewInputStream = Channels.newInputStream(channel);
                OutputStream outputStreamNewOutputStream = Channels.newOutputStream(channel2);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStreamNewInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    } else {
                        outputStreamNewOutputStream.write(bArr, 0, i);
                    }
                }
            } else {
                channel2.transferFrom(channel, 0L, Long.MAX_VALUE);
            }
            channel2.force(false);
            channel.close();
            channel2.close();
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                StringBuilder sbJ = c.a.a.a.a.j("Failed to create directories for ");
                sbJ.append(file.getAbsolutePath());
                throw new IOException(sbJ.toString());
            }
            if (fileCreateTempFile.renameTo(file)) {
                return;
            }
            StringBuilder sbJ2 = c.a.a.a.a.j("Failed to move intermediate file (");
            sbJ2.append(fileCreateTempFile.getAbsolutePath());
            sbJ2.append(") to destination (");
            sbJ2.append(file.getAbsolutePath());
            sbJ2.append(").");
            throw new IOException(sbJ2.toString());
        } catch (Throwable th) {
            channel.close();
            channel2.close();
            throw th;
        }
    }

    public final void c() {
        String databaseName = this.f.getDatabaseName();
        File databasePath = this.f2054b.getDatabasePath(databaseName);
        b.s.l.a aVar = new b.s.l.a(databaseName, this.f2054b.getFilesDir(), this.g == null);
        try {
            aVar.f2065b.lock();
            if (aVar.f2066c) {
                try {
                    FileChannel channel = new FileOutputStream(aVar.f2064a).getChannel();
                    aVar.f2067d = channel;
                    channel.lock();
                } catch (IOException e2) {
                    throw new IllegalStateException("Unable to grab copy lock.", e2);
                }
            }
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar.a();
                    return;
                } catch (IOException e3) {
                    throw new RuntimeException("Unable to copy database file.", e3);
                }
            }
            if (this.g == null) {
                aVar.a();
                return;
            }
            try {
                int iB = b.s.l.b.b(databasePath);
                int i = this.f2057e;
                if (iB == i) {
                    aVar.a();
                    return;
                }
                if (this.g.a(iB, i)) {
                    aVar.a();
                    return;
                }
                if (this.f2054b.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e4) {
                        Log.w("ROOM", "Unable to copy database file.", e4);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar.a();
                return;
            } catch (IOException e5) {
                Log.w("ROOM", "Unable to read database version.", e5);
                aVar.a();
                return;
            }
        } catch (Throwable th) {
            aVar.a();
            throw th;
        }
        aVar.a();
        throw th;
    }

    @Override // b.u.a.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f.close();
        this.h = false;
    }

    @Override // b.u.a.c
    public synchronized b.u.a.b e() {
        if (!this.h) {
            c();
            this.h = true;
        }
        return this.f.e();
    }

    @Override // b.u.a.c
    public String getDatabaseName() {
        return this.f.getDatabaseName();
    }

    @Override // b.u.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f.setWriteAheadLoggingEnabled(z);
    }
}
