.class public final Lc/d/b/a/e/a/fc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/c31<",
        "Lc/d/b/a/e/a/ry;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/gc1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gc1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 5

    check-cast p1, Lc/d/b/a/e/a/ry;

    iget-object v0, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    iget-object v1, v1, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/ry;->b()V

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    iput-object p1, v1, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    .line 1
    iget-object v2, p1, Lc/d/b/a/e/a/ry;->i:Lc/d/b/a/e/a/ir;

    if-eqz v2, :cond_1

    invoke-interface {v2, v1}, Lc/d/b/a/e/a/ir;->V(Lc/d/b/a/e/a/sm2;)V

    .line 2
    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/gc1;->g:Lc/d/b/a/e/a/yb1;

    .line 4
    new-instance v2, Lc/d/b/a/e/a/sy;

    iget-object v3, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    .line 5
    iget-object v4, v3, Lc/d/b/a/e/a/gc1;->g:Lc/d/b/a/e/a/yb1;

    .line 6
    invoke-direct {v2, p1, v3, v4}, Lc/d/b/a/e/a/sy;-><init>(Lc/d/b/a/e/a/ry;Lc/d/b/a/e/a/t;Lc/d/b/a/e/a/yb1;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/yb1;->b(Lc/d/b/a/e/a/vm2;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/x00;->a()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final zza()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/fc1;->a:Lc/d/b/a/e/a/gc1;

    const/4 v2, 0x0

    iput-object v2, v1, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
