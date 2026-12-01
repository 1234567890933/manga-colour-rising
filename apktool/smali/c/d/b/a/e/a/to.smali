.class public final Lc/d/b/a/e/a/to;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lc/d/b/a/e/a/tm;

.field public final d:Lc/d/b/a/e/a/g3;

.field public final e:Lc/d/b/a/e/a/j3;

.field public final f:Lc/d/b/a/a/v/b/w;

.field public final g:[J

.field public final h:[Ljava/lang/String;

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Lc/d/b/a/e/a/ao;

.field public o:Z

.field public p:Z

.field public q:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;Lc/d/b/a/e/a/j3;Lc/d/b/a/e/a/g3;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v6, Lc/d/b/a/a/v/b/v;

    invoke-direct {v6}, Lc/d/b/a/a/v/b/v;-><init>()V

    const-string v1, "min_1"

    const-wide/16 v2, 0x1

    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    move-object v0, v6

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/a/v/b/v;->a(Ljava/lang/String;DD)Lc/d/b/a/a/v/b/v;

    const-string v1, "1_5"

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    const-wide/high16 v4, 0x4014000000000000L    # 5.0

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/a/v/b/v;->a(Ljava/lang/String;DD)Lc/d/b/a/a/v/b/v;

    const-string v1, "5_10"

    const-wide/high16 v2, 0x4014000000000000L    # 5.0

    const-wide/high16 v4, 0x4024000000000000L    # 10.0

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/a/v/b/v;->a(Ljava/lang/String;DD)Lc/d/b/a/a/v/b/v;

    const-string v1, "10_20"

    const-wide/high16 v2, 0x4024000000000000L    # 10.0

    const-wide/high16 v4, 0x4034000000000000L    # 20.0

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/a/v/b/v;->a(Ljava/lang/String;DD)Lc/d/b/a/a/v/b/v;

    const-string v1, "20_30"

    const-wide/high16 v2, 0x4034000000000000L    # 20.0

    const-wide/high16 v4, 0x403e000000000000L    # 30.0

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/a/v/b/v;->a(Ljava/lang/String;DD)Lc/d/b/a/a/v/b/v;

    const-string v1, "30_max"

    const-wide/high16 v2, 0x403e000000000000L    # 30.0

    const-wide v4, 0x7fefffffffffffffL    # Double.MAX_VALUE

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/a/v/b/v;->a(Ljava/lang/String;DD)Lc/d/b/a/a/v/b/v;

    .line 1
    new-instance v0, Lc/d/b/a/a/v/b/w;

    invoke-direct {v0, v6}, Lc/d/b/a/a/v/b/w;-><init>(Lc/d/b/a/a/v/b/v;)V

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/to;->f:Lc/d/b/a/a/v/b/w;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->i:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->j:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->k:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->l:Z

    const-wide/16 v1, -0x1

    iput-wide v1, p0, Lc/d/b/a/e/a/to;->q:J

    iput-object p1, p0, Lc/d/b/a/e/a/to;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/to;->c:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/to;->b:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/to;->e:Lc/d/b/a/e/a/j3;

    iput-object p5, p0, Lc/d/b/a/e/a/to;->d:Lc/d/b/a/e/a/g3;

    sget-object p1, Lc/d/b/a/e/a/w2;->t:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_0

    new-array p1, v0, [Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/to;->h:[Ljava/lang/String;

    new-array p1, v0, [J

    iput-object p1, p0, Lc/d/b/a/e/a/to;->g:[J

    return-void

    :cond_0
    const-string p2, ","

    invoke-static {p1, p2}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length p2, p1

    new-array p3, p2, [Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/to;->h:[Ljava/lang/String;

    new-array p2, p2, [J

    iput-object p2, p0, Lc/d/b/a/e/a/to;->g:[J

    :goto_0
    array-length p2, p1

    if-ge v0, p2, :cond_1

    :try_start_0
    iget-object p2, p0, Lc/d/b/a/e/a/to;->g:[J

    aget-object p3, p1, v0

    invoke-static {p3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p3

    aput-wide p3, p2, v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p2

    const-string p3, "Unable to parse frame hash target time number."

    invoke-static {p3, p2}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p2, p0, Lc/d/b/a/e/a/to;->g:[J

    aput-wide v1, p2, v0

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ao;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/to;->e:Lc/d/b/a/e/a/j3;

    iget-object v1, p0, Lc/d/b/a/e/a/to;->d:Lc/d/b/a/e/a/g3;

    const-string v2, "vpc2"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lb/v/c;->A0(Lc/d/b/a/e/a/j3;Lc/d/b/a/e/a/g3;[Ljava/lang/String;)Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->i:Z

    iget-object v0, p0, Lc/d/b/a/e/a/to;->e:Lc/d/b/a/e/a/j3;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ao;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "vpn"

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/j3;->c(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p1, p0, Lc/d/b/a/e/a/to;->n:Lc/d/b/a/e/a/ao;

    return-void
.end method

.method public final b()V
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/to;->i:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lc/d/b/a/e/a/to;->j:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/to;->e:Lc/d/b/a/e/a/j3;

    iget-object v1, p0, Lc/d/b/a/e/a/to;->d:Lc/d/b/a/e/a/g3;

    const-string v2, "vfr2"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lb/v/c;->A0(Lc/d/b/a/e/a/j3;Lc/d/b/a/e/a/g3;[Ljava/lang/String;)Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->j:Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final c()V
    .locals 18

    move-object/from16 v0, p0

    sget-object v1, Lc/d/b/a/e/a/s4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_6

    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->o:Z

    if-nez v1, :cond_6

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "type"

    const-string v3, "native-player-metrics"

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v0, Lc/d/b/a/e/a/to;->b:Ljava/lang/String;

    const-string v3, "request"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v0, Lc/d/b/a/e/a/to;->n:Lc/d/b/a/e/a/ao;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ao;->e()Ljava/lang/String;

    move-result-object v2

    const-string v3, "player"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v0, Lc/d/b/a/e/a/to;->f:Lc/d/b/a/a/v/b/w;

    .line 1
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/ArrayList;

    iget-object v4, v2, Lc/d/b/a/a/v/b/w;->a:[Ljava/lang/String;

    array-length v4, v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v5, 0x0

    :goto_0
    iget-object v6, v2, Lc/d/b/a/a/v/b/w;->a:[Ljava/lang/String;

    array-length v7, v6

    if-ge v5, v7, :cond_0

    new-instance v7, Lc/d/b/a/a/v/b/u;

    aget-object v9, v6, v5

    iget-object v6, v2, Lc/d/b/a/a/v/b/w;->c:[D

    aget-wide v10, v6, v5

    iget-object v6, v2, Lc/d/b/a/a/v/b/w;->b:[D

    aget-wide v12, v6, v5

    iget-object v6, v2, Lc/d/b/a/a/v/b/w;->d:[I

    aget v6, v6, v5

    int-to-double v14, v6

    iget v8, v2, Lc/d/b/a/a/v/b/w;->e:I

    move/from16 v17, v5

    int-to-double v4, v8

    div-double/2addr v14, v4

    move-object v8, v7

    move/from16 v16, v6

    invoke-direct/range {v8 .. v16}, Lc/d/b/a/a/v/b/u;-><init>(Ljava/lang/String;DDDI)V

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v17, 0x1

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/a/v/b/u;

    iget-object v4, v3, Lc/d/b/a/a/v/b/u;->a:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "fps_c_"

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    :cond_1
    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v5}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_2
    iget v5, v3, Lc/d/b/a/a/v/b/u;->e:I

    invoke-static {v5}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, v3, Lc/d/b/a/a/v/b/u;->a:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "fps_p_"

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_3

    :cond_2
    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v5}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_3
    iget-wide v5, v3, Lc/d/b/a/a/v/b/u;->d:D

    invoke-static {v5, v6}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    const/4 v4, 0x0

    :goto_4
    iget-object v2, v0, Lc/d/b/a/e/a/to;->g:[J

    array-length v3, v2

    if-ge v4, v3, :cond_5

    iget-object v3, v0, Lc/d/b/a/e/a/to;->h:[Ljava/lang/String;

    aget-object v3, v3, v4

    if-eqz v3, :cond_4

    aget-wide v5, v2, v4

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x3

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v5, "fh_"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    .line 3
    :cond_5
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    iget-object v4, v0, Lc/d/b/a/e/a/to;->a:Landroid/content/Context;

    iget-object v5, v0, Lc/d/b/a/e/a/to;->c:Lc/d/b/a/e/a/tm;

    iget-object v5, v5, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    .line 5
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 7
    invoke-static {}, Lc/d/b/a/a/v/b/g1;->J()Ljava/lang/String;

    move-result-object v2

    const-string v3, "device"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lc/d/b/a/e/a/w2;->b()Ljava/util/List;

    move-result-object v2

    const-string v3, ","

    invoke-static {v3, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "eids"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 9
    new-instance v2, Lc/d/b/a/a/v/b/c1;

    invoke-direct {v2, v4, v5}, Lc/d/b/a/a/v/b/c1;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v3, "gmob-apps"

    invoke-static {v4, v5, v3, v1, v2}, Lc/d/b/a/e/a/im;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lc/d/b/a/e/a/hm;)V

    const/4 v1, 0x1

    .line 10
    iput-boolean v1, v0, Lc/d/b/a/e/a/to;->o:Z

    :cond_6
    return-void
.end method

.method public final d(Lc/d/b/a/e/a/ao;)V
    .locals 21

    move-object/from16 v0, p0

    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->k:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->l:Z

    if-nez v1, :cond_1

    invoke-static {}, Lb/v/c;->a1()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->l:Z

    if-nez v1, :cond_0

    const-string v1, "VideoMetricsMixin first frame"

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/to;->e:Lc/d/b/a/e/a/j3;

    iget-object v3, v0, Lc/d/b/a/e/a/to;->d:Lc/d/b/a/e/a/g3;

    const-string v4, "vff2"

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v3, v4}, Lb/v/c;->A0(Lc/d/b/a/e/a/j3;Lc/d/b/a/e/a/g3;[Ljava/lang/String;)Z

    iput-boolean v2, v0, Lc/d/b/a/e/a/to;->l:Z

    .line 1
    :cond_1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->d()J

    move-result-wide v3

    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->m:Z

    const-wide/16 v5, -0x1

    const/4 v7, 0x0

    const-wide/16 v8, 0x1

    if-eqz v1, :cond_4

    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->p:Z

    if-eqz v1, :cond_4

    iget-wide v10, v0, Lc/d/b/a/e/a/to;->q:J

    cmp-long v1, v10, v5

    if-eqz v1, :cond_4

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v8, v9}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v10

    iget-wide v12, v0, Lc/d/b/a/e/a/to;->q:J

    iget-object v1, v0, Lc/d/b/a/e/a/to;->f:Lc/d/b/a/a/v/b/w;

    long-to-double v10, v10

    sub-long v12, v3, v12

    long-to-double v12, v12

    div-double/2addr v10, v12

    .line 3
    iget v12, v1, Lc/d/b/a/a/v/b/w;->e:I

    add-int/2addr v12, v2

    iput v12, v1, Lc/d/b/a/a/v/b/w;->e:I

    move v12, v7

    :goto_0
    iget-object v13, v1, Lc/d/b/a/a/v/b/w;->c:[D

    array-length v14, v13

    if-ge v12, v14, :cond_4

    aget-wide v14, v13, v12

    cmpg-double v13, v14, v10

    if-gtz v13, :cond_2

    iget-object v13, v1, Lc/d/b/a/a/v/b/w;->b:[D

    aget-wide v16, v13, v12

    cmpg-double v13, v10, v16

    if-gez v13, :cond_2

    iget-object v13, v1, Lc/d/b/a/a/v/b/w;->d:[I

    aget v16, v13, v12

    add-int/lit8 v16, v16, 0x1

    aput v16, v13, v12

    :cond_2
    cmpg-double v13, v10, v14

    if-gez v13, :cond_3

    goto :goto_1

    :cond_3
    add-int/lit8 v12, v12, 0x1

    goto :goto_0

    .line 4
    :cond_4
    :goto_1
    iget-boolean v1, v0, Lc/d/b/a/e/a/to;->m:Z

    iput-boolean v1, v0, Lc/d/b/a/e/a/to;->p:Z

    iput-wide v3, v0, Lc/d/b/a/e/a/to;->q:J

    sget-object v1, Lc/d/b/a/e/a/w2;->u:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual/range {p1 .. p1}, Lc/d/b/a/e/a/ao;->n()I

    move-result v1

    int-to-long v10, v1

    move v1, v7

    :goto_2
    iget-object v12, v0, Lc/d/b/a/e/a/to;->h:[Ljava/lang/String;

    array-length v13, v12

    if-ge v1, v13, :cond_a

    aget-object v12, v12, v1

    if-eqz v12, :cond_6

    :cond_5
    move-object/from16 v12, p1

    goto :goto_6

    :cond_6
    iget-object v12, v0, Lc/d/b/a/e/a/to;->g:[J

    aget-wide v13, v12, v1

    sub-long v12, v10, v13

    invoke-static {v12, v13}, Ljava/lang/Math;->abs(J)J

    move-result-wide v12

    cmp-long v12, v3, v12

    if-lez v12, :cond_5

    iget-object v3, v0, Lc/d/b/a/e/a/to;->h:[Ljava/lang/String;

    const/16 v4, 0x8

    move-object/from16 v12, p1

    invoke-virtual {v12, v4, v4}, Landroid/view/TextureView;->getBitmap(II)Landroid/graphics/Bitmap;

    move-result-object v10

    const-wide/16 v11, 0x3f

    const-wide/16 v13, 0x0

    move v15, v7

    move-wide/from16 v16, v13

    :goto_3
    if-ge v15, v4, :cond_9

    move v8, v7

    :goto_4
    if-ge v8, v4, :cond_8

    invoke-virtual {v10, v8, v15}, Landroid/graphics/Bitmap;->getPixel(II)I

    move-result v9

    invoke-static {v9}, Landroid/graphics/Color;->blue(I)I

    move-result v18

    invoke-static {v9}, Landroid/graphics/Color;->red(I)I

    move-result v19

    add-int v19, v19, v18

    invoke-static {v9}, Landroid/graphics/Color;->green(I)I

    move-result v9

    add-int v9, v9, v19

    const/16 v4, 0x80

    if-le v9, v4, :cond_7

    const-wide/16 v19, 0x1

    goto :goto_5

    :cond_7
    move-wide/from16 v19, v13

    :goto_5
    long-to-int v4, v11

    shl-long v19, v19, v4

    or-long v16, v16, v19

    add-int/lit8 v8, v8, 0x1

    add-long/2addr v11, v5

    const/16 v4, 0x8

    goto :goto_4

    :cond_8
    add-int/lit8 v15, v15, 0x1

    const/16 v4, 0x8

    const-wide/16 v8, 0x1

    goto :goto_3

    :cond_9
    new-array v2, v2, [Ljava/lang/Object;

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    aput-object v4, v2, v7

    const-string v4, "%016X"

    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v3, v1

    return-void

    :goto_6
    add-int/lit8 v1, v1, 0x1

    const-wide/16 v8, 0x1

    goto :goto_2

    :cond_a
    return-void
.end method

.method public final e()V
    .locals 4

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->m:Z

    iget-boolean v1, p0, Lc/d/b/a/e/a/to;->j:Z

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lc/d/b/a/e/a/to;->k:Z

    if-nez v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/to;->e:Lc/d/b/a/e/a/j3;

    iget-object v2, p0, Lc/d/b/a/e/a/to;->d:Lc/d/b/a/e/a/g3;

    const-string v3, "vfp2"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lb/v/c;->A0(Lc/d/b/a/e/a/j3;Lc/d/b/a/e/a/g3;[Ljava/lang/String;)Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/to;->k:Z

    :cond_0
    return-void
.end method
