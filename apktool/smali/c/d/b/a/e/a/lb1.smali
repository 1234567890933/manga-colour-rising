.class public abstract Lc/d/b/a/e/a/lb1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/d31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AppOpenAd:",
        "Lc/d/b/a/e/a/x00;",
        "AppOpenRequestComponent::",
        "Lc/d/b/a/e/a/iy<",
        "TAppOpenAd;>;AppOpenRequestComponentBuilder::",
        "Lc/d/b/a/e/a/a40<",
        "TAppOpenRequestComponent;>;>",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/d31<",
        "TAppOpenAd;>;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/ct;

.field public final d:Lc/d/b/a/e/a/yb1;

.field public final e:Lc/d/b/a/e/a/pd1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/pd1<",
            "TAppOpenRequestComponent;TAppOpenAd;>;"
        }
    .end annotation
.end field

.field public final f:Landroid/view/ViewGroup;

.field public final g:Lc/d/b/a/e/a/lg1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public h:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "TAppOpenAd;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/yb1;Lc/d/b/a/e/a/lg1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/ct;",
            "Lc/d/b/a/e/a/pd1<",
            "TAppOpenRequestComponent;TAppOpenAd;>;",
            "Lc/d/b/a/e/a/yb1;",
            "Lc/d/b/a/e/a/lg1;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lb1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/lb1;->c:Lc/d/b/a/e/a/ct;

    iput-object p4, p0, Lc/d/b/a/e/a/lb1;->e:Lc/d/b/a/e/a/pd1;

    iput-object p5, p0, Lc/d/b/a/e/a/lb1;->d:Lc/d/b/a/e/a/yb1;

    iput-object p6, p0, Lc/d/b/a/e/a/lb1;->g:Lc/d/b/a/e/a/lg1;

    new-instance p2, Landroid/widget/FrameLayout;

    invoke-direct {p2, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lc/d/b/a/e/a/lb1;->f:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/lb1;->h:Lc/d/b/a/e/a/ct1;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final declared-synchronized b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/b31;",
            "Lc/d/b/a/e/a/c31<",
            "-TAppOpenAd;>;)Z"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    monitor-enter p0

    :try_start_0
    const-string v3, "loadAd must be called on the main UI thread."

    invoke-static {v3}, Lb/v/c;->e(Ljava/lang/String;)V

    const/4 v3, 0x0

    if-nez v2, :cond_0

    const-string v0, "Ad unit ID should not be null for app open ad."

    invoke-static {v0}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object v0, v1, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/e/a/gb1;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/gb1;-><init>(Lc/d/b/a/e/a/lb1;)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v3

    :cond_0
    :try_start_1
    iget-object v4, v1, Lc/d/b/a/e/a/lb1;->h:Lc/d/b/a/e/a/ct1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v4, :cond_1

    monitor-exit p0

    return v3

    :cond_1
    :try_start_2
    iget-object v3, v1, Lc/d/b/a/e/a/lb1;->a:Landroid/content/Context;

    iget-boolean v4, v0, Lc/d/b/a/e/a/ds2;->g:Z

    invoke-static {v3, v4}, Lc/d/b/a/e/a/hu0;->i(Landroid/content/Context;Z)V

    sget-object v3, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    iget-boolean v3, v0, Lc/d/b/a/e/a/ds2;->g:Z

    if-eqz v3, :cond_2

    iget-object v3, v1, Lc/d/b/a/e/a/lb1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {v3}, Lc/d/b/a/e/a/ct;->z()Lc/d/b/a/e/a/kp0;

    move-result-object v3

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/kp0;->b(Z)V

    :cond_2
    iget-object v3, v1, Lc/d/b/a/e/a/lb1;->g:Lc/d/b/a/e/a/lg1;

    .line 3
    iput-object v2, v3, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 4
    new-instance v2, Lc/d/b/a/e/a/hs2;

    const-string v6, "interstitial_mb"

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v5, v2

    invoke-direct/range {v5 .. v20}, Lc/d/b/a/e/a/hs2;-><init>(Ljava/lang/String;IIZII[Lc/d/b/a/e/a/hs2;ZZZZZZZZ)V

    .line 5
    iput-object v2, v3, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 6
    iput-object v0, v3, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 7
    invoke-virtual {v3}, Lc/d/b/a/e/a/lg1;->a()Lc/d/b/a/e/a/mg1;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/kb1;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/kb1;-><init>(Lc/d/b/a/e/a/jb1;)V

    iput-object v0, v2, Lc/d/b/a/e/a/kb1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v1, Lc/d/b/a/e/a/lb1;->e:Lc/d/b/a/e/a/pd1;

    new-instance v5, Lc/d/b/a/e/a/qd1;

    invoke-direct {v5, v2, v3}, Lc/d/b/a/e/a/qd1;-><init>(Lc/d/b/a/e/a/nd1;Lc/d/b/a/e/a/xh;)V

    new-instance v3, Lc/d/b/a/e/a/hb1;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/hb1;-><init>(Lc/d/b/a/e/a/lb1;)V

    invoke-interface {v0, v5, v3}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    iput-object v0, v1, Lc/d/b/a/e/a/lb1;->h:Lc/d/b/a/e/a/ct1;

    new-instance v3, Lc/d/b/a/e/a/jb1;

    move-object/from16 v5, p4

    invoke-direct {v3, v1, v5, v2}, Lc/d/b/a/e/a/jb1;-><init>(Lc/d/b/a/e/a/lb1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/kb1;)V

    iget-object v2, v1, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    .line 8
    new-instance v5, Lc/d/b/a/e/a/vs1;

    invoke-direct {v5, v0, v3}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v0, v5, v2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 9
    monitor-exit p0

    return v4

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public abstract c(Lc/d/b/a/e/a/vy;Lc/d/b/a/e/a/d40;Lc/d/b/a/e/a/s80;)Lc/d/b/a/e/a/a40;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/vy;",
            "Lc/d/b/a/e/a/d40;",
            "Lc/d/b/a/e/a/s80;",
            ")TAppOpenRequestComponentBuilder;"
        }
    .end annotation
.end method

.method public final declared-synchronized d(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/nd1;",
            ")TAppOpenRequestComponentBuilder;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    check-cast p1, Lc/d/b/a/e/a/kb1;

    sget-object v0, Lc/d/b/a/e/a/w2;->G4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/vy;

    iget-object v1, p0, Lc/d/b/a/e/a/lb1;->f:Landroid/view/ViewGroup;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    new-instance v1, Lc/d/b/a/e/a/c40;

    invoke-direct {v1}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v2, p0, Lc/d/b/a/e/a/lb1;->a:Landroid/content/Context;

    .line 3
    iput-object v2, v1, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 4
    iget-object p1, p1, Lc/d/b/a/e/a/kb1;->a:Lc/d/b/a/e/a/mg1;

    .line 5
    iput-object p1, v1, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 6
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, v1}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 7
    new-instance v1, Lc/d/b/a/e/a/r80;

    invoke-direct {v1}, Lc/d/b/a/e/a/r80;-><init>()V

    .line 8
    new-instance v2, Lc/d/b/a/e/a/s80;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 9
    invoke-virtual {p0, v0, p1, v2}, Lc/d/b/a/e/a/lb1;->c(Lc/d/b/a/e/a/vy;Lc/d/b/a/e/a/d40;Lc/d/b/a/e/a/s80;)Lc/d/b/a/e/a/a40;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/lb1;->d:Lc/d/b/a/e/a/yb1;

    .line 10
    new-instance v1, Lc/d/b/a/e/a/yb1;

    iget-object v2, v0, Lc/d/b/a/e/a/yb1;->b:Lc/d/b/a/e/a/nh1;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/yb1;-><init>(Lc/d/b/a/e/a/nh1;)V

    iput-object v0, v1, Lc/d/b/a/e/a/yb1;->i:Lc/d/b/a/e/a/yb1;

    .line 11
    new-instance v0, Lc/d/b/a/e/a/r80;

    invoke-direct {v0}, Lc/d/b/a/e/a/r80;-><init>()V

    iget-object v2, p0, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    .line 12
    iget-object v3, v0, Lc/d/b/a/e/a/r80;->h:Ljava/util/Set;

    new-instance v4, Lc/d/b/a/e/a/la0;

    invoke-direct {v4, v1, v2}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 13
    iget-object v2, p0, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    .line 14
    iget-object v3, v0, Lc/d/b/a/e/a/r80;->f:Ljava/util/Set;

    new-instance v4, Lc/d/b/a/e/a/la0;

    invoke-direct {v4, v1, v2}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v2, p0, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    .line 16
    iget-object v3, v0, Lc/d/b/a/e/a/r80;->m:Ljava/util/Set;

    new-instance v4, Lc/d/b/a/e/a/la0;

    invoke-direct {v4, v1, v2}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 17
    iget-object v2, p0, Lc/d/b/a/e/a/lb1;->b:Ljava/util/concurrent/Executor;

    .line 18
    iget-object v3, v0, Lc/d/b/a/e/a/r80;->l:Ljava/util/Set;

    new-instance v4, Lc/d/b/a/e/a/la0;

    invoke-direct {v4, v1, v2}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 19
    iput-object v1, v0, Lc/d/b/a/e/a/r80;->n:Lc/d/b/a/e/a/md1;

    .line 20
    new-instance v1, Lc/d/b/a/e/a/vy;

    iget-object v2, p0, Lc/d/b/a/e/a/lb1;->f:Landroid/view/ViewGroup;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    new-instance v2, Lc/d/b/a/e/a/c40;

    invoke-direct {v2}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v3, p0, Lc/d/b/a/e/a/lb1;->a:Landroid/content/Context;

    .line 21
    iput-object v3, v2, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 22
    iget-object p1, p1, Lc/d/b/a/e/a/kb1;->a:Lc/d/b/a/e/a/mg1;

    .line 23
    iput-object p1, v2, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 24
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, v2}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 25
    new-instance v2, Lc/d/b/a/e/a/s80;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 26
    invoke-virtual {p0, v1, p1, v2}, Lc/d/b/a/e/a/lb1;->c(Lc/d/b/a/e/a/vy;Lc/d/b/a/e/a/d40;Lc/d/b/a/e/a/s80;)Lc/d/b/a/e/a/a40;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
