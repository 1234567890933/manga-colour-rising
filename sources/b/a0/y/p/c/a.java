package b.a0.y.p.c;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import b.a0.m;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f518b = m.e("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f519a;

    public a(Context context) {
        this.f519a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
