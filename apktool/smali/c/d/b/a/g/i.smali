.class public final Lc/d/b/a/g/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/g/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        "TContinuationResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/g/r<",
        "TTResult;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Lc/d/b/a/e/a/on1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/on1<",
            "TTResult;TTContinuationResult;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/g/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/g/t<",
            "TTContinuationResult;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/on1;Lc/d/b/a/g/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/on1<",
            "TTResult;TTContinuationResult;>;",
            "Lc/d/b/a/g/t<",
            "TTContinuationResult;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/g/i;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/g/i;->b:Lc/d/b/a/e/a/on1;

    iput-object p3, p0, Lc/d/b/a/g/i;->c:Lc/d/b/a/g/t;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/g/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/g/f<",
            "TTResult;>;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/g/i;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/g/j;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/g/j;-><init>(Lc/d/b/a/g/i;Lc/d/b/a/g/f;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
