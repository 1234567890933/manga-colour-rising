package c.d.b.a.e.a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class a3 {
    public static final void a(final z2 z2Var, x2 x2Var) {
        File externalStorageDirectory;
        if (x2Var.f8283c == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(x2Var.f8284d)) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        Context context = x2Var.f8283c;
        String str = x2Var.f8284d;
        String str2 = x2Var.f8281a;
        Map<String, String> map = x2Var.f8282b;
        z2Var.f8674e = context;
        z2Var.f = str;
        z2Var.f8673d = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        z2Var.h = atomicBoolean;
        atomicBoolean.set(c4.f3837c.d().booleanValue());
        if (z2Var.h.get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            z2Var.i = new File(externalStorageDirectory, "sdk_csi_data.txt");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            z2Var.f8671b.put(entry.getKey(), entry.getValue());
        }
        zm.f8791a.execute(new Runnable(z2Var) { // from class: c.d.b.a.e.a.y2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final z2 f8472b;

            {
                this.f8472b = z2Var;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                Map<String, String> map2;
                z2 z2Var2 = this.f8472b;
                Objects.requireNonNull(z2Var2);
                while (true) {
                    try {
                        j3 j3VarTake = z2Var2.f8670a.take();
                        i3 i3VarB = j3VarTake.b();
                        if (!TextUtils.isEmpty(i3VarB.f5114a)) {
                            LinkedHashMap<String, String> linkedHashMap = z2Var2.f8671b;
                            synchronized (j3VarTake.f5309c) {
                                c.d.b.a.a.v.u.B.g.a();
                                map2 = j3VarTake.f5308b;
                            }
                            z2Var2.b(z2Var2.a(linkedHashMap, map2), i3VarB);
                        }
                    } catch (InterruptedException e2) {
                        b.v.c.w1("CsiReporter:reporter interrupted", e2);
                        return;
                    }
                }
            }
        });
        Map<String, e3> map2 = z2Var.f8672c;
        e3 e3Var = e3.f4242b;
        map2.put("action", e3Var);
        z2Var.f8672c.put("ad_format", e3Var);
        z2Var.f8672c.put("e", e3.f4243c);
    }
}
