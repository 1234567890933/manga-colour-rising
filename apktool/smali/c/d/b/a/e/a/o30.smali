.class public final Lc/d/b/a/e/a/o30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/tp1<",
        "Lc/d/b/a/e/a/wf1;",
        "Lc/d/b/a/a/v/b/l;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;"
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
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/o30;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/o30;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/o30;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/o30;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/o30;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/pt;

    invoke-virtual {v1}, Lc/d/b/a/e/a/pt;->b()Lc/d/b/a/e/a/tm;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/o30;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/i40;

    invoke-virtual {v2}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/n30;

    invoke-direct {v3, v0, v1, v2}, Lc/d/b/a/e/a/n30;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/mg1;)V

    return-object v3
.end method
