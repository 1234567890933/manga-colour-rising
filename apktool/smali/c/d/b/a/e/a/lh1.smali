.class public final Lc/d/b/a/e/a/lh1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/em;",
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

    iput-object p2, p0, Lc/d/b/a/e/a/lh1;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/lh1;->b()Lc/d/b/a/e/a/em;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/em;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/lh1;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/am;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/am;->c:Lc/d/b/a/e/a/em;

    return-object v0
.end method
