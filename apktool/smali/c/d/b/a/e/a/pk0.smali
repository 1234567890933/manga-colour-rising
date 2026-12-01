.class public final Lc/d/b/a/e/a/pk0;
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
        "Lc/d/b/a/e/a/l50;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mk0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ok0;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ok0;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mk0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/pk0;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/pk0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/nk0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/nk0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ir;

    new-instance v1, Lc/d/b/a/e/a/mk0;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/mk0;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 2
    new-instance v0, Lc/d/b/a/e/a/la0;

    sget-object v2, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method
