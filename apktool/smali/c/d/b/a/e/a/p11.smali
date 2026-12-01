.class public final Lc/d/b/a/e/a/p11;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/o11;",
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
            "Lc/d/b/a/e/a/g;",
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
            "Lc/d/b/a/e/a/yy;",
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
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/g;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/yy;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/p11;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/p11;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/p11;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/p11;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/p11;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/p11;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/vc0;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/vc0;->a:Lc/d/b/a/e/a/uc0;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/uc0;->b:Lc/d/b/a/e/a/g;

    .line 3
    iget-object v2, p0, Lc/d/b/a/e/a/p11;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/i40;

    invoke-virtual {v2}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/p11;->d:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/kz;

    .line 4
    iget-object v3, v3, Lc/d/b/a/e/a/kz;->a:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/cz;

    invoke-virtual {v3}, Lc/d/b/a/e/a/cz;->b()Lc/d/b/a/e/a/bz;

    move-result-object v3

    .line 5
    new-instance v4, Lc/d/b/a/e/a/o11;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/o11;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/g;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/yy;)V

    return-object v4
.end method
