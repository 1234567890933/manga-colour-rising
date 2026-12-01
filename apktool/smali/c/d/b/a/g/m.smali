.class public final Lc/d/b/a/g/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/g/f;

.field public final synthetic c:Lc/d/b/a/g/n;


# direct methods
.method public constructor <init>(Lc/d/b/a/g/n;Lc/d/b/a/g/f;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/g/m;->c:Lc/d/b/a/g/n;

    iput-object p2, p0, Lc/d/b/a/g/m;->b:Lc/d/b/a/g/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/g/m;->c:Lc/d/b/a/g/n;

    .line 1
    iget-object v0, v0, Lc/d/b/a/g/n;->b:Ljava/lang/Object;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/g/m;->c:Lc/d/b/a/g/n;

    .line 3
    iget-object v1, v1, Lc/d/b/a/g/n;->c:Lc/d/b/a/g/c;

    if-eqz v1, :cond_0

    .line 4
    iget-object v2, p0, Lc/d/b/a/g/m;->b:Lc/d/b/a/g/f;

    invoke-virtual {v2}, Lc/d/b/a/g/f;->a()Ljava/lang/Exception;

    move-result-object v2

    invoke-interface {v1, v2}, Lc/d/b/a/g/c;->a(Ljava/lang/Exception;)V

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
