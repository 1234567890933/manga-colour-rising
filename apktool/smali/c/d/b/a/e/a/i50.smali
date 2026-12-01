.class public final Lc/d/b/a/e/a/i50;
.super Lc/d/b/a/e/a/q80;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/q80<",
        "Lc/d/b/a/e/a/k50;",
        ">;"
    }
.end annotation


# instance fields
.field public c:Z


# direct methods
.method public constructor <init>(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/k50;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/q80;-><init>(Ljava/util/Set;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/i50;->c:Z

    return-void
.end method


# virtual methods
.method public final declared-synchronized zza()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/i50;->c:Z

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/h50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/i50;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
