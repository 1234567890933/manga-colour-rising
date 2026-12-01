.class public final Lc/d/b/a/e/a/gq0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/ct1<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/bk1;",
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


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/bk1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gq0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/gq0;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/gq0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/bk1;

    iget-object v1, p0, Lc/d/b/a/e/a/gq0;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    .line 1
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/a/v/b/d;->k(Landroid/content/Context;)Landroid/webkit/CookieManager;

    move-result-object v1

    sget-object v2, Lc/d/b/a/e/a/vj1;->u:Lc/d/b/a/e/a/vj1;

    new-instance v3, Lc/d/b/a/e/a/cq0;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/cq0;-><init>(Landroid/webkit/CookieManager;)V

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 4
    invoke-static {v3, v1, v2, v0}, Lc/d/b/a/e/a/wh1;->M0(Ljava/util/concurrent/Callable;Lc/d/b/a/e/a/dt1;Ljava/lang/Object;Lc/d/b/a/e/a/tj1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    const-wide/16 v1, 0x1

    .line 5
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/a/sj1;->e(JLjava/util/concurrent/TimeUnit;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    const-class v1, Ljava/lang/Exception;

    sget-object v2, Lc/d/b/a/e/a/dq0;->a:Lc/d/b/a/e/a/gj1;

    .line 6
    new-instance v3, Lc/d/b/a/e/a/pj1;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/pj1;-><init>(Lc/d/b/a/e/a/gj1;)V

    invoke-virtual {v0, v1, v3}, Lc/d/b/a/e/a/sj1;->d(Ljava/lang/Class;Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v0

    return-object v0
.end method
