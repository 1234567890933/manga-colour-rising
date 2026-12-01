package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class wo implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f8201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vo f8202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8205e;
    public float f = 1.0f;

    public wo(Context context, vo voVar) {
        this.f8201a = (AudioManager) context.getSystemService("audio");
        this.f8202b = voVar;
    }

    public final void a() {
        this.f8204d = false;
        b();
    }

    public final void b() {
        boolean z = false;
        if (!this.f8204d || this.f8205e || this.f <= 0.0f) {
            if (!this.f8203c) {
                return;
            }
            AudioManager audioManager = this.f8201a;
            if (audioManager != null) {
                if (audioManager.abandonAudioFocus(this) == 0) {
                    z = true;
                }
                this.f8203c = z;
            }
        } else {
            if (this.f8203c) {
                return;
            }
            AudioManager audioManager2 = this.f8201a;
            if (audioManager2 != null) {
                if (audioManager2.requestAudioFocus(this, 3, 2) == 1) {
                    z = true;
                }
                this.f8203c = z;
            }
        }
        this.f8202b.l();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f8203c = i > 0;
        this.f8202b.l();
    }
}
