package c.d.b.a.e.a;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class nj implements kg2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xi f6283c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, ch> f6281a = new LinkedHashMap(16, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6282b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6284d = 5242880;

    public nj(xi xiVar, int i) {
        this.f6283c = xiVar;
    }

    public nj(File file, int i) {
        this.f6283c = new hg(file);
    }

    public static byte[] f(zh zhVar, long j) throws IOException {
        long j2 = zhVar.f8754b - zhVar.f8755c;
        if (j >= 0 && j <= j2) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(zhVar).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder(73);
        sb.append("streamToBytes length=");
        sb.append(j);
        sb.append(", maxLength=");
        sb.append(j2);
        throw new IOException(sb.toString());
    }

    public static void g(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    public static int h(InputStream inputStream) {
        return (n(inputStream) << 24) | n(inputStream) | (n(inputStream) << 8) | (n(inputStream) << 16);
    }

    public static void i(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    public static long j(InputStream inputStream) {
        return (((long) n(inputStream)) & 255) | ((((long) n(inputStream)) & 255) << 8) | ((((long) n(inputStream)) & 255) << 16) | ((((long) n(inputStream)) & 255) << 24) | ((((long) n(inputStream)) & 255) << 32) | ((((long) n(inputStream)) & 255) << 40) | ((((long) n(inputStream)) & 255) << 48) | ((255 & ((long) n(inputStream))) << 56);
    }

    public static void k(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        i(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    public static String l(zh zhVar) {
        return new String(f(zhVar, j(zhVar)), "UTF-8");
    }

    public static int n(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    public static final String o(String str) {
        int length = str.length() / 2;
        String strValueOf = String.valueOf(String.valueOf(str.substring(0, length).hashCode()));
        String strValueOf2 = String.valueOf(String.valueOf(str.substring(length).hashCode()));
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    public final synchronized of2 a(String str) {
        ch chVar = this.f6281a.get(str);
        if (chVar == null) {
            return null;
        }
        File fileE = e(str);
        try {
            zh zhVar = new zh(new BufferedInputStream(new FileInputStream(fileE)), fileE.length());
            try {
                ch chVarA = ch.a(zhVar);
                if (!TextUtils.equals(str, chVarA.f3886b)) {
                    bb.b("%s: key=%s, found=%s", fileE.getAbsolutePath(), str, chVarA.f3886b);
                    ch chVarRemove = this.f6281a.remove(str);
                    if (chVarRemove != null) {
                        this.f6282b -= chVarRemove.f3885a;
                    }
                    zhVar.close();
                    return null;
                }
                byte[] bArrF = f(zhVar, zhVar.f8754b - zhVar.f8755c);
                of2 of2Var = new of2();
                of2Var.f6471a = bArrF;
                of2Var.f6472b = chVar.f3887c;
                of2Var.f6473c = chVar.f3888d;
                of2Var.f6474d = chVar.f3889e;
                of2Var.f6475e = chVar.f;
                of2Var.f = chVar.g;
                List<sn2> list = chVar.h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (sn2 sn2Var : list) {
                    treeMap.put(sn2Var.f7331a, sn2Var.f7332b);
                }
                of2Var.g = treeMap;
                of2Var.h = Collections.unmodifiableList(chVar.h);
                zhVar.close();
                return of2Var;
            } catch (Throwable th) {
                zhVar.close();
                throw th;
            }
        } catch (IOException e2) {
            bb.b("%s: %s", fileE.getAbsolutePath(), e2.toString());
            d(str);
            return null;
        }
    }

    public final synchronized void b(String str, of2 of2Var) {
        long j = this.f6282b;
        int length = of2Var.f6471a.length;
        int i = this.f6284d;
        if (j + ((long) length) <= i || length <= i * 0.9f) {
            File fileE = e(str);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileE));
                ch chVar = new ch(str, of2Var);
                try {
                    g(bufferedOutputStream, 538247942);
                    k(bufferedOutputStream, chVar.f3886b);
                    String str2 = chVar.f3887c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    k(bufferedOutputStream, str2);
                    i(bufferedOutputStream, chVar.f3888d);
                    i(bufferedOutputStream, chVar.f3889e);
                    i(bufferedOutputStream, chVar.f);
                    i(bufferedOutputStream, chVar.g);
                    List<sn2> list = chVar.h;
                    if (list != null) {
                        g(bufferedOutputStream, list.size());
                        for (sn2 sn2Var : list) {
                            k(bufferedOutputStream, sn2Var.f7331a);
                            k(bufferedOutputStream, sn2Var.f7332b);
                        }
                    } else {
                        g(bufferedOutputStream, 0);
                    }
                    bufferedOutputStream.flush();
                    bufferedOutputStream.write(of2Var.f6471a);
                    bufferedOutputStream.close();
                    chVar.f3885a = fileE.length();
                    m(str, chVar);
                    if (this.f6282b >= this.f6284d) {
                        if (bb.f3669a) {
                            bb.a("Pruning old cache entries.", new Object[0]);
                        }
                        long j2 = this.f6282b;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Iterator<Map.Entry<String, ch>> it = this.f6281a.entrySet().iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            ch value = it.next().getValue();
                            if (e(value.f3886b).delete()) {
                                this.f6282b -= value.f3885a;
                            } else {
                                String str3 = value.f3886b;
                                bb.b("Could not delete cache entry for key=%s, filename=%s", str3, o(str3));
                            }
                            it.remove();
                            i2++;
                            if (this.f6282b < this.f6284d * 0.9f) {
                                break;
                            }
                        }
                        if (bb.f3669a) {
                            bb.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.f6282b - j2), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        }
                    }
                } catch (IOException e2) {
                    bb.b("%s", e2.toString());
                    bufferedOutputStream.close();
                    bb.b("Failed to write header for %s", fileE.getAbsolutePath());
                    throw new IOException();
                }
            } catch (IOException unused) {
                if (!fileE.delete()) {
                    bb.b("Could not clean up file %s", fileE.getAbsolutePath());
                }
                if (!this.f6283c.zza().exists()) {
                    bb.b("Re-initializing cache after external clearing.", new Object[0]);
                    this.f6281a.clear();
                    this.f6282b = 0L;
                    c();
                }
            }
        }
    }

    public final synchronized void c() {
        File fileZza = this.f6283c.zza();
        if (!fileZza.exists()) {
            if (fileZza.mkdirs()) {
                return;
            }
            bb.c("Unable to create cache dir %s", fileZza.getAbsolutePath());
            return;
        }
        File[] fileArrListFiles = fileZza.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                long length = file.length();
                zh zhVar = new zh(new BufferedInputStream(new FileInputStream(file)), length);
                try {
                    ch chVarA = ch.a(zhVar);
                    chVarA.f3885a = length;
                    m(chVarA.f3886b, chVarA);
                    zhVar.close();
                } catch (Throwable th) {
                    zhVar.close();
                    throw th;
                }
            } catch (IOException unused) {
                file.delete();
            }
        }
    }

    public final synchronized void d(String str) {
        boolean zDelete = e(str).delete();
        ch chVarRemove = this.f6281a.remove(str);
        if (chVarRemove != null) {
            this.f6282b -= chVarRemove.f3885a;
        }
        if (zDelete) {
            return;
        }
        bb.b("Could not delete cache entry for key=%s, filename=%s", str, o(str));
    }

    public final File e(String str) {
        return new File(this.f6283c.zza(), o(str));
    }

    public final void m(String str, ch chVar) {
        if (this.f6281a.containsKey(str)) {
            this.f6282b = (chVar.f3885a - this.f6281a.get(str).f3885a) + this.f6282b;
        } else {
            this.f6282b += chVar.f3885a;
        }
        this.f6281a.put(str, chVar);
    }
}
