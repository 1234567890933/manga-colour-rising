.class public Lc/d/b/a/e/a/kn;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dn;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/dn<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/dn;

    invoke-direct {v0}, Lc/d/b/a/e/a/dn;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/kn;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v1, p0, Lc/d/b/a/e/a/kn;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v1, Lc/d/b/a/e/a/in;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/in;-><init>(Lc/d/b/a/e/a/kn;)V

    sget-object v2, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 1
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-virtual {v0, v3, v2}, Lc/d/b/a/e/a/dn;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hn<",
            "TT;>;",
            "Lc/d/b/a/e/a/fn;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/kn;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Lc/d/b/a/e/a/jn;

    invoke-direct {v1, p1, p2}, Lc/d/b/a/e/a/jn;-><init>(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    sget-object p1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 1
    new-instance p2, Lc/d/b/a/e/a/vs1;

    invoke-direct {p2, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p2, p1}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final b()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/kn;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final c()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/kn;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    return v0
.end method
