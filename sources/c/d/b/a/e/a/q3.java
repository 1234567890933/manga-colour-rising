package c.d.b.a.e.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.d.a.e f6801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.d.a.b f6802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.d.a.d f6803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p3 f6804d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
            for (int i = 0; i < listQueryIntentActivities.size(); i++) {
                if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i).activityInfo.name)) {
                    return resolveInfoResolveActivity.activityInfo.packageName.equals(wh1.B(context));
                }
            }
        }
        return false;
    }
}
