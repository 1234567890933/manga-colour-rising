.class public final Lc/d/b/a/e/a/ex;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/f8<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/fx;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fx;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ex;->a:Lc/d/b/a/e/a/fx;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iget-object p1, p0, Lc/d/b/a/e/a/ex;->a:Lc/d/b/a/e/a/fx;

    invoke-static {p1, p2}, Lc/d/b/a/e/a/fx;->b(Lc/d/b/a/e/a/fx;Ljava/util/Map;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/ex;->a:Lc/d/b/a/e/a/fx;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/fx;->c:Ljava/util/concurrent/Executor;

    .line 2
    new-instance p2, Lc/d/b/a/e/a/dx;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/dx;-><init>(Lc/d/b/a/e/a/ex;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
