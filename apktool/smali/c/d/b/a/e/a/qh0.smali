.class public final synthetic Lc/d/b/a/e/a/qh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ai0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ai0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qh0;->a:Lc/d/b/a/e/a/ai0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 3

    iget-object p1, p0, Lc/d/b/a/e/a/qh0;->a:Lc/d/b/a/e/a/ai0;

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/ai0;->c:Lc/d/b/a/e/a/hk0;

    invoke-static {}, Lc/d/b/a/e/a/hs2;->t()Lc/d/b/a/e/a/hs2;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v0

    .line 2
    new-instance v1, Lc/d/b/a/e/a/cn;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/cn;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/ai0;->a(Lc/d/b/a/e/a/ir;)V

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object p1

    new-instance v2, Lc/d/b/a/e/a/rh0;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/rh0;-><init>(Lc/d/b/a/e/a/cn;)V

    check-cast p1, Lc/d/b/a/e/a/pr;

    .line 4
    iput-object v2, p1, Lc/d/b/a/e/a/pr;->i:Lc/d/b/a/e/a/ts;

    .line 5
    sget-object p1, Lc/d/b/a/e/a/w2;->K1:Lc/d/b/a/e/a/o2;

    .line 6
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->loadUrl(Ljava/lang/String;)V

    return-object v1
.end method
