.class public final synthetic Lc/d/b/a/e/a/dx;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ex;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ex;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dx;->b:Lc/d/b/a/e/a/ex;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/dx;->b:Lc/d/b/a/e/a/ex;

    iget-object v0, v0, Lc/d/b/a/e/a/ex;->a:Lc/d/b/a/e/a/fx;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/fx;->d:Lc/d/b/a/e/a/kx;

    .line 2
    monitor-enter v0

    :try_start_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/kx;->b()V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lc/d/b/a/e/a/kx;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
