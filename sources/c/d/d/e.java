package c.d.d;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import c.d.b.a.b.i.i;
import c.d.b.a.b.k.g;
import java.util.Arrays;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10353e;
    public final String f;
    public final String g;

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        b.v.c.k(!g.a(str), "ApplicationId must be set.");
        this.f10350b = str;
        this.f10349a = str2;
        this.f10351c = str3;
        this.f10352d = str4;
        this.f10353e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static e a(Context context) {
        Objects.requireNonNull(context, "null reference");
        Resources resources = context.getResources();
        String resourcePackageName = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        int identifier = resources.getIdentifier("google_app_id", "string", resourcePackageName);
        String string = identifier == 0 ? null : resources.getString(identifier);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        int identifier2 = resources.getIdentifier("google_api_key", "string", resourcePackageName);
        String string2 = identifier2 == 0 ? null : resources.getString(identifier2);
        int identifier3 = resources.getIdentifier("firebase_database_url", "string", resourcePackageName);
        String string3 = identifier3 == 0 ? null : resources.getString(identifier3);
        int identifier4 = resources.getIdentifier("ga_trackingId", "string", resourcePackageName);
        String string4 = identifier4 == 0 ? null : resources.getString(identifier4);
        int identifier5 = resources.getIdentifier("gcm_defaultSenderId", "string", resourcePackageName);
        String string5 = identifier5 == 0 ? null : resources.getString(identifier5);
        int identifier6 = resources.getIdentifier("google_storage_bucket", "string", resourcePackageName);
        String string6 = identifier6 == 0 ? null : resources.getString(identifier6);
        int identifier7 = resources.getIdentifier("project_id", "string", resourcePackageName);
        return new e(string, string2, string3, string4, string5, string6, identifier7 != 0 ? resources.getString(identifier7) : null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return b.v.c.w(this.f10350b, eVar.f10350b) && b.v.c.w(this.f10349a, eVar.f10349a) && b.v.c.w(this.f10351c, eVar.f10351c) && b.v.c.w(this.f10352d, eVar.f10352d) && b.v.c.w(this.f10353e, eVar.f10353e) && b.v.c.w(this.f, eVar.f) && b.v.c.w(this.g, eVar.g);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10350b, this.f10349a, this.f10351c, this.f10352d, this.f10353e, this.f, this.g});
    }

    public String toString() {
        i iVar = new i(this);
        iVar.a("applicationId", this.f10350b);
        iVar.a("apiKey", this.f10349a);
        iVar.a("databaseUrl", this.f10351c);
        iVar.a("gcmSenderId", this.f10353e);
        iVar.a("storageBucket", this.f);
        iVar.a("projectId", this.g);
        return iVar.toString();
    }
}
