package c.d.b.a.e.a;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
public final class gs2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gs2 f4851a = new gs2();

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    public final ds2 a(Context context, h1 h1Var) {
        boolean z;
        String str;
        String className;
        Date date = h1Var.f4899a;
        long time = date != null ? date.getTime() : -1L;
        int i = h1Var.f4901c;
        Set<String> set = h1Var.f4902d;
        List listUnmodifiableList = !set.isEmpty() ? Collections.unmodifiableList(new ArrayList(set)) : null;
        c.d.b.a.a.o oVar = k1.a().f5518a;
        im imVar = ct2.j.f3976a;
        String strL = im.l(context);
        int i2 = 0;
        if (h1Var.i.contains(strL)) {
            z = true;
        } else {
            Objects.requireNonNull(oVar);
            if (new ArrayList(oVar.f2976a).contains(strL)) {
                z = true;
            } else {
                z = false;
            }
        }
        Location location = h1Var.f4903e;
        Bundle bundle = h1Var.f.getBundle(AdMobAdapter.class.getName());
        Context applicationContext = context.getApplicationContext();
        int i3 = 2;
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            while (true) {
                int i4 = i2 + 1;
                if (i4 >= stackTrace.length) {
                    className = null;
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i2];
                String className2 = stackTraceElement.getClassName();
                if ("loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) && (im.f5221c.equalsIgnoreCase(className2) || im.f5222d.equalsIgnoreCase(className2) || im.f5223e.equalsIgnoreCase(className2) || im.f.equalsIgnoreCase(className2) || im.g.equalsIgnoreCase(className2) || im.h.equalsIgnoreCase(className2))) {
                    className = stackTrace[i4].getClassName();
                    break;
                }
                i2 = i4;
            }
            if (packageName != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(packageName, ".");
                StringBuilder sb = new StringBuilder();
                if (stringTokenizer.hasMoreElements()) {
                    sb.append(stringTokenizer.nextToken());
                    while (true) {
                        int i5 = i3 - 1;
                        if (i3 <= 0 || !stringTokenizer.hasMoreElements()) {
                            break;
                        }
                        sb.append(".");
                        sb.append(stringTokenizer.nextToken());
                        i3 = i5;
                    }
                    packageName = sb.toString();
                }
                if (className == null || className.contains(packageName)) {
                    className = null;
                }
            } else {
                className = null;
            }
            str = className;
        } else {
            str = null;
        }
        boolean z2 = h1Var.l;
        c.d.b.a.a.o oVar2 = k1.a().f5518a;
        int i6 = h1Var.h;
        Objects.requireNonNull(oVar2);
        return new ds2(8, time, bundle, i, listUnmodifiableList, z, Math.max(i6, -1), false, null, null, location, null, h1Var.f, h1Var.j, Collections.unmodifiableList(new ArrayList(h1Var.k)), null, str, z2, null, Math.max(-1, -1), (String) Collections.max(Arrays.asList(null, ""), fs2.f4634b), new ArrayList(h1Var.f4900b), h1Var.m);
    }
}
