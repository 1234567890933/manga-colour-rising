package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class z2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f8673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f8674e;
    public String f;
    public AtomicBoolean h;
    public File i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue<j3> f8670a = new ArrayBlockingQueue(100);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<String, String> f8671b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, e3> f8672c = new HashMap();
    public final HashSet<String> g = new HashSet<>(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));

    public final Map<String, String> a(Map<String, String> map, Map<String, String> map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String str = (String) linkedHashMap.get(key);
            e3 e3Var = this.f8672c.get(key);
            if (e3Var == null) {
                e3Var = e3.f4241a;
            }
            linkedHashMap.put(key, e3Var.a(str, value));
        }
        return linkedHashMap;
    }

    public final void b(Map<String, String> map, i3 i3Var) throws Throwable {
        FileOutputStream fileOutputStream;
        Uri.Builder builderBuildUpon = Uri.parse(this.f8673d).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        if (i3Var != null) {
            StringBuilder sb = new StringBuilder(string);
            if (!TextUtils.isEmpty(i3Var.f5114a)) {
                sb.append("&it=");
                sb.append(i3Var.f5114a);
            }
            if (!TextUtils.isEmpty(i3Var.f5115b)) {
                sb.append("&blat=");
                sb.append(i3Var.f5115b);
            }
            string = sb.toString();
        }
        if (!this.h.get()) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            c.d.b.a.a.v.b.g1.j(this.f8674e, this.f, string);
            return;
        }
        File file = this.i;
        if (file == null) {
            b.v.c.t1("CsiReporter: File doesn't exists. Cannot write CSI data to file.");
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, true);
                try {
                    fileOutputStream.write(string.getBytes());
                    fileOutputStream.write(10);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        b.v.c.w1("CsiReporter: Cannot close file: sdk_csi_data.txt.", e2);
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream2 = fileOutputStream;
                    b.v.c.w1("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e4) {
                            b.v.c.w1("CsiReporter: Cannot close file: sdk_csi_data.txt.", e4);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            b.v.c.w1("CsiReporter: Cannot close file: sdk_csi_data.txt.", e5);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException e6) {
            e = e6;
        }
    }
}
