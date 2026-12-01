.class public final Lc/d/b/a/e/d/g$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic b:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v1, Lc/d/b/a/e/d/e0;

    invoke-direct {v1, p0, p2, p1}, Lc/d/b/a/e/d/e0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/os/Bundle;Landroid/app/Activity;)V

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v1, Lc/d/b/a/e/d/j0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/d/j0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;)V

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v1, Lc/d/b/a/e/d/f0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/d/f0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;)V

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v1, Lc/d/b/a/e/d/g0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/d/g0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;)V

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 3

    new-instance v0, Lc/d/b/a/e/d/ec;

    invoke-direct {v0}, Lc/d/b/a/e/d/ec;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v2, Lc/d/b/a/e/d/h0;

    invoke-direct {v2, p0, p1, v0}, Lc/d/b/a/e/d/h0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;Lc/d/b/a/e/d/ec;)V

    .line 1
    iget-object p1, v1, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    const-wide/16 v1, 0x32

    .line 2
    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/d/ec;->P1(J)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v1, Lc/d/b/a/e/d/d0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/d/d0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;)V

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    new-instance v1, Lc/d/b/a/e/d/i0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/d/i0;-><init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;)V

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
