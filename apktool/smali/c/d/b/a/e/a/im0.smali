.class public final Lc/d/b/a/e/a/im0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/hm0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/yn2;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Map<",
            "Lc/d/b/a/e/a/vj1;",
            "Lc/d/b/a/e/a/gm0;",
            ">;>;"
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
            "Lc/d/b/a/e/a/yn2;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Map<",
            "Lc/d/b/a/e/a/vj1;",
            "Lc/d/b/a/e/a/gm0;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/im0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/im0;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/im0;->b()Lc/d/b/a/e/a/hm0;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/hm0;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/im0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/yn2;

    iget-object v1, p0, Lc/d/b/a/e/a/im0;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/t92;

    invoke-virtual {v1}, Lc/d/b/a/e/a/t92;->b()Ljava/util/Map;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/hm0;

    invoke-direct {v2, v0, v1}, Lc/d/b/a/e/a/hm0;-><init>(Lc/d/b/a/e/a/yn2;Ljava/util/Map;)V

    return-object v2
.end method
