.class public final Lc/d/b/a/e/a/jh2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/s0;

.field public final synthetic c:Lc/d/b/a/e/a/ji2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ji2;Lc/d/b/a/e/a/s0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jh2;->c:Lc/d/b/a/e/a/ji2;

    iput-object p2, p0, Lc/d/b/a/e/a/jh2;->b:Lc/d/b/a/e/a/s0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/jh2;->c:Lc/d/b/a/e/a/ji2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ji2;->c:Ljava/util/concurrent/BlockingQueue;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/jh2;->b:Lc/d/b/a/e/a/s0;

    invoke-interface {v0, v1}, Ljava/util/concurrent/BlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    return-void
.end method
