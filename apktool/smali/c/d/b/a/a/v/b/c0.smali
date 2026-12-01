.class public final Lc/d/b/a/a/v/b/c0;
.super Lc/d/b/a/e/a/s0;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/s0<",
        "Lc/d/b/a/e/a/kr2;",
        ">;"
    }
.end annotation


# instance fields
.field public final n:Lc/d/b/a/e/a/dn;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/dn<",
            "Lc/d/b/a/e/a/kr2;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Lc/d/b/a/e/a/pm;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Lc/d/b/a/e/a/dn;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lc/d/b/a/e/a/dn<",
            "Lc/d/b/a/e/a/kr2;",
            ">;)V"
        }
    .end annotation

    new-instance p2, Lc/d/b/a/a/v/b/b0;

    invoke-direct {p2, p3}, Lc/d/b/a/a/v/b/b0;-><init>(Lc/d/b/a/e/a/dn;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0, p1, p2}, Lc/d/b/a/e/a/s0;-><init>(ILjava/lang/String;Lc/d/b/a/e/a/e4;)V

    iput-object p3, p0, Lc/d/b/a/a/v/b/c0;->n:Lc/d/b/a/e/a/dn;

    new-instance p2, Lc/d/b/a/e/a/pm;

    const/4 p3, 0x0

    invoke-direct {p2, p3}, Lc/d/b/a/e/a/pm;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lc/d/b/a/a/v/b/c0;->o:Lc/d/b/a/e/a/pm;

    .line 1
    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Lc/d/b/a/e/a/jm;

    const-string v1, "GET"

    invoke-direct {v0, p1, v1, p3, p3}, Lc/d/b/a/e/a/jm;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V

    const-string p1, "onNetworkRequest"

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/pm;->f(Ljava/lang/String;Lc/d/b/a/e/a/om;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public final p(Lc/d/b/a/e/a/kr2;)Lc/d/b/a/e/a/a6;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/kr2;",
            ")",
            "Lc/d/b/a/e/a/a6<",
            "Lc/d/b/a/e/a/kr2;",
            ">;"
        }
    .end annotation

    invoke-static {p1}, Lb/v/c;->l0(Lc/d/b/a/e/a/kr2;)Lc/d/b/a/e/a/of2;

    move-result-object v0

    .line 1
    new-instance v1, Lc/d/b/a/e/a/a6;

    invoke-direct {v1, p1, v0}, Lc/d/b/a/e/a/a6;-><init>(Ljava/lang/Object;Lc/d/b/a/e/a/of2;)V

    return-object v1
.end method

.method public final q(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/kr2;

    iget-object v0, p0, Lc/d/b/a/a/v/b/c0;->o:Lc/d/b/a/e/a/pm;

    iget-object v1, p1, Lc/d/b/a/e/a/kr2;->c:Ljava/util/Map;

    iget v2, p1, Lc/d/b/a/e/a/kr2;->a:I

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v3, Lc/d/b/a/e/a/lm;

    invoke-direct {v3, v2, v1}, Lc/d/b/a/e/a/lm;-><init>(ILjava/util/Map;)V

    const-string v1, "onNetworkResponse"

    invoke-virtual {v0, v1, v3}, Lc/d/b/a/e/a/pm;->f(Ljava/lang/String;Lc/d/b/a/e/a/om;)V

    const/16 v1, 0xc8

    if-lt v2, v1, :cond_1

    const/16 v1, 0x12c

    if-lt v2, v1, :cond_2

    :cond_1
    const/4 v1, 0x0

    .line 3
    new-instance v2, Lc/d/b/a/e/a/nm;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/nm;-><init>(Ljava/lang/String;)V

    const-string v1, "onNetworkRequestError"

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/pm;->f(Ljava/lang/String;Lc/d/b/a/e/a/om;)V

    .line 4
    :cond_2
    :goto_0
    iget-object v0, p0, Lc/d/b/a/a/v/b/c0;->o:Lc/d/b/a/e/a/pm;

    iget-object v1, p1, Lc/d/b/a/e/a/kr2;->b:[B

    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_4

    .line 5
    new-instance v2, Lc/d/b/a/e/a/mm;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/mm;-><init>([B)V

    const-string v1, "onNetworkResponseBody"

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/pm;->f(Ljava/lang/String;Lc/d/b/a/e/a/om;)V

    .line 6
    :cond_4
    :goto_1
    iget-object v0, p0, Lc/d/b/a/a/v/b/c0;->n:Lc/d/b/a/e/a/dn;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    return-void
.end method
