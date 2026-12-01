.class public final Lc/d/b/a/e/a/xt0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/wt0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/fu0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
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
            "Lc/d/b/a/e/a/fu0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xt0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/xt0;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/xt0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/gu0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/gu0;->b()Lc/d/b/a/e/a/fu0;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/xt0;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/jh1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/jh1;->b()Lc/d/b/a/a/v/b/v0;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/wt0;

    invoke-direct {v2, v0, v1}, Lc/d/b/a/e/a/wt0;-><init>(Lc/d/b/a/e/a/fu0;Lc/d/b/a/a/v/b/v0;)V

    return-object v2
.end method
