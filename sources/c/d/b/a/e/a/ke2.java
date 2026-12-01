package c.d.b.a.e.a;

import android.media.AudioTrack;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class ke2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioTrack f5618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5622e;
    public long f;
    public long g;
    public long h;
    public long i;

    public void a(AudioTrack audioTrack, boolean z) {
        this.f5618a = audioTrack;
        this.f5619b = z;
        this.g = -9223372036854775807L;
        this.f5621d = 0L;
        this.f5622e = 0L;
        this.f = 0L;
        if (audioTrack != null) {
            this.f5620c = audioTrack.getSampleRate();
        }
    }

    public final long b() {
        if (this.g != -9223372036854775807L) {
            return Math.min(this.i, ((((SystemClock.elapsedRealtime() * 1000) - this.g) * ((long) this.f5620c)) / 1000000) + this.h);
        }
        int playState = this.f5618a.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) this.f5618a.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f5619b) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f = this.f5621d;
            }
            playbackHeadPosition += this.f;
        }
        if (this.f5621d > playbackHeadPosition) {
            this.f5622e++;
        }
        this.f5621d = playbackHeadPosition;
        return playbackHeadPosition + (this.f5622e << 32);
    }

    public boolean c() {
        return false;
    }

    public long d() {
        throw new UnsupportedOperationException();
    }

    public long e() {
        throw new UnsupportedOperationException();
    }
}
