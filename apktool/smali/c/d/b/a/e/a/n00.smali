.class public final Lc/d/b/a/e/a/n00;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/m00;",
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
            "Lc/d/b/a/e/a/ir;",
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
            "Lc/d/b/a/e/a/tm;",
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
            "Lc/d/b/a/e/a/ir;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wf1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/tm;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/n00;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/n00;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/n00;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/n00;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/n00;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/kh1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/kh1;->b()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/n00;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/tz;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/tz;->a:Lc/d/b/a/e/a/fz;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/fz;->d:Lc/d/b/a/e/a/ir;

    .line 3
    iget-object v2, p0, Lc/d/b/a/e/a/n00;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/n10;

    invoke-virtual {v2}, Lc/d/b/a/e/a/n10;->b()Lc/d/b/a/e/a/wf1;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/n00;->d:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/pt;

    invoke-virtual {v3}, Lc/d/b/a/e/a/pt;->b()Lc/d/b/a/e/a/tm;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/m00;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/m00;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/tm;)V

    return-object v4
.end method
