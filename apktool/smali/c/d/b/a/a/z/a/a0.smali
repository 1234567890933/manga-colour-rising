.class public final Lc/d/b/a/a/z/a/a0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/is1<",
        "Lc/d/b/a/e/a/xh;",
        "Lc/d/b/a/a/z/a/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Lc/d/b/a/e/a/vq0;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/vq0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/a0;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/a/z/a/a0;->b:Lc/d/b/a/e/a/vq0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 8

    check-cast p1, Lc/d/b/a/e/a/xh;

    iget-object v0, p0, Lc/d/b/a/a/z/a/a0;->b:Lc/d/b/a/e/a/vq0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p1, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    .line 2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 3
    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->d(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/xr0;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    .line 4
    new-instance v2, Lc/d/b/a/e/a/xs1;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 5
    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/vq0;->c:Lc/d/b/a/e/a/lr0;

    iget-object v3, v1, Lc/d/b/a/e/a/jr0;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-boolean v4, v1, Lc/d/b/a/e/a/jr0;->c:Z

    if-eqz v4, :cond_1

    :goto_0
    iget-object v1, v1, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    move-object v2, v1

    goto :goto_1

    :cond_1
    iput-boolean v2, v1, Lc/d/b/a/e/a/jr0;->c:Z

    iput-object p1, v1, Lc/d/b/a/e/a/jr0;->e:Lc/d/b/a/e/a/xh;

    iget-object v2, v1, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v2}, Lc/d/b/a/b/i/b;->a()V

    iget-object v2, v1, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v4, Lc/d/b/a/e/a/kr0;

    invoke-direct {v4, v1}, Lc/d/b/a/e/a/kr0;-><init>(Lc/d/b/a/e/a/lr0;)V

    sget-object v5, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 6
    iget-object v2, v2, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v2, v4, v5}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_0

    .line 7
    :goto_1
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_2
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v1

    invoke-static {v2}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v2

    sget-object v3, Lc/d/b/a/e/a/w2;->e3:Lc/d/b/a/e/a/o2;

    .line 8
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v5, v0, Lc/d/b/a/e/a/vq0;->a:Ljava/util/concurrent/ScheduledExecutorService;

    int-to-long v6, v3

    invoke-static {v2, v6, v7, v4, v5}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/qs1;

    new-instance v3, Lc/d/b/a/e/a/tq0;

    invoke-direct {v3, v0, p1, v1}, Lc/d/b/a/e/a/tq0;-><init>(Lc/d/b/a/e/a/vq0;Lc/d/b/a/e/a/xh;I)V

    const-class v1, Ljava/lang/Throwable;

    iget-object v0, v0, Lc/d/b/a/e/a/vq0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, v1, v3, v0}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    .line 10
    new-instance v1, Lc/d/b/a/a/z/a/z;

    invoke-direct {v1, p1}, Lc/d/b/a/a/z/a/z;-><init>(Lc/d/b/a/e/a/xh;)V

    iget-object p1, p0, Lc/d/b/a/a/z/a/a0;->a:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 11
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
