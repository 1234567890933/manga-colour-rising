.class public final Lc/d/b/a/e/a/mb;
.super Lc/d/b/a/e/a/kn;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/kn<",
        "Lc/d/b/a/e/a/ha;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Ljava/lang/Object;

.field public d:Z

.field public e:I


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/b/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/v/b/t<",
            "Lc/d/b/a/e/a/ha;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/kn;-><init>()V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mb;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/mb;->d:Z

    iput p1, p0, Lc/d/b/a/e/a/mb;->e:I

    return-void
.end method


# virtual methods
.method public final d()Lc/d/b/a/e/a/hb;
    .locals 4

    new-instance v0, Lc/d/b/a/e/a/hb;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/hb;-><init>(Lc/d/b/a/e/a/mb;)V

    iget-object v1, p0, Lc/d/b/a/e/a/mb;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    new-instance v2, Lc/d/b/a/e/a/ib;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/ib;-><init>(Lc/d/b/a/e/a/hb;)V

    new-instance v3, Lc/d/b/a/e/a/jb;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/jb;-><init>(Lc/d/b/a/e/a/hb;)V

    invoke-virtual {p0, v2, v3}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    iget v2, p0, Lc/d/b/a/e/a/mb;->e:I

    const/4 v3, 0x1

    if-ltz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {v2}, Lb/v/c;->j(Z)V

    iget v2, p0, Lc/d/b/a/e/a/mb;->e:I

    add-int/2addr v2, v3

    iput v2, p0, Lc/d/b/a/e/a/mb;->e:I

    monitor-exit v1

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/mb;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/mb;->e:I

    if-lez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Lb/v/c;->j(Z)V

    const-string v1, "Releasing 1 reference for JS Engine"

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget v1, p0, Lc/d/b/a/e/a/mb;->e:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lc/d/b/a/e/a/mb;->e:I

    invoke-virtual {p0}, Lc/d/b/a/e/a/mb;->g()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final f()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/mb;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/mb;->e:I

    const/4 v2, 0x1

    if-ltz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Lb/v/c;->j(Z)V

    const-string v1, "Releasing root reference. JS Engine will be destroyed once other references are released."

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iput-boolean v2, p0, Lc/d/b/a/e/a/mb;->d:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/mb;->g()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final g()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/mb;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/mb;->e:I

    if-ltz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Lb/v/c;->j(Z)V

    iget-boolean v1, p0, Lc/d/b/a/e/a/mb;->d:Z

    if-eqz v1, :cond_1

    iget v1, p0, Lc/d/b/a/e/a/mb;->e:I

    if-nez v1, :cond_1

    const-string v1, "No reference is left (including root). Cleaning up engine."

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    new-instance v1, Lc/d/b/a/e/a/lb;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/lb;-><init>(Lc/d/b/a/e/a/mb;)V

    new-instance v2, Lc/d/b/a/e/a/gn;

    invoke-direct {v2}, Lc/d/b/a/e/a/gn;-><init>()V

    invoke-virtual {p0, v1, v2}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    goto :goto_1

    :cond_1
    const-string v1, "There are still references to the engine. Not destroying."

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    :goto_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
