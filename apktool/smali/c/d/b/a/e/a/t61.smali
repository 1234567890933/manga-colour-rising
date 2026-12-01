.class public final synthetic Lc/d/b/a/e/a/t61;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/x61;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/x61;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/t61;->a:Lc/d/b/a/e/a/x61;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/t61;->a:Lc/d/b/a/e/a/x61;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/x61;->b:Lc/d/b/a/e/a/mg1;

    iget-object v1, v1, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    if-nez v1, :cond_0

    sget-object v0, Lc/d/b/a/e/a/u61;->a:Lc/d/b/a/e/a/y61;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v0, Lc/d/b/a/e/a/v61;->a:Lc/d/b/a/e/a/y61;

    goto :goto_0

    :cond_1
    new-instance v2, Lc/d/b/a/e/a/w61;

    invoke-direct {v2, v0, v1}, Lc/d/b/a/e/a/w61;-><init>(Lc/d/b/a/e/a/x61;Ljava/util/ArrayList;)V

    move-object v0, v2

    :goto_0
    return-object v0
.end method
