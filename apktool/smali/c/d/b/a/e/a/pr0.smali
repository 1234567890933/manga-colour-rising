.class public final Lc/d/b/a/e/a/pr0;
.super Lc/d/b/a/e/a/jr0;
.source ""


# instance fields
.field public g:Ljava/lang/String;

.field public h:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/a/jr0;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/pr0;->h:I

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->q:Lc/d/b/a/a/v/b/i0;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/a/v/b/i0;->a()Landroid/os/Looper;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/lh;

    invoke-direct {v1, p1, v0, p0, p0}, Lc/d/b/a/e/a/lh;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V

    iput-object v1, p0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    return-void
.end method


# virtual methods
.method public final b(Lc/d/b/a/b/b;)V
    .locals 2

    const-string p1, "Cannot connect to remote service, fallback to local instance."

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Lc/d/b/a/e/a/xr0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 5

    iget-object p1, p0, Lc/d/b/a/e/a/jr0;->b:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/jr0;->d:Z

    if-nez v0, :cond_2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/jr0;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget v1, p0, Lc/d/b/a/e/a/pr0;->h:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v1}, Lc/d/b/a/e/a/lh;->p()Lc/d/b/a/e/a/sh;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/jr0;->e:Lc/d/b/a/e/a/xh;

    new-instance v3, Lc/d/b/a/e/a/ir0;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/ir0;-><init>(Lc/d/b/a/e/a/jr0;)V

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/sh;->k1(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/wh;)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x3

    if-ne v1, v2, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v1}, Lc/d/b/a/e/a/lh;->p()Lc/d/b/a/e/a/sh;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/pr0;->g:Ljava/lang/String;

    new-instance v3, Lc/d/b/a/e/a/ir0;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/ir0;-><init>(Lc/d/b/a/e/a/jr0;)V

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/sh;->A2(Ljava/lang/String;Lc/d/b/a/e/a/wh;)V

    goto :goto_1

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/xr0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    .line 1
    :try_start_2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v3, "RemoteUrlAndCacheKeyClientTask.onConnected"

    .line 2
    iget-object v4, v2, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v2, v2, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v4, v2}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v2

    invoke-interface {v2, v1, v3}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 3
    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/xr0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    :goto_0
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_2

    :catch_0
    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/xr0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    goto :goto_0

    :cond_2
    :goto_1
    monitor-exit p1

    return-void

    :goto_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0
.end method
