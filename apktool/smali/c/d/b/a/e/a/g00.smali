.class public final Lc/d/b/a/e/a/g00;
.super Lc/d/b/a/e/a/yy;
.source ""


# instance fields
.field public final i:Lc/d/b/a/e/a/u6;

.field public final j:Ljava/lang/Runnable;

.field public final k:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w00;Lc/d/b/a/e/a/u6;Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/yy;-><init>(Lc/d/b/a/e/a/w00;)V

    iput-object p2, p0, Lc/d/b/a/e/a/g00;->i:Lc/d/b/a/e/a/u6;

    iput-object p3, p0, Lc/d/b/a/e/a/g00;->j:Ljava/lang/Runnable;

    iput-object p4, p0, Lc/d/b/a/e/a/g00;->k:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v1, p0, Lc/d/b/a/e/a/g00;->j:Ljava/lang/Runnable;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v1, Lc/d/b/a/e/a/e00;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/e00;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    iget-object v0, p0, Lc/d/b/a/e/a/g00;->k:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/e/a/f00;

    invoke-direct {v2, p0, v1}, Lc/d/b/a/e/a/f00;-><init>(Lc/d/b/a/e/a/g00;Ljava/lang/Runnable;)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c()Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final d(Landroid/view/ViewGroup;Lc/d/b/a/e/a/hs2;)V
    .locals 0

    return-void
.end method

.method public final e()Lc/d/b/a/e/a/a1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final f()Lc/d/b/a/e/a/xf1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final g()Lc/d/b/a/e/a/xf1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final i()V
    .locals 0

    return-void
.end method
