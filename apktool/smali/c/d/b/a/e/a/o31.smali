.class public final Lc/d/b/a/e/a/o31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/m31;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/dt1;",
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
            "Lc/d/b/a/e/a/mg1;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/view/ViewGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/dt1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/view/ViewGroup;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/o31;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/o31;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/o31;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/o31;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/o31;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/dt1;

    iget-object v1, p0, Lc/d/b/a/e/a/o31;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/kh1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/kh1;->b()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/o31;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/i40;

    invoke-virtual {v2}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/o31;->d:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/wy;

    .line 1
    iget-object v3, v3, Lc/d/b/a/e/a/wy;->a:Lc/d/b/a/e/a/vy;

    .line 2
    iget-object v3, v3, Lc/d/b/a/e/a/vy;->a:Landroid/view/ViewGroup;

    .line 3
    new-instance v4, Lc/d/b/a/e/a/m31;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/m31;-><init>(Lc/d/b/a/e/a/dt1;Landroid/content/Context;Lc/d/b/a/e/a/mg1;Landroid/view/ViewGroup;)V

    return-object v4
.end method
