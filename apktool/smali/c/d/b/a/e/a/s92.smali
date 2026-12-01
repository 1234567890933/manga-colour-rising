.class public final Lc/d/b/a/e/a/s92;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/ea2;->z:Lc/d/b/a/e/a/g52;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/g52;->i()V

    .line 3
    sget-object v0, Lc/d/b/a/e/a/ea2;->z:Lc/d/b/a/e/a/g52;

    .line 4
    iget-object v1, v0, Lc/d/b/a/e/a/g52;->i:Lc/d/b/a/e/a/nc2;

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->c0(Lc/d/b/a/e/a/nc2;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/g52;->h:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/e/a/i42;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/i42;-><init>(Lc/d/b/a/e/a/g52;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    .line 5
    sget-object v1, Lc/d/b/a/e/a/ea2;->B:Lc/d/b/a/e/a/pn1;

    const/16 v2, 0x7d1

    const-wide/16 v3, -0x1

    .line 6
    invoke-virtual {v1, v2, v3, v4, v0}, Lc/d/b/a/e/a/pn1;->c(IJLjava/lang/Exception;)Lc/d/b/a/g/f;

    return-void
.end method
