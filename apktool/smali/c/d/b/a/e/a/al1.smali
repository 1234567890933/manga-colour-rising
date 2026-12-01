.class public final Lc/d/b/a/e/a/al1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/zk1;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uk1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wk1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uk1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/al1;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/wk1;

    invoke-direct {v0}, Lc/d/b/a/e/a/wk1;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/al1;->a:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/vk1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/vk1;->b()Lc/d/b/a/e/a/uk1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/zk1;

    invoke-direct {v2, v0, v1}, Lc/d/b/a/e/a/zk1;-><init>(Lc/d/b/a/e/a/wk1;Lc/d/b/a/e/a/uk1;)V

    return-object v2
.end method
