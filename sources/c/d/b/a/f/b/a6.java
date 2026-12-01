package c.d.b.a.f.b;

import android.content.Context;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f9291e;
    public long f;
    public c.d.b.a.e.d.e g;
    public boolean h;
    public Long i;

    public a6(Context context, c.d.b.a.e.d.e eVar, Long l) {
        this.h = true;
        Context applicationContext = context.getApplicationContext();
        Objects.requireNonNull(applicationContext, "null reference");
        this.f9287a = applicationContext;
        this.i = l;
        if (eVar != null) {
            this.g = eVar;
            this.f9288b = eVar.g;
            this.f9289c = eVar.f;
            this.f9290d = eVar.f8928e;
            this.h = eVar.f8927d;
            this.f = eVar.f8926c;
            Bundle bundle = eVar.h;
            if (bundle != null) {
                this.f9291e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
