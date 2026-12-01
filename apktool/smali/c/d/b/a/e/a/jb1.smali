.class public final Lc/d/b/a/e/a/jb1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/c31;

.field public final synthetic b:Lc/d/b/a/e/a/kb1;

.field public final synthetic c:Lc/d/b/a/e/a/lb1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lb1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/kb1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    iput-object p2, p0, Lc/d/b/a/e/a/jb1;->a:Lc/d/b/a/e/a/c31;

    iput-object p3, p0, Lc/d/b/a/e/a/jb1;->b:Lc/d/b/a/e/a/kb1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/lb1;->e:Lc/d/b/a/e/a/pd1;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/e/a/pd1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/iy;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-static {p1, v1}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v2

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object v2

    .line 3
    iget-object v2, v2, Lc/d/b/a/e/a/b20;->l:Lc/d/b/a/e/a/mv0;

    invoke-static {p1, v2}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v2

    .line 4
    :goto_0
    iget-object v3, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    monitor-enter v3

    :try_start_0
    iget-object v4, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    .line 5
    iput-object v1, v4, Lc/d/b/a/e/a/lb1;->h:Lc/d/b/a/e/a/ct1;

    if-eqz v0, :cond_1

    .line 6
    invoke-interface {v0}, Lc/d/b/a/e/a/iy;->a()Lc/d/b/a/e/a/t40;

    move-result-object v0

    .line 7
    new-instance v1, Lc/d/b/a/e/a/s40;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/s40;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 8
    sget-object v0, Lc/d/b/a/e/a/w2;->G4:Lc/d/b/a/e/a/o2;

    .line 9
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 10
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    .line 11
    iget-object v0, v0, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    .line 12
    new-instance v1, Lc/d/b/a/e/a/ib1;

    invoke-direct {v1, p0, v2}, Lc/d/b/a/e/a/ib1;-><init>(Lc/d/b/a/e/a/jb1;Lc/d/b/a/e/a/xr2;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_1

    .line 13
    :cond_1
    iget-object v0, v4, Lc/d/b/a/e/a/lb1;->d:Lc/d/b/a/e/a/yb1;

    .line 14
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/yb1;->Q(Lc/d/b/a/e/a/xr2;)V

    iget-object v0, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    iget-object v1, p0, Lc/d/b/a/e/a/jb1;->b:Lc/d/b/a/e/a/kb1;

    .line 15
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/lb1;->d(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object v0

    .line 16
    invoke-interface {v0}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/iy;

    invoke-interface {v0}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object v0

    .line 17
    iget-object v0, v0, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    .line 18
    sget-object v1, Lc/d/b/a/e/a/k80;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 19
    :cond_2
    :goto_1
    iget v0, v2, Lc/d/b/a/e/a/xr2;->b:I

    const-string v1, "AppOpenAdLoader.onFailure"

    invoke-static {v0, p1, v1}, Lc/d/b/a/e/a/hu0;->c(ILjava/lang/Throwable;Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/jb1;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {p1}, Lc/d/b/a/e/a/c31;->zza()V

    monitor-exit v3

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/x00;

    iget-object v0, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    const/4 v2, 0x0

    .line 1
    iput-object v2, v1, Lc/d/b/a/e/a/lb1;->h:Lc/d/b/a/e/a/ct1;

    .line 2
    sget-object v1, Lc/d/b/a/e/a/w2;->G4:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    iget-object v1, p1, Lc/d/b/a/e/a/x00;->g:Lc/d/b/a/e/a/p70;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/p70;->b:Lc/d/b/a/e/a/n70;

    .line 7
    iget-object v2, p0, Lc/d/b/a/e/a/jb1;->c:Lc/d/b/a/e/a/lb1;

    .line 8
    iget-object v2, v2, Lc/d/b/a/e/a/lb1;->d:Lc/d/b/a/e/a/yb1;

    .line 9
    iget-object v1, v1, Lc/d/b/a/e/a/n70;->a:Lc/d/b/a/e/a/p70;

    .line 10
    iput-object v2, v1, Lc/d/b/a/e/a/p70;->e:Lc/d/b/a/e/a/yb1;

    .line 11
    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/jb1;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/c31;->b(Ljava/lang/Object;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
