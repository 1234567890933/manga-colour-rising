package c.d.b.a.a.v.b;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3055a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3056b = 1.0f;

    public static float c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return 0.0f;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        if (streamMaxVolume == 0) {
            return 0.0f;
        }
        return streamVolume / streamMaxVolume;
    }

    public final synchronized float a() {
        float f;
        synchronized (this) {
            f = this.f3056b;
        }
        if (f >= 0.0f) {
            return f;
        }
        return 1.0f;
    }

    public final synchronized boolean b() {
        return this.f3055a;
    }
}
