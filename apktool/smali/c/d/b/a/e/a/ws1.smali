.class public final Lc/d/b/a/e/a/ws1;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Lc/d/b/a/e/a/kq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/kq1<",
            "Lc/d/b/a/e/a/ct1<",
            "+TV;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public synthetic constructor <init>(ZLc/d/b/a/e/a/kq1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lc/d/b/a/e/a/ws1;->a:Z

    iput-object p2, p0, Lc/d/b/a/e/a/ws1;->b:Lc/d/b/a/e/a/kq1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TC;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "TC;>;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/ms1;

    iget-object v1, p0, Lc/d/b/a/e/a/ws1;->b:Lc/d/b/a/e/a/kq1;

    iget-boolean v2, p0, Lc/d/b/a/e/a/ws1;->a:Z

    invoke-direct {v0, v1, v2, p2, p1}, Lc/d/b/a/e/a/ms1;-><init>(Lc/d/b/a/e/a/hq1;ZLjava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method
