.class public final synthetic Lc/d/b/a/e/a/lk;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/yk;

.field public final c:Lc/d/b/a/e/a/xk;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yk;Lc/d/b/a/e/a/xk;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lk;->b:Lc/d/b/a/e/a/yk;

    iput-object p2, p0, Lc/d/b/a/e/a/lk;->c:Lc/d/b/a/e/a/xk;

    iput-object p3, p0, Lc/d/b/a/e/a/lk;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/lk;->b:Lc/d/b/a/e/a/yk;

    iget-object v1, p0, Lc/d/b/a/e/a/lk;->c:Lc/d/b/a/e/a/xk;

    iget-object v2, p0, Lc/d/b/a/e/a/lk;->d:Ljava/lang/String;

    .line 1
    iget-object v3, v0, Lc/d/b/a/e/a/yk;->j:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ys;

    if-eqz v3, :cond_0

    :try_start_0
    iget-object v3, v0, Lc/d/b/a/e/a/yk;->j:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ys;

    invoke-interface {v1, v3}, Lc/d/b/a/e/a/xk;->a(Lc/d/b/a/e/a/ys;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v1, 0x0

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/yk;->a(Ljava/lang/String;Z)V

    :cond_0
    :goto_0
    return-void
.end method
