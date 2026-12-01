.class public final Lc/d/b/a/e/a/j10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/e10;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/us1;

.field public final synthetic b:Lc/d/b/a/e/a/l10;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/l10;Lc/d/b/a/e/a/us1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/j10;->b:Lc/d/b/a/e/a/l10;

    iput-object p2, p0, Lc/d/b/a/e/a/j10;->a:Lc/d/b/a/e/a/us1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/j10;->a:Lc/d/b/a/e/a/us1;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/us1;->a(Ljava/lang/Throwable;)V

    iget-object p1, p0, Lc/d/b/a/e/a/j10;->b:Lc/d/b/a/e/a/l10;

    invoke-static {p1}, Lc/d/b/a/e/a/l10;->a(Lc/d/b/a/e/a/l10;)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 7

    check-cast p1, Lc/d/b/a/e/a/e10;

    iget-object v0, p0, Lc/d/b/a/e/a/j10;->b:Lc/d/b/a/e/a/l10;

    iget-object p1, p1, Lc/d/b/a/e/a/e10;->a:Ljava/util/List;

    iget-object v1, p0, Lc/d/b/a/e/a/j10;->a:Lc/d/b/a/e/a/us1;

    if-eqz p1, :cond_2

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    invoke-static {v2}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ct1;

    new-instance v4, Lc/d/b/a/e/a/g10;

    invoke-direct {v4, v1}, Lc/d/b/a/e/a/g10;-><init>(Lc/d/b/a/e/a/us1;)V

    iget-object v5, v0, Lc/d/b/a/e/a/l10;->a:Ljava/util/concurrent/Executor;

    const-class v6, Ljava/lang/Throwable;

    invoke-static {v2, v6, v4, v5}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    new-instance v4, Lc/d/b/a/e/a/h10;

    invoke-direct {v4, v0, v1, v3}, Lc/d/b/a/e/a/h10;-><init>(Lc/d/b/a/e/a/l10;Lc/d/b/a/e/a/us1;Lc/d/b/a/e/a/ct1;)V

    iget-object v3, v0, Lc/d/b/a/e/a/l10;->a:Ljava/util/concurrent/Executor;

    invoke-static {v2, v4, v3}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    goto :goto_0

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/k10;

    invoke-direct {p1, v0, v1}, Lc/d/b/a/e/a/k10;-><init>(Lc/d/b/a/e/a/l10;Lc/d/b/a/e/a/us1;)V

    iget-object v0, v0, Lc/d/b/a/e/a/l10;->a:Ljava/util/concurrent/Executor;

    .line 2
    new-instance v1, Lc/d/b/a/e/a/vs1;

    invoke-direct {v1, v2, p1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v2, v1, v0}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_2

    .line 3
    :cond_2
    :goto_1
    iget-object p1, v0, Lc/d/b/a/e/a/l10;->a:Ljava/util/concurrent/Executor;

    new-instance v0, Lc/d/b/a/e/a/f10;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/f10;-><init>(Lc/d/b/a/e/a/us1;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :goto_2
    return-void
.end method
