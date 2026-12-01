.class public final Lc/d/b/a/e/a/zw;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/r40;
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/k50;
.implements Lc/d/b/a/e/a/tr2;
.implements Lc/d/b/a/e/a/g50;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Ljava/util/concurrent/Executor;

.field public final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public final e:Lc/d/b/a/e/a/hg1;

.field public final f:Lc/d/b/a/e/a/wf1;

.field public final g:Lc/d/b/a/e/a/bl1;

.field public final h:Lc/d/b/a/e/a/ug1;

.field public final i:Lc/d/b/a/e/a/ga2;

.field public final j:Lc/d/b/a/e/a/r3;

.field public final k:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public l:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public m:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/bl1;Lc/d/b/a/e/a/ug1;Landroid/view/View;Lc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/u3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zw;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/zw;->c:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/zw;->d:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p4, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iput-object p5, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iput-object p6, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iput-object p7, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iput-object p9, p0, Lc/d/b/a/e/a/zw;->i:Lc/d/b/a/e/a/ga2;

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p8}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lc/d/b/a/e/a/zw;->k:Ljava/lang/ref/WeakReference;

    iput-object p10, p0, Lc/d/b/a/e/a/zw;->j:Lc/d/b/a/e/a/r3;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    return-void
.end method

.method public final b0(Lc/d/b/a/e/a/xr2;)V
    .locals 5

    sget-object v0, Lc/d/b/a/e/a/w2;->T0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->n:Ljava/util/List;

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v4, 0x17

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v4, "2."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "@gw_mpe@"

    invoke-static {v2, v4, v3}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    invoke-virtual {v0, v2, v3, v1}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 0

    return-void
.end method

.method public final e()V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v4, v3, Lc/d/b/a/e/a/wf1;->i:Ljava/util/List;

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    return-void
.end method

.method public final g()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v4, v3, Lc/d/b/a/e/a/wf1;->g:Ljava/util/List;

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    return-void
.end method

