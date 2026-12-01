.class public final Lc/d/b/a/e/a/pt1;
.super Lc/d/b/a/e/a/ps1;
.source ""

# interfaces
.implements Ljava/util/concurrent/RunnableFuture;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/ps1<",
        "TV;>;",
        "Ljava/util/concurrent/RunnableFuture<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public volatile i:Lc/d/b/a/e/a/bt1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/bt1<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hs1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hs1<",
            "TV;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/ps1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/nt1;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/nt1;-><init>(Lc/d/b/a/e/a/pt1;Lc/d/b/a/e/a/hs1;)V

    iput-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Callable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "TV;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/ps1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/ot1;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/ot1;-><init>(Lc/d/b/a/e/a/pt1;Ljava/util/concurrent/Callable;)V

    iput-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    return-void
.end method


# virtual methods
.method public final g()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    if-eqz v0, :cond_0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x7

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "task=["

    const-string v3, "]"

    invoke-static {v2, v1, v0, v3}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-super {p0}, Lc/d/b/a/e/a/ur1;->g()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final h()V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/bt1;->e()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    return-void
.end method

.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/bt1;->run()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/pt1;->i:Lc/d/b/a/e/a/bt1;

    return-void
.end method
