.class public final Lc/d/b/a/g/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/g/f;

.field public final synthetic c:Lc/d/b/a/g/i;


# direct methods
.method public constructor <init>(Lc/d/b/a/g/i;Lc/d/b/a/g/f;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    iput-object p2, p0, Lc/d/b/a/g/j;->b:Lc/d/b/a/g/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/g/j;->b:Lc/d/b/a/g/f;

    check-cast v0, Lc/d/b/a/g/t;

    .line 1
    iget-boolean v0, v0, Lc/d/b/a/g/t;->d:Z

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    .line 3
    iget-object v0, v0, Lc/d/b/a/g/i;->c:Lc/d/b/a/g/t;

    .line 4
    iget-object v1, v0, Lc/d/b/a/g/t;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, v0, Lc/d/b/a/g/t;->c:Z

    if-eqz v2, :cond_0

    monitor-exit v1

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    iput-boolean v2, v0, Lc/d/b/a/g/t;->c:Z

    iput-boolean v2, v0, Lc/d/b/a/g/t;->d:Z

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, v0, Lc/d/b/a/g/t;->b:Lc/d/b/a/g/q;

    invoke-virtual {v1, v0}, Lc/d/b/a/g/q;->a(Lc/d/b/a/g/f;)V

    :goto_0
    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    .line 5
    :cond_1
    :try_start_2
    iget-object v0, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    .line 6
    iget-object v0, v0, Lc/d/b/a/g/i;->b:Lc/d/b/a/e/a/on1;

    .line 7
    iget-object v1, p0, Lc/d/b/a/g/j;->b:Lc/d/b/a/g/f;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/on1;->a(Lc/d/b/a/g/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lc/d/b/a/g/e; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    iget-object v1, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    .line 8
    iget-object v1, v1, Lc/d/b/a/g/i;->c:Lc/d/b/a/g/t;

    .line 9
    invoke-virtual {v1, v0}, Lc/d/b/a/g/t;->e(Ljava/lang/Object;)V

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    .line 10
    iget-object v1, v1, Lc/d/b/a/g/i;->c:Lc/d/b/a/g/t;

    .line 11
    invoke-virtual {v1, v0}, Lc/d/b/a/g/t;->d(Ljava/lang/Exception;)V

    return-void

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/RuntimeException;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    instance-of v1, v1, Ljava/lang/Exception;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    .line 12
    iget-object v1, v1, Lc/d/b/a/g/i;->c:Lc/d/b/a/g/t;

    .line 13
    invoke-virtual {v0}, Ljava/lang/RuntimeException;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    check-cast v0, Ljava/lang/Exception;

    invoke-virtual {v1, v0}, Lc/d/b/a/g/t;->d(Ljava/lang/Exception;)V

    return-void

    :cond_2
    iget-object v1, p0, Lc/d/b/a/g/j;->c:Lc/d/b/a/g/i;

    .line 14
    iget-object v1, v1, Lc/d/b/a/g/i;->c:Lc/d/b/a/g/t;

    .line 15
    invoke-virtual {v1, v0}, Lc/d/b/a/g/t;->d(Ljava/lang/Exception;)V

    return-void
.end method
