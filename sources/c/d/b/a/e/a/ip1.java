package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ip1 {
    public static final HashMap<String, Class<?>> g = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xa2 f5244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pn1 f5245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mn1 f5246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xo1 f5247e;
    public final Object f = new Object();

    public ip1(Context context, xa2 xa2Var, pn1 pn1Var, mn1 mn1Var) {
        this.f5243a = context;
        this.f5244b = xa2Var;
        this.f5245c = pn1Var;
        this.f5246d = mn1Var;
    }

    public final void a(yo1 yo1Var) {
        int i;
        Exception exc;
        pn1 pn1Var;
        FileInputStream fileInputStream;
        byte[] bArrH;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                Constructor<?> declaredConstructor = c(yo1Var).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE);
                Object[] objArr = new Object[6];
                objArr[0] = this.f5243a;
                objArr[1] = "msa-r";
                FileInputStream fileInputStream2 = null;
                if (yo1Var.f8602e == null) {
                    try {
                        fileInputStream = new FileInputStream(yo1Var.f8601d);
                        try {
                            bArrH = x32.E(fileInputStream).H();
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        } catch (IOException unused2) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            bArrH = null;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused5) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    yo1Var.f8602e = bArrH;
                }
                byte[] bArr = yo1Var.f8602e;
                objArr[2] = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
                objArr[3] = null;
                objArr[4] = new Bundle();
                objArr[5] = 2;
                xo1 xo1Var = new xo1(declaredConstructor.newInstance(objArr), yo1Var, this.f5244b, this.f5245c);
                if (!xo1Var.b()) {
                    throw new hp1(4000, "init failed");
                }
                int iD = xo1Var.d();
                if (iD != 0) {
                    StringBuilder sb = new StringBuilder(15);
                    sb.append("ci: ");
                    sb.append(iD);
                    throw new hp1(4001, sb.toString());
                }
                synchronized (this.f) {
                    xo1 xo1Var2 = this.f5247e;
                    if (xo1Var2 != null) {
                        try {
                            xo1Var2.c();
                        } catch (hp1 e2) {
                            this.f5245c.c(e2.f5055b, -1L, e2);
                        }
                        this.f5247e = xo1Var;
                    } else {
                        this.f5247e = xo1Var;
                    }
                    throw th;
                }
                this.f5245c.b(3000, System.currentTimeMillis() - jCurrentTimeMillis);
            } catch (Exception e3) {
                throw new hp1(2004, e3);
            }
        } catch (hp1 e4) {
            pn1 pn1Var2 = this.f5245c;
            i = e4.f5055b;
            pn1Var = pn1Var2;
            exc = e4;
            pn1Var.c(i, System.currentTimeMillis() - jCurrentTimeMillis, exc);
        } catch (Exception e5) {
            i = 4010;
            pn1Var = this.f5245c;
            exc = e5;
            pn1Var.c(i, System.currentTimeMillis() - jCurrentTimeMillis, exc);
        }
    }

    public final xo1 b() {
        xo1 xo1Var;
        synchronized (this.f) {
            xo1Var = this.f5247e;
        }
        return xo1Var;
    }

    public final synchronized Class<?> c(yo1 yo1Var) {
        String strV = yo1Var.f8598a.v();
        HashMap<String, Class<?>> map = g;
        Class<?> cls = map.get(strV);
        if (cls != null) {
            return cls;
        }
        try {
            if (!this.f5246d.a(yo1Var.f8599b)) {
                throw new hp1(2026, "VM did not pass signature verification");
            }
            try {
                File file = yo1Var.f8600c;
                if (!file.exists()) {
                    file.mkdirs();
                }
                Class clsLoadClass = new DexClassLoader(yo1Var.f8599b.getAbsolutePath(), file.getAbsolutePath(), null, this.f5243a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                map.put(strV, clsLoadClass);
                return clsLoadClass;
            } catch (ClassNotFoundException | IllegalArgumentException | SecurityException e2) {
                throw new hp1(2008, e2);
            }
        } catch (GeneralSecurityException e3) {
            throw new hp1(2026, e3);
        }
    }
}
