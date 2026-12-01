package c.d.b.a.a.v.b;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.dn;
import c.d.b.a.e.a.w2;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3098a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public String f3099b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public String f3100c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f3101d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3102e = "";

    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[PHI: r0 r2 r6
      0x0077: PHI (r0v3 'e' java.lang.Throwable) = (r0v2 'e' java.lang.Throwable), (r0v5 'e' java.lang.Throwable) binds: [B:20:0x0075, B:15:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v2 java.lang.String) binds: [B:20:0x0075, B:15:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r6v7 java.lang.String) = (r6v5 java.lang.String), (r6v10 java.lang.String) binds: [B:20:0x0075, B:15:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String e(Context context, String str, String str2) {
        String strValueOf;
        String str3;
        String str4;
        HashMap map = new HashMap();
        map.put("User-Agent", c.d.b.a.a.v.u.B.f3184c.B(context, str2));
        ct1<String> ct1VarA = new d0(context).a(0, str, map, null);
        try {
            return (String) ((dn) ct1VarA).get(((Integer) ct2.j.f.a(w2.B2)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            strValueOf = String.valueOf(str);
            str3 = "Interrupted while retrieving a response from: ";
            if (strValueOf.length() != 0) {
                str4 = str3.concat(strValueOf);
            } else {
                str4 = new String("Interrupted while retrieving a response from: ");
            }
            b.v.c.p1(str4, e);
            ((dn) ct1VarA).cancel(true);
            return null;
        } catch (TimeoutException e3) {
            e = e3;
            strValueOf = String.valueOf(str);
            str3 = "Timeout while retrieving a response from: ";
            if (strValueOf.length() != 0) {
                str4 = str3.concat(strValueOf);
            } else {
                str4 = new String("Timeout while retrieving a response from: ");
            }
            b.v.c.p1(str4, e);
            ((dn) ct1VarA).cancel(true);
            return null;
        } catch (Exception e4) {
            String strValueOf2 = String.valueOf(str);
            b.v.c.p1(strValueOf2.length() != 0 ? "Error retrieving a response from: ".concat(strValueOf2) : new String("Error retrieving a response from: "), e4);
            return null;
        }
    }

    public final boolean a(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !c.d.b.a.a.v.u.B.m.c()) {
            return false;
        }
        b.v.c.h1("Sending troubleshooting signals to the server.");
        b(context, str, str2, str3);
        return true;
    }

    public final void b(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = g(context, (String) ct2.j.f.a(w2.A2), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        g1.j(context, str, builderBuildUpon.build().toString());
    }

    public final boolean c() {
        boolean z;
        synchronized (this.f3098a) {
            z = this.f3101d;
        }
        return z;
    }

    public final void d(Context context, String str, boolean z, boolean z2) {
        if (context instanceof Activity) {
            g1.i.post(new n(context, str, z, z2));
        } else {
            b.v.c.s1("Can not create dialog without Activity Context");
        }
    }

    public final void f(Context context, String str, String str2) {
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        g1.r(context, g(context, (String) ct2.j.f.a(w2.x2), str, str2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006f A[Catch: all -> 0x0034, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0013, B:7:0x0019, B:12:0x003d, B:14:0x0045, B:16:0x0058, B:19:0x006a, B:11:0x0036, B:20:0x006f, B:21:0x0071), top: B:26:0x000b, inners: #1, #2 }] */
    public final Uri g(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f3098a) {
            if (TextUtils.isEmpty(this.f3099b)) {
                g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    b.v.c.m(fileInputStreamOpenFileInput, byteArrayOutputStream, true, 1024);
                    str5 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (IOException unused) {
                    b.v.c.h1("Error reading from internal storage.");
                    str5 = "";
                }
                this.f3099b = str5;
                if (TextUtils.isEmpty(str5)) {
                    c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                    g1 g1Var2 = uVar.f3184c;
                    String string = UUID.randomUUID().toString();
                    this.f3099b = string;
                    g1 g1Var3 = uVar.f3184c;
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        fileOutputStreamOpenFileOutput.write(string.getBytes("UTF-8"));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e2) {
                        b.v.c.p1("Error writing to file in internal storage.", e2);
                    }
                    str4 = this.f3099b;
                } else {
                    str4 = this.f3099b;
                }
            } else {
                str4 = this.f3099b;
            }
            throw th;
        }
        builderBuildUpon.appendQueryParameter("linkedDeviceId", str4);
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }
}
