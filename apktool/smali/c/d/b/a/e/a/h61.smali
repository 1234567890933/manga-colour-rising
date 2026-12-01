.class public final synthetic Lc/d/b/a/e/a/h61;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/i61;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/i61;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/h61;->a:Lc/d/b/a/e/a/i61;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/h61;->a:Lc/d/b/a/e/a/i61;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/j61;

    iget-object v0, v0, Lc/d/b/a/e/a/i61;->b:Lc/d/b/a/e/a/kp0;

    .line 2
    monitor-enter v0

    :try_start_0
    sget-object v2, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-boolean v2, v0, Lc/d/b/a/e/a/kp0;->k:Z

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v2, v0, Lc/d/b/a/e/a/kp0;->i:J

    .line 5
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 6
    invoke-interface {v4}, Lc/d/b/a/b/k/b;->b()J

    move-result-wide v4

    const-wide/16 v6, 0x3e8

    div-long/2addr v4, v6

    cmp-long v2, v2, v4

    if-gez v2, :cond_1

    const-string v2, "{}"

    iput-object v2, v0, Lc/d/b/a/e/a/kp0;->h:Ljava/lang/String;

    goto :goto_0

    :cond_1
    iget-object v2, v0, Lc/d/b/a/e/a/kp0;->h:Ljava/lang/String;

    const-string v3, "{}"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    iget-object v2, v0, Lc/d/b/a/e/a/kp0;->h:Ljava/lang/String;

    goto :goto_1

    :cond_3
    :goto_0
    const-string v2, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit v0

    .line 7
    invoke-direct {v1, v2}, Lc/d/b/a/e/a/j61;-><init>(Ljava/lang/String;)V

    return-object v1

    :catchall_0
    move-exception v1

    .line 8
    monitor-exit v0

    throw v1
.end method
