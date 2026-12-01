.class public final Lc/d/b/a/e/a/hs0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Lc/d/b/a/e/a/pr0;

.field public final c:Lc/d/b/a/e/a/m92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/m92<",
            "Lc/d/b/a/e/a/xs0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/pr0;Lc/d/b/a/e/a/m92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/dt1;",
            "Lc/d/b/a/e/a/pr0;",
            "Lc/d/b/a/e/a/m92<",
            "Lc/d/b/a/e/a/xs0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hs0;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/hs0;->b:Lc/d/b/a/e/a/pr0;

    iput-object p3, p0, Lc/d/b/a/e/a/hs0;->c:Lc/d/b/a/e/a/m92;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<RetT:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/xh;",
            "Lc/d/b/a/e/a/gs0<",
            "Ljava/io/InputStream;",
            ">;",
            "Lc/d/b/a/e/a/gs0<",
            "Ljava/io/InputStream;",
            ">;",
            "Lc/d/b/a/e/a/is1<",
            "Ljava/io/InputStream;",
            "TRetT;>;)",
            "Lc/d/b/a/e/a/ct1<",
            "TRetT;>;"
        }
    .end annotation

    iget-object v0, p1, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->d(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p2, Lc/d/b/a/e/a/xr0;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    .line 3
    new-instance v0, Lc/d/b/a/e/a/xs1;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p2, p1}, Lc/d/b/a/e/a/gs0;->a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    const-class v0, Ljava/util/concurrent/ExecutionException;

    sget-object v1, Lc/d/b/a/e/a/yr0;->a:Lc/d/b/a/e/a/is1;

    iget-object v2, p0, Lc/d/b/a/e/a/hs0;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {p2, v0, v1, v2}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object p2

    iget-object v0, p0, Lc/d/b/a/e/a/hs0;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {p2, p4, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/zr0;

    invoke-direct {v0, p0, p3, p1, p4}, Lc/d/b/a/e/a/zr0;-><init>(Lc/d/b/a/e/a/hs0;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/is1;)V

    const-class p1, Lc/d/b/a/e/a/xr0;

    iget-object p3, p0, Lc/d/b/a/e/a/hs0;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {p2, p1, v0, p3}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
