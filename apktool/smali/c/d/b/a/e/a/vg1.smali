.class public final Lc/d/b/a/e/a/vg1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/ug1;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uu0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/el1;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wf1;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/zf1;",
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
            "Lc/d/b/a/e/a/uu0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/el1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wf1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/zf1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vg1;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/vg1;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/vg1;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/vg1;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/vg1;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/uu0;

    iget-object v1, p0, Lc/d/b/a/e/a/vg1;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/el1;

    iget-object v2, p0, Lc/d/b/a/e/a/vg1;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/n10;

    invoke-virtual {v2}, Lc/d/b/a/e/a/n10;->b()Lc/d/b/a/e/a/wf1;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/vg1;->d:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/p10;

    .line 1
    iget-object v3, v3, Lc/d/b/a/e/a/p10;->a:Lc/d/b/a/e/a/m10;

    .line 2
    iget-object v3, v3, Lc/d/b/a/e/a/m10;->a:Lc/d/b/a/e/a/hg1;

    iget-object v3, v3, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v3, v3, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    .line 3
    new-instance v4, Lc/d/b/a/e/a/ug1;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/ug1;-><init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V

    return-object v4
.end method
