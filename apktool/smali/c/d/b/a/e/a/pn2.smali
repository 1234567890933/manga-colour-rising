.class public final synthetic Lc/d/b/a/e/a/pn2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/dn;

.field public final c:Ljava/util/concurrent/Future;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dn;Ljava/util/concurrent/Future;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pn2;->b:Lc/d/b/a/e/a/dn;

    iput-object p2, p0, Lc/d/b/a/e/a/pn2;->c:Ljava/util/concurrent/Future;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/pn2;->b:Lc/d/b/a/e/a/dn;

    iget-object v1, p0, Lc/d/b/a/e/a/pn2;->c:Ljava/util/concurrent/Future;

    invoke-virtual {v0}, Lc/d/b/a/e/a/dn;->isCancelled()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-interface {v1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    :cond_0
    return-void
.end method
