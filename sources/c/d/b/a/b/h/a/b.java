package c.d.b.a.b.h.a;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import c.d.b.a.b.i.r;
import com.google.android.gms.common.api.Status;
import javax.annotation.concurrent.GuardedBy;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f3283d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("sLock")
    public static b f3284e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Status f3286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3287c;

    public b(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        this.f3287c = identifier != 0 && resources.getInteger(identifier) == 0;
        r.a(context);
        String string = r.f3333c;
        if (string == null) {
            Resources resources2 = context.getResources();
            int identifier2 = resources2.getIdentifier("google_app_id", "string", resources2.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
            string = identifier2 == 0 ? null : resources2.getString(identifier2);
        }
        if (TextUtils.isEmpty(string)) {
            this.f3286b = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.f3285a = null;
        } else {
            this.f3285a = string;
            this.f3286b = Status.g;
        }
    }

    public static b a(String str) {
        b bVar;
        synchronized (f3283d) {
            bVar = f3284e;
            if (bVar == null) {
                StringBuilder sb = new StringBuilder(str.length() + 34);
                sb.append("Initialize must be called before ");
                sb.append(str);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
        }
        return bVar;
    }
}
