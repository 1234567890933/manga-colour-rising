.class public final Lc/d/b/a/e/a/ai2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ei2;
.implements Lc/d/b/a/e/a/di2;


# instance fields
.field public final b:Landroid/net/Uri;

.field public final c:Lc/d/b/a/e/a/ij2;

.field public final d:Lc/d/b/a/e/a/kf2;

.field public final e:I

.field public final f:Landroid/os/Handler;

.field public final g:Lc/d/b/a/e/a/zh2;

.field public final h:Lc/d/b/a/e/a/vd2;

.field public final i:I

.field public j:Lc/d/b/a/e/a/di2;

.field public k:Lc/d/b/a/e/a/xd2;

.field public l:Z


# direct methods
.method public constructor <init>(Landroid/net/Uri;Lc/d/b/a/e/a/ij2;Lc/d/b/a/e/a/kf2;ILandroid/os/Handler;Lc/d/b/a/e/a/zh2;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ai2;->b:Landroid/net/Uri;

    iput-object p2, p0, Lc/d/b/a/e/a/ai2;->c:Lc/d/b/a/e/a/ij2;

    iput-object p3, p0, Lc/d/b/a/e/a/ai2;->d:Lc/d/b/a/e/a/kf2;

    iput p4, p0, Lc/d/b/a/e/a/ai2;->e:I

    iput-object p5, p0, Lc/d/b/a/e/a/ai2;->f:Landroid/os/Handler;

    iput-object p6, p0, Lc/d/b/a/e/a/ai2;->g:Lc/d/b/a/e/a/zh2;

    iput p7, p0, Lc/d/b/a/e/a/ai2;->i:I

    new-instance p1, Lc/d/b/a/e/a/vd2;

    invoke-direct {p1}, Lc/d/b/a/e/a/vd2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ai2;->h:Lc/d/b/a/e/a/vd2;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/ci2;)V
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/yh2;

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/yh2;->j:Lc/d/b/a/e/a/wh2;

    iget-object v1, p1, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    new-instance v2, Lc/d/b/a/e/a/th2;

    invoke-direct {v2, p1, v0}, Lc/d/b/a/e/a/th2;-><init>(Lc/d/b/a/e/a/yh2;Lc/d/b/a/e/a/wh2;)V

    .line 2
    iget-object v0, v1, Lc/d/b/a/e/a/uj2;->b:Lc/d/b/a/e/a/sj2;

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/sj2;->b(Z)V

    :cond_0
    iget-object v0, v1, Lc/d/b/a/e/a/uj2;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    iget-object v0, v1, Lc/d/b/a/e/a/uj2;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 3
    iget-object v0, p1, Lc/d/b/a/e/a/yh2;->n:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iput-boolean v3, p1, Lc/d/b/a/e/a/yh2;->G:Z

    return-void
.end method

.method public final c(ILc/d/b/a/e/a/mj2;)Lc/d/b/a/e/a/ci2;
    .locals 10

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->Y(Z)V

    new-instance p1, Lc/d/b/a/e/a/yh2;

    iget-object v1, p0, Lc/d/b/a/e/a/ai2;->b:Landroid/net/Uri;

    iget-object v0, p0, Lc/d/b/a/e/a/ai2;->c:Lc/d/b/a/e/a/ij2;

    invoke-interface {v0}, Lc/d/b/a/e/a/ij2;->zza()Lc/d/b/a/e/a/jj2;

    move-result-object v2

    iget-object v0, p0, Lc/d/b/a/e/a/ai2;->d:Lc/d/b/a/e/a/kf2;

    invoke-interface {v0}, Lc/d/b/a/e/a/kf2;->zza()[Lc/d/b/a/e/a/jf2;

    move-result-object v3

    iget v4, p0, Lc/d/b/a/e/a/ai2;->e:I

    iget-object v5, p0, Lc/d/b/a/e/a/ai2;->f:Landroid/os/Handler;

    iget-object v6, p0, Lc/d/b/a/e/a/ai2;->g:Lc/d/b/a/e/a/zh2;

    iget v9, p0, Lc/d/b/a/e/a/ai2;->i:I

    move-object v0, p1

    move-object v7, p0

    move-object v8, p2

    invoke-direct/range {v0 .. v9}, Lc/d/b/a/e/a/yh2;-><init>(Landroid/net/Uri;Lc/d/b/a/e/a/jj2;[Lc/d/b/a/e/a/jf2;ILandroid/os/Handler;Lc/d/b/a/e/a/zh2;Lc/d/b/a/e/a/di2;Lc/d/b/a/e/a/mj2;I)V

    return-object p1
.end method

.method public final d(Lc/d/b/a/e/a/gd2;ZLc/d/b/a/e/a/di2;)V
    .locals 2

    iput-object p3, p0, Lc/d/b/a/e/a/ai2;->j:Lc/d/b/a/e/a/di2;

    new-instance p1, Lc/d/b/a/e/a/pi2;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {p1, v0, v1}, Lc/d/b/a/e/a/pi2;-><init>(J)V

    iput-object p1, p0, Lc/d/b/a/e/a/ai2;->k:Lc/d/b/a/e/a/xd2;

    const/4 p2, 0x0

    invoke-interface {p3, p1, p2}, Lc/d/b/a/e/a/di2;->f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V

    return-void
.end method

.method public final e()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/ai2;->j:Lc/d/b/a/e/a/di2;

    return-void
.end method

.method public final f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V
    .locals 5

    iget-object p2, p0, Lc/d/b/a/e/a/ai2;->h:Lc/d/b/a/e/a/vd2;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p2, v0}, Lc/d/b/a/e/a/xd2;->d(ILc/d/b/a/e/a/vd2;Z)Lc/d/b/a/e/a/vd2;

    iget-wide v1, p2, Lc/d/b/a/e/a/vd2;->c:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, v1, v3

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    :cond_0
    iget-boolean p2, p0, Lc/d/b/a/e/a/ai2;->l:Z

    if-eqz p2, :cond_1

    if-nez v0, :cond_1

    return-void

    :cond_1
    iput-object p1, p0, Lc/d/b/a/e/a/ai2;->k:Lc/d/b/a/e/a/xd2;

    iput-boolean v0, p0, Lc/d/b/a/e/a/ai2;->l:Z

    iget-object p2, p0, Lc/d/b/a/e/a/ai2;->j:Lc/d/b/a/e/a/di2;

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0}, Lc/d/b/a/e/a/di2;->f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V

    return-void
.end method
