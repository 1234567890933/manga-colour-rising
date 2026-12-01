.class public abstract Lc/d/b/a/e/a/wg2;
.super Lc/d/b/a/e/a/ad2;
.source ""


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x13
.end annotation


# static fields
.field public static final P:[B


# instance fields
.field public A:[Ljava/nio/ByteBuffer;

.field public B:[Ljava/nio/ByteBuffer;

.field public C:J

.field public D:I

.field public E:I

.field public F:Z

.field public G:Z

.field public H:I

.field public I:I

.field public J:Z

.field public K:Z

.field public L:Z

.field public M:Z

.field public N:Z

.field public O:Lc/d/b/a/e/a/af2;

.field public final i:Lc/d/b/a/e/a/yg2;

.field public final j:Lc/d/b/a/e/a/bf2;

.field public final k:Lc/d/b/a/e/a/bf2;

.field public final l:Lc/d/b/a/e/a/od2;

.field public final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Landroid/media/MediaCodec$BufferInfo;

.field public o:Lc/d/b/a/e/a/nd2;

.field public p:Landroid/media/MediaCodec;

.field public q:Lc/d/b/a/e/a/ug2;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    .line 1
    sget v0, Lc/d/b/a/e/a/hk2;->a:I

    const/16 v0, 0x26

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    add-int v3, v2, v2

    const-string v4, "0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78"

    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x10

    invoke-static {v5, v6}, Ljava/lang/Character;->digit(CI)I

    move-result v5

    shl-int/lit8 v5, v5, 0x4

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-static {v3, v6}, Ljava/lang/Character;->digit(CI)I

    move-result v3

    add-int/2addr v3, v5

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 2
    :cond_0
    sput-object v1, Lc/d/b/a/e/a/wg2;->P:[B

    return-void
.end method

.method public constructor <init>(ILc/d/b/a/e/a/yg2;)V
    .locals 2

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/ad2;-><init>(I)V

    sget p1, Lc/d/b/a/e/a/hk2;->a:I

    const/4 v0, 0x0

    const/16 v1, 0x10

    if-lt p1, v1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput-object p2, p0, Lc/d/b/a/e/a/wg2;->i:Lc/d/b/a/e/a/yg2;

    new-instance p1, Lc/d/b/a/e/a/bf2;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/bf2;-><init>(I)V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    new-instance p1, Lc/d/b/a/e/a/bf2;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/bf2;-><init>(I)V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    new-instance p1, Lc/d/b/a/e/a/od2;

    invoke-direct {p1}, Lc/d/b/a/e/a/od2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    new-instance p1, Landroid/media/MediaCodec$BufferInfo;

    invoke-direct {p1}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iput v0, p0, Lc/d/b/a/e/a/wg2;->H:I

    iput v0, p0, Lc/d/b/a/e/a/wg2;->I:I

    return-void
.end method


# virtual methods
.method public abstract A(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/nd2;)I
.end method

.method public C(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/nd2;Z)Lc/d/b/a/e/a/ug2;
    .locals 0

    iget-object p1, p2, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lc/d/b/a/e/a/eh2;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/ug2;

    move-result-object p1

    return-object p1
.end method

.method public abstract D(Lc/d/b/a/e/a/ug2;Landroid/media/MediaCodec;Lc/d/b/a/e/a/nd2;Landroid/media/MediaCrypto;)V
.end method

.method public abstract E(Ljava/lang/String;JJ)V
.end method

.method public F(Lc/d/b/a/e/a/nd2;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    iget-object p1, p1, Lc/d/b/a/e/a/nd2;->j:Lc/d/b/a/e/a/ff2;

    if-nez v0, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/nd2;->j:Lc/d/b/a/e/a/ff2;

    :goto_0
    invoke-static {p1, v1}, Lc/d/b/a/e/a/hk2;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    iget-object p1, p1, Lc/d/b/a/e/a/nd2;->j:Lc/d/b/a/e/a/ff2;

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Media requires a DrmSessionManager"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1
    new-instance v0, Lc/d/b/a/e/a/cd2;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 2
    throw v0

    :cond_2
    :goto_1
    iget-object p1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    const/4 v1, 0x1

    if-eqz p1, :cond_4

    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->q:Lc/d/b/a/e/a/ug2;

    iget-boolean v2, v2, Lc/d/b/a/e/a/ug2;->b:Z

    iget-object v3, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    invoke-virtual {p0, p1, v2, v0, v3}, Lc/d/b/a/e/a/wg2;->Q(Landroid/media/MediaCodec;ZLc/d/b/a/e/a/nd2;Lc/d/b/a/e/a/nd2;)Z

    move-result p1

    if-eqz p1, :cond_4

    iput-boolean v1, p0, Lc/d/b/a/e/a/wg2;->G:Z

    iput v1, p0, Lc/d/b/a/e/a/wg2;->H:I

    iget-boolean p1, p0, Lc/d/b/a/e/a/wg2;->t:Z

    const/4 v2, 0x0

    if-eqz p1, :cond_3

    iget-object p1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    iget v3, p1, Lc/d/b/a/e/a/nd2;->k:I

    iget v4, v0, Lc/d/b/a/e/a/nd2;->k:I

    if-ne v3, v4, :cond_3

    iget p1, p1, Lc/d/b/a/e/a/nd2;->l:I

    iget v0, v0, Lc/d/b/a/e/a/nd2;->l:I

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    move v1, v2

    :goto_2
    iput-boolean v1, p0, Lc/d/b/a/e/a/wg2;->y:Z

    return-void

    :cond_4
    iget-boolean p1, p0, Lc/d/b/a/e/a/wg2;->J:Z

    if-eqz p1, :cond_5

    iput v1, p0, Lc/d/b/a/e/a/wg2;->I:I

    return-void

    :cond_5
    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->N()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->K()V

    return-void
.end method

.method public abstract G(Landroid/media/MediaCodec;Landroid/media/MediaFormat;)V
.end method

.method public final H()V
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/wg2;->I:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->N()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->K()V

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->M:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->J()V

    return-void
.end method

.method public abstract I(JJLandroid/media/MediaCodec;Ljava/nio/ByteBuffer;IIJZ)Z
.end method

.method public J()V
    .locals 0

    return-void
.end method

.method public final K()V
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    if-nez v0, :cond_14

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    if-nez v0, :cond_0

    goto/16 :goto_d

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->q:Lc/d/b/a/e/a/ug2;

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-nez v1, :cond_2

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->i:Lc/d/b/a/e/a/yg2;

    invoke-virtual {p0, v1, v0, v3}, Lc/d/b/a/e/a/wg2;->C(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/nd2;Z)Lc/d/b/a/e/a/ug2;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->q:Lc/d/b/a/e/a/ug2;
    :try_end_0
    .catch Lc/d/b/a/e/a/ah2; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/vg2;

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    const v4, -0xc34f

    invoke-direct {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/vg2;-><init>(Lc/d/b/a/e/a/nd2;Ljava/lang/Throwable;ZI)V

    .line 1
    new-instance v1, Lc/d/b/a/e/a/cd2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 2
    throw v1

    :catch_0
    move-exception v0

    new-instance v1, Lc/d/b/a/e/a/vg2;

    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    const v4, -0xc34e

    invoke-direct {v1, v2, v0, v3, v4}, Lc/d/b/a/e/a/vg2;-><init>(Lc/d/b/a/e/a/nd2;Ljava/lang/Throwable;ZI)V

    .line 3
    new-instance v0, Lc/d/b/a/e/a/cd2;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 4
    throw v0

    :cond_2
    :goto_0
    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/wg2;->M(Lc/d/b/a/e/a/ug2;)Z

    move-result v0

    if-nez v0, :cond_3

    return-void

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->q:Lc/d/b/a/e/a/ug2;

    iget-object v0, v0, Lc/d/b/a/e/a/ug2;->a:Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    sget v4, Lc/d/b/a/e/a/hk2;->a:I

    const/16 v5, 0x15

    const/4 v10, 0x1

    if-ge v4, v5, :cond_4

    iget-object v1, v1, Lc/d/b/a/e/a/nd2;->i:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    const-string v1, "OMX.MTK.VIDEO.DECODER.AVC"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    move v1, v10

    goto :goto_1

    :cond_4
    move v1, v3

    :goto_1
    iput-boolean v1, p0, Lc/d/b/a/e/a/wg2;->r:Z

    const/16 v1, 0x13

    const/16 v6, 0x12

    if-lt v4, v6, :cond_7

    if-ne v4, v6, :cond_5

    const-string v7, "OMX.SEC.avc.dec"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    const-string v7, "OMX.SEC.avc.dec.secure"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    :cond_5
    if-ne v4, v1, :cond_6

    sget-object v7, Lc/d/b/a/e/a/hk2;->d:Ljava/lang/String;

    const-string v8, "SM-G800"

    invoke-virtual {v7, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_6

    const-string v7, "OMX.Exynos.avc.dec"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    const-string v7, "OMX.Exynos.avc.dec.secure"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_2

    :cond_6
    move v7, v3

    goto :goto_3

    :cond_7
    :goto_2
    move v7, v10

    :goto_3
    iput-boolean v7, p0, Lc/d/b/a/e/a/wg2;->s:Z

    const/16 v7, 0x18

    if-ge v4, v7, :cond_a

    const-string v7, "OMX.Nvidia.h264.decode"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8

    const-string v7, "OMX.Nvidia.h264.decode.secure"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_a

    :cond_8
    sget-object v7, Lc/d/b/a/e/a/hk2;->b:Ljava/lang/String;

    const-string v8, "flounder"

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    const-string v8, "flounder_lte"

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    const-string v8, "grouper"

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    const-string v8, "tilapia"

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_a

    :cond_9
    move v7, v10

    goto :goto_4

    :cond_a
    move v7, v3

    :goto_4
    iput-boolean v7, p0, Lc/d/b/a/e/a/wg2;->t:Z

    const/16 v7, 0x11

    if-gt v4, v7, :cond_c

    const-string v7, "OMX.rk.video_decoder.avc"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_b

    const-string v7, "OMX.allwinner.video.decoder.avc"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    :cond_b
    move v7, v10

    goto :goto_5

    :cond_c
    move v7, v3

    :goto_5
    iput-boolean v7, p0, Lc/d/b/a/e/a/wg2;->u:Z

    const/16 v7, 0x17

    if-gt v4, v7, :cond_e

    const-string v7, "OMX.google.vorbis.decoder"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_d

    goto :goto_7

    :cond_d
    :goto_6
    move v1, v10

    goto :goto_8

    :cond_e
    :goto_7
    if-gt v4, v1, :cond_f

    sget-object v1, Lc/d/b/a/e/a/hk2;->b:Ljava/lang/String;

    const-string v7, "hb2000"

    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    const-string v1, "OMX.amlogic.avc.decoder.awesome"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    const-string v1, "OMX.amlogic.avc.decoder.awesome.secure"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    goto :goto_6

    :cond_f
    move v1, v3

    :goto_8
    iput-boolean v1, p0, Lc/d/b/a/e/a/wg2;->v:Z

    if-ne v4, v5, :cond_10

    const-string v1, "OMX.google.aac.decoder"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    move v1, v10

    goto :goto_9

    :cond_10
    move v1, v3

    :goto_9
    iput-boolean v1, p0, Lc/d/b/a/e/a/wg2;->w:Z

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    if-gt v4, v6, :cond_11

    iget v1, v1, Lc/d/b/a/e/a/nd2;->s:I

    if-ne v1, v10, :cond_11

    const-string v1, "OMX.MTK.AUDIO.DECODER.MP3"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_11

    move v1, v10

    goto :goto_a

    :cond_11
    move v1, v3

    :goto_a
    iput-boolean v1, p0, Lc/d/b/a/e/a/wg2;->x:Z

    :try_start_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    const-string v1, "createCodec:"

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-eqz v7, :cond_12

    invoke-virtual {v1, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_b

    :cond_12
    new-instance v6, Ljava/lang/String;

    invoke-direct {v6, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v1, v6

    :goto_b
    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->U(Ljava/lang/String;)V

    invoke-static {v0}, Landroid/media/MediaCodec;->createByCodecName(Ljava/lang/String;)Landroid/media/MediaCodec;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-static {}, Lc/d/b/a/e/a/wh1;->w0()V

    const-string v1, "configureCodec"

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->U(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->q:Lc/d/b/a/e/a/ug2;

    iget-object v6, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget-object v7, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    invoke-virtual {p0, v1, v6, v7, v2}, Lc/d/b/a/e/a/wg2;->D(Lc/d/b/a/e/a/ug2;Landroid/media/MediaCodec;Lc/d/b/a/e/a/nd2;Landroid/media/MediaCrypto;)V

    invoke-static {}, Lc/d/b/a/e/a/wh1;->w0()V

    const-string v1, "startCodec"

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->U(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v1}, Landroid/media/MediaCodec;->start()V

    invoke-static {}, Lc/d/b/a/e/a/wh1;->w0()V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    sub-long v8, v6, v4

    move-object v4, p0

    move-object v5, v0

    invoke-virtual/range {v4 .. v9}, Lc/d/b/a/e/a/wg2;->E(Ljava/lang/String;JJ)V

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v1}, Landroid/media/MediaCodec;->getInputBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->A:[Ljava/nio/ByteBuffer;

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v1}, Landroid/media/MediaCodec;->getOutputBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->B:[Ljava/nio/ByteBuffer;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 5
    iget v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_13

    .line 6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    add-long/2addr v0, v2

    goto :goto_c

    :cond_13
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    :goto_c
    iput-wide v0, p0, Lc/d/b/a/e/a/wg2;->C:J

    const/4 v0, -0x1

    iput v0, p0, Lc/d/b/a/e/a/wg2;->D:I

    iput v0, p0, Lc/d/b/a/e/a/wg2;->E:I

    iput-boolean v10, p0, Lc/d/b/a/e/a/wg2;->N:Z

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    iget v1, v0, Lc/d/b/a/e/a/af2;->a:I

    add-int/2addr v1, v10

    iput v1, v0, Lc/d/b/a/e/a/af2;->a:I

    return-void

    :catch_1
    move-exception v1

    new-instance v2, Lc/d/b/a/e/a/vg2;

    iget-object v4, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    invoke-direct {v2, v4, v1, v3, v0}, Lc/d/b/a/e/a/vg2;-><init>(Lc/d/b/a/e/a/nd2;Ljava/lang/Throwable;ZLjava/lang/String;)V

    .line 7
    new-instance v0, Lc/d/b/a/e/a/cd2;

    invoke-direct {v0, v2}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 8
    throw v0

    :cond_14
    :goto_d
    return-void
.end method

.method public M(Lc/d/b/a/e/a/ug2;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public N()V
    .locals 4

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lc/d/b/a/e/a/wg2;->C:J

    const/4 v0, -0x1

    iput v0, p0, Lc/d/b/a/e/a/wg2;->D:I

    iput v0, p0, Lc/d/b/a/e/a/wg2;->E:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->F:Z

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->A:[Ljava/nio/ByteBuffer;

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->B:[Ljava/nio/ByteBuffer;

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->q:Lc/d/b/a/e/a/ug2;

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->G:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->J:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->r:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->s:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->t:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->u:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->v:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->x:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->y:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->z:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/wg2;->K:Z

    iput v0, p0, Lc/d/b/a/e/a/wg2;->H:I

    iput v0, p0, Lc/d/b/a/e/a/wg2;->I:I

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iput-object v1, v0, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    if-eqz v0, :cond_0

    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    iget v3, v2, Lc/d/b/a/e/a/af2;->b:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v2, Lc/d/b/a/e/a/af2;->b:I

    :try_start_0
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    return-void

    :catchall_0
    move-exception v0

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    throw v0

    :catchall_1
    move-exception v0

    :try_start_2
    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v2}, Landroid/media/MediaCodec;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    throw v0

    :catchall_2
    move-exception v0

    iput-object v1, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    throw v0

    :cond_0
    return-void
.end method

.method public O()Z
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    .line 1
    iget-boolean v0, p0, Lc/d/b/a/e/a/ad2;->g:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lc/d/b/a/e/a/ad2;->h:Z

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    .line 2
    iget-object v3, v0, Lc/d/b/a/e/a/xh2;->b:Lc/d/b/a/e/a/yh2;

    iget v0, v0, Lc/d/b/a/e/a/xh2;->a:I

    .line 3
    iget-boolean v4, v3, Lc/d/b/a/e/a/yh2;->F:Z

    if-nez v4, :cond_2

    invoke-virtual {v3}, Lc/d/b/a/e/a/yh2;->n()Z

    move-result v4

    if-nez v4, :cond_1

    iget-object v3, v3, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ni2;

    .line 4
    iget-object v0, v0, Lc/d/b/a/e/a/ni2;->a:Lc/d/b/a/e/a/li2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/li2;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    move v0, v2

    goto :goto_1

    :cond_2
    :goto_0
    move v0, v1

    :goto_1
    if-nez v0, :cond_5

    .line 5
    iget v0, p0, Lc/d/b/a/e/a/wg2;->E:I

    if-gez v0, :cond_5

    iget-wide v3, p0, Lc/d/b/a/e/a/wg2;->C:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v3, v5

    if-eqz v0, :cond_4

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    iget-wide v5, p0, Lc/d/b/a/e/a/wg2;->C:J

    cmp-long v0, v3, v5

    if-ltz v0, :cond_3

    goto :goto_2

    :cond_3
    return v1

    :cond_4
    :goto_2
    move v1, v2

    :cond_5
    return v1
.end method

.method public P(Lc/d/b/a/e/a/bf2;)V
    .locals 0

    return-void
.end method

.method public Q(Landroid/media/MediaCodec;ZLc/d/b/a/e/a/nd2;Lc/d/b/a/e/a/nd2;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final f(JJ)V
    .locals 28

    move-object/from16 v13, p0

    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->M:Z

    if-eqz v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->J()V

    return-void

    :cond_0
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    const/4 v1, -0x4

    const/4 v14, -0x5

    const/4 v15, 0x1

    if-nez v0, :cond_3

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/bf2;->a()V

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    iget-object v2, v13, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v13, v0, v2, v15}, Lc/d/b/a/e/a/ad2;->r(Lc/d/b/a/e/a/od2;Lc/d/b/a/e/a/bf2;Z)I

    move-result v0

    if-ne v0, v14, :cond_1

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    iget-object v0, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    invoke-virtual {v13, v0}, Lc/d/b/a/e/a/wg2;->F(Lc/d/b/a/e/a/nd2;)V

    goto :goto_0

    :cond_1
    if-ne v0, v1, :cond_2

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/bf2;->b()Z

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->L:Z

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    :cond_2
    return-void

    :cond_3
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->K()V

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    const/4 v12, 0x0

    if-eqz v0, :cond_32

    const-string v0, "drainAndFeed"

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->U(Ljava/lang/String;)V

    :goto_1
    iget v0, v13, Lc/d/b/a/e/a/wg2;->E:I

    const/4 v10, -0x3

    const/4 v11, 0x2

    const-wide/16 v8, 0x0

    const/4 v7, -0x1

    if-gez v0, :cond_11

    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->w:Z

    if-eqz v0, :cond_5

    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->K:Z

    if-eqz v0, :cond_5

    :try_start_0
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    invoke-virtual {v0, v1, v8, v9}, Landroid/media/MediaCodec;->dequeueOutputBuffer(Landroid/media/MediaCodec$BufferInfo;J)I

    move-result v0

    iput v0, v13, Lc/d/b/a/e/a/wg2;->E:I
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->M:Z

    if-eqz v0, :cond_4

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->N()V

    :cond_4
    :goto_2
    move v14, v7

    move v0, v11

    goto/16 :goto_8

    :cond_5
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    invoke-virtual {v0, v1, v8, v9}, Landroid/media/MediaCodec;->dequeueOutputBuffer(Landroid/media/MediaCodec$BufferInfo;J)I

    move-result v0

    iput v0, v13, Lc/d/b/a/e/a/wg2;->E:I

    :goto_3
    if-ltz v0, :cond_b

    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->z:Z

    if-eqz v1, :cond_6

    iput-boolean v12, v13, Lc/d/b/a/e/a/wg2;->z:Z

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v1, v0, v12}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    iput v7, v13, Lc/d/b/a/e/a/wg2;->E:I

    goto :goto_1

    :cond_6
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iget v1, v0, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/lit8 v1, v1, 0x4

    if-eqz v1, :cond_7

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    iput v7, v13, Lc/d/b/a/e/a/wg2;->E:I

    goto :goto_2

    :cond_7
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->B:[Ljava/nio/ByteBuffer;

    iget v2, v13, Lc/d/b/a/e/a/wg2;->E:I

    aget-object v1, v1, v2

    if-eqz v1, :cond_8

    iget v0, v0, Landroid/media/MediaCodec$BufferInfo;->offset:I

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iget v2, v0, Landroid/media/MediaCodec$BufferInfo;->offset:I

    iget v0, v0, Landroid/media/MediaCodec$BufferInfo;->size:I

    add-int/2addr v2, v0

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    :cond_8
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iget-wide v0, v0, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-object v2, v13, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    move v3, v12

    :goto_4
    if-ge v3, v2, :cond_a

    iget-object v4, v13, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v4, v4, v0

    if-nez v4, :cond_9

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move v0, v15

    goto :goto_5

    :cond_9
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_a
    move v0, v12

    :goto_5
    iput-boolean v0, v13, Lc/d/b/a/e/a/wg2;->F:Z

    goto :goto_6

    :cond_b
    const/4 v1, -0x2

    if-ne v0, v1, :cond_e

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v0}, Landroid/media/MediaCodec;->getOutputFormat()Landroid/media/MediaFormat;

    move-result-object v0

    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->t:Z

    if-eqz v1, :cond_c

    const-string v1, "width"

    invoke-virtual {v0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v1

    const/16 v2, 0x20

    if-ne v1, v2, :cond_c

    const-string v1, "height"

    invoke-virtual {v0, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v1

    if-ne v1, v2, :cond_c

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->z:Z

    goto/16 :goto_1

    :cond_c
    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->x:Z

    if-eqz v1, :cond_d

    const-string v1, "channel-count"

    invoke-virtual {v0, v1, v15}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_d
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v13, v1, v0}, Lc/d/b/a/e/a/wg2;->G(Landroid/media/MediaCodec;Landroid/media/MediaFormat;)V

    goto/16 :goto_1

    :cond_e
    if-ne v0, v10, :cond_f

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {v0}, Landroid/media/MediaCodec;->getOutputBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v0

    iput-object v0, v13, Lc/d/b/a/e/a/wg2;->B:[Ljava/nio/ByteBuffer;

    goto/16 :goto_1

    :cond_f
    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->u:Z

    if-eqz v0, :cond_4

    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->L:Z

    if-nez v0, :cond_10

    iget v0, v13, Lc/d/b/a/e/a/wg2;->I:I

    if-ne v0, v11, :cond_4

    :cond_10
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    goto/16 :goto_2

    :cond_11
    :goto_6
    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->w:Z

    if-eqz v0, :cond_12

    iget-boolean v0, v13, Lc/d/b/a/e/a/wg2;->K:Z

    if-eqz v0, :cond_12

    :try_start_1
    iget-object v6, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->B:[Ljava/nio/ByteBuffer;

    iget v4, v13, Lc/d/b/a/e/a/wg2;->E:I

    aget-object v0, v0, v4

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iget v5, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    iget-wide v2, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->F:Z
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    move/from16 v16, v1

    move-object/from16 v1, p0

    move-wide/from16 v17, v2

    move-wide/from16 v2, p1

    move/from16 v19, v4

    move/from16 v20, v5

    move-wide/from16 v4, p3

    move v14, v7

    move-object v7, v0

    move/from16 v8, v19

    move/from16 v9, v20

    move v0, v11

    move-wide/from16 v10, v17

    move/from16 v12, v16

    :try_start_2
    invoke-virtual/range {v1 .. v12}, Lc/d/b/a/e/a/wg2;->I(JJLandroid/media/MediaCodec;Ljava/nio/ByteBuffer;IIJZ)Z

    move-result v1
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_7

    :catch_1
    move v14, v7

    move v0, v11

    :catch_2
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->M:Z

    if-eqz v1, :cond_13

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->N()V

    goto :goto_8

    :cond_12
    move v14, v7

    move v0, v11

    iget-object v6, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->B:[Ljava/nio/ByteBuffer;

    iget v8, v13, Lc/d/b/a/e/a/wg2;->E:I

    aget-object v7, v1, v8

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iget v9, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    iget-wide v10, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-boolean v12, v13, Lc/d/b/a/e/a/wg2;->F:Z

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-wide/from16 v4, p3

    invoke-virtual/range {v1 .. v12}, Lc/d/b/a/e/a/wg2;->I(JJLandroid/media/MediaCodec;Ljava/nio/ByteBuffer;IIJZ)Z

    move-result v1

    :goto_7
    if-eqz v1, :cond_13

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->n:Landroid/media/MediaCodec$BufferInfo;

    iget-wide v0, v0, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iput v14, v13, Lc/d/b/a/e/a/wg2;->E:I

    const/4 v12, 0x0

    const/4 v14, -0x5

    goto/16 :goto_1

    .line 1
    :cond_13
    :goto_8
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    if-eqz v1, :cond_2f

    iget v2, v13, Lc/d/b/a/e/a/wg2;->I:I

    if-eq v2, v0, :cond_2f

    iget-boolean v2, v13, Lc/d/b/a/e/a/wg2;->L:Z

    if-eqz v2, :cond_14

    goto/16 :goto_12

    :cond_14
    iget v2, v13, Lc/d/b/a/e/a/wg2;->D:I

    if-gez v2, :cond_16

    const-wide/16 v2, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/media/MediaCodec;->dequeueInputBuffer(J)I

    move-result v1

    iput v1, v13, Lc/d/b/a/e/a/wg2;->D:I

    if-gez v1, :cond_15

    :goto_9
    const/4 v4, 0x0

    const/4 v6, -0x3

    const/4 v12, 0x0

    goto/16 :goto_14

    :cond_15
    iget-object v4, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->A:[Ljava/nio/ByteBuffer;

    aget-object v1, v5, v1

    iput-object v1, v4, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v4}, Lc/d/b/a/e/a/bf2;->a()V

    goto :goto_a

    :cond_16
    const-wide/16 v2, 0x0

    :goto_a
    iget v1, v13, Lc/d/b/a/e/a/wg2;->I:I

    if-ne v1, v15, :cond_18

    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->u:Z

    if-nez v1, :cond_17

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->K:Z

    iget-object v4, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget v5, v13, Lc/d/b/a/e/a/wg2;->D:I

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x4

    invoke-virtual/range {v4 .. v10}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    iput v14, v13, Lc/d/b/a/e/a/wg2;->D:I

    :cond_17
    iput v0, v13, Lc/d/b/a/e/a/wg2;->I:I

    goto :goto_9

    :cond_18
    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->y:Z

    const/4 v4, 0x0

    if-eqz v1, :cond_19

    iput-boolean v4, v13, Lc/d/b/a/e/a/wg2;->y:Z

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v1, v1, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    sget-object v5, Lc/d/b/a/e/a/wg2;->P:[B

    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    iget-object v6, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget v7, v13, Lc/d/b/a/e/a/wg2;->D:I

    array-length v1, v5

    const/4 v8, 0x0

    const/16 v9, 0x26

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    invoke-virtual/range {v6 .. v12}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    iput v14, v13, Lc/d/b/a/e/a/wg2;->D:I

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->J:Z

    move v12, v15

    const/4 v6, -0x3

    goto/16 :goto_14

    :cond_19
    iget v1, v13, Lc/d/b/a/e/a/wg2;->H:I

    if-ne v1, v15, :cond_1b

    move v12, v4

    :goto_b
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    iget-object v1, v1, Lc/d/b/a/e/a/nd2;->i:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v12, v1, :cond_1a

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    iget-object v1, v1, Lc/d/b/a/e/a/nd2;->i:Ljava/util/List;

    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v5, v5, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    add-int/lit8 v12, v12, 0x1

    goto :goto_b

    :cond_1a
    iput v0, v13, Lc/d/b/a/e/a/wg2;->H:I

    :cond_1b
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v1, v1, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->position()I

    move-result v1

    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    iget-object v6, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v13, v5, v6, v4}, Lc/d/b/a/e/a/ad2;->r(Lc/d/b/a/e/a/od2;Lc/d/b/a/e/a/bf2;Z)I

    move-result v5

    const/4 v6, -0x3

    if-ne v5, v6, :cond_1c

    goto/16 :goto_13

    :cond_1c
    const/4 v7, -0x5

    if-ne v5, v7, :cond_1f

    iget v1, v13, Lc/d/b/a/e/a/wg2;->H:I

    if-ne v1, v0, :cond_1d

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/bf2;->a()V

    iput v15, v13, Lc/d/b/a/e/a/wg2;->H:I

    :cond_1d
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    iget-object v1, v1, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    invoke-virtual {v13, v1}, Lc/d/b/a/e/a/wg2;->F(Lc/d/b/a/e/a/nd2;)V

    :cond_1e
    :goto_c
    move v12, v15

    goto/16 :goto_14

    :cond_1f
    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v5}, Lc/d/b/a/e/a/bf2;->b()Z

    move-result v5

    if-eqz v5, :cond_22

    iget v1, v13, Lc/d/b/a/e/a/wg2;->H:I

    if-ne v1, v0, :cond_20

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/bf2;->a()V

    iput v15, v13, Lc/d/b/a/e/a/wg2;->H:I

    :cond_20
    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->L:Z

    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->J:Z

    if-nez v1, :cond_21

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    goto/16 :goto_13

    :cond_21
    :try_start_3
    iget-boolean v1, v13, Lc/d/b/a/e/a/wg2;->u:Z

    if-nez v1, :cond_30

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->K:Z

    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget v5, v13, Lc/d/b/a/e/a/wg2;->D:I

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x4

    move-object/from16 v21, v1

    move/from16 v22, v5

    invoke-virtual/range {v21 .. v27}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    iput v14, v13, Lc/d/b/a/e/a/wg2;->D:I
    :try_end_3
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_3 .. :try_end_3} :catch_3

    goto/16 :goto_13

    :catch_3
    move-exception v0

    .line 2
    new-instance v1, Lc/d/b/a/e/a/cd2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 3
    throw v1

    :cond_22
    iget-boolean v5, v13, Lc/d/b/a/e/a/wg2;->N:Z

    if-eqz v5, :cond_23

    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    .line 4
    invoke-virtual {v5, v15}, Lc/d/b/a/e/a/bf2;->c(I)Z

    move-result v5

    if-nez v5, :cond_23

    .line 5
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/bf2;->a()V

    iget v1, v13, Lc/d/b/a/e/a/wg2;->H:I

    if-ne v1, v0, :cond_1e

    iput v15, v13, Lc/d/b/a/e/a/wg2;->H:I

    goto :goto_c

    :cond_23
    iput-boolean v4, v13, Lc/d/b/a/e/a/wg2;->N:Z

    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    const/high16 v7, 0x40000000    # 2.0f

    .line 6
    invoke-virtual {v5, v7}, Lc/d/b/a/e/a/bf2;->c(I)Z

    move-result v5

    .line 7
    iget-boolean v7, v13, Lc/d/b/a/e/a/wg2;->r:Z

    if-eqz v7, :cond_2a

    if-nez v5, :cond_2a

    iget-object v7, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v7, v7, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->position()I

    move-result v8

    move v9, v4

    move v12, v9

    :goto_d
    add-int/lit8 v10, v12, 0x1

    if-ge v10, v8, :cond_28

    invoke-virtual {v7, v12}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v11

    and-int/lit16 v11, v11, 0xff

    const/4 v0, 0x3

    if-ne v9, v0, :cond_25

    if-ne v11, v15, :cond_26

    invoke-virtual {v7, v10}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v0

    and-int/lit8 v0, v0, 0x1f

    const/4 v11, 0x7

    if-ne v0, v11, :cond_24

    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    move-result-object v0

    add-int/lit8 v12, v12, -0x3

    invoke-virtual {v0, v12}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    invoke-virtual {v7, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v7, v0}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    goto :goto_f

    :cond_24
    move v11, v15

    goto :goto_e

    :cond_25
    if-nez v11, :cond_26

    add-int/lit8 v9, v9, 0x1

    :cond_26
    :goto_e
    if-eqz v11, :cond_27

    move v9, v4

    :cond_27
    move v12, v10

    const/4 v0, 0x2

    goto :goto_d

    :cond_28
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    :goto_f
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v0, v0, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->position()I

    move-result v0

    if-nez v0, :cond_29

    goto/16 :goto_c

    :cond_29
    iput-boolean v4, v13, Lc/d/b/a/e/a/wg2;->r:Z

    :cond_2a
    :try_start_4
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-wide v7, v0, Lc/d/b/a/e/a/bf2;->d:J

    const/high16 v9, -0x80000000

    .line 8
    invoke-virtual {v0, v9}, Lc/d/b/a/e/a/bf2;->c(I)Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 9
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    invoke-interface {v0, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2b
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v0, v0, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v13, v0}, Lc/d/b/a/e/a/wg2;->P(Lc/d/b/a/e/a/bf2;)V

    if-eqz v5, :cond_2e

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v0, v0, Lc/d/b/a/e/a/bf2;->b:Lc/d/b/a/e/a/ze2;

    .line 10
    iget-object v0, v0, Lc/d/b/a/e/a/ze2;->g:Landroid/media/MediaCodec$CryptoInfo;

    if-nez v1, :cond_2c

    goto :goto_10

    .line 11
    :cond_2c
    iget-object v5, v0, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    if-nez v5, :cond_2d

    new-array v5, v15, [I

    iput-object v5, v0, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    :cond_2d
    iget-object v5, v0, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    aget v9, v5, v4

    add-int/2addr v9, v1

    aput v9, v5, v4

    :goto_10
    iget-object v1, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget v5, v13, Lc/d/b/a/e/a/wg2;->D:I

    const/16 v23, 0x0

    const/16 v27, 0x0

    move-object/from16 v21, v1

    move/from16 v22, v5

    move-object/from16 v24, v0

    move-wide/from16 v25, v7

    invoke-virtual/range {v21 .. v27}, Landroid/media/MediaCodec;->queueSecureInputBuffer(IILandroid/media/MediaCodec$CryptoInfo;JI)V

    goto :goto_11

    :cond_2e
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    iget v1, v13, Lc/d/b/a/e/a/wg2;->D:I

    const/16 v23, 0x0

    iget-object v5, v13, Lc/d/b/a/e/a/wg2;->j:Lc/d/b/a/e/a/bf2;

    iget-object v5, v5, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->limit()I

    move-result v24

    const/16 v27, 0x0

    move-object/from16 v21, v0

    move/from16 v22, v1

    move-wide/from16 v25, v7

    invoke-virtual/range {v21 .. v27}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    :goto_11
    iput v14, v13, Lc/d/b/a/e/a/wg2;->D:I

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->J:Z

    iput v4, v13, Lc/d/b/a/e/a/wg2;->H:I

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    iget v1, v0, Lc/d/b/a/e/a/af2;->c:I

    add-int/2addr v1, v15

    iput v1, v0, Lc/d/b/a/e/a/af2;->c:I
    :try_end_4
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_4 .. :try_end_4} :catch_4

    goto/16 :goto_c

    :catch_4
    move-exception v0

    .line 12
    new-instance v1, Lc/d/b/a/e/a/cd2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 13
    throw v1

    :cond_2f
    :goto_12
    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    const/4 v6, -0x3

    :cond_30
    :goto_13
    move v12, v4

    :goto_14
    if-nez v12, :cond_31

    .line 14
    invoke-static {}, Lc/d/b/a/e/a/wh1;->w0()V

    goto/16 :goto_17

    :cond_31
    const/4 v0, 0x2

    goto/16 :goto_8

    :cond_32
    move v4, v12

    .line 15
    iget-object v0, v13, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    iget-wide v2, v13, Lc/d/b/a/e/a/ad2;->f:J

    sub-long v2, p1, v2

    .line 16
    iget-object v5, v0, Lc/d/b/a/e/a/xh2;->b:Lc/d/b/a/e/a/yh2;

    iget v0, v0, Lc/d/b/a/e/a/xh2;->a:I

    .line 17
    iget-object v6, v5, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v6, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ni2;

    iget-boolean v5, v5, Lc/d/b/a/e/a/yh2;->F:Z

    if-eqz v5, :cond_34

    invoke-virtual {v0}, Lc/d/b/a/e/a/ni2;->h()J

    move-result-wide v5

    cmp-long v5, v2, v5

    if-lez v5, :cond_34

    .line 18
    iget-object v2, v0, Lc/d/b/a/e/a/ni2;->a:Lc/d/b/a/e/a/li2;

    .line 19
    monitor-enter v2

    :try_start_5
    invoke-virtual {v2}, Lc/d/b/a/e/a/li2;->a()Z

    move-result v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const-wide/16 v5, -0x1

    if-nez v3, :cond_33

    monitor-exit v2

    move-wide v7, v5

    goto :goto_15

    :cond_33
    :try_start_6
    iget v3, v2, Lc/d/b/a/e/a/li2;->k:I

    iget v7, v2, Lc/d/b/a/e/a/li2;->i:I

    add-int/2addr v3, v7

    iget v8, v2, Lc/d/b/a/e/a/li2;->a:I

    add-int/lit8 v9, v3, -0x1

    rem-int/2addr v9, v8

    rem-int/2addr v3, v8

    iput v3, v2, Lc/d/b/a/e/a/li2;->k:I

    iget v3, v2, Lc/d/b/a/e/a/li2;->j:I

    add-int/2addr v3, v7

    iput v3, v2, Lc/d/b/a/e/a/li2;->j:I

    iput v4, v2, Lc/d/b/a/e/a/li2;->i:I

    iget-object v3, v2, Lc/d/b/a/e/a/li2;->c:[J

    aget-wide v7, v3, v9

    iget-object v3, v2, Lc/d/b/a/e/a/li2;->d:[I

    aget v3, v3, v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    int-to-long v9, v3

    add-long/2addr v7, v9

    monitor-exit v2

    :goto_15
    cmp-long v2, v7, v5

    if-eqz v2, :cond_35

    .line 20
    invoke-virtual {v0, v7, v8}, Lc/d/b/a/e/a/ni2;->k(J)V

    goto :goto_16

    :catchall_0
    move-exception v0

    .line 21
    monitor-exit v2

    throw v0

    .line 22
    :cond_34
    invoke-virtual {v0, v2, v3, v15}, Lc/d/b/a/e/a/ni2;->i(JZ)Z

    .line 23
    :cond_35
    :goto_16
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/bf2;->a()V

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    iget-object v2, v13, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v13, v0, v2, v4}, Lc/d/b/a/e/a/ad2;->r(Lc/d/b/a/e/a/od2;Lc/d/b/a/e/a/bf2;Z)I

    move-result v0

    const/4 v2, -0x5

    if-ne v0, v2, :cond_36

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->l:Lc/d/b/a/e/a/od2;

    iget-object v0, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    invoke-virtual {v13, v0}, Lc/d/b/a/e/a/wg2;->F(Lc/d/b/a/e/a/nd2;)V

    goto :goto_17

    :cond_36
    if-ne v0, v1, :cond_37

    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->k:Lc/d/b/a/e/a/bf2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/bf2;->b()Z

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput-boolean v15, v13, Lc/d/b/a/e/a/wg2;->L:Z

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/wg2;->H()V

    :cond_37
    :goto_17
    iget-object v0, v13, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    .line 24
    monitor-enter v0

    monitor-exit v0

    return-void
.end method

.method public s(Z)V
    .locals 0

    new-instance p1, Lc/d/b/a/e/a/af2;

    invoke-direct {p1}, Lc/d/b/a/e/a/af2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    return-void
.end method

.method public v(JZ)V
    .locals 0

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/wg2;->L:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/wg2;->M:Z

    iget-object p2, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    if-eqz p2, :cond_3

    const-wide p2, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p2, p0, Lc/d/b/a/e/a/wg2;->C:J

    const/4 p2, -0x1

    iput p2, p0, Lc/d/b/a/e/a/wg2;->D:I

    iput p2, p0, Lc/d/b/a/e/a/wg2;->E:I

    const/4 p2, 0x1

    iput-boolean p2, p0, Lc/d/b/a/e/a/wg2;->N:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/wg2;->F:Z

    iget-object p3, p0, Lc/d/b/a/e/a/wg2;->m:Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->clear()V

    iput-boolean p1, p0, Lc/d/b/a/e/a/wg2;->y:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/wg2;->z:Z

    iget-boolean p3, p0, Lc/d/b/a/e/a/wg2;->s:Z

    if-nez p3, :cond_2

    iget-boolean p3, p0, Lc/d/b/a/e/a/wg2;->v:Z

    if-eqz p3, :cond_0

    iget-boolean p3, p0, Lc/d/b/a/e/a/wg2;->K:Z

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    iget p3, p0, Lc/d/b/a/e/a/wg2;->I:I

    if-eqz p3, :cond_1

    goto :goto_0

    :cond_1
    iget-object p3, p0, Lc/d/b/a/e/a/wg2;->p:Landroid/media/MediaCodec;

    invoke-virtual {p3}, Landroid/media/MediaCodec;->flush()V

    iput-boolean p1, p0, Lc/d/b/a/e/a/wg2;->J:Z

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->N()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->K()V

    :goto_1
    iget-boolean p1, p0, Lc/d/b/a/e/a/wg2;->G:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    if-eqz p1, :cond_3

    iput p2, p0, Lc/d/b/a/e/a/wg2;->H:I

    :cond_3
    return-void
.end method

.method public x()Z
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/wg2;->M:Z

    return v0
.end method

.method public z()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/wg2;->o:Lc/d/b/a/e/a/nd2;

    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/wg2;->N()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    throw v0
.end method
