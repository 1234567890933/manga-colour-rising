.class public final synthetic Lc/d/b/a/e/a/bs0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gs0;


# instance fields
.field public final a:Lc/d/b/a/e/a/pr0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pr0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bs0;->a:Lc/d/b/a/e/a/pr0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/bs0;->a:Lc/d/b/a/e/a/pr0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/jr0;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget v2, v0, Lc/d/b/a/e/a/pr0;->h:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eq v2, v3, :cond_0

    if-eq v2, v4, :cond_0

    new-instance p1, Lc/d/b/a/e/a/xr0;

    invoke-direct {p1, v4}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    .line 2
    new-instance v0, Lc/d/b/a/e/a/xs1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    .line 3
    :goto_0
    monitor-exit v1

    goto :goto_1

    :cond_0
    iget-boolean v2, v0, Lc/d/b/a/e/a/jr0;->c:Z

    if-eqz v2, :cond_1

    iget-object v0, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    goto :goto_0

    :cond_1
    iput v4, v0, Lc/d/b/a/e/a/pr0;->h:I

    iput-boolean v3, v0, Lc/d/b/a/e/a/jr0;->c:Z

    iput-object p1, v0, Lc/d/b/a/e/a/jr0;->e:Lc/d/b/a/e/a/xh;

    iget-object p1, v0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {p1}, Lc/d/b/a/b/i/b;->a()V

    iget-object p1, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/nr0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/nr0;-><init>(Lc/d/b/a/e/a/pr0;)V

    sget-object v3, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 4
    iget-object p1, p1, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {p1, v2, v3}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    goto :goto_0

    :goto_1
    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
