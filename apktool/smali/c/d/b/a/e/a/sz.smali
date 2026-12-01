.class public final Lc/d/b/a/e/a/sz;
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
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/e70;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fz;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/fz;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/e70;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/sz;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/sz;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/r00;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/r00;->a:Lc/d/b/a/e/a/q00;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/q00;->a:Lc/d/b/a/e/a/e70;

    .line 3
    new-instance v1, Lc/d/b/a/e/a/la0;

    new-instance v2, Lc/d/b/a/e/a/ez;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/ez;-><init>(Lc/d/b/a/e/a/e70;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-object v1
.end method
