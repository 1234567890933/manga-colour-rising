.class public final synthetic Lc/d/b/a/e/a/xp0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/aq0;

.field public final b:Lc/d/b/a/e/a/xh;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/aq0;Lc/d/b/a/e/a/xh;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xp0;->a:Lc/d/b/a/e/a/aq0;

    iput-object p2, p0, Lc/d/b/a/e/a/xp0;->b:Lc/d/b/a/e/a/xh;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/xp0;->a:Lc/d/b/a/e/a/aq0;

    iget-object v1, p0, Lc/d/b/a/e/a/xp0;->b:Lc/d/b/a/e/a/xh;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/aq0;->c:Lc/d/b/a/e/a/hr0;

    iget-object v2, v0, Lc/d/b/a/e/a/jr0;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-boolean v3, v0, Lc/d/b/a/e/a/jr0;->c:Z

    if-eqz v3, :cond_0

    :goto_0
    iget-object v0, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    goto :goto_1

    :cond_0
    const/4 v3, 0x1

    iput-boolean v3, v0, Lc/d/b/a/e/a/jr0;->c:Z

    iput-object v1, v0, Lc/d/b/a/e/a/jr0;->e:Lc/d/b/a/e/a/xh;

    iget-object v1, v0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->a()V

    iget-object v1, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v3, Lc/d/b/a/e/a/gr0;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/gr0;-><init>(Lc/d/b/a/e/a/hr0;)V

    sget-object v4, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v1, v3, v4}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_0

    .line 3
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v1, Lc/d/b/a/e/a/w2;->e3:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v1, v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/a/dn;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/InputStream;

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
