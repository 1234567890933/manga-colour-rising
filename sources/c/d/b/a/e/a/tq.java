package c.d.b.a.e.a;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class tq extends qq {
    public static final Set<String> g = Collections.synchronizedSet(new HashSet());
    public static final DecimalFormat h = new DecimalFormat("#,###");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f7555e;
    public boolean f;

    public tq(so soVar) {
        super(soVar);
        File cacheDir = this.f6931b.getCacheDir();
        if (cacheDir == null) {
            b.v.c.t1("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(cacheDir, "admobVideoStreams");
        this.f7555e = file;
        if (!file.isDirectory() && !this.f7555e.mkdirs()) {
            String strValueOf = String.valueOf(this.f7555e.getAbsolutePath());
            b.v.c.t1(strValueOf.length() != 0 ? "Could not create preload cache directory at ".concat(strValueOf) : new String("Could not create preload cache directory at "));
            this.f7555e = null;
        } else {
            if (this.f7555e.setReadable(true, false) && this.f7555e.setExecutable(true, false)) {
                return;
            }
            String strValueOf2 = String.valueOf(this.f7555e.getAbsolutePath());
            b.v.c.t1(strValueOf2.length() != 0 ? "Could not set cache file permissions at ".concat(strValueOf2) : new String("Could not set cache file permissions at "));
            this.f7555e = null;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final boolean i(String str) throws Throwable {
        int i;
        String str2;
        String strConcat;
        FileOutputStream fileOutputStream;
        String str3;
        boolean z;
        boolean zDelete;
        FileOutputStream fileOutputStream2 = null;
        if (this.f7555e == null) {
            p(str, null, "noCacheDir", null);
            return false;
        }
        do {
            File file = this.f7555e;
            if (file == null) {
                i = 0;
            } else {
                i = 0;
                for (File file2 : file.listFiles()) {
                    if (!file2.getName().endsWith(".done")) {
                        i++;
                    }
                }
            }
            o2<Integer> o2Var = w2.n;
            ct2 ct2Var = ct2.j;
            if (i <= ((Integer) ct2Var.f.a(o2Var)).intValue()) {
                File file3 = new File(this.f7555e, im.b(str));
                File fileR = r(file3);
                if (file3.isFile() && fileR.isFile()) {
                    int length = (int) file3.length();
                    String strValueOf = String.valueOf(str);
                    b.v.c.h1(strValueOf.length() != 0 ? "Stream cache hit at ".concat(strValueOf) : new String("Stream cache hit at "));
                    im.f5220b.post(new nq(this, str, file3.getAbsolutePath(), length));
                    return true;
                }
                String strValueOf2 = String.valueOf(this.f7555e.getAbsolutePath());
                String strValueOf3 = String.valueOf(str);
                String strConcat2 = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
                Set<String> set = g;
                synchronized (set) {
                    if (set.contains(strConcat2)) {
                        String strValueOf4 = String.valueOf(str);
                        b.v.c.t1(strValueOf4.length() != 0 ? "Stream cache already in progress at ".concat(strValueOf4) : new String("Stream cache already in progress at "));
                        p(str, file3.getAbsolutePath(), "inProgress", null);
                        return false;
                    }
                    set.add(strConcat2);
                    String str4 = "error";
                    try {
                        HttpURLConnection httpURLConnectionA = new np1().a(new sq(str), 265);
                        int responseCode = httpURLConnectionA.getResponseCode();
                        if (responseCode >= 400) {
                            str2 = "badUrl";
                            try {
                                String strValueOf5 = String.valueOf(Integer.toString(responseCode));
                                strConcat = strValueOf5.length() != 0 ? "HTTP request failed. Code: ".concat(strValueOf5) : new String("HTTP request failed. Code: ");
                                try {
                                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32);
                                    sb.append("HTTP status code ");
                                    sb.append(responseCode);
                                    sb.append(" at ");
                                    sb.append(str);
                                    throw new IOException(sb.toString());
                                } catch (IOException e2) {
                                    e = e2;
                                } catch (RuntimeException e3) {
                                    e = e3;
                                }
                            } catch (IOException | RuntimeException e4) {
                                e = e4;
                                strConcat = null;
                            }
                        } else {
                            int contentLength = httpURLConnectionA.getContentLength();
                            if (contentLength < 0) {
                                String strValueOf6 = String.valueOf(str);
                                b.v.c.t1(strValueOf6.length() != 0 ? "Stream cache aborted, missing content-length header at ".concat(strValueOf6) : new String("Stream cache aborted, missing content-length header at "));
                                p(str, file3.getAbsolutePath(), "contentLengthMissing", null);
                                set.remove(strConcat2);
                                return false;
                            }
                            String str5 = h.format(contentLength);
                            int iIntValue = ((Integer) ct2Var.f.a(w2.o)).intValue();
                            if (contentLength > iIntValue) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 33 + String.valueOf(str).length());
                                sb2.append("Content length ");
                                sb2.append(str5);
                                sb2.append(" exceeds limit at ");
                                sb2.append(str);
                                b.v.c.t1(sb2.toString());
                                String strValueOf7 = String.valueOf(str5);
                                p(str, file3.getAbsolutePath(), "sizeExceeded", strValueOf7.length() != 0 ? "File too big for full file cache. Size: ".concat(strValueOf7) : new String("File too big for full file cache. Size: "));
                                set.remove(strConcat2);
                                return false;
                            }
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 20 + String.valueOf(str).length());
                            sb3.append("Caching ");
                            sb3.append(str5);
                            sb3.append(" bytes from ");
                            sb3.append(str);
                            b.v.c.h1(sb3.toString());
                            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionA.getInputStream());
                            FileOutputStream fileOutputStream3 = new FileOutputStream(file3);
                            try {
                                FileChannel channel = fileOutputStream3.getChannel();
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                c.d.b.a.b.k.b bVar = c.d.b.a.a.v.u.B.j;
                                long jA = bVar.a();
                                long jLongValue = ((Long) ct2Var.f.a(w2.r)).longValue();
                                long j = Long.MIN_VALUE;
                                Object obj = new Object();
                                long jLongValue2 = ((Long) ct2Var.f.a(w2.q)).longValue();
                                int i2 = 0;
                                while (true) {
                                    int i3 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                    if (i3 < 0) {
                                        fileOutputStream3.close();
                                        if (b.v.c.A1(3)) {
                                            String str6 = h.format(i2);
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 22 + String.valueOf(str).length());
                                            sb4.append("Preloaded ");
                                            sb4.append(str6);
                                            sb4.append(" bytes from ");
                                            sb4.append(str);
                                            b.v.c.h1(sb4.toString());
                                        }
                                        file3.setReadable(true, false);
                                        if (fileR.isFile()) {
                                            fileR.setLastModified(System.currentTimeMillis());
                                        } else {
                                            try {
                                                fileR.createNewFile();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        im.f5220b.post(new nq(this, str, file3.getAbsolutePath(), i2));
                                        g.remove(strConcat2);
                                        return true;
                                    }
                                    int i4 = i3 + i2;
                                    if (i4 > iIntValue) {
                                        str2 = "sizeExceeded";
                                        try {
                                            String strValueOf8 = String.valueOf(Integer.toString(i4));
                                            String strConcat3 = strValueOf8.length() != 0 ? "File too big for full file cache. Size: ".concat(strValueOf8) : new String("File too big for full file cache. Size: ");
                                            try {
                                                throw new IOException("stream cache file size limit exceeded");
                                            } catch (IOException | RuntimeException e5) {
                                                e = e5;
                                                strConcat = strConcat3;
                                                fileOutputStream2 = fileOutputStream3;
                                            }
                                        } catch (IOException | RuntimeException e6) {
                                            e = e6;
                                            fileOutputStream = fileOutputStream3;
                                            fileOutputStream2 = fileOutputStream;
                                            strConcat = null;
                                        }
                                    } else {
                                        byteBufferAllocate.flip();
                                        while (channel.write(byteBufferAllocate) > 0) {
                                        }
                                        byteBufferAllocate.clear();
                                        if (bVar.a() - jA > 1000 * jLongValue2) {
                                            fileOutputStream = fileOutputStream3;
                                            str2 = "downloadTimeout";
                                            try {
                                                String string = Long.toString(jLongValue2);
                                                StringBuilder sb5 = new StringBuilder(String.valueOf(string).length() + 29);
                                                sb5.append("Timeout exceeded. Limit: ");
                                                sb5.append(string);
                                                sb5.append(" sec");
                                                String string2 = sb5.toString();
                                                try {
                                                    throw new IOException("stream cache time limit exceeded");
                                                } catch (IOException | RuntimeException e7) {
                                                    e = e7;
                                                    strConcat = string2;
                                                    fileOutputStream2 = fileOutputStream;
                                                }
                                            } catch (IOException e8) {
                                                e = e8;
                                                fileOutputStream2 = fileOutputStream;
                                                strConcat = null;
                                            } catch (RuntimeException e9) {
                                                e = e9;
                                                fileOutputStream2 = fileOutputStream;
                                                strConcat = null;
                                            }
                                        } else if (this.f) {
                                            fileOutputStream = fileOutputStream3;
                                            try {
                                                throw new IOException("abort requested");
                                            } catch (IOException | RuntimeException e10) {
                                                e = e10;
                                                str2 = "externalAbort";
                                            }
                                        } else {
                                            synchronized (obj) {
                                                try {
                                                    long jC = c.d.b.a.a.v.u.B.j.c();
                                                    if (j + jLongValue > jC) {
                                                        z = false;
                                                    } else {
                                                        j = jC;
                                                        z = true;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    while (true) {
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    }
                                                }
                                            }
                                            if (z) {
                                                str3 = str4;
                                                fileOutputStream = fileOutputStream3;
                                                try {
                                                    try {
                                                        im.f5220b.post(new kq(this, str, file3.getAbsolutePath(), i4, contentLength));
                                                    } catch (RuntimeException e11) {
                                                        e = e11;
                                                    }
                                                } catch (IOException e12) {
                                                    e = e12;
                                                }
                                            } else {
                                                fileOutputStream = fileOutputStream3;
                                                str3 = str4;
                                            }
                                            i2 = i4;
                                            readableByteChannelNewChannel = readableByteChannelNewChannel;
                                            bVar = bVar;
                                            str4 = str3;
                                            byteBufferAllocate = byteBufferAllocate;
                                            channel = channel;
                                            fileOutputStream3 = fileOutputStream;
                                            iIntValue = iIntValue;
                                        }
                                        fileOutputStream2 = fileOutputStream;
                                        strConcat = null;
                                    }
                                    str2 = str3;
                                    fileOutputStream2 = fileOutputStream;
                                    strConcat = null;
                                }
                            } catch (IOException | RuntimeException e13) {
                                e = e13;
                                fileOutputStream = fileOutputStream3;
                                str3 = str4;
                            }
                        }
                    } catch (IOException | RuntimeException e14) {
                        e = e14;
                        str2 = "error";
                        strConcat = null;
                        fileOutputStream2 = null;
                    }
                    if (e instanceof RuntimeException) {
                        am amVar = c.d.b.a.a.v.u.B.g;
                        ih.c(amVar.f3527e, amVar.f).a(e, "VideoStreamFullFileCache.preload");
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException | NullPointerException unused2) {
                    }
                    if (this.f) {
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 26);
                        sb6.append("Preload aborted for URL \"");
                        sb6.append(str);
                        sb6.append("\"");
                        b.v.c.s1(sb6.toString());
                    } else {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 25);
                        sb7.append("Preload failed for URL \"");
                        sb7.append(str);
                        sb7.append("\"");
                        b.v.c.w1(sb7.toString(), e);
                    }
                    if (file3.exists() && !file3.delete()) {
                        String strValueOf9 = String.valueOf(file3.getAbsolutePath());
                        b.v.c.t1(strValueOf9.length() != 0 ? "Could not delete partial cache file at ".concat(strValueOf9) : new String("Could not delete partial cache file at "));
                    }
                    p(str, file3.getAbsolutePath(), str2, strConcat);
                    g.remove(strConcat2);
                    return false;
                }
            }
            File file4 = this.f7555e;
            if (file4 == null) {
                break;
            }
            long j2 = Long.MAX_VALUE;
            File file5 = null;
            for (File file6 : file4.listFiles()) {
                if (!file6.getName().endsWith(".done")) {
                    long jLastModified = file6.lastModified();
                    if (jLastModified < j2) {
                        file5 = file6;
                        j2 = jLastModified;
                    }
                }
            }
            if (file5 != null) {
                zDelete = file5.delete();
                File fileR2 = r(file5);
                if (fileR2.isFile()) {
                    zDelete &= fileR2.delete();
                }
            } else {
                zDelete = false;
            }
        } while (zDelete);
        b.v.c.t1("Unable to expire stream cache");
        p(str, null, "expireFailed", null);
        return false;
    }

    @Override // c.d.b.a.e.a.qq
    public final void o() {
        this.f = true;
    }

    public final File r(File file) {
        return new File(this.f7555e, String.valueOf(file.getName()).concat(".done"));
    }
}
