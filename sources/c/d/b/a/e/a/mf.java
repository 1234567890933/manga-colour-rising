package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mf extends uf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f6031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f6032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6033e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;

    public mf(ir irVar, Map<String, String> map) {
        long j;
        super(irVar, "createCalendarEvent");
        this.f6031c = map;
        this.f6032d = irVar.h();
        this.f6033e = f("description");
        this.h = f("summary");
        String str = map.get("start_ticks");
        long j2 = -1;
        if (str == null) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                j = -1;
            }
        }
        this.f = j;
        String str2 = this.f6031c.get("end_ticks");
        if (str2 != null) {
            try {
                j2 = Long.parseLong(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        this.g = j2;
        this.i = f("location");
    }

    public final String f(String str) {
        return TextUtils.isEmpty(this.f6031c.get(str)) ? "" : this.f6031c.get(str);
    }
}
