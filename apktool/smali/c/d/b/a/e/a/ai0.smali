.class public final Lc/d/b/a/e/a/ai0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/mg1;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/hk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mg1;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/hk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ai0;->a:Lc/d/b/a/e/a/mg1;

    iput-object p2, p0, Lc/d/b/a/e/a/ai0;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/ai0;->c:Lc/d/b/a/e/a/hk0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ir;)V
    .locals 9

    const-string v0, "/video"

    sget-object v1, Lc/d/b/a/e/a/e8;->m:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v0, "/videoMeta"

    sget-object v1, Lc/d/b/a/e/a/e8;->n:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v0, Lc/d/b/a/e/a/rq;

    invoke-direct {v0}, Lc/d/b/a/e/a/rq;-><init>()V

    const-string v1, "/precache"

    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v0, "/delayPageLoaded"

    sget-object v1, Lc/d/b/a/e/a/e8;->q:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v0, "/instrument"

    sget-object v1, Lc/d/b/a/e/a/e8;->o:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v0, "/log"

    sget-object v1, Lc/d/b/a/e/a/e8;->h:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v0, "/videoClicked"

    sget-object v1, Lc/d/b/a/e/a/e8;->i:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pr;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, v0, Lc/d/b/a/e/a/pr;->o:Z

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const-string v0, "/click"

    .line 2
    sget-object v1, Lc/d/b/a/e/a/e8;->a:Lc/d/b/a/e/a/f8;

    sget-object v1, Lc/d/b/a/e/a/q7;->a:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v0, Lc/d/b/a/e/a/w2;->L1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "/getNativeAdViewSignals"

    sget-object v1, Lc/d/b/a/e/a/e8;->t:Lc/d/b/a/e/a/f8;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ai0;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->b:Lc/d/b/a/e/a/v9;

    if-eqz v0, :cond_1

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pr;

    .line 5
    iget-object v1, v0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    iput-boolean v2, v0, Lc/d/b/a/e/a/pr;->p:Z

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 6
    new-instance v0, Lc/d/b/a/e/a/p8;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v3, v0

    invoke-direct/range {v3 .. v8}, Lc/d/b/a/e/a/p8;-><init>(Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/of;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;)V

    const-string v1, "/open"

    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 7
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    .line 8
    :cond_1
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    const/4 v1, 0x0

    check-cast v0, Lc/d/b/a/e/a/pr;

    .line 9
    iget-object v2, v0, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_3
    iput-boolean v1, v0, Lc/d/b/a/e/a/pr;->p:Z

    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 10
    :goto_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->x:Lc/d/b/a/e/a/yk;

    .line 11
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lc/d/b/a/e/a/l8;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/l8;-><init>(Landroid/content/Context;)V

    const-string v1, "/logScionEvent"

    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    :cond_2
    return-void

    :catchall_1
    move-exception p1

    .line 12
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1

    :catchall_2
    move-exception p1

    .line 13
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw p1
.end method
