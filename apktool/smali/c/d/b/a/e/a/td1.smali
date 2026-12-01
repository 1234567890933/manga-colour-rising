.class public final Lc/d/b/a/e/a/td1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/pd1<",
        "Lc/d/b/a/e/a/pj0;",
        "Lc/d/b/a/e/a/mj0;",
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
            "Lc/d/b/a/e/a/nh1;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ei1;",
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
            "Lc/d/b/a/e/a/nh1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ei1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/td1;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/td1;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/td1;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/td1;->b()Lc/d/b/a/e/a/pd1;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/pd1;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/pd1<",
            "Lc/d/b/a/e/a/pj0;",
            "Lc/d/b/a/e/a/mj0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/td1;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/td1;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/nh1;

    iget-object v2, p0, Lc/d/b/a/e/a/td1;->c:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ei1;

    sget-object v3, Lc/d/b/a/e/a/w2;->O3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-lez v3, :cond_0

    new-instance v3, Lc/d/b/a/e/a/qc1;

    invoke-direct {v3}, Lc/d/b/a/e/a/qc1;-><init>()V

    sget-object v4, Lc/d/b/a/e/a/vh1;->b:Lc/d/b/a/e/a/vh1;

    new-instance v5, Lc/d/b/a/e/a/uc1;

    invoke-direct {v5, v3}, Lc/d/b/a/e/a/uc1;-><init>(Lc/d/b/a/e/a/pd1;)V

    invoke-virtual {v2, v4, v0, v1, v5}, Lc/d/b/a/e/a/ei1;->a(Lc/d/b/a/e/a/vh1;Landroid/content/Context;Lc/d/b/a/e/a/nh1;Lc/d/b/a/e/a/uc1;)Lc/d/b/a/e/a/di1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/xc1;

    new-instance v2, Lc/d/b/a/e/a/gd1;

    new-instance v3, Lc/d/b/a/e/a/fd1;

    invoke-direct {v3}, Lc/d/b/a/e/a/fd1;-><init>()V

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/gd1;-><init>(Lc/d/b/a/e/a/pd1;)V

    new-instance v3, Lc/d/b/a/e/a/dd1;

    iget-object v4, v0, Lc/d/b/a/e/a/di1;->a:Lc/d/b/a/e/a/rh1;

    sget-object v5, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-direct {v3, v4, v5}, Lc/d/b/a/e/a/dd1;-><init>(Lc/d/b/a/e/a/rh1;Ljava/util/concurrent/Executor;)V

    iget-object v0, v0, Lc/d/b/a/e/a/di1;->b:Lc/d/b/a/e/a/ni1;

    invoke-direct {v1, v2, v3, v0, v5}, Lc/d/b/a/e/a/xc1;-><init>(Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/ni1;Ljava/util/concurrent/Executor;)V

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/fd1;

    invoke-direct {v1}, Lc/d/b/a/e/a/fd1;-><init>()V

    :goto_0
    return-object v1
.end method
