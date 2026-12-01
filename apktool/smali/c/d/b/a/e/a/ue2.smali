.class public final Lc/d/b/a/e/a/ue2;
.super Lc/d/b/a/e/a/wg2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/zj2;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x10
.end annotation


# instance fields
.field public final Q:Lc/d/b/a/e/a/he2;

.field public final R:Lc/d/b/a/e/a/qe2;

.field public S:Z

.field public T:I

.field public U:I

.field public V:J

.field public W:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/gf2;ZLandroid/os/Handler;Lc/d/b/a/e/a/ie2;)V
    .locals 0

    const/4 p2, 0x0

    new-array p2, p2, [Lc/d/b/a/e/a/ae2;

    const/4 p3, 0x1

    invoke-direct {p0, p3, p1}, Lc/d/b/a/e/a/wg2;-><init>(ILc/d/b/a/e/a/yg2;)V

    new-instance p1, Lc/d/b/a/e/a/qe2;

    new-instance p3, Lc/d/b/a/e/a/te2;

    invoke-direct {p3, p0}, Lc/d/b/a/e/a/te2;-><init>(Lc/d/b/a/e/a/ue2;)V

    invoke-direct {p1, p2, p3}, Lc/d/b/a/e/a/qe2;-><init>([Lc/d/b/a/e/a/ae2;Lc/d/b/a/e/a/te2;)V

    iput-object p1, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    new-instance p1, Lc/d/b/a/e/a/he2;

    invoke-direct {p1, p4, p5}, Lc/d/b/a/e/a/he2;-><init>(Landroid/os/Handler;Lc/d/b/a/e/a/ie2;)V

    iput-object p1, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    return-void
.end method


# virtual methods
.method public final A(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/nd2;)I
    .locals 9

    iget-object p1, p2, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->e0(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    sget v0, Lc/d/b/a/e/a/hk2;->a:I

    const/16 v2, 0x15

    if-lt v0, v2, :cond_1

    const/16 v3, 0x10

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    invoke-static {p1, v1}, Lc/d/b/a/e/a/eh2;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/ug2;

    move-result-object p1

    const/4 v4, 0x1

    if-nez p1, :cond_2

    return v4

    :cond_2
    const/4 v5, 0x2

    const/4 v6, 0x3

    if-lt v0, v2, :cond_a

    iget v0, p2, Lc/d/b/a/e/a/nd2;->t:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_6

    .line 1
    iget-object v7, p1, Lc/d/b/a/e/a/ug2;->f:Landroid/media/MediaCodecInfo$CodecCapabilities;

    if-nez v7, :cond_3

    const-string v0, "sampleRate.caps"

    goto :goto_1

    :cond_3
    invoke-virtual {v7}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    move-result-object v7

    if-nez v7, :cond_4

    const-string v0, "sampleRate.aCaps"

    goto :goto_1

    :cond_4
    invoke-virtual {v7, v0}, Landroid/media/MediaCodecInfo$AudioCapabilities;->isSampleRateSupported(I)Z

    move-result v7

    if-nez v7, :cond_5

    const/16 v7, 0x1f

    const-string v8, "sampleRate.support, "

    invoke-static {v7, v8, v0}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    :goto_1
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/ug2;->b(Ljava/lang/String;)V

    move v0, v1

    goto :goto_2

    :cond_5
    move v0, v4

    :goto_2
    if-eqz v0, :cond_b

    .line 2
    :cond_6
    iget p2, p2, Lc/d/b/a/e/a/nd2;->s:I

    if-eq p2, v2, :cond_a

    .line 3
    iget-object v0, p1, Lc/d/b/a/e/a/ug2;->f:Landroid/media/MediaCodecInfo$CodecCapabilities;

    if-nez v0, :cond_7

    const-string p2, "channelCount.caps"

    goto :goto_3

    :cond_7
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    move-result-object v0

    if-nez v0, :cond_8

    const-string p2, "channelCount.aCaps"

    goto :goto_3

    :cond_8
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$AudioCapabilities;->getMaxInputChannelCount()I

    move-result v0

    if-ge v0, p2, :cond_9

    const/16 v0, 0x21

    const-string v2, "channelCount.support, "

    invoke-static {v0, v2, p2}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    :goto_3
    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ug2;->b(Ljava/lang/String;)V

    goto :goto_4

    :cond_9
    move v1, v4

    :goto_4
    if-eqz v1, :cond_b

    :cond_a
    move v5, v6

    :cond_b
    or-int/lit8 p1, v3, 0x4

    or-int/2addr p1, v5

    return p1
.end method

.method public final B()J
    .locals 26

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/ue2;->x()Z

    move-result v2

    .line 1
    invoke-virtual {v1}, Lc/d/b/a/e/a/qe2;->l()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_e

    iget v3, v1, Lc/d/b/a/e/a/qe2;->E:I

    if-eqz v3, :cond_e

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->i:Landroid/media/AudioTrack;

    invoke-virtual {v3}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v3

    const/4 v7, 0x3

    const-wide/32 v8, 0xf4240

    const-wide/16 v10, 0x3e8

    if-ne v3, v7, :cond_7

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    .line 2
    invoke-virtual {v3}, Lc/d/b/a/e/a/ke2;->b()J

    move-result-wide v12

    mul-long/2addr v12, v8

    iget v3, v3, Lc/d/b/a/e/a/ke2;->c:I

    int-to-long v14, v3

    div-long/2addr v12, v14

    const-wide/16 v14, 0x0

    cmp-long v3, v12, v14

    if-nez v3, :cond_0

    goto/16 :goto_4

    .line 3
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v16

    div-long v5, v16, v10

    iget-wide v8, v1, Lc/d/b/a/e/a/qe2;->w:J

    sub-long v7, v5, v8

    const-wide/16 v18, 0x7530

    cmp-long v3, v7, v18

    if-ltz v3, :cond_2

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->f:[J

    iget v7, v1, Lc/d/b/a/e/a/qe2;->t:I

    sub-long v8, v12, v5

    aput-wide v8, v3, v7

    add-int/lit8 v7, v7, 0x1

    const/16 v3, 0xa

    rem-int/2addr v7, v3

    iput v7, v1, Lc/d/b/a/e/a/qe2;->t:I

    iget v7, v1, Lc/d/b/a/e/a/qe2;->u:I

    if-ge v7, v3, :cond_1

    add-int/lit8 v7, v7, 0x1

    iput v7, v1, Lc/d/b/a/e/a/qe2;->u:I

    :cond_1
    iput-wide v5, v1, Lc/d/b/a/e/a/qe2;->w:J

    iput-wide v14, v1, Lc/d/b/a/e/a/qe2;->v:J

    move v3, v4

    :goto_0
    iget v7, v1, Lc/d/b/a/e/a/qe2;->u:I

    if-ge v3, v7, :cond_2

    iget-wide v8, v1, Lc/d/b/a/e/a/qe2;->v:J

    iget-object v14, v1, Lc/d/b/a/e/a/qe2;->f:[J

    aget-wide v20, v14, v3

    int-to-long v14, v7

    div-long v20, v20, v14

    add-long v7, v20, v8

    iput-wide v7, v1, Lc/d/b/a/e/a/qe2;->v:J

    add-int/lit8 v3, v3, 0x1

    const-wide/16 v14, 0x0

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Lc/d/b/a/e/a/qe2;->p()Z

    move-result v3

    if-nez v3, :cond_7

    iget-wide v7, v1, Lc/d/b/a/e/a/qe2;->y:J

    sub-long v7, v5, v7

    const-wide/32 v14, 0x7a120

    cmp-long v3, v7, v14

    if-ltz v3, :cond_7

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/ke2;->c()Z

    move-result v3

    iput-boolean v3, v1, Lc/d/b/a/e/a/qe2;->x:Z

    const-string v7, "AudioTrack"

    if-eqz v3, :cond_5

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/ke2;->d()J

    move-result-wide v14

    div-long/2addr v14, v10

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/ke2;->e()J

    move-result-wide v10

    iget-wide v8, v1, Lc/d/b/a/e/a/qe2;->G:J

    cmp-long v3, v14, v8

    if-gez v3, :cond_3

    goto :goto_2

    :cond_3
    sub-long v8, v14, v5

    invoke-static {v8, v9}, Ljava/lang/Math;->abs(J)J

    move-result-wide v8

    const-wide/32 v22, 0x4c4b40

    cmp-long v3, v8, v22

    const-string v8, ", "

    if-lez v3, :cond_4

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v9, 0x88

    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v9, "Spurious audio timestamp (system clock mismatch): "

    goto :goto_1

    :cond_4
    invoke-virtual {v1, v10, v11}, Lc/d/b/a/e/a/qe2;->m(J)J

    move-result-wide v24

    sub-long v24, v24, v12

    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->abs(J)J

    move-result-wide v24

    cmp-long v3, v24, v22

    if-lez v3, :cond_5

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v9, 0x8a

    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v9, "Spurious audio timestamp (frame position mismatch): "

    :goto_1
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v7, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :goto_2
    iput-boolean v4, v1, Lc/d/b/a/e/a/qe2;->x:Z

    :cond_5
    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->z:Ljava/lang/reflect/Method;

    if-eqz v3, :cond_6

    const/4 v8, 0x0

    :try_start_0
    iget-object v9, v1, Lc/d/b/a/e/a/qe2;->i:Landroid/media/AudioTrack;

    invoke-virtual {v3, v9, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    int-to-long v9, v3

    const-wide/16 v11, 0x3e8

    mul-long/2addr v9, v11

    iget-wide v11, v1, Lc/d/b/a/e/a/qe2;->o:J

    sub-long/2addr v9, v11

    iput-wide v9, v1, Lc/d/b/a/e/a/qe2;->H:J

    const-wide/16 v11, 0x0

    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v9

    iput-wide v9, v1, Lc/d/b/a/e/a/qe2;->H:J

    const-wide/32 v11, 0x4c4b40

    cmp-long v3, v9, v11

    if-lez v3, :cond_6

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v11, 0x3d

    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v11, "Ignoring impossibly large audio latency: "

    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v7, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    const-wide/16 v9, 0x0

    iput-wide v9, v1, Lc/d/b/a/e/a/qe2;->H:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    iput-object v8, v1, Lc/d/b/a/e/a/qe2;->z:Ljava/lang/reflect/Method;

    :cond_6
    :goto_3
    iput-wide v5, v1, Lc/d/b/a/e/a/qe2;->y:J

    :cond_7
    :goto_4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    const-wide/16 v7, 0x3e8

    div-long/2addr v5, v7

    iget-boolean v3, v1, Lc/d/b/a/e/a/qe2;->x:Z

    if-eqz v3, :cond_8

    iget-object v2, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ke2;->d()J

    move-result-wide v2

    div-long/2addr v2, v7

    sub-long/2addr v5, v2

    invoke-virtual {v1, v5, v6}, Lc/d/b/a/e/a/qe2;->n(J)J

    move-result-wide v2

    iget-object v5, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    invoke-virtual {v5}, Lc/d/b/a/e/a/ke2;->e()J

    move-result-wide v5

    add-long/2addr v5, v2

    invoke-virtual {v1, v5, v6}, Lc/d/b/a/e/a/qe2;->m(J)J

    move-result-wide v2

    goto :goto_6

    :cond_8
    iget v3, v1, Lc/d/b/a/e/a/qe2;->u:I

    if-nez v3, :cond_9

    iget-object v3, v1, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    .line 4
    invoke-virtual {v3}, Lc/d/b/a/e/a/ke2;->b()J

    move-result-wide v5

    const-wide/32 v7, 0xf4240

    mul-long/2addr v5, v7

    iget v3, v3, Lc/d/b/a/e/a/ke2;->c:I

    int-to-long v7, v3

    div-long/2addr v5, v7

    goto :goto_5

    .line 5
    :cond_9
    iget-wide v7, v1, Lc/d/b/a/e/a/qe2;->v:J

    add-long/2addr v5, v7

    :goto_5
    if-nez v2, :cond_a

    iget-wide v2, v1, Lc/d/b/a/e/a/qe2;->H:J

    sub-long v2, v5, v2

    goto :goto_6

    :cond_a
    move-wide v2, v5

    :goto_6
    iget-wide v5, v1, Lc/d/b/a/e/a/qe2;->F:J

    :goto_7
    iget-object v7, v1, Lc/d/b/a/e/a/qe2;->h:Ljava/util/LinkedList;

    invoke-virtual {v7}, Ljava/util/LinkedList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_b

    iget-object v7, v1, Lc/d/b/a/e/a/qe2;->h:Ljava/util/LinkedList;

    invoke-virtual {v7}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/oe2;

    .line 6
    iget-wide v7, v7, Lc/d/b/a/e/a/oe2;->c:J

    cmp-long v7, v2, v7

    if-ltz v7, :cond_b

    .line 7
    iget-object v7, v1, Lc/d/b/a/e/a/qe2;->h:Ljava/util/LinkedList;

    invoke-virtual {v7}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/oe2;

    .line 8
    iget-object v8, v7, Lc/d/b/a/e/a/oe2;->a:Lc/d/b/a/e/a/rd2;

    .line 9
    iput-object v8, v1, Lc/d/b/a/e/a/qe2;->q:Lc/d/b/a/e/a/rd2;

    .line 10
    iget-wide v8, v7, Lc/d/b/a/e/a/oe2;->c:J

    .line 11
    iput-wide v8, v1, Lc/d/b/a/e/a/qe2;->s:J

    .line 12
    iget-wide v7, v7, Lc/d/b/a/e/a/oe2;->b:J

    .line 13
    iget-wide v9, v1, Lc/d/b/a/e/a/qe2;->F:J

    sub-long/2addr v7, v9

    iput-wide v7, v1, Lc/d/b/a/e/a/qe2;->r:J

    goto :goto_7

    :cond_b
    iget-object v7, v1, Lc/d/b/a/e/a/qe2;->q:Lc/d/b/a/e/a/rd2;

    iget v7, v7, Lc/d/b/a/e/a/rd2;->a:F

    const/high16 v8, 0x3f800000    # 1.0f

    cmpl-float v7, v7, v8

    if-nez v7, :cond_c

    iget-wide v7, v1, Lc/d/b/a/e/a/qe2;->r:J

    add-long/2addr v2, v7

    iget-wide v7, v1, Lc/d/b/a/e/a/qe2;->s:J

    sub-long/2addr v2, v7

    goto :goto_8

    :cond_c
    iget-object v7, v1, Lc/d/b/a/e/a/qe2;->h:Ljava/util/LinkedList;

    invoke-virtual {v7}, Ljava/util/LinkedList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_d

    iget-object v7, v1, Lc/d/b/a/e/a/qe2;->b:Lc/d/b/a/e/a/xe2;

    .line 14
    iget-wide v12, v7, Lc/d/b/a/e/a/xe2;->k:J

    const-wide/16 v8, 0x400

    cmp-long v8, v12, v8

    if-ltz v8, :cond_d

    .line 15
    iget-wide v14, v1, Lc/d/b/a/e/a/qe2;->r:J

    iget-wide v8, v1, Lc/d/b/a/e/a/qe2;->s:J

    sub-long v8, v2, v8

    .line 16
    iget-wide v10, v7, Lc/d/b/a/e/a/xe2;->j:J

    .line 17
    invoke-static/range {v8 .. v13}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v1

    add-long v2, v1, v14

    goto :goto_8

    :cond_d
    iget-wide v7, v1, Lc/d/b/a/e/a/qe2;->r:J

    iget-object v9, v1, Lc/d/b/a/e/a/qe2;->q:Lc/d/b/a/e/a/rd2;

    iget v9, v9, Lc/d/b/a/e/a/rd2;->a:F

    float-to-double v9, v9

    iget-wide v11, v1, Lc/d/b/a/e/a/qe2;->s:J

    sub-long/2addr v2, v11

    long-to-double v1, v2

    mul-double/2addr v9, v1

    double-to-long v1, v9

    add-long v2, v1, v7

    :goto_8
    add-long/2addr v5, v2

    goto :goto_9

    :cond_e
    const-wide/high16 v5, -0x8000000000000000L

    :goto_9
    const-wide/high16 v1, -0x8000000000000000L

    cmp-long v1, v5, v1

    if-eqz v1, :cond_10

    .line 18
    iget-boolean v1, v0, Lc/d/b/a/e/a/ue2;->W:Z

    if-eqz v1, :cond_f

    goto :goto_a

    :cond_f
    iget-wide v1, v0, Lc/d/b/a/e/a/ue2;->V:J

    invoke-static {v1, v2, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    :goto_a
    iput-wide v5, v0, Lc/d/b/a/e/a/ue2;->V:J

    iput-boolean v4, v0, Lc/d/b/a/e/a/ue2;->W:Z

    :cond_10
    iget-wide v1, v0, Lc/d/b/a/e/a/ue2;->V:J

    return-wide v1
.end method

.method public final C(Lc/d/b/a/e/a/yg2;Lc/d/b/a/e/a/nd2;Z)Lc/d/b/a/e/a/ug2;
    .locals 0

    .line 1
    iget-object p1, p2, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lc/d/b/a/e/a/eh2;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/ug2;

    move-result-object p1

    return-object p1
.end method

.method public final D(Lc/d/b/a/e/a/ug2;Landroid/media/MediaCodec;Lc/d/b/a/e/a/nd2;Landroid/media/MediaCrypto;)V
    .locals 3

    iget-object p1, p1, Lc/d/b/a/e/a/ug2;->a:Ljava/lang/String;

    sget p4, Lc/d/b/a/e/a/hk2;->a:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/16 v2, 0x18

    if-ge p4, v2, :cond_0

    const-string p4, "OMX.SEC.aac.dec"

    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lc/d/b/a/e/a/hk2;->c:Ljava/lang/String;

    const-string p4, "samsung"

    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lc/d/b/a/e/a/hk2;->b:Ljava/lang/String;

    const-string p4, "zeroflte"

    invoke-virtual {p1, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p4

    if-nez p4, :cond_1

    const-string p4, "herolte"

    invoke-virtual {p1, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p4

    if-nez p4, :cond_1

    const-string p4, "heroqlte"

    invoke-virtual {p1, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    :cond_1
    :goto_0
    iput-boolean v0, p0, Lc/d/b/a/e/a/ue2;->S:Z

    invoke-virtual {p3}, Lc/d/b/a/e/a/nd2;->i()Landroid/media/MediaFormat;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p1, p3, p3, v1}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    return-void
.end method

.method public final E(Ljava/lang/String;JJ)V
    .locals 0

    iget-object p2, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    .line 1
    iget-object p3, p2, Lc/d/b/a/e/a/he2;->a:Landroid/os/Handler;

    new-instance p4, Lc/d/b/a/e/a/ce2;

    invoke-direct {p4, p2, p1}, Lc/d/b/a/e/a/ce2;-><init>(Lc/d/b/a/e/a/he2;Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final F(Lc/d/b/a/e/a/nd2;)V
    .locals 3

    invoke-super {p0, p1}, Lc/d/b/a/e/a/wg2;->F(Lc/d/b/a/e/a/nd2;)V

    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/he2;->a:Landroid/os/Handler;

    new-instance v2, Lc/d/b/a/e/a/de2;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/e/a/de2;-><init>(Lc/d/b/a/e/a/he2;Lc/d/b/a/e/a/nd2;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2
    iget-object v0, p1, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    const-string v1, "audio/raw"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p1, Lc/d/b/a/e/a/nd2;->u:I

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    iput v0, p0, Lc/d/b/a/e/a/ue2;->T:I

    iget p1, p1, Lc/d/b/a/e/a/nd2;->s:I

    iput p1, p0, Lc/d/b/a/e/a/ue2;->U:I

    return-void
.end method

.method public final G(Landroid/media/MediaCodec;Landroid/media/MediaFormat;)V
    .locals 8

    const-string p1, "channel-count"

    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result p1

    const-string v0, "sample-rate"

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v4

    const-string v2, "audio/raw"

    iget-boolean p2, p0, Lc/d/b/a/e/a/ue2;->S:Z

    const/4 v0, 0x0

    const/4 v1, 0x6

    if-eqz p2, :cond_2

    if-ne p1, v1, :cond_2

    iget p1, p0, Lc/d/b/a/e/a/ue2;->U:I

    if-ge p1, v1, :cond_1

    new-array p1, p1, [I

    const/4 p2, 0x0

    :goto_0
    iget v0, p0, Lc/d/b/a/e/a/ue2;->U:I

    if-ge p2, v0, :cond_0

    aput p2, p1, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    move-object v7, p1

    goto :goto_1

    :cond_1
    move-object v7, v0

    :goto_1
    move v3, v1

    goto :goto_2

    :cond_2
    move v3, p1

    move-object v7, v0

    :goto_2
    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    iget v5, p0, Lc/d/b/a/e/a/ue2;->T:I

    const/4 v6, 0x0

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/qe2;->a(Ljava/lang/String;IIII[I)V
    :try_end_0
    .catch Lc/d/b/a/e/a/me2; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 1
    new-instance p2, Lc/d/b/a/e/a/cd2;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 2
    throw p2
.end method

.method public final I(JJLandroid/media/MediaCodec;Ljava/nio/ByteBuffer;IIJZ)Z
    .locals 0

    const/4 p1, 0x0

    const/4 p2, 0x1

    if-eqz p11, :cond_1

    invoke-virtual {p5, p7, p1}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    iget-object p1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    iget p3, p1, Lc/d/b/a/e/a/af2;->e:I

    add-int/2addr p3, p2

    iput p3, p1, Lc/d/b/a/e/a/af2;->e:I

    iget-object p1, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    .line 1
    iget p3, p1, Lc/d/b/a/e/a/qe2;->E:I

    if-ne p3, p2, :cond_0

    const/4 p3, 0x2

    iput p3, p1, Lc/d/b/a/e/a/qe2;->E:I

    :cond_0
    return p2

    .line 2
    :cond_1
    :try_start_0
    iget-object p3, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    invoke-virtual {p3, p6, p9, p10}, Lc/d/b/a/e/a/qe2;->c(Ljava/nio/ByteBuffer;J)Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-virtual {p5, p7, p1}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    iget-object p1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    iget p3, p1, Lc/d/b/a/e/a/af2;->d:I

    add-int/2addr p3, p2

    iput p3, p1, Lc/d/b/a/e/a/af2;->d:I
    :try_end_0
    .catch Lc/d/b/a/e/a/ne2; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lc/d/b/a/e/a/pe2; {:try_start_0 .. :try_end_0} :catch_0

    return p2

    :cond_2
    return p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    .line 3
    :goto_0
    new-instance p2, Lc/d/b/a/e/a/cd2;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 4
    throw p2
.end method

.method public final J()V
    .locals 8

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/qe2;->Q:Z

    if-nez v1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->l()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->j()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->o()J

    move-result-wide v2

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/ke2;->b()J

    move-result-wide v4

    iput-wide v4, v1, Lc/d/b/a/e/a/ke2;->h:J

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    const-wide/16 v6, 0x3e8

    mul-long/2addr v4, v6

    iput-wide v4, v1, Lc/d/b/a/e/a/ke2;->g:J

    iput-wide v2, v1, Lc/d/b/a/e/a/ke2;->i:J

    iget-object v1, v1, Lc/d/b/a/e/a/ke2;->a:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->stop()V

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, v0, Lc/d/b/a/e/a/qe2;->Q:Z
    :try_end_0
    .catch Lc/d/b/a/e/a/pe2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    return-void

    .line 4
    :goto_1
    new-instance v1, Lc/d/b/a/e/a/cd2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    .line 5
    throw v1
.end method

.method public final O()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->d()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-super {p0}, Lc/d/b/a/e/a/wg2;->O()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final e()Lc/d/b/a/e/a/zj2;
    .locals 0

    return-object p0
.end method

.method public final o(ILjava/lang/Object;)V
    .locals 1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 1
    iget v0, p1, Lc/d/b/a/e/a/qe2;->I:F

    cmpl-float v0, v0, p2

    if-eqz v0, :cond_1

    iput p2, p1, Lc/d/b/a/e/a/qe2;->I:F

    invoke-virtual {p1}, Lc/d/b/a/e/a/qe2;->k()V

    :cond_1
    return-void
.end method

.method public final p(Lc/d/b/a/e/a/rd2;)Lc/d/b/a/e/a/rd2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/qe2;->e(Lc/d/b/a/e/a/rd2;)Lc/d/b/a/e/a/rd2;

    move-result-object p1

    return-object p1
.end method

.method public final q()Lc/d/b/a/e/a/rd2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/qe2;->q:Lc/d/b/a/e/a/rd2;

    return-object v0
.end method

.method public final s(Z)V
    .locals 3

    .line 1
    new-instance p1, Lc/d/b/a/e/a/af2;

    invoke-direct {p1}, Lc/d/b/a/e/a/af2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/he2;->a:Landroid/os/Handler;

    new-instance v2, Lc/d/b/a/e/a/be2;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/e/a/be2;-><init>(Lc/d/b/a/e/a/he2;Lc/d/b/a/e/a/af2;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 4
    iget-object p1, p0, Lc/d/b/a/e/a/ad2;->b:Lc/d/b/a/e/a/td2;

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final v(JZ)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Lc/d/b/a/e/a/wg2;->v(JZ)V

    iget-object p3, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    invoke-virtual {p3}, Lc/d/b/a/e/a/qe2;->f()V

    iput-wide p1, p0, Lc/d/b/a/e/a/ue2;->V:J

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ue2;->W:Z

    return-void
.end method

.method public final w()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->b()V

    return-void
.end method

.method public final x()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lc/d/b/a/e/a/wg2;->M:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->l()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    iget-boolean v2, v0, Lc/d/b/a/e/a/qe2;->Q:Z

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->d()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v3

    :goto_1
    if-eqz v0, :cond_2

    return v3

    :cond_2
    return v1
.end method

.method public final y()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    const/4 v1, 0x0

    .line 1
    iput-boolean v1, v0, Lc/d/b/a/e/a/qe2;->R:Z

    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->l()Z

    move-result v2

    if-eqz v2, :cond_1

    const-wide/16 v2, 0x0

    .line 2
    iput-wide v2, v0, Lc/d/b/a/e/a/qe2;->v:J

    iput v1, v0, Lc/d/b/a/e/a/qe2;->u:I

    iput v1, v0, Lc/d/b/a/e/a/qe2;->t:I

    iput-wide v2, v0, Lc/d/b/a/e/a/qe2;->w:J

    iput-boolean v1, v0, Lc/d/b/a/e/a/qe2;->x:Z

    iput-wide v2, v0, Lc/d/b/a/e/a/qe2;->y:J

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/qe2;->g:Lc/d/b/a/e/a/ke2;

    .line 4
    iget-wide v1, v0, Lc/d/b/a/e/a/ke2;->g:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, v1, v3

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/ke2;->a:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final z()V
    .locals 5

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->R:Lc/d/b/a/e/a/qe2;

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/qe2;->f()V

    iget-object v1, v0, Lc/d/b/a/e/a/qe2;->c:[Lc/d/b/a/e/a/ae2;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x3

    if-ge v3, v4, :cond_0

    aget-object v4, v1, v3

    invoke-interface {v4}, Lc/d/b/a/e/a/ae2;->h()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    iput v2, v0, Lc/d/b/a/e/a/qe2;->S:I

    iput-boolean v2, v0, Lc/d/b/a/e/a/qe2;->R:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    :try_start_1
    invoke-super {p0}, Lc/d/b/a/e/a/wg2;->z()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object v0, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    .line 3
    monitor-enter v0

    monitor-exit v0

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/he2;->a(Lc/d/b/a/e/a/af2;)V

    return-void

    :catchall_1
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    .line 5
    monitor-enter v1

    monitor-exit v1

    .line 6
    iget-object v1, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/he2;->a(Lc/d/b/a/e/a/af2;)V

    throw v0

    :goto_1
    :try_start_2
    invoke-super {p0}, Lc/d/b/a/e/a/wg2;->z()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    .line 7
    monitor-enter v1

    monitor-exit v1

    .line 8
    iget-object v1, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/he2;->a(Lc/d/b/a/e/a/af2;)V

    throw v0

    :catchall_2
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    .line 9
    monitor-enter v1

    monitor-exit v1

    .line 10
    iget-object v1, p0, Lc/d/b/a/e/a/ue2;->Q:Lc/d/b/a/e/a/he2;

    iget-object v2, p0, Lc/d/b/a/e/a/wg2;->O:Lc/d/b/a/e/a/af2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/he2;->a(Lc/d/b/a/e/a/af2;)V

    throw v0
.end method
