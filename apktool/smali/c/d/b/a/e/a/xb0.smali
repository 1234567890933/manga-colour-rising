.class public final Lc/d/b/a/e/a/xb0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/la0<",
        "Lc/d/b/a/e/a/v70;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/lb0;

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lb0;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/lb0;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xb0;->a:Lc/d/b/a/e/a/lb0;

    iput-object p2, p0, Lc/d/b/a/e/a/xb0;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/xb0;->a:Lc/d/b/a/e/a/lb0;

    iget-object v1, p0, Lc/d/b/a/e/a/xb0;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/Executor;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/lb0;->b:Lc/d/b/a/e/a/ir;

    new-instance v2, Lc/d/b/a/e/a/la0;

    new-instance v3, Lc/d/b/a/e/a/kb0;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/kb0;-><init>(Lc/d/b/a/e/a/ir;)V

    invoke-direct {v2, v3, v1}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-object v2
.end method
