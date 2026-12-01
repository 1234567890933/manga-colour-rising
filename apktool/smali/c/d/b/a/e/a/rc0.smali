.class public final Lc/d/b/a/e/a/rc0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/qc0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/gk;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/yk;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/fo2;",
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
            "Lc/d/b/a/e/a/gk;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/yk;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/view/View;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/fo2;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/rc0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/rc0;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/rc0;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/rc0;->d:Lc/d/b/a/e/a/w92;

    iput-object p5, p0, Lc/d/b/a/e/a/rc0;->e:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/rc0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/ub0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ub0;->b()Lc/d/b/a/e/a/gk;

    move-result-object v2

    iget-object v0, p0, Lc/d/b/a/e/a/rc0;->b:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/kh1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/kh1;->b()Landroid/content/Context;

    move-result-object v3

    iget-object v0, p0, Lc/d/b/a/e/a/rc0;->c:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lc/d/b/a/e/a/yk;

    iget-object v0, p0, Lc/d/b/a/e/a/rc0;->d:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/nb0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/nb0;->a:Lc/d/b/a/e/a/lb0;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/lb0;->b:Lc/d/b/a/e/a/ir;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->c0()Landroid/webkit/WebView;

    move-result-object v0

    :goto_0
    move-object v5, v0

    .line 3
    iget-object v0, p0, Lc/d/b/a/e/a/rc0;->e:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lc/d/b/a/e/a/fo2;

    new-instance v0, Lc/d/b/a/e/a/qc0;

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/qc0;-><init>(Lc/d/b/a/e/a/gk;Landroid/content/Context;Lc/d/b/a/e/a/yk;Landroid/view/View;Lc/d/b/a/e/a/fo2;)V

    return-object v0
.end method
