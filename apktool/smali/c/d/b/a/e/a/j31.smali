.class public final Lc/d/b/a/e/a/j31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/x00;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/c31;

.field public final synthetic b:Lc/d/b/a/e/a/zc0;

.field public final synthetic c:Lc/d/b/a/e/a/k31;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/k31;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/zc0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/j31;->c:Lc/d/b/a/e/a/k31;

    iput-object p2, p0, Lc/d/b/a/e/a/j31;->a:Lc/d/b/a/e/a/c31;

    iput-object p3, p0, Lc/d/b/a/e/a/j31;->b:Lc/d/b/a/e/a/zc0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/j31;->b:Lc/d/b/a/e/a/zc0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/zc0;->a()Lc/d/b/a/e/a/b20;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/b20;->l:Lc/d/b/a/e/a/mv0;

    invoke-static {p1, v0}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/j31;->b:Lc/d/b/a/e/a/zc0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/zc0;->b()Lc/d/b/a/e/a/t40;

    move-result-object v1

    .line 3
    new-instance v2, Lc/d/b/a/e/a/s40;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/s40;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/j31;->c:Lc/d/b/a/e/a/k31;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    .line 6
    invoke-virtual {v1}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/i31;

    invoke-direct {v2, p0, v0}, Lc/d/b/a/e/a/i31;-><init>(Lc/d/b/a/e/a/j31;Lc/d/b/a/e/a/xr2;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    iget v0, v0, Lc/d/b/a/e/a/xr2;->b:I

    const-string v1, "NativeAdLoader.onFailure"

    invoke-static {v0, p1, v1}, Lc/d/b/a/e/a/hu0;->c(ILjava/lang/Throwable;Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/j31;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {p1}, Lc/d/b/a/e/a/c31;->zza()V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/x00;

    iget-object v0, p0, Lc/d/b/a/e/a/j31;->c:Lc/d/b/a/e/a/k31;

    monitor-enter v0

    .line 1
    :try_start_0
    iget-object v1, p1, Lc/d/b/a/e/a/x00;->g:Lc/d/b/a/e/a/p70;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/p70;->b:Lc/d/b/a/e/a/n70;

    .line 3
    iget-object v2, p0, Lc/d/b/a/e/a/j31;->c:Lc/d/b/a/e/a/k31;

    .line 4
    iget-object v2, v2, Lc/d/b/a/e/a/k31;->d:Lc/d/b/a/e/a/a31;

    .line 5
    iget-object v2, v2, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/n70;->a:Lc/d/b/a/e/a/p70;

    .line 7
    iput-object v2, v1, Lc/d/b/a/e/a/p70;->c:Lc/d/b/a/e/a/m21;

    .line 8
    iget-object v1, p0, Lc/d/b/a/e/a/j31;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/c31;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lc/d/b/a/e/a/j31;->c:Lc/d/b/a/e/a/k31;

    .line 9
    iget-object p1, p1, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    .line 10
    invoke-virtual {p1}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object p1

    new-instance v1, Lc/d/b/a/e/a/h31;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/h31;-><init>(Lc/d/b/a/e/a/j31;)V

    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
