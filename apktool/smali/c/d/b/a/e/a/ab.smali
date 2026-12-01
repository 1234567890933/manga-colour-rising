.class public final Lc/d/b/a/e/a/ab;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/mb;

.field public final synthetic c:Lc/d/b/a/e/a/ha;

.field public final synthetic d:Lc/d/b/a/e/a/nb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ab;->d:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/ab;->b:Lc/d/b/a/e/a/mb;

    iput-object p3, p0, Lc/d/b/a/e/a/ab;->c:Lc/d/b/a/e/a/ha;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ab;->d:Lc/d/b/a/e/a/nb;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/ab;->b:Lc/d/b/a/e/a/mb;

    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->c()I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/ab;->b:Lc/d/b/a/e/a/mb;

    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->c()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/ab;->b:Lc/d/b/a/e/a/mb;

    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->b()V

    sget-object v1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    iget-object v2, p0, Lc/d/b/a/e/a/ab;->c:Lc/d/b/a/e/a/ha;

    .line 3
    new-instance v3, Lc/d/b/a/e/a/za;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/za;-><init>(Lc/d/b/a/e/a/ha;)V

    .line 4
    invoke-interface {v1, v3}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    const-string v1, "Could not receive loaded message in a timely manner. Rejecting."

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
