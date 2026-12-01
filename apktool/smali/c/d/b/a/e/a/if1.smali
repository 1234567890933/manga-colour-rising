.class public final Lc/d/b/a/e/a/if1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/mj0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/c31;

.field public final synthetic b:Lc/d/b/a/e/a/jf1;

.field public final synthetic c:Lc/d/b/a/e/a/kf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kf1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/jf1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    iput-object p2, p0, Lc/d/b/a/e/a/if1;->a:Lc/d/b/a/e/a/c31;

    iput-object p3, p0, Lc/d/b/a/e/a/if1;->b:Lc/d/b/a/e/a/jf1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/kf1;->e:Lc/d/b/a/e/a/pd1;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/e/a/pd1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pj0;

    if-nez v0, :cond_0

    const/4 v1, 0x0

    invoke-static {p1, v1}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/pj0;->b()Lc/d/b/a/e/a/b20;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/b20;->l:Lc/d/b/a/e/a/mv0;

    invoke-static {p1, v1}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v1

    .line 4
    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    monitor-enter v2

    if-eqz v0, :cond_1

    :try_start_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/pj0;->a()Lc/d/b/a/e/a/t40;

    move-result-object v0

    .line 5
    new-instance v3, Lc/d/b/a/e/a/s40;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/s40;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/kf1;->b:Ljava/util/concurrent/Executor;

    .line 8
    new-instance v3, Lc/d/b/a/e/a/hf1;

    invoke-direct {v3, p0, v1}, Lc/d/b/a/e/a/hf1;-><init>(Lc/d/b/a/e/a/if1;Lc/d/b/a/e/a/xr2;)V

    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    .line 9
    iget-object v0, v0, Lc/d/b/a/e/a/kf1;->d:Lc/d/b/a/e/a/bf1;

    .line 10
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/bf1;->Q(Lc/d/b/a/e/a/xr2;)V

    iget-object v0, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    iget-object v3, p0, Lc/d/b/a/e/a/if1;->b:Lc/d/b/a/e/a/jf1;

    .line 11
    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/kf1;->c(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/dv;

    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lc/d/b/a/e/a/dv;->e()Lc/d/b/a/e/a/pj0;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/pj0;->b()Lc/d/b/a/e/a/b20;

    move-result-object v0

    .line 13
    iget-object v0, v0, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    .line 14
    sget-object v3, Lc/d/b/a/e/a/k80;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 15
    :goto_1
    iget v0, v1, Lc/d/b/a/e/a/xr2;->b:I

    const-string v1, "RewardedAdLoader.onFailure"

    invoke-static {v0, p1, v1}, Lc/d/b/a/e/a/hu0;->c(ILjava/lang/Throwable;Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/if1;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {p1}, Lc/d/b/a/e/a/c31;->zza()V

    monitor-exit v2

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/mj0;

    iget-object v0, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    monitor-enter v0

    .line 1
    :try_start_0
    iget-object v1, p1, Lc/d/b/a/e/a/x00;->g:Lc/d/b/a/e/a/p70;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/p70;->b:Lc/d/b/a/e/a/n70;

    .line 3
    iget-object v2, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    .line 4
    iget-object v2, v2, Lc/d/b/a/e/a/kf1;->d:Lc/d/b/a/e/a/bf1;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/n70;->a:Lc/d/b/a/e/a/p70;

    .line 6
    iput-object v2, v1, Lc/d/b/a/e/a/p70;->f:Lc/d/b/a/e/a/bf1;

    .line 7
    iget-object v1, p0, Lc/d/b/a/e/a/if1;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/c31;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    .line 8
    iget-object v1, p1, Lc/d/b/a/e/a/kf1;->b:Ljava/util/concurrent/Executor;

    .line 9
    iget-object p1, p1, Lc/d/b/a/e/a/kf1;->d:Lc/d/b/a/e/a/bf1;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    new-instance v2, Lc/d/b/a/e/a/gf1;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/gf1;-><init>(Lc/d/b/a/e/a/bf1;)V

    .line 12
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    iget-object p1, p0, Lc/d/b/a/e/a/if1;->c:Lc/d/b/a/e/a/kf1;

    .line 13
    iget-object p1, p1, Lc/d/b/a/e/a/kf1;->d:Lc/d/b/a/e/a/bf1;

    .line 14
    invoke-virtual {p1}, Lc/d/b/a/e/a/bf1;->n()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
