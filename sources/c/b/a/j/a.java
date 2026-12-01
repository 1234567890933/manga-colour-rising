package c.b.a.j;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f2281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f2282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f2283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f2284e;
    public final int f;
    public long g;
    public final int h;
    public Writer j;
    public int l;
    public long i = 0;
    public final LinkedHashMap<String, d> k = new LinkedHashMap<>(0, 0.75f, true);
    public long m = 0;
    public final ThreadPoolExecutor n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    public final Callable<Void> o = new CallableC0053a();

    /* JADX INFO: renamed from: c.b.a.j.a$a, reason: collision with other inner class name */
    public class CallableC0053a implements Callable<Void> {
        public CallableC0053a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (a.this) {
                a aVar = a.this;
                if (aVar.j != null) {
                    aVar.q();
                    if (a.this.j()) {
                        a.this.o();
                        a.this.l = 0;
                    }
                }
            }
            return null;
        }
    }

    public static final class b implements ThreadFactory {
        public b(CallableC0053a callableC0053a) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f2286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f2287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2288c;

        public c(d dVar, CallableC0053a callableC0053a) {
            this.f2286a = dVar;
            this.f2287b = dVar.f2294e ? null : new boolean[a.this.h];
        }

        public void a() {
            a.a(a.this, this, false);
        }

        public File b(int i) {
            File file;
            synchronized (a.this) {
                d dVar = this.f2286a;
                if (dVar.f != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.f2294e) {
                    this.f2287b[i] = true;
                }
                file = dVar.f2293d[i];
                if (!a.this.f2281b.exists()) {
                    a.this.f2281b.mkdirs();
                }
            }
            return file;
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f2291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public File[] f2292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public File[] f2293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2294e;
        public c f;
        public long g;

        public d(String str, CallableC0053a callableC0053a) {
            this.f2290a = str;
            int i = a.this.h;
            this.f2291b = new long[i];
            this.f2292c = new File[i];
            this.f2293d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < a.this.h; i2++) {
                sb.append(i2);
                this.f2292c[i2] = new File(a.this.f2281b, sb.toString());
                sb.append(".tmp");
                this.f2293d[i2] = new File(a.this.f2281b, sb.toString());
                sb.setLength(length);
            }
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f2291b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException b(String[] strArr) throws IOException {
            StringBuilder sbJ = c.a.a.a.a.j("unexpected journal line: ");
            sbJ.append(Arrays.toString(strArr));
            throw new IOException(sbJ.toString());
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File[] f2295a;

        public e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC0053a callableC0053a) {
            this.f2295a = fileArr;
        }
    }

    public a(File file, int i, int i2, long j) {
        this.f2281b = file;
        this.f = i;
        this.f2282c = new File(file, "journal");
        this.f2283d = new File(file, "journal.tmp");
        this.f2284e = new File(file, "journal.bkp");
        this.h = i2;
        this.g = j;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004f A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0055 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0087 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8 A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0072 A[SYNTHETIC] */
    public static void a(a aVar, c cVar, boolean z) {
        File file;
        synchronized (aVar) {
            d dVar = cVar.f2286a;
            if (dVar.f != cVar) {
                throw new IllegalStateException();
            }
            if (!z || dVar.f2294e) {
                for (int i = 0; i < aVar.h; i++) {
                    file = dVar.f2293d[i];
                    if (z) {
                        f(file);
                    } else if (file.exists()) {
                        File file2 = dVar.f2292c[i];
                        file.renameTo(file2);
                        long j = dVar.f2291b[i];
                        long length = file2.length();
                        dVar.f2291b[i] = length;
                        aVar.i = (aVar.i - j) + length;
                    }
                }
                aVar.l++;
                dVar.f = null;
                if (dVar.f2294e || z) {
                    dVar.f2294e = true;
                    aVar.j.append((CharSequence) "CLEAN");
                    aVar.j.append(' ');
                    aVar.j.append((CharSequence) dVar.f2290a);
                    aVar.j.append((CharSequence) dVar.a());
                    aVar.j.append('\n');
                    if (z) {
                        long j2 = aVar.m;
                        aVar.m = 1 + j2;
                        dVar.g = j2;
                    }
                } else {
                    aVar.k.remove(dVar.f2290a);
                    aVar.j.append((CharSequence) "REMOVE");
                    aVar.j.append(' ');
                    aVar.j.append((CharSequence) dVar.f2290a);
                    aVar.j.append('\n');
                }
                h(aVar.j);
                if (aVar.i <= aVar.g || aVar.j()) {
                    aVar.n.submit(aVar.o);
                }
            } else {
                for (int i2 = 0; i2 < aVar.h; i2++) {
                    if (!cVar.f2287b[i2]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    }
                    if (!dVar.f2293d[i2].exists()) {
                        cVar.a();
                    }
                }
                while (i < aVar.h) {
                    file = dVar.f2293d[i];
                    if (z) {
                        f(file);
                    } else if (file.exists()) {
                        File file3 = dVar.f2292c[i];
                        file.renameTo(file3);
                        long j3 = dVar.f2291b[i];
                        long length2 = file3.length();
                        dVar.f2291b[i] = length2;
                        aVar.i = (aVar.i - j3) + length2;
                    }
                }
                aVar.l++;
                dVar.f = null;
                if (dVar.f2294e || z) {
                    dVar.f2294e = true;
                    aVar.j.append((CharSequence) "CLEAN");
                    aVar.j.append(' ');
                    aVar.j.append((CharSequence) dVar.f2290a);
                    aVar.j.append((CharSequence) dVar.a());
                    aVar.j.append('\n');
                    if (z) {
                        long j4 = aVar.m;
                        aVar.m = 1 + j4;
                        dVar.g = j4;
                    }
                } else {
                    aVar.k.remove(dVar.f2290a);
                    aVar.j.append((CharSequence) "REMOVE");
                    aVar.j.append(' ');
                    aVar.j.append((CharSequence) dVar.f2290a);
                    aVar.j.append('\n');
                }
                h(aVar.j);
                if (aVar.i <= aVar.g) {
                    aVar.n.submit(aVar.o);
                } else {
                    aVar.n.submit(aVar.o);
                }
            }
        }
    }

    @TargetApi(26)
    public static void d(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void f(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void h(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static a k(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                p(file2, file3, false);
            }
        }
        a aVar = new a(file, i, i2, j);
        if (aVar.f2282c.exists()) {
            try {
                aVar.m();
                aVar.l();
                return aVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                aVar.close();
                c.b.a.j.c.a(aVar.f2281b);
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i, i2, j);
        aVar2.o();
        return aVar2;
    }

    public static void p(File file, File file2, boolean z) throws IOException {
        if (z) {
            f(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final void c() {
        if (this.j == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.j == null) {
            return;
        }
        Iterator it = new ArrayList(this.k.values()).iterator();
        while (it.hasNext()) {
            c cVar = ((d) it.next()).f;
            if (cVar != null) {
                cVar.a();
            }
        }
        q();
        d(this.j);
        this.j = null;
    }

    public c g(String str) {
        synchronized (this) {
            c();
            d dVar = this.k.get(str);
            if (dVar == null) {
                dVar = new d(str, null);
                this.k.put(str, dVar);
            } else if (dVar.f != null) {
                return null;
            }
            c cVar = new c(dVar, null);
            dVar.f = cVar;
            this.j.append((CharSequence) "DIRTY");
            this.j.append(' ');
            this.j.append((CharSequence) str);
            this.j.append('\n');
            h(this.j);
            return cVar;
        }
    }

    public synchronized e i(String str) {
        c();
        d dVar = this.k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f2294e) {
            return null;
        }
        for (File file : dVar.f2292c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.l++;
        this.j.append((CharSequence) "READ");
        this.j.append(' ');
        this.j.append((CharSequence) str);
        this.j.append('\n');
        if (j()) {
            this.n.submit(this.o);
        }
        return new e(this, str, dVar.g, dVar.f2292c, dVar.f2291b, null);
    }

    public final boolean j() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    public final void l() throws IOException {
        f(this.f2283d);
        Iterator<d> it = this.k.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.h) {
                    this.i += next.f2291b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.h) {
                    f(next.f2292c[i]);
                    f(next.f2293d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void m() {
        c.b.a.j.b bVar = new c.b.a.j.b(new FileInputStream(this.f2282c), c.b.a.j.c.f2301a);
        try {
            String strC = bVar.c();
            String strC2 = bVar.c();
            String strC3 = bVar.c();
            String strC4 = bVar.c();
            String strC5 = bVar.c();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.f).equals(strC3) || !Integer.toString(this.h).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    n(bVar.c());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    if (bVar.f == -1) {
                        o();
                    } else {
                        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2282c, true), c.b.a.j.c.f2301a));
                    }
                    try {
                        bVar.close();
                        return;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void n(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException(c.a.a.a.a.d("unexpected journal line: ", str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = this.k.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring, null);
            this.k.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f = new c(dVar, null);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException(c.a.a.a.a.d("unexpected journal line: ", str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f2294e = true;
        dVar.f = null;
        if (strArrSplit.length != a.this.h) {
            dVar.b(strArrSplit);
            throw null;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                dVar.f2291b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                dVar.b(strArrSplit);
                throw null;
            }
        }
    }

    public final synchronized void o() {
        Writer writer = this.j;
        if (writer != null) {
            d(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2283d), c.b.a.j.c.f2301a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.h));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.k.values()) {
                bufferedWriter.write(dVar.f != null ? "DIRTY " + dVar.f2290a + '\n' : "CLEAN " + dVar.f2290a + dVar.a() + '\n');
            }
            d(bufferedWriter);
            if (this.f2282c.exists()) {
                p(this.f2282c, this.f2284e, true);
            }
            p(this.f2283d, this.f2282c, false);
            this.f2284e.delete();
            this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2282c, true), c.b.a.j.c.f2301a));
        } catch (Throwable th) {
            d(bufferedWriter);
            throw th;
        }
    }

    public final void q() {
        while (this.i > this.g) {
            String key = this.k.entrySet().iterator().next().getKey();
            synchronized (this) {
                c();
                d dVar = this.k.get(key);
                if (dVar != null && dVar.f == null) {
                    for (int i = 0; i < this.h; i++) {
                        File file = dVar.f2292c[i];
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j = this.i;
                        long[] jArr = dVar.f2291b;
                        this.i = j - jArr[i];
                        jArr[i] = 0;
                    }
                    this.l++;
                    this.j.append((CharSequence) "REMOVE");
                    this.j.append(' ');
                    this.j.append((CharSequence) key);
                    this.j.append('\n');
                    this.k.remove(key);
                    if (j()) {
                        this.n.submit(this.o);
                    }
                }
            }
        }
    }
}
