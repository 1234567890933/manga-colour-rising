.class public final synthetic Lc/d/b/a/e/a/ph0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ai0;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ai0;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ph0;->a:Lc/d/b/a/e/a/ai0;

    iput-object p2, p0, Lc/d/b/a/e/a/ph0;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/ph0;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 8

    iget-object p1, p0, Lc/d/b/a/e/a/ph0;->a:Lc/d/b/a/e/a/ai0;

    iget-object v0, p0, Lc/d/b/a/e/a/ph0;->b:Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/e/a/ph0;->c:Ljava/lang/String;

    .line 1
    iget-object v2, p1, Lc/d/b/a/e/a/ai0;->c:Lc/d/b/a/e/a/hk0;

    invoke-static {}, Lc/d/b/a/e/a/hs2;->t()Lc/d/b/a/e/a/hs2;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4, v4}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v2

    .line 2
    new-instance v3, Lc/d/b/a/e/a/cn;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/cn;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p1, v2}, Lc/d/b/a/e/a/ai0;->a(Lc/d/b/a/e/a/ir;)V

    iget-object v5, p1, Lc/d/b/a/e/a/ai0;->a:Lc/d/b/a/e/a/mg1;

    iget-object v5, v5, Lc/d/b/a/e/a/mg1;->b:Lc/d/b/a/e/a/v9;

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    .line 4
    new-instance v5, Lc/d/b/a/e/a/ws;

    const/4 v7, 0x5

    invoke-direct {v5, v7, v6, v6}, Lc/d/b/a/e/a/ws;-><init>(III)V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v5, Lc/d/b/a/e/a/ws;

    const/4 v7, 0x4

    invoke-direct {v5, v7, v6, v6}, Lc/d/b/a/e/a/ws;-><init>(III)V

    .line 6
    :goto_0
    invoke-interface {v2, v5}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v5

    new-instance v6, Lc/d/b/a/e/a/sh0;

    invoke-direct {v6, p1, v2, v3}, Lc/d/b/a/e/a/sh0;-><init>(Lc/d/b/a/e/a/ai0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/cn;)V

    check-cast v5, Lc/d/b/a/e/a/pr;

    .line 7
    iput-object v6, v5, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    .line 8
    invoke-interface {v2, v0, v1, v4}, Lc/d/b/a/e/a/ir;->G0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v3
.end method
