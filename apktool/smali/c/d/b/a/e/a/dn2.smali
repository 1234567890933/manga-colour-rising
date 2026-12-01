.class public final Lc/d/b/a/e/a/dn2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/fn2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fn2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 2

    iget-object p1, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    const/4 v1, 0x0

    .line 3
    iput-object v1, v0, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    .line 4
    iget-object v0, v0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 2

    iget-object p1, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->f()Landroid/os/IInterface;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ln2;

    .line 5
    iput-object v1, v0, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_1
    const-string v1, "Unable to obtain a cache service instance."

    .line 6
    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    invoke-static {v0}, Lc/d/b/a/e/a/fn2;->c(Lc/d/b/a/e/a/fn2;)V

    :cond_0
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/dn2;->a:Lc/d/b/a/e/a/fn2;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
