.class public final Lc/d/b/a/e/a/ur0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/wr0;


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wr0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/dt1;

.field public final c:Lc/d/b/a/e/a/i70;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/i70;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wr0;",
            ">;>;",
            "Lc/d/b/a/e/a/dt1;",
            "Lc/d/b/a/e/a/i70;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ur0;->a:Ljava/util/Map;

    iput-object p2, p0, Lc/d/b/a/e/a/ur0;->b:Lc/d/b/a/e/a/dt1;

    iput-object p3, p0, Lc/d/b/a/e/a/ur0;->c:Lc/d/b/a/e/a/i70;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xh;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hg1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/ur0;->c:Lc/d/b/a/e/a/i70;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/g70;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/g70;-><init>(Lc/d/b/a/e/a/xh;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 2
    new-instance v0, Lc/d/b/a/e/a/wp0;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/wp0;-><init>(I)V

    .line 3
    new-instance v1, Lc/d/b/a/e/a/xs1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    .line 4
    sget-object v0, Lc/d/b/a/e/a/w2;->I4:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v2, ","

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v0, v3

    iget-object v5, p0, Lc/d/b/a/e/a/ur0;->a:Ljava/util/Map;

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/w92;

    if-eqz v4, :cond_0

    new-instance v5, Lc/d/b/a/e/a/sr0;

    invoke-direct {v5, v4, p1}, Lc/d/b/a/e/a/sr0;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/xh;)V

    const-class v4, Lc/d/b/a/e/a/wp0;

    iget-object v6, p0, Lc/d/b/a/e/a/ur0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v1, v4, v5, v6}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/tr0;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/tr0;-><init>(Lc/d/b/a/e/a/ur0;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 7
    new-instance v2, Lc/d/b/a/e/a/vs1;

    invoke-direct {v2, v1, p1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v1, v2, v0}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object v1
.end method
