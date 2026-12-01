.class public final synthetic Lc/d/b/a/e/a/tc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/xc1;

.field public final b:Lc/d/b/a/e/a/od1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xc1;Lc/d/b/a/e/a/od1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tc1;->a:Lc/d/b/a/e/a/xc1;

    iput-object p2, p0, Lc/d/b/a/e/a/tc1;->b:Lc/d/b/a/e/a/od1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/tc1;->a:Lc/d/b/a/e/a/xc1;

    iget-object v1, p0, Lc/d/b/a/e/a/tc1;->b:Lc/d/b/a/e/a/od1;

    check-cast p1, Lc/d/b/a/e/a/ki1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    iget-object v2, p1, Lc/d/b/a/e/a/ki1;->a:Lc/d/b/a/e/a/zh1;

    if-eqz v2, :cond_0

    iget-object v2, p1, Lc/d/b/a/e/a/ki1;->b:Lc/d/b/a/e/a/mi1;

    if-eqz v2, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/so2;->v()Lc/d/b/a/e/a/ko2;

    move-result-object v3

    invoke-static {}, Lc/d/b/a/e/a/jo2;->v()Lc/d/b/a/e/a/io2;

    move-result-object v4

    sget-object v5, Lc/d/b/a/e/a/mo2;->d:Lc/d/b/a/e/a/mo2;

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/io2;->l(Lc/d/b/a/e/a/mo2;)Lc/d/b/a/e/a/io2;

    invoke-static {}, Lc/d/b/a/e/a/po2;->v()Lc/d/b/a/e/a/no2;

    move-result-object v5

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/io2;->m(Lc/d/b/a/e/a/no2;)Lc/d/b/a/e/a/io2;

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/ko2;->l(Lc/d/b/a/e/a/io2;)Lc/d/b/a/e/a/ko2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/so2;

    iget-object v4, p1, Lc/d/b/a/e/a/ki1;->a:Lc/d/b/a/e/a/zh1;

    iget-object v4, v4, Lc/d/b/a/e/a/zh1;->a:Lc/d/b/a/e/a/b20;

    .line 2
    iget-object v4, v4, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    .line 3
    new-instance v5, Lc/d/b/a/e/a/h80;

    invoke-direct {v5, v3}, Lc/d/b/a/e/a/h80;-><init>(Lc/d/b/a/e/a/so2;)V

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 4
    iget-object p1, p1, Lc/d/b/a/e/a/ki1;->a:Lc/d/b/a/e/a/zh1;

    check-cast v2, Lc/d/b/a/e/a/vc1;

    iget-object v2, v2, Lc/d/b/a/e/a/vc1;->b:Lc/d/b/a/e/a/qd1;

    invoke-virtual {v0, p1, v2, v1}, Lc/d/b/a/e/a/xc1;->c(Lc/d/b/a/e/a/zh1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/wp0;

    const/4 v0, 0x1

    const-string v1, "Empty prefetch"

    invoke-direct {p1, v0, v1}, Lc/d/b/a/e/a/wp0;-><init>(ILjava/lang/String;)V

    throw p1
.end method
