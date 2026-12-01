.class public final Lc/d/b/a/a/v/q;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lc/d/b/a/e/a/ga2;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/a/v/t;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/t;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/a/v/q;->a:Lc/d/b/a/a/v/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/a/v/q;->a:Lc/d/b/a/a/v/t;

    .line 1
    iget-object v1, v0, Lc/d/b/a/a/v/t;->b:Lc/d/b/a/e/a/tm;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    .line 3
    iget-object v0, v0, Lc/d/b/a/a/v/t;->e:Landroid/content/Context;

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 4
    invoke-static {v1, v0, v2, v3}, Lc/d/b/a/e/a/fa2;->r(Ljava/lang/String;Landroid/content/Context;ZI)Lc/d/b/a/e/a/fa2;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/ga2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ga2;-><init>(Lc/d/b/a/e/a/b82;)V

    return-object v1
.end method
