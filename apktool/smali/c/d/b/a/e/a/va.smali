.class public final synthetic Lc/d/b/a/e/a/va;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/nb;

.field public final c:Lc/d/b/a/e/a/mb;

.field public final d:Lc/d/b/a/e/a/ha;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/va;->b:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/va;->c:Lc/d/b/a/e/a/mb;

    iput-object p3, p0, Lc/d/b/a/e/a/va;->d:Lc/d/b/a/e/a/ha;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/va;->b:Lc/d/b/a/e/a/nb;

    iget-object v1, p0, Lc/d/b/a/e/a/va;->c:Lc/d/b/a/e/a/mb;

    iget-object v2, p0, Lc/d/b/a/e/a/va;->d:Lc/d/b/a/e/a/ha;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->c()I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->c()I

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->b()V

    sget-object v1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    .line 2
    new-instance v3, Lc/d/b/a/e/a/wa;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/wa;-><init>(Lc/d/b/a/e/a/ha;)V

    .line 3
    invoke-interface {v1, v3}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    const-string v1, "Could not receive loaded message in a timely manner. Rejecting."

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    :cond_1
    :goto_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
