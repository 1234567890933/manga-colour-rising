.class public final synthetic Lc/d/b/a/e/a/oj;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/tj;

.field public final c:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/tj;Landroid/graphics/Bitmap;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/oj;->b:Lc/d/b/a/e/a/tj;

    iput-object p2, p0, Lc/d/b/a/e/a/oj;->c:Landroid/graphics/Bitmap;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/oj;->b:Lc/d/b/a/e/a/tj;

    iget-object v1, p0, Lc/d/b/a/e/a/oj;->c:Landroid/graphics/Bitmap;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v2, Lc/d/b/a/e/a/x32;->c:Lc/d/b/a/e/a/x32;

    new-instance v2, Lc/d/b/a/e/a/v32;

    const/16 v3, 0x80

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/v32;-><init>(I)V

    .line 3
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    iget-object v1, v0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    invoke-static {}, Lc/d/b/a/e/a/s82;->v()Lc/d/b/a/e/a/p82;

    move-result-object v3

    invoke-virtual {v2}, Lc/d/b/a/e/a/v32;->a()Lc/d/b/a/e/a/x32;

    move-result-object v2

    .line 4
    iget-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_0

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v5, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/s82;

    invoke-static {v5, v2}, Lc/d/b/a/e/a/s82;->z(Lc/d/b/a/e/a/s82;Lc/d/b/a/e/a/x32;)V

    .line 5
    iget-boolean v2, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_1

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v2, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/s82;

    invoke-static {v2}, Lc/d/b/a/e/a/s82;->y(Lc/d/b/a/e/a/s82;)V

    .line 6
    sget-object v2, Lc/d/b/a/e/a/r82;->d:Lc/d/b/a/e/a/r82;

    .line 7
    iget-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_2

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v5, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/s82;

    invoke-static {v5, v2}, Lc/d/b/a/e/a/s82;->x(Lc/d/b/a/e/a/s82;Lc/d/b/a/e/a/r82;)V

    .line 8
    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/s82;

    .line 9
    iget-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/c92;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/c92;->I(Lc/d/b/a/e/a/c92;Lc/d/b/a/e/a/s82;)V

    .line 10
    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
