.class public final Lc/d/b/a/e/a/ac1;
.super Lc/d/b/a/e/a/lb1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/lb1<",
        "Lc/d/b/a/e/a/ry;",
        "Lc/d/b/a/e/a/my;",
        "Lc/d/b/a/e/a/fu;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/yb1;Lc/d/b/a/e/a/lg1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/ct;",
            "Lc/d/b/a/e/a/pd1<",
            "Lc/d/b/a/e/a/my;",
            "Lc/d/b/a/e/a/ry;",
            ">;",
            "Lc/d/b/a/e/a/yb1;",
            "Lc/d/b/a/e/a/lg1;",
            ")V"
        }
    .end annotation

    invoke-direct/range {p0 .. p6}, Lc/d/b/a/e/a/lb1;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/yb1;Lc/d/b/a/e/a/lg1;)V

    return-void
.end method


# virtual methods
.method public final bridge c(Lc/d/b/a/e/a/vy;Lc/d/b/a/e/a/d40;Lc/d/b/a/e/a/s80;)Lc/d/b/a/e/a/a40;
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/lb1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ct;->o()Lc/d/b/a/e/a/fu;

    move-result-object p1

    .line 1
    iput-object p2, p1, Lc/d/b/a/e/a/fu;->b:Lc/d/b/a/e/a/d40;

    .line 2
    iput-object p3, p1, Lc/d/b/a/e/a/fu;->a:Lc/d/b/a/e/a/s80;

    return-object p1
.end method
