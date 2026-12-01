.class public final Lc/d/b/a/e/a/uo0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public final d:J

.field public final e:Lc/d/b/a/e/a/dn;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/dn<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Landroid/content/Context;

.field public final g:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lc/d/b/a/e/a/uk0;

.field public final i:Ljava/util/concurrent/Executor;

.field public final j:Ljava/util/concurrent/Executor;

.field public final k:Ljava/util/concurrent/ScheduledExecutorService;

.field public final l:Lc/d/b/a/e/a/gn0;

.field public final m:Lc/d/b/a/e/a/tm;

.field public final n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/m9;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Lc/d/b/a/e/a/v90;

.field public p:Z


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Landroid/content/Context;Ljava/lang/ref/WeakReference;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/uk0;Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/e/a/gn0;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/v90;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Landroid/content/Context;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/uk0;",
            "Ljava/util/concurrent/ScheduledExecutorService;",
            "Lc/d/b/a/e/a/gn0;",
            "Lc/d/b/a/e/a/tm;",
            "Lc/d/b/a/e/a/v90;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/uo0;->a:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/uo0;->b:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/uo0;->c:Z

    new-instance v1, Lc/d/b/a/e/a/dn;

    invoke-direct {v1}, Lc/d/b/a/e/a/dn;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/uo0;->e:Lc/d/b/a/e/a/dn;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    const/4 v2, 0x1

    iput-boolean v2, p0, Lc/d/b/a/e/a/uo0;->p:Z

    iput-object p5, p0, Lc/d/b/a/e/a/uo0;->h:Lc/d/b/a/e/a/uk0;

    iput-object p2, p0, Lc/d/b/a/e/a/uo0;->f:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/uo0;->g:Ljava/lang/ref/WeakReference;

    iput-object p4, p0, Lc/d/b/a/e/a/uo0;->i:Ljava/util/concurrent/Executor;

    iput-object p6, p0, Lc/d/b/a/e/a/uo0;->k:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p1, p0, Lc/d/b/a/e/a/uo0;->j:Ljava/util/concurrent/Executor;

    iput-object p7, p0, Lc/d/b/a/e/a/uo0;->l:Lc/d/b/a/e/a/gn0;

    iput-object p8, p0, Lc/d/b/a/e/a/uo0;->m:Lc/d/b/a/e/a/tm;

    iput-object p9, p0, Lc/d/b/a/e/a/uo0;->o:Lc/d/b/a/e/a/v90;

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {p1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide p1

    iput-wide p1, p0, Lc/d/b/a/e/a/uo0;->d:J

    .line 3
    new-instance p1, Lc/d/b/a/e/a/m9;

    const-string p2, "com.google.android.gms.ads.MobileAds"

    const-string p3, ""

    invoke-direct {p1, p2, v0, v0, p3}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-virtual {v1, p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static c(Lc/d/b/a/e/a/uo0;Ljava/lang/String;ZLjava/lang/String;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v0, Lc/d/b/a/e/a/m9;

    invoke-direct {v0, p1, p2, p4, p3}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    sget-object v0, Lc/d/b/a/e/a/k4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/uo0;->m:Lc/d/b/a/e/a/tm;

    iget v0, v0, Lc/d/b/a/e/a/tm;->d:I

    sget-object v2, Lc/d/b/a/e/a/w2;->a1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-lt v0, v2, :cond_3

    iget-boolean v0, p0, Lc/d/b/a/e/a/uo0;->p:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/uo0;->a:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/uo0;->a:Z

    if-eqz v0, :cond_2

    monitor-exit p0

    return-void

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/uo0;->l:Lc/d/b/a/e/a/gn0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/gn0;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/uo0;->o:Lc/d/b/a/e/a/v90;

    .line 3
    sget-object v2, Lc/d/b/a/e/a/t90;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/uo0;->e:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/jo0;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/jo0;-><init>(Lc/d/b/a/e/a/uo0;)V

    iget-object v4, p0, Lc/d/b/a/e/a/uo0;->i:Ljava/util/concurrent/Executor;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, v2, v4}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 6
    iput-boolean v1, p0, Lc/d/b/a/e/a/uo0;->a:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/uo0;->d()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/uo0;->k:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v2, Lc/d/b/a/e/a/lo0;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/lo0;-><init>(Lc/d/b/a/e/a/uo0;)V

    sget-object v4, Lc/d/b/a/e/a/w2;->c1:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v1, v2, v3, v4, v5}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    new-instance v1, Lc/d/b/a/e/a/ro0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/ro0;-><init>(Lc/d/b/a/e/a/uo0;)V

    iget-object v2, p0, Lc/d/b/a/e/a/uo0;->i:Ljava/util/concurrent/Executor;

    .line 9
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v0, v3, v2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 10
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_3
    :goto_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/uo0;->a:Z

    if-nez v0, :cond_4

    const-string v0, "com.google.android.gms.ads.MobileAds"

    const-string v2, ""

    const/4 v3, 0x0

    .line 11
    iget-object v4, p0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v5, Lc/d/b/a/e/a/m9;

    invoke-direct {v5, v0, v1, v3, v2}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {v4, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object v0, p0, Lc/d/b/a/e/a/uo0;->e:Lc/d/b/a/e/a/dn;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/uo0;->a:Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/uo0;->b:Z

    :cond_4
    return-void
.end method

.method public final b()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/m9;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/m9;

    new-instance v4, Lc/d/b/a/e/a/m9;

    iget-boolean v5, v3, Lc/d/b/a/e/a/m9;->c:Z

    iget v6, v3, Lc/d/b/a/e/a/m9;->d:I

    iget-object v3, v3, Lc/d/b/a/e/a/m9;->e:Ljava/lang/String;

    invoke-direct {v4, v2, v5, v6, v3}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final declared-synchronized d()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lc/d/b/a/a/v/b/y0;

    :try_start_1
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/y0;->p()Lc/d/b/a/e/a/wl;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/wl;->e:Ljava/lang/String;

    .line 4
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :cond_0
    :try_start_2
    new-instance v1, Lc/d/b/a/e/a/dn;

    invoke-direct {v1}, Lc/d/b/a/e/a/dn;-><init>()V

    .line 5
    iget-object v0, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 6
    invoke-virtual {v0}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/ko0;

    invoke-direct {v2, p0, v1}, Lc/d/b/a/e/a/ko0;-><init>(Lc/d/b/a/e/a/uo0;Lc/d/b/a/e/a/dn;)V

    check-cast v0, Lc/d/b/a/a/v/b/y0;

    .line 7
    iget-object v0, v0, Lc/d/b/a/a/v/b/y0;->c:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 8
    monitor-exit p0

    return-object v1

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final e(Ljava/lang/String;ZLjava/lang/String;I)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v1, Lc/d/b/a/e/a/m9;

    invoke-direct {v1, p1, p2, p4, p3}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
