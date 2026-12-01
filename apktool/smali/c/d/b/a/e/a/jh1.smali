.class public final Lc/d/b/a/e/a/jh1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/a/v/b/v0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/am;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ih1;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ih1;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/am;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/jh1;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/jh1;->b()Lc/d/b/a/a/v/b/v0;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/a/v/b/v0;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/jh1;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/am;

    invoke-virtual {v0}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v0

    return-object v0
.end method
