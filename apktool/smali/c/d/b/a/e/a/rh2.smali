.class public final Lc/d/b/a/e/a/rh2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/yh2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yh2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/rh2;->b:Lc/d/b/a/e/a/yh2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/rh2;->b:Lc/d/b/a/e/a/yh2;

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/yh2;->G:Z

    if-nez v1, :cond_5

    iget-boolean v1, v0, Lc/d/b/a/e/a/yh2;->s:Z

    if-nez v1, :cond_5

    iget-object v1, v0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    if-eqz v1, :cond_5

    iget-boolean v1, v0, Lc/d/b/a/e/a/yh2;->r:Z

    if-nez v1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    iget-object v4, v0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v4}, Lc/d/b/a/e/a/ni2;->g()Lc/d/b/a/e/a/nd2;

    move-result-object v4

    if-eqz v4, :cond_5

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v3, v0, Lc/d/b/a/e/a/yh2;->k:Lc/d/b/a/e/a/xj2;

    .line 2
    monitor-enter v3

    :try_start_0
    iput-boolean v2, v3, Lc/d/b/a/e/a/xj2;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    .line 3
    new-array v3, v1, [Lc/d/b/a/e/a/qi2;

    new-array v4, v1, [Z

    iput-object v4, v0, Lc/d/b/a/e/a/yh2;->z:[Z

    new-array v4, v1, [Z

    iput-object v4, v0, Lc/d/b/a/e/a/yh2;->y:[Z

    iget-object v4, v0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    invoke-interface {v4}, Lc/d/b/a/e/a/pf2;->a()J

    move-result-wide v4

    iput-wide v4, v0, Lc/d/b/a/e/a/yh2;->x:J

    move v4, v2

    :goto_1
    const/4 v5, 0x1

    if-ge v4, v1, :cond_4

    iget-object v6, v0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v6}, Lc/d/b/a/e/a/ni2;->g()Lc/d/b/a/e/a/nd2;

    move-result-object v6

    new-instance v7, Lc/d/b/a/e/a/qi2;

    new-array v8, v5, [Lc/d/b/a/e/a/nd2;

    aput-object v6, v8, v2

    invoke-direct {v7, v8}, Lc/d/b/a/e/a/qi2;-><init>([Lc/d/b/a/e/a/nd2;)V

    aput-object v7, v3, v4

    iget-object v6, v6, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    invoke-static {v6}, Lc/d/b/a/e/a/wh1;->A0(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_3

    invoke-static {v6}, Lc/d/b/a/e/a/wh1;->e0(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_2

    goto :goto_2

    :cond_2
    move v5, v2

    :cond_3
    :goto_2
    iget-object v6, v0, Lc/d/b/a/e/a/yh2;->z:[Z

    aput-boolean v5, v6, v4

    iget-boolean v6, v0, Lc/d/b/a/e/a/yh2;->A:Z

    or-int/2addr v5, v6

    iput-boolean v5, v0, Lc/d/b/a/e/a/yh2;->A:Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_4
    new-instance v1, Lc/d/b/a/e/a/ri2;

    invoke-direct {v1, v3}, Lc/d/b/a/e/a/ri2;-><init>([Lc/d/b/a/e/a/qi2;)V

    iput-object v1, v0, Lc/d/b/a/e/a/yh2;->w:Lc/d/b/a/e/a/ri2;

    iput-boolean v5, v0, Lc/d/b/a/e/a/yh2;->s:Z

    iget-object v1, v0, Lc/d/b/a/e/a/yh2;->g:Lc/d/b/a/e/a/di2;

    new-instance v2, Lc/d/b/a/e/a/pi2;

    iget-wide v3, v0, Lc/d/b/a/e/a/yh2;->x:J

    iget-object v5, v0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    invoke-interface {v5}, Lc/d/b/a/e/a/pf2;->zza()Z

    invoke-direct {v2, v3, v4}, Lc/d/b/a/e/a/pi2;-><init>(J)V

    const/4 v3, 0x0

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/di2;->f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V

    iget-object v1, v0, Lc/d/b/a/e/a/yh2;->p:Lc/d/b/a/e/a/bi2;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/bi2;->b(Lc/d/b/a/e/a/ci2;)V

    goto :goto_3

    :catchall_0
    move-exception v0

    .line 4
    monitor-exit v3

    throw v0

    :cond_5
    :goto_3
    return-void
.end method
