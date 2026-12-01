.class public final Lc/d/b/a/e/a/gg2;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:I

.field public static final b:I

.field public static final c:I

.field public static final d:I

.field public static final e:I

.field public static final f:I

.field public static final g:I

.field public static final h:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "vide"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->a:I

    const-string v0, "soun"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->b:I

    const-string v0, "text"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->c:I

    const-string v0, "sbtl"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->d:I

    const-string v0, "subt"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->e:I

    const-string v0, "clcp"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->f:I

    const-string v0, "cenc"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->g:I

    const-string v0, "meta"

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/gg2;->h:I

    return-void
.end method

.method public static a(Lc/d/b/a/e/a/zf2;Lc/d/b/a/e/a/ag2;JLc/d/b/a/e/a/ff2;Z)Lc/d/b/a/e/a/qg2;
    .locals 68

    move-object/from16 v0, p0

    sget-object v1, Lc/d/b/a/e/a/yd2;->c:[I

    sget-object v2, Lc/d/b/a/e/a/yd2;->b:[I

    sget v3, Lc/d/b/a/e/a/bg2;->F:I

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v3

    sget v4, Lc/d/b/a/e/a/bg2;->T:I

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v4

    iget-object v4, v4, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    const/16 v5, 0x10

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v4}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v4

    sget v6, Lc/d/b/a/e/a/gg2;->b:I

    const/4 v8, 0x4

    const/4 v9, -0x1

    if-ne v4, v6, :cond_0

    const/4 v14, 0x1

    goto :goto_1

    :cond_0
    sget v6, Lc/d/b/a/e/a/gg2;->a:I

    if-ne v4, v6, :cond_1

    const/4 v14, 0x2

    goto :goto_1

    :cond_1
    sget v6, Lc/d/b/a/e/a/gg2;->c:I

    if-eq v4, v6, :cond_4

    sget v6, Lc/d/b/a/e/a/gg2;->d:I

    if-eq v4, v6, :cond_4

    sget v6, Lc/d/b/a/e/a/gg2;->e:I

    if-eq v4, v6, :cond_4

    sget v6, Lc/d/b/a/e/a/gg2;->f:I

    if-ne v4, v6, :cond_2

    goto :goto_0

    :cond_2
    sget v6, Lc/d/b/a/e/a/gg2;->h:I

    if-ne v4, v6, :cond_3

    move v14, v8

    goto :goto_1

    :cond_3
    move v14, v9

    goto :goto_1

    :cond_4
    :goto_0
    const/4 v14, 0x3

    :goto_1
    const/4 v4, 0x0

    if-ne v14, v9, :cond_5

    return-object v4

    :cond_5
    sget v6, Lc/d/b/a/e/a/bg2;->P:I

    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v6

    iget-object v6, v6, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    const/16 v12, 0x8

    invoke-virtual {v6, v12}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v13

    shr-int/lit8 v13, v13, 0x18

    and-int/lit16 v13, v13, 0xff

    if-nez v13, :cond_6

    move v15, v12

    goto :goto_2

    :cond_6
    move v15, v5

    :goto_2
    invoke-virtual {v6, v15}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v15

    invoke-virtual {v6, v8}, Lc/d/b/a/e/a/dk2;->g(I)V

    .line 1
    iget v4, v6, Lc/d/b/a/e/a/dk2;->b:I

    if-nez v13, :cond_7

    move v10, v8

    goto :goto_3

    :cond_7
    move v10, v12

    :goto_3
    const/4 v11, 0x0

    :goto_4
    const-wide/16 v20, 0x0

    const-wide v22, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v11, v10, :cond_a

    .line 2
    iget-object v7, v6, Lc/d/b/a/e/a/dk2;->a:[B

    add-int v25, v4, v11

    aget-byte v7, v7, v25

    if-eq v7, v9, :cond_9

    if-nez v13, :cond_8

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v10

    goto :goto_5

    :cond_8
    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->o()J

    move-result-wide v10

    :goto_5
    cmp-long v4, v10, v20

    if-nez v4, :cond_b

    goto :goto_6

    :cond_9
    add-int/lit8 v11, v11, 0x1

    goto :goto_4

    :cond_a
    invoke-virtual {v6, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    :goto_6
    move-wide/from16 v10, v22

    :cond_b
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v4

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v7

    invoke-virtual {v6, v8}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v13

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v6

    const/high16 v9, 0x10000

    const/high16 v8, -0x10000

    if-nez v4, :cond_f

    if-ne v7, v9, :cond_e

    if-ne v13, v8, :cond_d

    if-nez v6, :cond_c

    const/16 v4, 0x5a

    goto :goto_8

    :cond_c
    move v13, v8

    :cond_d
    move v7, v9

    :cond_e
    const/4 v4, 0x0

    :cond_f
    if-nez v4, :cond_13

    if-ne v7, v8, :cond_12

    if-ne v13, v9, :cond_11

    if-nez v6, :cond_10

    const/16 v4, 0x10e

    goto :goto_8

    :cond_10
    move v7, v8

    goto :goto_7

    :cond_11
    move v7, v8

    :cond_12
    move v9, v13

    :goto_7
    move v13, v9

    const/4 v4, 0x0

    :cond_13
    if-ne v4, v8, :cond_14

    if-nez v7, :cond_14

    if-nez v13, :cond_14

    if-ne v6, v8, :cond_14

    const/16 v4, 0xb4

    goto :goto_8

    :cond_14
    const/4 v4, 0x0

    :goto_8
    cmp-long v6, p2, v22

    if-nez v6, :cond_15

    move-object/from16 v6, p1

    move-wide/from16 v27, v10

    goto :goto_9

    :cond_15
    move-object/from16 v6, p1

    move-wide/from16 v27, p2

    :goto_9
    iget-object v6, v6, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v6, v12}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v7

    shr-int/lit8 v7, v7, 0x18

    and-int/lit16 v7, v7, 0xff

    if-nez v7, :cond_16

    move v7, v12

    goto :goto_a

    :cond_16
    move v7, v5

    :goto_a
    invoke-virtual {v6, v7}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v6}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v6

    cmp-long v8, v27, v22

    if-nez v8, :cond_17

    goto :goto_b

    :cond_17
    const-wide/32 v29, 0xf4240

    move-wide/from16 v31, v6

    invoke-static/range {v27 .. v32}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v8

    move-wide/from16 v22, v8

    :goto_b
    sget v8, Lc/d/b/a/e/a/bg2;->G:I

    invoke-virtual {v3, v8}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v8

    sget v9, Lc/d/b/a/e/a/bg2;->H:I

    invoke-virtual {v8, v9}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v8

    sget v9, Lc/d/b/a/e/a/bg2;->S:I

    invoke-virtual {v3, v9}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v3

    iget-object v3, v3, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v3, v12}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v9

    shr-int/lit8 v9, v9, 0x18

    and-int/lit16 v9, v9, 0xff

    if-nez v9, :cond_18

    move v10, v12

    goto :goto_c

    :cond_18
    move v10, v5

    :goto_c
    invoke-virtual {v3, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v10

    if-nez v9, :cond_19

    const/4 v9, 0x4

    goto :goto_d

    :cond_19
    move v9, v12

    :goto_d
    invoke-virtual {v3, v9}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v3

    new-instance v9, Ljava/lang/StringBuilder;

    const/4 v13, 0x3

    invoke-direct {v9, v13}, Ljava/lang/StringBuilder;-><init>(I)V

    shr-int/lit8 v13, v3, 0xa

    and-int/lit8 v13, v13, 0x1f

    add-int/lit8 v13, v13, 0x60

    int-to-char v13, v13

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    shr-int/lit8 v13, v3, 0x5

    and-int/lit8 v13, v13, 0x1f

    add-int/lit8 v13, v13, 0x60

    int-to-char v13, v13

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v3, v3, 0x1f

    add-int/lit8 v3, v3, 0x60

    int-to-char v3, v3

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    invoke-static {v9, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v3

    sget v9, Lc/d/b/a/e/a/bg2;->U:I

    invoke-virtual {v8, v9}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v8

    iget-object v8, v8, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    iget-object v9, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    const/16 v10, 0xc

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v10

    new-instance v11, Lc/d/b/a/e/a/dg2;

    invoke-direct {v11, v10}, Lc/d/b/a/e/a/dg2;-><init>(I)V

    const/4 v13, 0x0

    :goto_e
    if-ge v13, v10, :cond_6b

    .line 3
    iget v5, v8, Lc/d/b/a/e/a/dk2;->b:I

    .line 4
    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v12

    move-wide/from16 p2, v6

    move/from16 p1, v10

    if-lez v12, :cond_1a

    const/4 v10, 0x1

    goto :goto_f

    :cond_1a
    const/4 v10, 0x0

    :goto_f
    const-string v6, "childAtomSize should be positive"

    invoke-static {v10, v6}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v7

    sget v10, Lc/d/b/a/e/a/bg2;->c:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->d:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->a0:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->l0:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->e:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->f:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->g:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->K0:I

    if-eq v7, v10, :cond_4e

    sget v10, Lc/d/b/a/e/a/bg2;->L0:I

    if-ne v7, v10, :cond_1b

    goto/16 :goto_2a

    :cond_1b
    sget v10, Lc/d/b/a/e/a/bg2;->j:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->b0:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->o:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->q:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->s:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->v:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->t:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->u:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->y0:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->z0:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->m:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->n:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->k:I

    if-eq v7, v10, :cond_25

    sget v10, Lc/d/b/a/e/a/bg2;->O0:I

    if-ne v7, v10, :cond_1c

    goto/16 :goto_13

    :cond_1c
    sget v6, Lc/d/b/a/e/a/bg2;->k0:I

    if-eq v7, v6, :cond_1f

    sget v10, Lc/d/b/a/e/a/bg2;->u0:I

    if-eq v7, v10, :cond_1f

    sget v10, Lc/d/b/a/e/a/bg2;->v0:I

    if-eq v7, v10, :cond_1f

    sget v10, Lc/d/b/a/e/a/bg2;->w0:I

    if-eq v7, v10, :cond_1f

    sget v10, Lc/d/b/a/e/a/bg2;->x0:I

    if-ne v7, v10, :cond_1d

    goto :goto_10

    :cond_1d
    sget v6, Lc/d/b/a/e/a/bg2;->N0:I

    if-ne v7, v6, :cond_1e

    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v41

    .line 5
    new-instance v6, Lc/d/b/a/e/a/nd2;

    move-object/from16 v40, v6

    const/16 v42, 0x0

    const/16 v44, 0x0

    const/16 v45, -0x1

    const/16 v46, -0x1

    const/16 v47, -0x1

    const/16 v48, -0x1

    const/high16 v49, -0x40800000    # -1.0f

    const/16 v50, -0x1

    const/high16 v51, -0x40800000    # -1.0f

    const/16 v52, 0x0

    const/16 v53, -0x1

    const/16 v54, 0x0

    const/16 v55, -0x1

    const/16 v56, -0x1

    const/16 v57, -0x1

    const/16 v58, -0x1

    const/16 v59, -0x1

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, -0x1

    const-wide v63, 0x7fffffffffffffffL

    const/16 v65, 0x0

    const/16 v67, 0x0

    const-string v43, "application/x-camera-motion"

    move-object/from16 v66, p4

    invoke-direct/range {v40 .. v67}, Lc/d/b/a/e/a/nd2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFIF[BILc/d/b/a/e/a/kk2;IIIIIILjava/lang/String;IJLjava/util/List;Lc/d/b/a/e/a/ff2;Lc/d/b/a/e/a/hh2;)V

    .line 6
    iput-object v6, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    :cond_1e
    move-object/from16 v46, v1

    move-object/from16 v43, v2

    move-object/from16 v41, v3

    move/from16 v42, v4

    move v4, v5

    move v10, v12

    move v3, v13

    move/from16 v40, v14

    const/4 v5, 0x3

    goto/16 :goto_3b

    :cond_1f
    :goto_10
    add-int/lit8 v10, v5, 0x10

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/dk2;->f(I)V

    const-wide v27, 0x7fffffffffffffffL

    const-string v10, "application/ttml+xml"

    if-ne v7, v6, :cond_20

    move-object/from16 v41, v3

    move/from16 v40, v14

    goto :goto_11

    :cond_20
    sget v6, Lc/d/b/a/e/a/bg2;->u0:I

    if-ne v7, v6, :cond_21

    add-int/lit8 v6, v12, -0x10

    new-array v7, v6, [B

    .line 7
    iget-object v10, v8, Lc/d/b/a/e/a/dk2;->a:[B

    move/from16 v40, v14

    iget v14, v8, Lc/d/b/a/e/a/dk2;->b:I

    move-object/from16 v41, v3

    const/4 v3, 0x0

    invoke-static {v10, v14, v7, v3, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v3, v8, Lc/d/b/a/e/a/dk2;->b:I

    add-int/2addr v3, v6

    iput v3, v8, Lc/d/b/a/e/a/dk2;->b:I

    .line 8
    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const-string v6, "application/x-quicktime-tx3g"

    move-object/from16 v35, v3

    move-wide/from16 v33, v27

    move-object/from16 v28, v6

    goto :goto_12

    :cond_21
    move-object/from16 v41, v3

    move/from16 v40, v14

    sget v3, Lc/d/b/a/e/a/bg2;->v0:I

    if-ne v7, v3, :cond_22

    const-string v10, "application/x-mp4-vtt"

    goto :goto_11

    :cond_22
    sget v3, Lc/d/b/a/e/a/bg2;->w0:I

    if-ne v7, v3, :cond_23

    move-object/from16 v28, v10

    move-wide/from16 v33, v20

    const/16 v35, 0x0

    goto :goto_12

    :cond_23
    sget v3, Lc/d/b/a/e/a/bg2;->x0:I

    if-ne v7, v3, :cond_24

    const/4 v3, 0x1

    iput v3, v11, Lc/d/b/a/e/a/dg2;->d:I

    const-string v10, "application/x-mp4-cea-608"

    :goto_11
    move-wide/from16 v33, v27

    const/16 v35, 0x0

    move-object/from16 v28, v10

    :goto_12
    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v27

    const/16 v29, 0x0

    const/16 v30, 0x0

    move-object/from16 v31, v9

    move-object/from16 v32, p4

    invoke-static/range {v27 .. v35}, Lc/d/b/a/e/a/nd2;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc/d/b/a/e/a/ff2;JLjava/util/List;)Lc/d/b/a/e/a/nd2;

    move-result-object v3

    iput-object v3, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    goto :goto_15

    :cond_24
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_25
    :goto_13
    move-object/from16 v41, v3

    move/from16 v40, v14

    add-int/lit8 v3, v5, 0x10

    invoke-virtual {v8, v3}, Lc/d/b/a/e/a/dk2;->f(I)V

    const/4 v3, 0x6

    if-eqz p5, :cond_26

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v10

    invoke-virtual {v8, v3}, Lc/d/b/a/e/a/dk2;->g(I)V

    goto :goto_14

    :cond_26
    const/16 v10, 0x8

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    const/4 v10, 0x0

    :goto_14
    if-eqz v10, :cond_29

    const/4 v14, 0x1

    if-ne v10, v14, :cond_27

    goto :goto_16

    :cond_27
    const/4 v14, 0x2

    if-ne v10, v14, :cond_28

    const/16 v10, 0x10

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->m()J

    move-result-wide v27

    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v27

    move v14, v4

    invoke-static/range {v27 .. v28}, Ljava/lang/Math;->round(D)J

    move-result-wide v3

    long-to-int v3, v3

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v4

    const/16 v10, 0x14

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    move/from16 v42, v14

    goto :goto_17

    :cond_28
    :goto_15
    move v14, v4

    move-object/from16 v46, v1

    move/from16 v45, v5

    move/from16 v44, v12

    move/from16 v43, v13

    move/from16 v42, v14

    const/4 v5, 0x4

    const/4 v12, -0x1

    goto/16 :goto_29

    :cond_29
    :goto_16
    move v14, v4

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v4

    const/4 v3, 0x6

    invoke-virtual {v8, v3}, Lc/d/b/a/e/a/dk2;->g(I)V

    .line 9
    iget-object v3, v8, Lc/d/b/a/e/a/dk2;->a:[B

    move/from16 v27, v4

    iget v4, v8, Lc/d/b/a/e/a/dk2;->b:I

    add-int/lit8 v0, v4, 0x1

    iput v0, v8, Lc/d/b/a/e/a/dk2;->b:I

    aget-byte v4, v3, v4

    move/from16 v42, v14

    add-int/lit8 v14, v0, 0x1

    iput v14, v8, Lc/d/b/a/e/a/dk2;->b:I

    aget-byte v0, v3, v0

    const/4 v3, 0x2

    add-int/2addr v14, v3

    iput v14, v8, Lc/d/b/a/e/a/dk2;->b:I

    and-int/lit16 v3, v4, 0xff

    const/16 v4, 0x8

    shl-int/2addr v3, v4

    and-int/lit16 v0, v0, 0xff

    or-int/2addr v3, v0

    const/4 v0, 0x1

    if-ne v10, v0, :cond_2a

    const/16 v0, 0x10

    .line 10
    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->g(I)V

    :cond_2a
    move/from16 v4, v27

    .line 11
    :goto_17
    iget v0, v8, Lc/d/b/a/e/a/dk2;->b:I

    .line 12
    sget v10, Lc/d/b/a/e/a/bg2;->b0:I

    if-ne v7, v10, :cond_2b

    invoke-static {v8, v5, v12, v11, v13}, Lc/d/b/a/e/a/gg2;->c(Lc/d/b/a/e/a/dk2;IILc/d/b/a/e/a/dg2;I)I

    move-result v7

    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->f(I)V

    :cond_2b
    sget v10, Lc/d/b/a/e/a/bg2;->o:I

    const-string v14, "audio/raw"

    if-ne v7, v10, :cond_2c

    const-string v7, "audio/ac3"

    goto :goto_1a

    :cond_2c
    sget v10, Lc/d/b/a/e/a/bg2;->q:I

    if-ne v7, v10, :cond_2d

    const-string v7, "audio/eac3"

    goto :goto_1a

    :cond_2d
    sget v10, Lc/d/b/a/e/a/bg2;->s:I

    if-ne v7, v10, :cond_2e

    const-string v7, "audio/vnd.dts"

    goto :goto_1a

    :cond_2e
    sget v10, Lc/d/b/a/e/a/bg2;->t:I

    if-eq v7, v10, :cond_37

    sget v10, Lc/d/b/a/e/a/bg2;->u:I

    if-ne v7, v10, :cond_2f

    goto :goto_19

    :cond_2f
    sget v10, Lc/d/b/a/e/a/bg2;->v:I

    if-ne v7, v10, :cond_30

    const-string v7, "audio/vnd.dts.hd;profile=lbr"

    goto :goto_1a

    :cond_30
    sget v10, Lc/d/b/a/e/a/bg2;->y0:I

    if-ne v7, v10, :cond_31

    const-string v7, "audio/3gpp"

    goto :goto_1a

    :cond_31
    sget v10, Lc/d/b/a/e/a/bg2;->z0:I

    if-ne v7, v10, :cond_32

    const-string v7, "audio/amr-wb"

    goto :goto_1a

    :cond_32
    sget v10, Lc/d/b/a/e/a/bg2;->m:I

    if-eq v7, v10, :cond_36

    sget v10, Lc/d/b/a/e/a/bg2;->n:I

    if-ne v7, v10, :cond_33

    goto :goto_18

    :cond_33
    sget v10, Lc/d/b/a/e/a/bg2;->k:I

    if-ne v7, v10, :cond_34

    const-string v7, "audio/mpeg"

    goto :goto_1a

    :cond_34
    sget v10, Lc/d/b/a/e/a/bg2;->O0:I

    if-ne v7, v10, :cond_35

    const-string v7, "audio/alac"

    goto :goto_1a

    :cond_35
    const/4 v7, 0x0

    goto :goto_1a

    :cond_36
    :goto_18
    move-object v7, v14

    goto :goto_1a

    :cond_37
    :goto_19
    const-string v7, "audio/vnd.dts.hd"

    :goto_1a
    move/from16 v43, v13

    const/4 v10, 0x0

    :goto_1b
    sub-int v13, v0, v5

    if-ge v13, v12, :cond_4a

    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v13

    move/from16 v44, v12

    if-lez v13, :cond_38

    const/4 v12, 0x1

    goto :goto_1c

    :cond_38
    const/4 v12, 0x0

    :goto_1c
    invoke-static {v12, v6}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v12

    move/from16 v45, v5

    sget v5, Lc/d/b/a/e/a/bg2;->K:I

    if-eq v12, v5, :cond_41

    move-object/from16 v34, v10

    if-eqz p5, :cond_39

    sget v10, Lc/d/b/a/e/a/bg2;->l:I

    if-ne v12, v10, :cond_39

    move-object/from16 v46, v1

    goto/16 :goto_20

    :cond_39
    sget v5, Lc/d/b/a/e/a/bg2;->p:I

    if-ne v12, v5, :cond_3c

    add-int/lit8 v5, v0, 0x8

    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v27

    .line 13
    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v5

    and-int/lit16 v5, v5, 0xc0

    const/4 v10, 0x6

    shr-int/2addr v5, v10

    aget v30, v2, v5

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v5

    and-int/lit8 v10, v5, 0x38

    const/4 v12, 0x3

    shr-int/2addr v10, v12

    aget v10, v1, v10

    const/4 v12, 0x4

    and-int/2addr v5, v12

    if-eqz v5, :cond_3a

    add-int/lit8 v10, v10, 0x1

    :cond_3a
    move/from16 v29, v10

    const-string v28, "audio/ac3"

    move-object/from16 v31, p4

    move-object/from16 v32, v9

    invoke-static/range {v27 .. v32}, Lc/d/b/a/e/a/nd2;->b(Ljava/lang/String;Ljava/lang/String;IILc/d/b/a/e/a/ff2;Ljava/lang/String;)Lc/d/b/a/e/a/nd2;

    move-result-object v5

    .line 14
    :goto_1d
    iput-object v5, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    :cond_3b
    move-object/from16 v46, v1

    const/4 v1, 0x0

    goto/16 :goto_1e

    :cond_3c
    sget v5, Lc/d/b/a/e/a/bg2;->r:I

    if-ne v12, v5, :cond_3e

    add-int/lit8 v5, v0, 0x8

    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v27

    const/4 v5, 0x2

    .line 15
    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v5

    and-int/lit16 v5, v5, 0xc0

    const/4 v10, 0x6

    shr-int/2addr v5, v10

    aget v30, v2, v5

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v5

    and-int/lit8 v12, v5, 0xe

    const/16 v18, 0x1

    shr-int/lit8 v12, v12, 0x1

    aget v12, v1, v12

    and-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_3d

    add-int/lit8 v12, v12, 0x1

    :cond_3d
    move/from16 v29, v12

    const-string v28, "audio/eac3"

    move-object/from16 v31, p4

    move-object/from16 v32, v9

    invoke-static/range {v27 .. v32}, Lc/d/b/a/e/a/nd2;->b(Ljava/lang/String;Ljava/lang/String;IILc/d/b/a/e/a/ff2;Ljava/lang/String;)Lc/d/b/a/e/a/nd2;

    move-result-object v5

    goto :goto_1d

    :cond_3e
    const/4 v10, 0x6

    .line 16
    sget v5, Lc/d/b/a/e/a/bg2;->w:I

    if-ne v12, v5, :cond_3f

    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v27

    move-object/from16 v28, v7

    move/from16 v29, v4

    move/from16 v30, v3

    move-object/from16 v31, p4

    move-object/from16 v32, v9

    invoke-static/range {v27 .. v32}, Lc/d/b/a/e/a/nd2;->b(Ljava/lang/String;Ljava/lang/String;IILc/d/b/a/e/a/ff2;Ljava/lang/String;)Lc/d/b/a/e/a/nd2;

    move-result-object v5

    goto :goto_1d

    :cond_3f
    sget v5, Lc/d/b/a/e/a/bg2;->O0:I

    if-ne v12, v5, :cond_3b

    new-array v5, v13, [B

    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->f(I)V

    .line 17
    iget-object v12, v8, Lc/d/b/a/e/a/dk2;->a:[B

    iget v10, v8, Lc/d/b/a/e/a/dk2;->b:I

    move-object/from16 v46, v1

    const/4 v1, 0x0

    invoke-static {v12, v10, v5, v1, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v10, v8, Lc/d/b/a/e/a/dk2;->b:I

    add-int/2addr v10, v13

    iput v10, v8, Lc/d/b/a/e/a/dk2;->b:I

    move-object v10, v5

    goto :goto_1f

    :goto_1e
    move-object/from16 v10, v34

    :cond_40
    :goto_1f
    const/4 v5, 0x4

    const/4 v12, -0x1

    goto/16 :goto_26

    :cond_41
    move-object/from16 v46, v1

    move-object/from16 v34, v10

    :goto_20
    const/4 v1, 0x0

    if-ne v12, v5, :cond_42

    move v5, v0

    goto :goto_23

    .line 18
    :cond_42
    iget v5, v8, Lc/d/b/a/e/a/dk2;->b:I

    :goto_21
    sub-int v10, v5, v0

    if-ge v10, v13, :cond_44

    .line 19
    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v10

    if-lez v10, :cond_43

    const/4 v12, 0x1

    goto :goto_22

    :cond_43
    move v12, v1

    :goto_22
    invoke-static {v12, v6}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v12

    sget v1, Lc/d/b/a/e/a/bg2;->K:I

    if-eq v12, v1, :cond_45

    add-int/2addr v5, v10

    const/4 v1, 0x0

    goto :goto_21

    :cond_44
    const/4 v5, -0x1

    :cond_45
    :goto_23
    const/4 v1, -0x1

    if-eq v5, v1, :cond_49

    invoke-static {v8, v5}, Lc/d/b/a/e/a/gg2;->b(Lc/d/b/a/e/a/dk2;I)Landroid/util/Pair;

    move-result-object v1

    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object v7, v5

    check-cast v7, Ljava/lang/String;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object v10, v1

    check-cast v10, [B

    const-string v1, "audio/mp4a-latm"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_40

    .line 20
    new-instance v1, Lc/d/b/a/e/a/ck2;

    array-length v3, v10

    invoke-direct {v1, v10, v3}, Lc/d/b/a/e/a/ck2;-><init>([BI)V

    invoke-static {v1}, Lc/d/b/a/e/a/wj2;->a(Lc/d/b/a/e/a/ck2;)I

    move-result v3

    invoke-static {v1}, Lc/d/b/a/e/a/wj2;->b(Lc/d/b/a/e/a/ck2;)I

    move-result v4

    const/4 v5, 0x4

    invoke-virtual {v1, v5}, Lc/d/b/a/e/a/ck2;->a(I)I

    move-result v12

    const/4 v5, 0x5

    if-eq v3, v5, :cond_46

    const/16 v5, 0x1d

    if-ne v3, v5, :cond_47

    :cond_46
    invoke-static {v1}, Lc/d/b/a/e/a/wj2;->b(Lc/d/b/a/e/a/ck2;)I

    move-result v4

    invoke-static {v1}, Lc/d/b/a/e/a/wj2;->a(Lc/d/b/a/e/a/ck2;)I

    move-result v3

    const/16 v5, 0x16

    if-ne v3, v5, :cond_47

    const/4 v5, 0x4

    invoke-virtual {v1, v5}, Lc/d/b/a/e/a/ck2;->a(I)I

    move-result v12

    goto :goto_24

    :cond_47
    const/4 v5, 0x4

    :goto_24
    sget-object v1, Lc/d/b/a/e/a/wj2;->c:[I

    aget v1, v1, v12

    const/4 v12, -0x1

    if-eq v1, v12, :cond_48

    const/4 v3, 0x1

    goto :goto_25

    :cond_48
    const/4 v3, 0x0

    :goto_25
    invoke-static {v3}, Lc/d/b/a/e/a/wh1;->Y(Z)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v3, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    .line 21
    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_26

    :cond_49
    move v12, v1

    const/4 v5, 0x4

    move-object/from16 v10, v34

    :goto_26
    add-int/2addr v0, v13

    move/from16 v12, v44

    move/from16 v5, v45

    move-object/from16 v1, v46

    goto/16 :goto_1b

    :cond_4a
    move-object/from16 v46, v1

    move/from16 v45, v5

    move-object/from16 v34, v10

    move/from16 v44, v12

    const/4 v5, 0x4

    const/4 v12, -0x1

    iget-object v0, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    if-nez v0, :cond_4d

    if-eqz v7, :cond_4d

    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v1, v0, :cond_4b

    move/from16 v33, v12

    goto :goto_27

    :cond_4b
    const/16 v33, 0x2

    :goto_27
    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v27

    if-nez v34, :cond_4c

    const/16 v34, 0x0

    goto :goto_28

    :cond_4c
    invoke-static/range {v34 .. v34}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    move-object/from16 v34, v0

    :goto_28
    const/16 v29, 0x0

    const/16 v30, -0x1

    const/16 v36, 0x0

    move-object/from16 v28, v7

    move/from16 v31, v4

    move/from16 v32, v3

    move-object/from16 v35, p4

    move-object/from16 v37, v9

    invoke-static/range {v27 .. v37}, Lc/d/b/a/e/a/nd2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/util/List;Lc/d/b/a/e/a/ff2;ILjava/lang/String;)Lc/d/b/a/e/a/nd2;

    move-result-object v0

    iput-object v0, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    :cond_4d
    :goto_29
    move/from16 v3, v43

    move/from16 v10, v44

    move/from16 v4, v45

    const/4 v5, 0x3

    move-object/from16 v43, v2

    goto/16 :goto_3b

    :cond_4e
    :goto_2a
    move-object/from16 v46, v1

    move-object/from16 v41, v3

    move/from16 v42, v4

    move/from16 v45, v5

    move/from16 v44, v12

    move/from16 v43, v13

    move/from16 v40, v14

    const/4 v5, 0x4

    const/4 v12, -0x1

    add-int/lit8 v0, v45, 0x10

    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->f(I)V

    const/16 v0, 0x10

    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v31

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v32

    const/16 v1, 0x32

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/dk2;->g(I)V

    .line 22
    iget v1, v8, Lc/d/b/a/e/a/dk2;->b:I

    .line 23
    sget v3, Lc/d/b/a/e/a/bg2;->a0:I

    if-ne v7, v3, :cond_4f

    move/from16 v3, v43

    move/from16 v10, v44

    move/from16 v4, v45

    invoke-static {v8, v4, v10, v11, v3}, Lc/d/b/a/e/a/gg2;->c(Lc/d/b/a/e/a/dk2;IILc/d/b/a/e/a/dg2;I)I

    move-result v7

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/dk2;->f(I)V

    goto :goto_2b

    :cond_4f
    move/from16 v3, v43

    move/from16 v10, v44

    move/from16 v4, v45

    :goto_2b
    const/high16 v13, 0x3f800000    # 1.0f

    move/from16 v37, v12

    move/from16 v35, v13

    const/4 v13, 0x0

    const/16 v28, 0x0

    const/16 v33, 0x0

    const/16 v36, 0x0

    :goto_2c
    sub-int v14, v1, v4

    if-ge v14, v10, :cond_69

    invoke-virtual {v8, v1}, Lc/d/b/a/e/a/dk2;->f(I)V

    .line 24
    iget v14, v8, Lc/d/b/a/e/a/dk2;->b:I

    .line 25
    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v25

    if-nez v25, :cond_51

    .line 26
    iget v0, v8, Lc/d/b/a/e/a/dk2;->b:I

    sub-int/2addr v0, v4

    if-ne v0, v10, :cond_50

    goto/16 :goto_3a

    :cond_50
    const/4 v0, 0x0

    goto :goto_2d

    :cond_51
    move/from16 v0, v25

    :goto_2d
    if-lez v0, :cond_52

    const/4 v5, 0x1

    goto :goto_2e

    :cond_52
    const/4 v5, 0x0

    .line 27
    :goto_2e
    invoke-static {v5, v6}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v5

    sget v12, Lc/d/b/a/e/a/bg2;->I:I

    if-ne v5, v12, :cond_55

    if-nez v28, :cond_53

    const/4 v5, 0x1

    goto :goto_2f

    :cond_53
    const/4 v5, 0x0

    :goto_2f
    invoke-static {v5}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    add-int/lit8 v14, v14, 0x8

    invoke-virtual {v8, v14}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-static {v8}, Lc/d/b/a/e/a/ik2;->a(Lc/d/b/a/e/a/dk2;)Lc/d/b/a/e/a/ik2;

    move-result-object v5

    iget-object v12, v5, Lc/d/b/a/e/a/ik2;->a:Ljava/util/List;

    iget v14, v5, Lc/d/b/a/e/a/ik2;->b:I

    iput v14, v11, Lc/d/b/a/e/a/dg2;->c:I

    if-nez v13, :cond_54

    iget v5, v5, Lc/d/b/a/e/a/ik2;->c:F

    move/from16 v35, v5

    :cond_54
    const-string v5, "video/avc"

    goto :goto_31

    :cond_55
    sget v12, Lc/d/b/a/e/a/bg2;->J:I

    if-ne v5, v12, :cond_57

    if-nez v28, :cond_56

    const/4 v5, 0x1

    goto :goto_30

    :cond_56
    const/4 v5, 0x0

    :goto_30
    invoke-static {v5}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    add-int/lit8 v14, v14, 0x8

    invoke-virtual {v8, v14}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-static {v8}, Lc/d/b/a/e/a/nk2;->a(Lc/d/b/a/e/a/dk2;)Lc/d/b/a/e/a/nk2;

    move-result-object v5

    iget-object v12, v5, Lc/d/b/a/e/a/nk2;->a:Ljava/util/List;

    iget v5, v5, Lc/d/b/a/e/a/nk2;->b:I

    iput v5, v11, Lc/d/b/a/e/a/dg2;->c:I

    const-string v5, "video/hevc"

    :goto_31
    move-object/from16 v33, v12

    :goto_32
    move-object/from16 v28, v5

    goto :goto_36

    :cond_57
    sget v12, Lc/d/b/a/e/a/bg2;->M0:I

    if-ne v5, v12, :cond_5a

    if-nez v28, :cond_58

    const/4 v5, 0x1

    goto :goto_33

    :cond_58
    const/4 v5, 0x0

    :goto_33
    invoke-static {v5}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    sget v5, Lc/d/b/a/e/a/bg2;->K0:I

    if-ne v7, v5, :cond_59

    const-string v5, "video/x-vnd.on2.vp8"

    goto :goto_32

    :cond_59
    const-string v5, "video/x-vnd.on2.vp9"

    goto :goto_32

    :cond_5a
    sget v12, Lc/d/b/a/e/a/bg2;->h:I

    if-ne v5, v12, :cond_5c

    if-nez v28, :cond_5b

    const/4 v5, 0x1

    goto :goto_34

    :cond_5b
    const/4 v5, 0x0

    :goto_34
    invoke-static {v5}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    const-string v5, "video/3gpp"

    goto :goto_32

    :cond_5c
    sget v12, Lc/d/b/a/e/a/bg2;->K:I

    if-ne v5, v12, :cond_5f

    if-nez v28, :cond_5d

    const/4 v5, 0x1

    goto :goto_35

    :cond_5d
    const/4 v5, 0x0

    :goto_35
    invoke-static {v5}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    invoke-static {v8, v14}, Lc/d/b/a/e/a/gg2;->b(Lc/d/b/a/e/a/dk2;I)Landroid/util/Pair;

    move-result-object v5

    iget-object v12, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v5, [B

    invoke-static {v5}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    move-object/from16 v28, v12

    :goto_36
    move-object/from16 v43, v2

    move-object/from16 v27, v6

    :cond_5e
    :goto_37
    const/4 v5, 0x3

    goto/16 :goto_39

    :cond_5f
    sget v12, Lc/d/b/a/e/a/bg2;->j0:I

    if-ne v5, v12, :cond_60

    add-int/lit8 v14, v14, 0x8

    invoke-virtual {v8, v14}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v12

    int-to-float v12, v12

    div-float v35, v5, v12

    move-object/from16 v43, v2

    move-object/from16 v27, v6

    const/4 v5, 0x3

    const/4 v13, 0x1

    goto/16 :goto_39

    :cond_60
    sget v12, Lc/d/b/a/e/a/bg2;->I0:I

    if-ne v5, v12, :cond_63

    add-int/lit8 v5, v14, 0x8

    :goto_38
    sub-int v12, v5, v14

    if-ge v12, v0, :cond_62

    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v12

    move-object/from16 v43, v2

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v2

    move-object/from16 v27, v6

    sget v6, Lc/d/b/a/e/a/bg2;->J0:I

    if-ne v2, v6, :cond_61

    iget-object v2, v8, Lc/d/b/a/e/a/dk2;->a:[B

    add-int/2addr v12, v5

    invoke-static {v2, v5, v12}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v36

    goto :goto_37

    :cond_61
    add-int/2addr v5, v12

    move-object/from16 v6, v27

    move-object/from16 v2, v43

    goto :goto_38

    :cond_62
    move-object/from16 v43, v2

    move-object/from16 v27, v6

    const/4 v5, 0x3

    const/16 v36, 0x0

    goto :goto_39

    :cond_63
    move-object/from16 v43, v2

    move-object/from16 v27, v6

    sget v2, Lc/d/b/a/e/a/bg2;->H0:I

    if-ne v5, v2, :cond_5e

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v2

    const/4 v5, 0x3

    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->g(I)V

    if-nez v2, :cond_68

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v2

    if-eqz v2, :cond_67

    const/4 v6, 0x1

    if-eq v2, v6, :cond_66

    const/4 v6, 0x2

    if-eq v2, v6, :cond_65

    if-eq v2, v5, :cond_64

    goto :goto_39

    :cond_64
    move/from16 v37, v5

    goto :goto_39

    :cond_65
    const/16 v37, 0x2

    goto :goto_39

    :cond_66
    const/16 v37, 0x1

    goto :goto_39

    :cond_67
    const/16 v37, 0x0

    :cond_68
    :goto_39
    add-int/2addr v1, v0

    move-object/from16 v6, v27

    move-object/from16 v2, v43

    const/16 v0, 0x10

    const/4 v5, 0x4

    const/4 v12, -0x1

    goto/16 :goto_2c

    :cond_69
    :goto_3a
    move-object/from16 v43, v2

    const/4 v5, 0x3

    if-eqz v28, :cond_6a

    invoke-static {v15}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v27

    const/16 v29, 0x0

    const/16 v30, -0x1

    const/16 v38, 0x0

    move/from16 v34, v42

    move-object/from16 v39, p4

    invoke-static/range {v27 .. v39}, Lc/d/b/a/e/a/nd2;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;IF[BILc/d/b/a/e/a/kk2;Lc/d/b/a/e/a/ff2;)Lc/d/b/a/e/a/nd2;

    move-result-object v0

    iput-object v0, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    :cond_6a
    :goto_3b
    add-int v0, v4, v10

    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/dk2;->f(I)V

    add-int/lit8 v13, v3, 0x1

    move-object/from16 v0, p0

    move/from16 v10, p1

    move-wide/from16 v6, p2

    move/from16 v14, v40

    move-object/from16 v3, v41

    move/from16 v4, v42

    move-object/from16 v2, v43

    move-object/from16 v1, v46

    const/16 v5, 0x10

    const/16 v12, 0x8

    goto/16 :goto_e

    :cond_6b
    move-object/from16 v41, v3

    move-wide/from16 p2, v6

    move/from16 v40, v14

    sget v0, Lc/d/b/a/e/a/bg2;->Q:I

    move-object/from16 v1, p0

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v0

    if-eqz v0, :cond_71

    sget v1, Lc/d/b/a/e/a/bg2;->R:I

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v0

    if-nez v0, :cond_6c

    goto :goto_3f

    :cond_6c
    iget-object v0, v0, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v1

    shr-int/lit8 v1, v1, 0x18

    and-int/lit16 v1, v1, 0xff

    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v2

    new-array v3, v2, [J

    new-array v4, v2, [J

    const/4 v5, 0x0

    :goto_3c
    if-ge v5, v2, :cond_70

    const/4 v6, 0x1

    if-ne v1, v6, :cond_6d

    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->o()J

    move-result-wide v7

    goto :goto_3d

    :cond_6d
    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v7

    :goto_3d
    aput-wide v7, v3, v5

    if-ne v1, v6, :cond_6e

    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->m()J

    move-result-wide v6

    goto :goto_3e

    :cond_6e
    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v6

    int-to-long v6, v6

    :goto_3e
    aput-wide v6, v4, v5

    .line 28
    iget-object v6, v0, Lc/d/b/a/e/a/dk2;->a:[B

    iget v7, v0, Lc/d/b/a/e/a/dk2;->b:I

    add-int/lit8 v8, v7, 0x1

    iput v8, v0, Lc/d/b/a/e/a/dk2;->b:I

    aget-byte v7, v6, v7

    add-int/lit8 v9, v8, 0x1

    iput v9, v0, Lc/d/b/a/e/a/dk2;->b:I

    and-int/lit16 v7, v7, 0xff

    const/16 v9, 0x8

    shl-int/2addr v7, v9

    aget-byte v6, v6, v8

    and-int/lit16 v6, v6, 0xff

    or-int/2addr v6, v7

    int-to-short v6, v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_6f

    const/4 v6, 0x2

    .line 29
    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/dk2;->g(I)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_3c

    :cond_6f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unsupported media rate."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_70
    invoke-static {v3, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v0

    move-object v1, v0

    const/4 v0, 0x0

    goto :goto_40

    :cond_71
    :goto_3f
    const/4 v0, 0x0

    invoke-static {v0, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    :goto_40
    iget-object v2, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    if-nez v2, :cond_72

    return-object v0

    :cond_72
    new-instance v0, Lc/d/b/a/e/a/qg2;

    move-object/from16 v2, v41

    iget-object v2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    iget-object v4, v11, Lc/d/b/a/e/a/dg2;->b:Lc/d/b/a/e/a/nd2;

    iget v5, v11, Lc/d/b/a/e/a/dg2;->d:I

    iget-object v6, v11, Lc/d/b/a/e/a/dg2;->a:[Lc/d/b/a/e/a/rg2;

    iget v7, v11, Lc/d/b/a/e/a/dg2;->c:I

    iget-object v8, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object/from16 v25, v8

    check-cast v25, [J

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object/from16 v26, v1

    check-cast v26, [J

    move-object v12, v0

    move v13, v15

    move/from16 v14, v40

    move-wide v15, v2

    move-wide/from16 v17, p2

    move-wide/from16 v19, v22

    move-object/from16 v21, v4

    move/from16 v22, v5

    move-object/from16 v23, v6

    move/from16 v24, v7

    invoke-direct/range {v12 .. v26}, Lc/d/b/a/e/a/qg2;-><init>(IIJJJLc/d/b/a/e/a/nd2;I[Lc/d/b/a/e/a/rg2;I[J[J)V

    return-object v0
.end method

.method public static b(Lc/d/b/a/e/a/dk2;I)Landroid/util/Pair;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/dk2;",
            "I)",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation

    const/16 v0, 0xc

    add-int/2addr p1, v0

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/dk2;->f(I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-static {p0}, Lc/d/b/a/e/a/gg2;->d(Lc/d/b/a/e/a/dk2;)I

    const/4 v1, 0x2

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v2

    and-int/lit16 v3, v2, 0x80

    if-eqz v3, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/dk2;->g(I)V

    :cond_0
    and-int/lit8 v3, v2, 0x40

    if-eqz v3, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v3

    invoke-virtual {p0, v3}, Lc/d/b/a/e/a/dk2;->g(I)V

    :cond_1
    const/16 v3, 0x20

    and-int/2addr v2, v3

    if-eqz v2, :cond_2

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/dk2;->g(I)V

    :cond_2
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-static {p0}, Lc/d/b/a/e/a/gg2;->d(Lc/d/b/a/e/a/dk2;)I

    invoke-virtual {p0}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v1

    const/4 v2, 0x0

    if-eq v1, v3, :cond_9

    const/16 v3, 0x21

    if-eq v1, v3, :cond_8

    const/16 v3, 0x23

    if-eq v1, v3, :cond_7

    const/16 v3, 0x40

    if-eq v1, v3, :cond_6

    const/16 v3, 0x6b

    if-eq v1, v3, :cond_5

    const/16 v3, 0xa5

    if-eq v1, v3, :cond_4

    const/16 v3, 0xa6

    if-eq v1, v3, :cond_3

    packed-switch v1, :pswitch_data_0

    packed-switch v1, :pswitch_data_1

    goto :goto_1

    :pswitch_0
    const-string p0, "audio/vnd.dts.hd"

    goto :goto_0

    :pswitch_1
    const-string p0, "audio/vnd.dts"

    goto :goto_0

    :cond_3
    const-string v2, "audio/eac3"

    goto :goto_1

    :cond_4
    const-string v2, "audio/ac3"

    goto :goto_1

    :cond_5
    const-string p0, "audio/mpeg"

    :goto_0
    invoke-static {p0, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p0

    return-object p0

    :cond_6
    :pswitch_2
    const-string v2, "audio/mp4a-latm"

    goto :goto_1

    :cond_7
    const-string v2, "video/hevc"

    goto :goto_1

    :cond_8
    const-string v2, "video/avc"

    goto :goto_1

    :cond_9
    const-string v2, "video/mp4v-es"

    :goto_1
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-static {p0}, Lc/d/b/a/e/a/gg2;->d(Lc/d/b/a/e/a/dk2;)I

    move-result p1

    new-array v0, p1, [B

    const/4 v1, 0x0

    .line 1
    iget-object v3, p0, Lc/d/b/a/e/a/dk2;->a:[B

    iget v4, p0, Lc/d/b/a/e/a/dk2;->b:I

    invoke-static {v3, v4, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v1, p0, Lc/d/b/a/e/a/dk2;->b:I

    add-int/2addr v1, p1

    iput v1, p0, Lc/d/b/a/e/a/dk2;->b:I

    .line 2
    invoke-static {v2, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p0

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x66
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xa9
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static c(Lc/d/b/a/e/a/dk2;IILc/d/b/a/e/a/dg2;I)I
    .locals 16

    move-object/from16 v0, p0

    .line 1
    iget v1, v0, Lc/d/b/a/e/a/dk2;->b:I

    :goto_0
    sub-int v2, v1, p1

    const/4 v3, 0x0

    move/from16 v4, p2

    if-ge v2, v4, :cond_d

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v2

    const/4 v5, 0x1

    if-lez v2, :cond_0

    move v6, v5

    goto :goto_1

    :cond_0
    move v6, v3

    :goto_1
    const-string v7, "childAtomSize should be positive"

    invoke-static {v6, v7}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v6

    sget v7, Lc/d/b/a/e/a/bg2;->W:I

    if-ne v6, v7, :cond_c

    add-int/lit8 v6, v1, 0x8

    const/4 v7, 0x0

    move v8, v3

    move-object v9, v7

    move-object v10, v9

    :goto_2
    sub-int v11, v6, v1

    if-ge v11, v2, :cond_7

    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v11

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v12

    sget v13, Lc/d/b/a/e/a/bg2;->c0:I

    if-ne v12, v13, :cond_1

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_4

    :cond_1
    sget v13, Lc/d/b/a/e/a/bg2;->X:I

    if-ne v12, v13, :cond_3

    const/4 v8, 0x4

    invoke-virtual {v0, v8}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v8

    sget v12, Lc/d/b/a/e/a/gg2;->g:I

    if-ne v8, v12, :cond_2

    move v8, v5

    goto :goto_4

    :cond_2
    move v8, v3

    goto :goto_4

    :cond_3
    sget v13, Lc/d/b/a/e/a/bg2;->Y:I

    if-ne v12, v13, :cond_6

    add-int/lit8 v10, v6, 0x8

    :goto_3
    sub-int v12, v10, v6

    if-ge v12, v11, :cond_5

    invoke-virtual {v0, v10}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v13

    sget v14, Lc/d/b/a/e/a/bg2;->Z:I

    if-ne v13, v14, :cond_4

    const/4 v10, 0x6

    invoke-virtual {v0, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->i()I

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v10

    const/16 v12, 0x10

    new-array v13, v12, [B

    .line 3
    iget-object v14, v0, Lc/d/b/a/e/a/dk2;->a:[B

    iget v15, v0, Lc/d/b/a/e/a/dk2;->b:I

    invoke-static {v14, v15, v13, v3, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v14, v0, Lc/d/b/a/e/a/dk2;->b:I

    add-int/2addr v14, v12

    iput v14, v0, Lc/d/b/a/e/a/dk2;->b:I

    .line 4
    new-instance v12, Lc/d/b/a/e/a/rg2;

    invoke-direct {v12, v10, v13}, Lc/d/b/a/e/a/rg2;-><init>(I[B)V

    move-object v10, v12

    goto :goto_4

    :cond_4
    add-int/2addr v10, v12

    goto :goto_3

    :cond_5
    move-object v10, v7

    :cond_6
    :goto_4
    add-int/2addr v6, v11

    goto :goto_2

    :cond_7
    if-eqz v8, :cond_a

    if-eqz v9, :cond_8

    move v6, v5

    goto :goto_5

    :cond_8
    move v6, v3

    :goto_5
    const-string v7, "frma atom is mandatory"

    invoke-static {v6, v7}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    if-eqz v10, :cond_9

    move v3, v5

    :cond_9
    const-string v5, "schi->tenc atom is mandatory"

    invoke-static {v3, v5}, Lc/d/b/a/e/a/wh1;->y0(ZLjava/lang/Object;)V

    invoke-static {v9, v10}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v7

    :cond_a
    if-nez v7, :cond_b

    goto :goto_6

    :cond_b
    move-object/from16 v5, p3

    iget-object v0, v5, Lc/d/b/a/e/a/dg2;->a:[Lc/d/b/a/e/a/rg2;

    iget-object v1, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/rg2;

    aput-object v1, v0, p4

    iget-object v0, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_c
    :goto_6
    move-object/from16 v5, p3

    add-int/2addr v1, v2

    goto/16 :goto_0

    :cond_d
    return v3
.end method

.method public static d(Lc/d/b/a/e/a/dk2;)I
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v0

    and-int/lit8 v1, v0, 0x7f

    :goto_0
    const/16 v2, 0x80

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/dk2;->i()I

    move-result v0

    shl-int/lit8 v1, v1, 0x7

    and-int/lit8 v2, v0, 0x7f

    or-int/2addr v1, v2

    goto :goto_0

    :cond_0
    return v1
.end method
