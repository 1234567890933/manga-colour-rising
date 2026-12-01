package b.b.c;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static s f760d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f763c = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f765b;
    }

    public s(Context context, LocationManager locationManager) {
        this.f761a = context;
        this.f762b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f762b.isProviderEnabled(str)) {
                return this.f762b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d("TwilightManager", "Failed to get last known location", e2);
            return null;
        }
    }
}
