.class public final synthetic Lc/d/b/a/e/a/p30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/r30;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/r30;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/p30;->b:Lc/d/b/a/e/a/r30;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/p30;->b:Lc/d/b/a/e/a/r30;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v1

    if-eqz v1, :cond_0

    :goto_0
    monitor-exit v0

    goto :goto_1

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/jt1;->k(Ljava/lang/Object;)Z

    goto :goto_0

    :goto_1
    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