.method public final declared-synchronized i()V
    .locals 9

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/zw;->m:Z

    if-nez v0, :cond_4

    sget-object v0, Lc/d/b/a/e/a/w2;->F1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->i:Lc/d/b/a/e/a/ga2;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/ga2;->b:Lc/d/b/a/e/a/b82;

    .line 4
    iget-object v3, p0, Lc/d/b/a/e/a/zw;->b:Landroid/content/Context;

    iget-object v4, p0, Lc/d/b/a/e/a/zw;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    invoke-interface {v0, v3, v4, v2}, Lc/d/b/a/e/a/b82;->f(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    move-result-object v0

    move-object v5, v0

    goto :goto_0

    :cond_0
    move-object v5, v2

    :goto_0
    sget-object v0, Lc/d/b/a/e/a/w2;->f0:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v3, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v8, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v0, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/zf1;->g:Z

    if-nez v0, :cond_2

    :cond_1
    sget-object v0, Lc/d/b/a/e/a/g4;->b:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    const/4 v4, 0x0

    const/4 v6, 0x0

    iget-object v7, v3, Lc/d/b/a/e/a/wf1;->d:Ljava/util/List;

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/bl1;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    iput-boolean v8, p0, Lc/d/b/a/e/a/zw;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_3
    :try_start_1
    invoke-static {v2}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v0

    sget-object v2, Lc/d/b/a/e/a/w2;->B0:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v4, p0, Lc/d/b/a/e/a/zw;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/qs1;

    new-instance v1, Lc/d/b/a/e/a/yw;

    invoke-direct {v1, p0, v5}, Lc/d/b/a/e/a/yw;-><init>(Lc/d/b/a/e/a/zw;Ljava/lang/String;)V

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->c:Ljava/util/concurrent/Executor;

    .line 9
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v0, v3, v2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 10
    iput-boolean v8, p0, Lc/d/b/a/e/a/zw;->m:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :cond_4
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized m()V
    .locals 8

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/zw;->l:Z

    if-eqz v0, :cond_0

    new-instance v7, Ljava/util/ArrayList;

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->d:Ljava/util/List;

    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->f:Ljava/util/List;

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/bl1;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v4, v3, Lc/d/b/a/e/a/wf1;->m:Ljava/util/List;

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v4, v3, Lc/d/b/a/e/a/wf1;->f:Ljava/util/List;

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :goto_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/zw;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final y(Lc/d/b/a/e/a/mi;Ljava/lang/String;Ljava/lang/String;)V
    .locals 11

    iget-object p2, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object p3, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v1, v0, Lc/d/b/a/e/a/wf1;->h:Ljava/util/List;

    .line 1
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v3, p3, Lc/d/b/a/e/a/bl1;->g:Lc/d/b/a/b/k/b;

    invoke-interface {v3}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    :try_start_0
    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/ki;

    .line 2
    iget-object v5, v5, Lc/d/b/a/e/a/ki;->b:Ljava/lang/String;

    .line 3
    check-cast p1, Lc/d/b/a/e/a/ki;

    .line 4
    iget p1, p1, Lc/d/b/a/e/a/ki;->c:I

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v6, p3, Lc/d/b/a/e/a/bl1;->f:Lc/d/b/a/e/a/ig1;

    const-string v7, ""

    const-string v8, "fakeForAdDebugLog"

    if-nez v6, :cond_0

    move-object v6, v7

    goto :goto_0

    :cond_0
    iget-object v6, v6, Lc/d/b/a/e/a/ig1;->a:Ljava/lang/String;

    .line 6
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_1

    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v9

    if-eqz v9, :cond_1

    move-object v6, v8

    .line 7
    :cond_1
    :goto_0
    iget-object v9, p3, Lc/d/b/a/e/a/bl1;->f:Lc/d/b/a/e/a/ig1;

    if-nez v9, :cond_2

    goto :goto_1

    :cond_2
    iget-object v7, v9, Lc/d/b/a/e/a/ig1;->b:Ljava/lang/String;

    .line 8
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_3

    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v9

    if-eqz v9, :cond_3

    move-object v7, v8

    .line 9
    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v6}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "@gw_rwd_userid@"

    invoke-static {v8, v10, v9}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v7}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "@gw_rwd_custom_data@"

    invoke-static {v8, v10, v9}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v9

    const-string v10, "@gw_tmstmp@"

    invoke-static {v8, v10, v9}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v5}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "@gw_rwd_itm@"

    invoke-static {v8, v10, v9}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "@gw_rwd_amt@"

    invoke-static {v8, v9, p1}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, p3, Lc/d/b/a/e/a/bl1;->b:Ljava/lang/String;

    const-string v10, "@gw_sdkver@"

    invoke-static {v8, v10, v9}, Lc/d/b/a/e/a/bl1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, p3, Lc/d/b/a/e/a/bl1;->e:Landroid/content/Context;

    iget-boolean v10, v0, Lc/d/b/a/e/a/wf1;->Q:Z

    invoke-static {v8, v9, v10}, Lb/v/c;->q0(Ljava/lang/String;Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :catch_0
    move-exception p1

    const-string p3, "Unable to determine award type and amount."

    invoke-static {p3, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    :cond_4
    invoke-virtual {p2, v2}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    return-void
.end method

.method public final z()V
    .locals 5

    sget-object v0, Lc/d/b/a/e/a/w2;->f0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v0, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/zf1;->g:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/g4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/zw;->j:Lc/d/b/a/e/a/r3;

    .line 3
    iget-object v2, v0, Lc/d/b/a/e/a/r3;->a:Landroid/view/MotionEvent;

    .line 4
    iget-object v0, v0, Lc/d/b/a/e/a/r3;->b:Landroid/view/MotionEvent;

    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v0

    sget-object v2, Lc/d/b/a/e/a/w2;->B0:Lc/d/b/a/e/a/o2;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v4, p0, Lc/d/b/a/e/a/zw;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/qs1;

    new-instance v1, Lc/d/b/a/e/a/xw;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/xw;-><init>(Lc/d/b/a/e/a/zw;)V

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->c:Ljava/util/concurrent/Executor;

    .line 8
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v0, v3, v2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    iget-object v1, p0, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    iget-object v3, p0, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    iget-object v4, v3, Lc/d/b/a/e/a/wf1;->c:Ljava/util/List;

    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    .line 10
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 11
    iget-object v2, p0, Lc/d/b/a/e/a/zw;->b:Landroid/content/Context;

    invoke-static {v2}, Lc/d/b/a/a/v/b/g1;->f(Landroid/content/Context;)Z

    move-result v2

    const/4 v3, 0x1

    if-eq v3, v2, :cond_2

    goto :goto_1

    :cond_2
    const/4 v3, 0x2

    :goto_1
    invoke-virtual {v0, v1, v3}, Lc/d/b/a/e/a/ug1;->b(Ljava/util/List;I)V

    return-void
.end method
