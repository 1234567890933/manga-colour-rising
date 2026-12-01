.class public final Lc/d/b/a/e/a/qc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pd1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R::",
        "Lc/d/b/a/e/a/b40<",
        "TAdT;>;AdT:",
        "Lc/d/b/a/e/a/x00;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pd1<",
        "TR;",
        "Lc/d/b/a/e/a/zh1<",
        "TAdT;>;>;"
    }
.end annotation


# instance fields
.field public a:Lc/d/b/a/e/a/b40;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/qd1;",
            "Lc/d/b/a/e/a/od1<",
            "TR;>;)",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/zh1<",
            "TAdT;>;>;"
        }
    .end annotation

    iget-object v0, p1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {p2, v0}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/ud1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ud1;-><init>()V

    invoke-interface {p2, v0}, Lc/d/b/a/e/a/a40;->c(Lc/d/b/a/e/a/ud1;)Lc/d/b/a/e/a/a40;

    invoke-interface {p2}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/b40;

    iput-object p2, p0, Lc/d/b/a/e/a/qc1;->a:Lc/d/b/a/e/a/b40;

    invoke-interface {p2}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/zh1;

    invoke-direct {v0}, Lc/d/b/a/e/a/zh1;-><init>()V

    iget-object p1, p1, Lc/d/b/a/e/a/qd1;->a:Lc/d/b/a/e/a/xh;

    if-eqz p1, :cond_0

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/b20;->a(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lc/d/b/a/e/a/b20;->b()Lc/d/b/a/e/a/ct1;

    move-result-object p1

    :goto_0
    invoke-static {p1}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object p1

    new-instance v1, Lc/d/b/a/e/a/oc1;

    invoke-direct {v1, p0, v0, p2}, Lc/d/b/a/e/a/oc1;-><init>(Lc/d/b/a/e/a/qc1;Lc/d/b/a/e/a/zh1;Lc/d/b/a/e/a/b20;)V

    sget-object p2, Lc/d/b/a/e/a/ns1;->b:Lc/d/b/a/e/a/ns1;

    invoke-static {p1, v1, p2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    new-instance v1, Lc/d/b/a/e/a/pc1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/pc1;-><init>(Lc/d/b/a/e/a/zh1;)V

    invoke-static {p1, v1, p2}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic b()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/qc1;->a:Lc/d/b/a/e/a/b40;

    return-object v0
.end method
