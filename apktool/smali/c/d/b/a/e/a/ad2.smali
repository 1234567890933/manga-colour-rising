.class public abstract Lc/d/b/a/e/a/ad2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/sd2;


# instance fields
.field public final a:I

.field public b:Lc/d/b/a/e/a/td2;

.field public c:I

.field public d:I

.field public e:Lc/d/b/a/e/a/xh2;

.field public f:J

.field public g:Z

.field public h:Z


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lc/d/b/a/e/a/ad2;->a:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ad2;->g:Z

    return-void
.end method


# virtual methods
.method public final L(I)V
    .locals 0

    iput p1, p0, Lc/d/b/a/e/a/ad2;->c:I

    return-void
.end method

.method public final a()Lc/d/b/a/e/a/ad2;
    .locals 0

    return-object p0
.end method

.method public final b(J)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ad2;->h:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/ad2;->g:Z

    invoke-virtual {p0, p1, p2, v0}, Lc/d/b/a/e/a/ad2;->v(JZ)V

    return-void
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    return v0
.end method

.method public final d(Lc/d/b/a/e/a/td2;[Lc/d/b/a/e/a/nd2;Lc/d/b/a/e/a/xh2;JZJ)V
    .locals 3

    iget v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput-object p1, p0, Lc/d/b/a/e/a/ad2;->b:Lc/d/b/a/e/a/td2;

    iput v2, p0, Lc/d/b/a/e/a/ad2;->d:I

    invoke-virtual {p0, p6}, Lc/d/b/a/e/a/ad2;->s(Z)V

    .line 1
    iget-boolean p1, p0, Lc/d/b/a/e/a/ad2;->h:Z

    xor-int/2addr p1, v2

    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput-object p3, p0, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    iput-boolean v1, p0, Lc/d/b/a/e/a/ad2;->g:Z

    iput-wide p7, p0, Lc/d/b/a/e/a/ad2;->f:J

    invoke-virtual {p0, p2, p7, p8}, Lc/d/b/a/e/a/ad2;->t([Lc/d/b/a/e/a/nd2;J)V

    .line 2
    invoke-virtual {p0, p4, p5, p6}, Lc/d/b/a/e/a/ad2;->v(JZ)V

    return-void
.end method

.method public e()Lc/d/b/a/e/a/zj2;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final g()V
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    const/4 v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    invoke-virtual {p0}, Lc/d/b/a/e/a/ad2;->w()V

    return-void
.end method

.method public final h()Z
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/ad2;->g:Z

    return v0
.end method

.method public final i()Lc/d/b/a/e/a/xh2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    return-object v0
.end method

.method public final j()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/ad2;->h:Z

    return-void
.end method

.method public final k()Z
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/ad2;->h:Z

    return v0
.end method

.method public final l([Lc/d/b/a/e/a/nd2;Lc/d/b/a/e/a/xh2;J)V
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/ad2;->h:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput-object p2, p0, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    const/4 p2, 0x0

    iput-boolean p2, p0, Lc/d/b/a/e/a/ad2;->g:Z

    iput-wide p3, p0, Lc/d/b/a/e/a/ad2;->f:J

    invoke-virtual {p0, p1, p3, p4}, Lc/d/b/a/e/a/ad2;->t([Lc/d/b/a/e/a/nd2;J)V

    return-void
.end method

.method public final m()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/xh2;->b:Lc/d/b/a/e/a/yh2;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    const/high16 v1, -0x80000000

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/uj2;->b(I)V

    return-void
.end method

.method public final n()V
    .locals 3

    iget v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput v2, p0, Lc/d/b/a/e/a/ad2;->d:I

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    iput-boolean v2, p0, Lc/d/b/a/e/a/ad2;->h:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/ad2;->z()V

    return-void
.end method

.method public final r(Lc/d/b/a/e/a/od2;Lc/d/b/a/e/a/bf2;Z)I
    .locals 44

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    iget-object v3, v1, Lc/d/b/a/e/a/ad2;->e:Lc/d/b/a/e/a/xh2;

    .line 1
    iget-object v4, v3, Lc/d/b/a/e/a/xh2;->b:Lc/d/b/a/e/a/yh2;

    iget v3, v3, Lc/d/b/a/e/a/xh2;->a:I

    .line 2
    iget-boolean v5, v4, Lc/d/b/a/e/a/yh2;->u:Z

    const/4 v6, 0x1

    if-nez v5, :cond_1b

    invoke-virtual {v4}, Lc/d/b/a/e/a/yh2;->n()Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_b

    :cond_0
    iget-object v5, v4, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ni2;

    iget-boolean v5, v4, Lc/d/b/a/e/a/yh2;->F:Z

    iget-wide v10, v4, Lc/d/b/a/e/a/yh2;->C:J

    .line 3
    iget-object v4, v3, Lc/d/b/a/e/a/ni2;->a:Lc/d/b/a/e/a/li2;

    iget-object v12, v3, Lc/d/b/a/e/a/ni2;->g:Lc/d/b/a/e/a/nd2;

    iget-object v13, v3, Lc/d/b/a/e/a/ni2;->b:Lc/d/b/a/e/a/ki2;

    .line 4
    monitor-enter v4

    :try_start_0
    invoke-virtual {v4}, Lc/d/b/a/e/a/li2;->a()Z

    move-result v14

    const/4 v15, 0x0

    if-nez v14, :cond_4

    if-eqz v5, :cond_1

    const/4 v5, 0x4

    .line 5
    iput v5, v2, Lc/d/b/a/e/a/bf2;->a:I

    move-wide/from16 v16, v10

    goto/16 :goto_1

    .line 6
    :cond_1
    iget-object v5, v4, Lc/d/b/a/e/a/li2;->q:Lc/d/b/a/e/a/nd2;

    if-eqz v5, :cond_3

    if-nez p3, :cond_2

    if-eq v5, v12, :cond_3

    :cond_2
    iput-object v5, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    move-wide/from16 v16, v10

    goto/16 :goto_5

    :cond_3
    move-wide/from16 v16, v10

    goto :goto_3

    :cond_4
    if-nez p3, :cond_8

    iget-object v5, v4, Lc/d/b/a/e/a/li2;->h:[Lc/d/b/a/e/a/nd2;

    iget v14, v4, Lc/d/b/a/e/a/li2;->k:I

    aget-object v5, v5, v14

    if-eq v5, v12, :cond_5

    goto :goto_4

    :cond_5
    iget-object v5, v2, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    if-eqz v5, :cond_3

    iget-object v5, v4, Lc/d/b/a/e/a/li2;->f:[J

    aget-wide v7, v5, v14

    iput-wide v7, v2, Lc/d/b/a/e/a/bf2;->d:J

    iget-object v5, v4, Lc/d/b/a/e/a/li2;->e:[I

    aget v5, v5, v14

    .line 7
    iput v5, v2, Lc/d/b/a/e/a/bf2;->a:I

    .line 8
    iget-object v5, v4, Lc/d/b/a/e/a/li2;->d:[I

    aget v5, v5, v14

    iput v5, v13, Lc/d/b/a/e/a/ki2;->a:I

    iget-object v5, v4, Lc/d/b/a/e/a/li2;->c:[J

    move-wide/from16 v16, v10

    aget-wide v9, v5, v14

    iput-wide v9, v13, Lc/d/b/a/e/a/ki2;->b:J

    iget-object v5, v4, Lc/d/b/a/e/a/li2;->g:[Lc/d/b/a/e/a/qf2;

    aget-object v5, v5, v14

    iput-object v5, v13, Lc/d/b/a/e/a/ki2;->d:Lc/d/b/a/e/a/qf2;

    iget-wide v9, v4, Lc/d/b/a/e/a/li2;->m:J

    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v7

    iput-wide v7, v4, Lc/d/b/a/e/a/li2;->m:J

    iget v5, v4, Lc/d/b/a/e/a/li2;->i:I

    add-int/lit8 v5, v5, -0x1

    iput v5, v4, Lc/d/b/a/e/a/li2;->i:I

    iget v7, v4, Lc/d/b/a/e/a/li2;->k:I

    add-int/2addr v7, v6

    iput v7, v4, Lc/d/b/a/e/a/li2;->k:I

    iget v8, v4, Lc/d/b/a/e/a/li2;->j:I

    add-int/2addr v8, v6

    iput v8, v4, Lc/d/b/a/e/a/li2;->j:I

    iget v8, v4, Lc/d/b/a/e/a/li2;->a:I

    if-ne v7, v8, :cond_6

    iput v15, v4, Lc/d/b/a/e/a/li2;->k:I

    move v7, v15

    :cond_6
    if-lez v5, :cond_7

    iget-object v5, v4, Lc/d/b/a/e/a/li2;->c:[J

    aget-wide v7, v5, v7

    goto :goto_0

    :cond_7
    iget-wide v7, v13, Lc/d/b/a/e/a/ki2;->b:J

    iget v5, v13, Lc/d/b/a/e/a/ki2;->a:I

    int-to-long v9, v5

    add-long/2addr v7, v9

    :goto_0
    iput-wide v7, v13, Lc/d/b/a/e/a/ki2;->c:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit v4

    const/4 v4, -0x4

    :goto_2
    const/4 v5, -0x5

    goto :goto_6

    :goto_3
    monitor-exit v4

    const/4 v4, -0x3

    goto :goto_2

    :cond_8
    :goto_4
    move-wide/from16 v16, v10

    :try_start_1
    iget-object v5, v4, Lc/d/b/a/e/a/li2;->h:[Lc/d/b/a/e/a/nd2;

    iget v7, v4, Lc/d/b/a/e/a/li2;->k:I

    aget-object v5, v5, v7

    iput-object v5, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_5
    monitor-exit v4

    const/4 v4, -0x5

    goto :goto_2

    :goto_6
    if-eq v4, v5, :cond_1a

    const/4 v5, -0x4

    if-eq v4, v5, :cond_9

    goto/16 :goto_b

    .line 9
    :cond_9
    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/bf2;->b()Z

    move-result v4

    if-nez v4, :cond_19

    iget-wide v4, v2, Lc/d/b/a/e/a/bf2;->d:J

    cmp-long v4, v4, v16

    if-gez v4, :cond_a

    .line 10
    iget v4, v2, Lc/d/b/a/e/a/bf2;->a:I

    const/high16 v5, -0x80000000

    or-int/2addr v4, v5

    iput v4, v2, Lc/d/b/a/e/a/bf2;->a:I

    :cond_a
    const/high16 v4, 0x40000000    # 2.0f

    .line 11
    invoke-virtual {v2, v4}, Lc/d/b/a/e/a/bf2;->c(I)Z

    move-result v4

    if-eqz v4, :cond_14

    .line 12
    iget-object v4, v3, Lc/d/b/a/e/a/ni2;->b:Lc/d/b/a/e/a/ki2;

    iget-wide v7, v4, Lc/d/b/a/e/a/ki2;->b:J

    iget-object v5, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v5, v6}, Lc/d/b/a/e/a/dk2;->a(I)V

    iget-object v5, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v5, v5, Lc/d/b/a/e/a/dk2;->a:[B

    invoke-virtual {v3, v7, v8, v5, v6}, Lc/d/b/a/e/a/ni2;->j(J[BI)V

    const-wide/16 v9, 0x1

    add-long/2addr v7, v9

    iget-object v5, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v5, v5, Lc/d/b/a/e/a/dk2;->a:[B

    aget-byte v5, v5, v15

    and-int/lit16 v9, v5, 0x80

    and-int/lit8 v5, v5, 0x7f

    iget-object v10, v2, Lc/d/b/a/e/a/bf2;->b:Lc/d/b/a/e/a/ze2;

    iget-object v11, v10, Lc/d/b/a/e/a/ze2;->a:[B

    const/16 v13, 0x10

    if-nez v11, :cond_b

    new-array v11, v13, [B

    iput-object v11, v10, Lc/d/b/a/e/a/ze2;->a:[B

    :cond_b
    iget-object v10, v10, Lc/d/b/a/e/a/ze2;->a:[B

    invoke-virtual {v3, v7, v8, v10, v5}, Lc/d/b/a/e/a/ni2;->j(J[BI)V

    int-to-long v10, v5

    add-long/2addr v7, v10

    if-eqz v9, :cond_c

    iget-object v5, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    const/4 v10, 0x2

    invoke-virtual {v5, v10}, Lc/d/b/a/e/a/dk2;->a(I)V

    iget-object v5, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v5, v5, Lc/d/b/a/e/a/dk2;->a:[B

    invoke-virtual {v3, v7, v8, v5, v10}, Lc/d/b/a/e/a/ni2;->j(J[BI)V

    const-wide/16 v10, 0x2

    add-long/2addr v7, v10

    iget-object v5, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v5

    goto :goto_7

    :cond_c
    move v5, v6

    :goto_7
    iget-object v10, v2, Lc/d/b/a/e/a/bf2;->b:Lc/d/b/a/e/a/ze2;

    iget-object v11, v10, Lc/d/b/a/e/a/ze2;->d:[I

    if-eqz v11, :cond_d

    array-length v14, v11

    if-ge v14, v5, :cond_e

    :cond_d
    new-array v11, v5, [I

    :cond_e
    iget-object v10, v10, Lc/d/b/a/e/a/ze2;->e:[I

    if-eqz v10, :cond_f

    array-length v14, v10

    if-ge v14, v5, :cond_10

    :cond_f
    new-array v10, v5, [I

    :cond_10
    if-eqz v9, :cond_11

    mul-int/lit8 v9, v5, 0x6

    iget-object v14, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v14, v9}, Lc/d/b/a/e/a/dk2;->a(I)V

    iget-object v14, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v14, v14, Lc/d/b/a/e/a/dk2;->a:[B

    invoke-virtual {v3, v7, v8, v14, v9}, Lc/d/b/a/e/a/ni2;->j(J[BI)V

    int-to-long v12, v9

    add-long/2addr v7, v12

    iget-object v9, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v9, v15}, Lc/d/b/a/e/a/dk2;->f(I)V

    move v9, v15

    :goto_8
    if-ge v9, v5, :cond_12

    iget-object v12, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v12}, Lc/d/b/a/e/a/dk2;->j()I

    move-result v12

    aput v12, v11, v9

    iget-object v12, v3, Lc/d/b/a/e/a/ni2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v12}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v12

    aput v12, v10, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_8

    :cond_11
    aput v15, v11, v15

    iget v9, v4, Lc/d/b/a/e/a/ki2;->a:I

    iget-wide v12, v4, Lc/d/b/a/e/a/ki2;->b:J

    sub-long v12, v7, v12

    long-to-int v12, v12

    sub-int/2addr v9, v12

    aput v9, v10, v15

    :cond_12
    iget-object v9, v4, Lc/d/b/a/e/a/ki2;->d:Lc/d/b/a/e/a/qf2;

    iget-object v12, v2, Lc/d/b/a/e/a/bf2;->b:Lc/d/b/a/e/a/ze2;

    iget-object v9, v9, Lc/d/b/a/e/a/qf2;->a:[B

    iget-object v13, v12, Lc/d/b/a/e/a/ze2;->a:[B

    .line 13
    iput v5, v12, Lc/d/b/a/e/a/ze2;->f:I

    iput-object v11, v12, Lc/d/b/a/e/a/ze2;->d:[I

    iput-object v10, v12, Lc/d/b/a/e/a/ze2;->e:[I

    iput-object v9, v12, Lc/d/b/a/e/a/ze2;->b:[B

    iput-object v13, v12, Lc/d/b/a/e/a/ze2;->a:[B

    iput v6, v12, Lc/d/b/a/e/a/ze2;->c:I

    sget v14, Lc/d/b/a/e/a/hk2;->a:I

    const/16 v15, 0x10

    if-lt v14, v15, :cond_13

    iget-object v15, v12, Lc/d/b/a/e/a/ze2;->g:Landroid/media/MediaCodec$CryptoInfo;

    iput v5, v15, Landroid/media/MediaCodec$CryptoInfo;->numSubSamples:I

    iput-object v11, v15, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    iput-object v10, v15, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfEncryptedData:[I

    iput-object v9, v15, Landroid/media/MediaCodec$CryptoInfo;->key:[B

    iput-object v13, v15, Landroid/media/MediaCodec$CryptoInfo;->iv:[B

    iput v6, v15, Landroid/media/MediaCodec$CryptoInfo;->mode:I

    const/16 v5, 0x18

    if-lt v14, v5, :cond_13

    iget-object v5, v12, Lc/d/b/a/e/a/ze2;->h:Lc/d/b/a/e/a/ye2;

    .line 14
    iget-object v9, v5, Lc/d/b/a/e/a/ye2;->b:Landroid/media/MediaCodec$CryptoInfo$Pattern;

    const/4 v10, 0x0

    invoke-virtual {v9, v10, v10}, Landroid/media/MediaCodec$CryptoInfo$Pattern;->set(II)V

    iget-object v9, v5, Lc/d/b/a/e/a/ye2;->a:Landroid/media/MediaCodec$CryptoInfo;

    iget-object v5, v5, Lc/d/b/a/e/a/ye2;->b:Landroid/media/MediaCodec$CryptoInfo$Pattern;

    invoke-virtual {v9, v5}, Landroid/media/MediaCodec$CryptoInfo;->setPattern(Landroid/media/MediaCodec$CryptoInfo$Pattern;)V

    .line 15
    :cond_13
    iget-wide v9, v4, Lc/d/b/a/e/a/ki2;->b:J

    sub-long/2addr v7, v9

    long-to-int v5, v7

    int-to-long v7, v5

    add-long/2addr v9, v7

    iput-wide v9, v4, Lc/d/b/a/e/a/ki2;->b:J

    iget v7, v4, Lc/d/b/a/e/a/ki2;->a:I

    sub-int/2addr v7, v5

    iput v7, v4, Lc/d/b/a/e/a/ki2;->a:I

    :cond_14
    iget-object v4, v3, Lc/d/b/a/e/a/ni2;->b:Lc/d/b/a/e/a/ki2;

    iget v4, v4, Lc/d/b/a/e/a/ki2;->a:I

    .line 16
    iget-object v5, v2, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    const/4 v7, 0x0

    if-eqz v5, :cond_18

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->capacity()I

    move-result v5

    iget-object v8, v2, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->position()I

    move-result v8

    add-int/2addr v8, v4

    if-lt v5, v8, :cond_17

    .line 17
    iget-object v4, v3, Lc/d/b/a/e/a/ni2;->b:Lc/d/b/a/e/a/ki2;

    iget-wide v8, v4, Lc/d/b/a/e/a/ki2;->b:J

    iget-object v5, v2, Lc/d/b/a/e/a/bf2;->c:Ljava/nio/ByteBuffer;

    iget v4, v4, Lc/d/b/a/e/a/ki2;->a:I

    invoke-virtual {v3, v8, v9}, Lc/d/b/a/e/a/ni2;->k(J)V

    :cond_15
    :goto_9
    if-lez v4, :cond_16

    iget-object v10, v3, Lc/d/b/a/e/a/ni2;->e:Lc/d/b/a/e/a/mi2;

    iget-wide v10, v10, Lc/d/b/a/e/a/mi2;->a:J

    sub-long v10, v8, v10

    long-to-int v10, v10

    const/high16 v11, 0x10000

    sub-int/2addr v11, v10

    invoke-static {v4, v11}, Ljava/lang/Math;->min(II)I

    move-result v11

    iget-object v12, v3, Lc/d/b/a/e/a/ni2;->e:Lc/d/b/a/e/a/mi2;

    iget-object v12, v12, Lc/d/b/a/e/a/mi2;->d:Lc/d/b/a/e/a/gj2;

    iget-object v13, v12, Lc/d/b/a/e/a/gj2;->a:[B

    invoke-virtual {v5, v13, v10, v11}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    int-to-long v13, v11

    add-long/2addr v8, v13

    sub-int/2addr v4, v11

    iget-object v10, v3, Lc/d/b/a/e/a/ni2;->e:Lc/d/b/a/e/a/mi2;

    iget-wide v10, v10, Lc/d/b/a/e/a/mi2;->b:J

    cmp-long v10, v8, v10

    if-nez v10, :cond_15

    iget-object v10, v3, Lc/d/b/a/e/a/ni2;->k:Lc/d/b/a/e/a/mj2;

    invoke-virtual {v10, v12}, Lc/d/b/a/e/a/mj2;->b(Lc/d/b/a/e/a/gj2;)V

    iget-object v10, v3, Lc/d/b/a/e/a/ni2;->e:Lc/d/b/a/e/a/mi2;

    iput-object v7, v10, Lc/d/b/a/e/a/mi2;->d:Lc/d/b/a/e/a/gj2;

    iget-object v10, v10, Lc/d/b/a/e/a/mi2;->e:Lc/d/b/a/e/a/mi2;

    iput-object v10, v3, Lc/d/b/a/e/a/ni2;->e:Lc/d/b/a/e/a/mi2;

    goto :goto_9

    :cond_16
    iget-object v4, v3, Lc/d/b/a/e/a/ni2;->b:Lc/d/b/a/e/a/ki2;

    iget-wide v4, v4, Lc/d/b/a/e/a/ki2;->c:J

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/ni2;->k(J)V

    goto :goto_a

    .line 18
    :cond_17
    invoke-virtual {v2, v8}, Lc/d/b/a/e/a/bf2;->d(I)Ljava/nio/ByteBuffer;

    throw v7

    :cond_18
    invoke-virtual {v2, v4}, Lc/d/b/a/e/a/bf2;->d(I)Ljava/nio/ByteBuffer;

    throw v7

    :cond_19
    :goto_a
    const/4 v3, -0x4

    const/4 v5, -0x4

    goto :goto_c

    .line 19
    :cond_1a
    iget-object v4, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    iput-object v4, v3, Lc/d/b/a/e/a/ni2;->g:Lc/d/b/a/e/a/nd2;

    const/4 v3, -0x4

    const/4 v5, -0x5

    goto :goto_c

    :catchall_0
    move-exception v0

    .line 20
    monitor-exit v4

    throw v0

    :cond_1b
    :goto_b
    const/4 v3, -0x4

    const/4 v5, -0x3

    :goto_c
    if-ne v5, v3, :cond_1e

    .line 21
    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/bf2;->b()Z

    move-result v0

    if-eqz v0, :cond_1d

    iput-boolean v6, v1, Lc/d/b/a/e/a/ad2;->g:Z

    iget-boolean v0, v1, Lc/d/b/a/e/a/ad2;->h:Z

    if-eqz v0, :cond_1c

    return v3

    :cond_1c
    const/4 v0, -0x3

    return v0

    :cond_1d
    iget-wide v3, v2, Lc/d/b/a/e/a/bf2;->d:J

    iget-wide v6, v1, Lc/d/b/a/e/a/ad2;->f:J

    add-long/2addr v3, v6

    iput-wide v3, v2, Lc/d/b/a/e/a/bf2;->d:J

    goto/16 :goto_d

    :cond_1e
    const/4 v2, -0x5

    if-ne v5, v2, :cond_1f

    iget-object v2, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    iget-wide v3, v2, Lc/d/b/a/e/a/nd2;->x:J

    const-wide v6, 0x7fffffffffffffffL

    cmp-long v6, v3, v6

    if-eqz v6, :cond_1f

    iget-wide v5, v1, Lc/d/b/a/e/a/ad2;->f:J

    new-instance v7, Lc/d/b/a/e/a/nd2;

    move-object/from16 v16, v7

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->b:Ljava/lang/String;

    move-object/from16 v17, v8

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->f:Ljava/lang/String;

    move-object/from16 v18, v8

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    move-object/from16 v19, v8

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->d:Ljava/lang/String;

    move-object/from16 v20, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->c:I

    move/from16 v21, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->h:I

    move/from16 v22, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->k:I

    move/from16 v23, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->l:I

    move/from16 v24, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->m:F

    move/from16 v25, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->n:I

    move/from16 v26, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->o:F

    move/from16 v27, v8

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->q:[B

    move-object/from16 v28, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->p:I

    move/from16 v29, v8

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->r:Lc/d/b/a/e/a/kk2;

    move-object/from16 v30, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->s:I

    move/from16 v31, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->t:I

    move/from16 v32, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->u:I

    move/from16 v33, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->v:I

    move/from16 v34, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->w:I

    move/from16 v35, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->y:I

    move/from16 v36, v8

    iget-object v8, v2, Lc/d/b/a/e/a/nd2;->z:Ljava/lang/String;

    move-object/from16 v37, v8

    iget v8, v2, Lc/d/b/a/e/a/nd2;->A:I

    move/from16 v38, v8

    add-long v39, v3, v5

    iget-object v3, v2, Lc/d/b/a/e/a/nd2;->i:Ljava/util/List;

    move-object/from16 v41, v3

    iget-object v3, v2, Lc/d/b/a/e/a/nd2;->j:Lc/d/b/a/e/a/ff2;

    move-object/from16 v42, v3

    iget-object v2, v2, Lc/d/b/a/e/a/nd2;->e:Lc/d/b/a/e/a/hh2;

    move-object/from16 v43, v2

    invoke-direct/range {v16 .. v43}, Lc/d/b/a/e/a/nd2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFIF[BILc/d/b/a/e/a/kk2;IIIIIILjava/lang/String;IJLjava/util/List;Lc/d/b/a/e/a/ff2;Lc/d/b/a/e/a/hh2;)V

    iput-object v7, v0, Lc/d/b/a/e/a/od2;->a:Lc/d/b/a/e/a/nd2;

    const/4 v0, -0x5

    return v0

    :cond_1f
    :goto_d
    return v5
.end method

.method public abstract s(Z)V
.end method

.method public t([Lc/d/b/a/e/a/nd2;J)V
    .locals 0

    return-void
.end method

.method public final u()V
    .locals 3

    iget v0, p0, Lc/d/b/a/e/a/ad2;->d:I

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-ne v0, v2, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iput v1, p0, Lc/d/b/a/e/a/ad2;->d:I

    invoke-virtual {p0}, Lc/d/b/a/e/a/ad2;->y()V

    return-void
.end method

.method public abstract v(JZ)V
.end method

.method public abstract w()V
.end method

.method public abstract y()V
.end method

.method public abstract z()V
.end method

.method public final zza()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/ad2;->a:I

    return v0
.end method
