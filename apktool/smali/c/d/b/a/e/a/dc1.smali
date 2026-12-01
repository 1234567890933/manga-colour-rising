.class public final synthetic Lc/d/b/a/e/a/dc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/gc1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gc1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dc1;->b:Lc/d/b/a/e/a/gc1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/dc1;->b:Lc/d/b/a/e/a/gc1;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/gc1;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/cc1;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/cc1;-><init>(Lc/d/b/a/e/a/gc1;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
