.class public final Lc/d/b/a/e/a/k30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/j30;",
        ">;"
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
            "Lc/d/b/a/e/a/mg1;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uo0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uo0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k30;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/k30;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/k30;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/k30;->d:Lc/d/b/a/e/a/w92;

    iput-object p5, p0, Lc/d/b/a/e/a/k30;->e:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/k30;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/kh1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/kh1;->b()Landroid/content/Context;

    move-result-object v2

    iget-object v0, p0, Lc/d/b/a/e/a/k30;->b:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/i40;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v3

    iget-object v0, p0, Lc/d/b/a/e/a/k30;->c:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/pt;

    invoke-virtual {v0}, Lc/d/b/a/e/a/pt;->b()Lc/d/b/a/e/a/tm;

    move-result-object v4

    iget-object v0, p0, Lc/d/b/a/e/a/k30;->d:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/jh1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/jh1;->b()Lc/d/b/a/a/v/b/v0;

    move-result-object v5

    iget-object v0, p0, Lc/d/b/a/e/a/k30;->e:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lc/d/b/a/e/a/uo0;

    new-instance v0, Lc/d/b/a/e/a/j30;

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/j30;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/b/v0;Lc/d/b/a/e/a/uo0;)V

    return-object v0
.end method
