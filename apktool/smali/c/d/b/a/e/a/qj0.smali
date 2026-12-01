.class public final Lc/d/b/a/e/a/qj0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/hv0<",
        "Lc/d/b/a/e/a/mj0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/i01<",
            "Lc/d/b/a/e/a/mj0;",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/fx0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/i01<",
            "Lc/d/b/a/e/a/mj0;",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/i01<",
            "Lc/d/b/a/e/a/mj0;",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/fx0;",
            ">;>;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/i01<",
            "Lc/d/b/a/e/a/mj0;",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;>;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qj0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/qj0;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/qj0;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/qj0;->a:Lc/d/b/a/e/a/w92;

    iget-object v1, p0, Lc/d/b/a/e/a/qj0;->b:Lc/d/b/a/e/a/w92;

    iget-object v2, p0, Lc/d/b/a/e/a/qj0;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/i40;

    invoke-virtual {v2}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v2

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->o:Lc/d/b/a/e/a/dg1;

    iget v2, v2, Lc/d/b/a/e/a/dg1;->a:I

    add-int/lit8 v3, v2, -0x1

    if-eqz v2, :cond_1

    if-eqz v3, :cond_0

    check-cast v1, Lc/d/b/a/e/a/j01;

    invoke-virtual {v1}, Lc/d/b/a/e/a/j01;->b()Lc/d/b/a/e/a/i01;

    move-result-object v0

    goto :goto_0

    :cond_0
    check-cast v0, Lc/d/b/a/e/a/j01;

    invoke-virtual {v0}, Lc/d/b/a/e/a/j01;->b()Lc/d/b/a/e/a/i01;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_1
    const/4 v0, 0x0

    throw v0
.end method
