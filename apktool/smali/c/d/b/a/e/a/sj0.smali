.class public final Lc/d/b/a/e/a/sj0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/fo2;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sj0;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/sj0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/i40;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v0

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->o:Lc/d/b/a/e/a/dg1;

    iget v0, v0, Lc/d/b/a/e/a/dg1;->a:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    sget-object v0, Lc/d/b/a/e/a/fo2;->n:Lc/d/b/a/e/a/fo2;

    goto :goto_0

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/fo2;->j:Lc/d/b/a/e/a/fo2;

    :goto_0
    return-object v0
.end method
