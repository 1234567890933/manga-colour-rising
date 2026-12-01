package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class yn extends ao implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    public static final Map<Integer, String> s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final so f8584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final to f8585e;
    public final boolean f;
    public int g;
    public int h;
    public MediaPlayer i;
    public Uri j;
    public int k;
    public int l;
    public int m;
    public qo n;
    public final boolean o;
    public int p;
    public zn q;
    public Integer r;

    static {
        HashMap map = new HashMap();
        s = map;
        map.put(-1004, "MEDIA_ERROR_IO");
        map.put(-1007, "MEDIA_ERROR_MALFORMED");
        map.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        map.put(-110, "MEDIA_ERROR_TIMED_OUT");
        map.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        map.put(100, "MEDIA_ERROR_SERVER_DIED");
        map.put(1, "MEDIA_ERROR_UNKNOWN");
        map.put(1, "MEDIA_INFO_UNKNOWN");
        map.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        map.put(701, "MEDIA_INFO_BUFFERING_START");
        map.put(702, "MEDIA_INFO_BUFFERING_END");
        map.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        map.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        map.put(802, "MEDIA_INFO_METADATA_UPDATE");
        map.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        map.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public yn(Context context, so soVar, boolean z, boolean z2, to toVar) {
        super(context);
        this.g = 0;
        this.h = 0;
        this.r = null;
        setSurfaceTextureListener(this);
        this.f8584d = soVar;
        this.f8585e = toVar;
        this.o = z;
        this.f = z2;
        toVar.a(this);
    }

    public final void C() {
        SurfaceTexture surfaceTexture;
        b.v.c.w0("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture2 = getSurfaceTexture();
        if (this.j == null || surfaceTexture2 == null) {
            return;
        }
        E(false);
        try {
            c.d.b.a.a.v.a.z zVar = c.d.b.a.a.v.u.B.r;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.i = mediaPlayer;
            mediaPlayer.setOnBufferingUpdateListener(this);
            this.i.setOnCompletionListener(this);
            this.i.setOnErrorListener(this);
            this.i.setOnInfoListener(this);
            this.i.setOnPreparedListener(this);
            this.i.setOnVideoSizeChangedListener(this);
            this.m = 0;
            if (this.o) {
                qo qoVar = new qo(getContext());
                this.n = qoVar;
                int width = getWidth();
                int height = getHeight();
                qoVar.n = width;
                qoVar.m = height;
                qoVar.p = surfaceTexture2;
                this.n.start();
                qo qoVar2 = this.n;
                if (qoVar2.p == null) {
                    surfaceTexture = null;
                } else {
                    try {
                        qoVar2.u.await();
                    } catch (InterruptedException unused) {
                    }
                    surfaceTexture = qoVar2.o;
                }
                if (surfaceTexture != null) {
                    surfaceTexture2 = surfaceTexture;
                } else {
                    this.n.b();
                    this.n = null;
                }
            }
            this.i.setDataSource(getContext(), this.j);
            c.d.b.a.a.v.a.a0 a0Var = c.d.b.a.a.v.u.B.s;
            this.i.setSurface(new Surface(surfaceTexture2));
            this.i.setAudioStreamType(3);
            this.i.setScreenOnWhilePlaying(true);
            this.i.prepareAsync();
            G(1);
        } catch (IOException | IllegalArgumentException | IllegalStateException e2) {
            String strValueOf = String.valueOf(this.j);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
            sb.append("Failed to initialize MediaPlayer at ");
            sb.append(strValueOf);
            b.v.c.w1(sb.toString(), e2);
            onError(this.i, 1, 0);
        }
    }

    public final void D() {
        if (this.f && F() && this.i.getCurrentPosition() > 0 && this.h != 3) {
            b.v.c.w0("AdMediaPlayerView nudging MediaPlayer");
            MediaPlayer mediaPlayer = this.i;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.setVolume(0.0f, 0.0f);
                } catch (IllegalStateException unused) {
                }
            } else {
                b.v.c.t1("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            }
            this.i.start();
            int currentPosition = this.i.getCurrentPosition();
            long jA = c.d.b.a.a.v.u.B.j.a();
            while (F() && this.i.getCurrentPosition() == currentPosition && c.d.b.a.a.v.u.B.j.a() - jA <= 250) {
            }
            this.i.pause();
            l();
        }
    }

    public final void E(boolean z) {
        b.v.c.w0("AdMediaPlayerView release");
        qo qoVar = this.n;
        if (qoVar != null) {
            qoVar.b();
            this.n = null;
        }
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.i.release();
            this.i = null;
            G(0);
            if (z) {
                this.h = 0;
            }
        }
    }

    public final boolean F() {
        int i;
        return (this.i == null || (i = this.g) == -1 || i == 0 || i == 1) ? false : true;
    }

    public final void G(int i) {
        if (i == 3) {
            this.f8585e.e();
            wo woVar = this.f3535c;
            woVar.f8204d = true;
            woVar.b();
        } else if (this.g == 3) {
            this.f8585e.m = false;
            this.f3535c.a();
        }
        this.g = i;
    }

    @Override // c.d.b.a.e.a.ao
    public final String e() {
        String str = true != this.o ? "" : " spherical";
        return str.length() != 0 ? "MediaPlayer".concat(str) : new String("MediaPlayer");
    }

    @Override // c.d.b.a.e.a.ao
    public final void g(zn znVar) {
        this.q = znVar;
    }

    @Override // c.d.b.a.e.a.ao
    public final void h(String str) {
        Uri uri = Uri.parse(str);
        jn2 jn2VarT = jn2.t(uri);
        if (jn2VarT == null || jn2VarT.f5450b != null) {
            if (jn2VarT != null) {
                uri = Uri.parse(jn2VarT.f5450b);
            }
            this.j = uri;
            this.p = 0;
            C();
            requestLayout();
            invalidate();
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void i() {
        b.v.c.w0("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.i.release();
            this.i = null;
            G(0);
            this.h = 0;
        }
        this.f8585e.c();
    }

    @Override // c.d.b.a.e.a.ao
    public final void j() {
        b.v.c.w0("AdMediaPlayerView play");
        if (F()) {
            this.i.start();
            G(3);
            this.f3534b.f6098c = true;
            c.d.b.a.a.v.b.g1.i.post(new wn(this));
        }
        this.h = 3;
    }

    @Override // c.d.b.a.e.a.ao
    public final void k() {
        b.v.c.w0("AdMediaPlayerView pause");
        if (F() && this.i.isPlaying()) {
            this.i.pause();
            G(4);
            c.d.b.a.a.v.b.g1.i.post(new xn(this));
        }
        this.h = 4;
    }

    @Override // c.d.b.a.e.a.ao, c.d.b.a.e.a.vo
    public final void l() {
        wo woVar = this.f3535c;
        float f = woVar.f8203c ? woVar.f8205e ? 0.0f : woVar.f : 0.0f;
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer == null) {
            b.v.c.t1("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        } else {
            try {
                mediaPlayer.setVolume(f, f);
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final int m() {
        if (F()) {
            return this.i.getDuration();
        }
        return -1;
    }

    @Override // c.d.b.a.e.a.ao
    public final int n() {
        if (F()) {
            return this.i.getCurrentPosition();
        }
        return 0;
    }

    @Override // c.d.b.a.e.a.ao
    public final void o(int i) {
        StringBuilder sb = new StringBuilder(34);
        sb.append("AdMediaPlayerView seek ");
        sb.append(i);
        b.v.c.w0(sb.toString());
        if (!F()) {
            this.p = i;
        } else {
            this.i.seekTo(i);
            this.p = 0;
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.m = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        b.v.c.w0("AdMediaPlayerView completion");
        G(5);
        this.h = 5;
        c.d.b.a.a.v.b.g1.i.post(new rn(this));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Map<Integer, String> map = s;
        String str = map.get(Integer.valueOf(i));
        String str2 = map.get(Integer.valueOf(i2));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer error: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        b.v.c.t1(sb.toString());
        G(-1);
        this.h = -1;
        c.d.b.a.a.v.b.g1.i.post(new sn(this, str, str2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        Map<Integer, String> map = s;
        String str = map.get(Integer.valueOf(i));
        String str2 = map.get(Integer.valueOf(i2));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer info: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        b.v.c.w0(sb.toString());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int defaultSize = TextureView.getDefaultSize(this.k, i);
        int defaultSize2 = TextureView.getDefaultSize(this.l, i2);
        if (this.k > 0 && this.l > 0 && this.n == null) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                if (mode == 1073741824) {
                    i6 = (this.l * size) / this.k;
                    if (mode2 == Integer.MIN_VALUE || i6 <= size2) {
                        defaultSize2 = i6;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                } else {
                    if (mode2 == 1073741824) {
                        i5 = (this.k * size2) / this.l;
                        if (mode != Integer.MIN_VALUE && i5 > size) {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    } else {
                        i3 = this.k;
                        i4 = this.l;
                        if (mode2 == Integer.MIN_VALUE || i4 <= size2) {
                            i5 = i3;
                            size2 = i4;
                        } else {
                            i5 = (size2 * i3) / i4;
                        }
                        if (mode == Integer.MIN_VALUE && i5 > size) {
                            defaultSize2 = (i4 * size) / i3;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i5;
                    defaultSize2 = size2;
                }
            } else if (mode2 == 1073741824) {
                int i7 = this.k;
                int i8 = i7 * size2;
                int i9 = this.l;
                int i10 = size * i9;
                if (i8 < i10) {
                    defaultSize = i8 / i9;
                } else {
                    if (i8 > i10) {
                        defaultSize2 = i10 / i7;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else {
                mode = 1073741824;
                if (mode == 1073741824) {
                    i6 = (this.l * size) / this.k;
                    if (mode2 == Integer.MIN_VALUE) {
                    }
                    defaultSize2 = i6;
                    defaultSize = size;
                } else {
                    if (mode2 == 1073741824) {
                        i5 = (this.k * size2) / this.l;
                        if (mode != Integer.MIN_VALUE) {
                        }
                    } else {
                        i3 = this.k;
                        i4 = this.l;
                        if (mode2 == Integer.MIN_VALUE) {
                            i5 = i3;
                            size2 = i4;
                        } else {
                            i5 = i3;
                            size2 = i4;
                        }
                        if (mode == Integer.MIN_VALUE) {
                            defaultSize2 = (i4 * size) / i3;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i5;
                    defaultSize2 = size2;
                }
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        qo qoVar = this.n;
        if (qoVar != null) {
            qoVar.a(defaultSize, defaultSize2);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        b.v.c.w0("AdMediaPlayerView prepared");
        G(2);
        this.f8585e.b();
        c.d.b.a.a.v.b.g1.i.post(new qn(this, mediaPlayer));
        this.k = mediaPlayer.getVideoWidth();
        this.l = mediaPlayer.getVideoHeight();
        int i = this.p;
        if (i != 0) {
            o(i);
        }
        D();
        int i2 = this.k;
        int i3 = this.l;
        StringBuilder sb = new StringBuilder(62);
        sb.append("AdMediaPlayerView stream dimensions: ");
        sb.append(i2);
        sb.append(" x ");
        sb.append(i3);
        b.v.c.s1(sb.toString());
        if (this.h == 3) {
            j();
        }
        l();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        b.v.c.w0("AdMediaPlayerView surface created");
        C();
        c.d.b.a.a.v.b.g1.i.post(new tn(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        b.v.c.w0("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null && this.p == 0) {
            this.p = mediaPlayer.getCurrentPosition();
        }
        qo qoVar = this.n;
        if (qoVar != null) {
            qoVar.b();
        }
        c.d.b.a.a.v.b.g1.i.post(new vn(this));
        E(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        b.v.c.w0("AdMediaPlayerView surface changed");
        int i3 = this.h;
        boolean z = false;
        if (this.k == i && this.l == i2) {
            z = true;
        }
        if (this.i != null && i3 == 3 && z) {
            int i4 = this.p;
            if (i4 != 0) {
                o(i4);
            }
            j();
        }
        qo qoVar = this.n;
        if (qoVar != null) {
            qoVar.a(i, i2);
        }
        c.d.b.a.a.v.b.g1.i.post(new un(this, i, i2));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f8585e.d(this);
        this.f3534b.a(surfaceTexture, this.q);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = new StringBuilder(57);
        sb.append("AdMediaPlayerView size changed: ");
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        b.v.c.w0(sb.toString());
        this.k = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.l = videoHeight;
        if (this.k == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i) {
        StringBuilder sb = new StringBuilder(58);
        sb.append("AdMediaPlayerView window visibility changed to ");
        sb.append(i);
        b.v.c.w0(sb.toString());
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this, i) { // from class: c.d.b.a.e.a.pn

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final yn f6714b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f6715c;

            {
                this.f6714b = this;
                this.f6715c = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                yn ynVar = this.f6714b;
                int i2 = this.f6715c;
                zn znVar = ynVar.q;
                if (znVar != null) {
                    ((io) znVar).onWindowVisibilityChanged(i2);
                }
            }
        });
        super.onWindowVisibilityChanged(i);
    }

    @Override // c.d.b.a.e.a.ao
    public final void p(float f, float f2) {
        qo qoVar = this.n;
        if (qoVar != null) {
            qoVar.c(f, f2);
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final int q() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // c.d.b.a.e.a.ao
    public final int r() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // c.d.b.a.e.a.ao
    public final long s() {
        if (this.r != null) {
            return (u() * ((long) this.m)) / 100;
        }
        return -1L;
    }

    @Override // c.d.b.a.e.a.ao
    public final long t() {
        return 0L;
    }

    @Override // android.view.View
    public final String toString() {
        String name = yn.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return c.a.a.a.a.g(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
    }

    @Override // c.d.b.a.e.a.ao
    public final long u() {
        if (this.r != null) {
            return ((long) (F() ? this.i.getDuration() : -1)) * ((long) this.r.intValue());
        }
        return -1L;
    }

    @Override // c.d.b.a.e.a.ao
    public final int v() {
        if (Build.VERSION.SDK_INT < 26 || !F()) {
            return -1;
        }
        return this.i.getMetrics().getInt("android.media.mediaplayer.dropped");
    }
}
