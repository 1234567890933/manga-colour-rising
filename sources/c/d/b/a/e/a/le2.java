package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public final class le2 extends ke2 {
    public final AudioTimestamp j = new AudioTimestamp();
    public long k;
    public long l;
    public long m;

    @Override // c.d.b.a.e.a.ke2
    public final void a(AudioTrack audioTrack, boolean z) {
        super.a(audioTrack, z);
        this.k = 0L;
        this.l = 0L;
        this.m = 0L;
    }

    @Override // c.d.b.a.e.a.ke2
    public final boolean c() {
        boolean timestamp = this.f5618a.getTimestamp(this.j);
        if (timestamp) {
            long j = this.j.framePosition;
            if (this.l > j) {
                this.k++;
            }
            this.l = j;
            this.m = j + (this.k << 32);
        }
        return timestamp;
    }

    @Override // c.d.b.a.e.a.ke2
    public final long d() {
        return this.j.nanoTime;
    }

    @Override // c.d.b.a.e.a.ke2
    public final long e() {
        return this.m;
    }
}
