package c.d.b.a.e.a;

import android.content.Context;
import android.media.AudioManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class x41 implements o81<y41> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f8304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8305b;

    public x41(dt1 dt1Var, Context context) {
        this.f8304a = dt1Var;
        this.f8305b = context;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<y41> zza() {
        return this.f8304a.d(new Callable(this) { // from class: c.d.b.a.e.a.w41

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final x41 f8088a;

            {
                this.f8088a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                AudioManager audioManager = (AudioManager) this.f8088a.f8305b.getSystemService("audio");
                int mode = audioManager.getMode();
                boolean zIsMusicActive = audioManager.isMusicActive();
                boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
                int streamVolume = audioManager.getStreamVolume(3);
                int ringerMode = audioManager.getRingerMode();
                int streamVolume2 = audioManager.getStreamVolume(2);
                c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                return new y41(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, ringerMode, streamVolume2, uVar.h.a(), uVar.h.b());
            }
        });
    }
}
