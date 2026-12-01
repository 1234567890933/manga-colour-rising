.class public final synthetic Lc/d/b/a/e/a/jx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ir;

.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Lc/d/b/a/e/a/ib0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lx0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ib0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/jx0;->a:Lc/d/b/a/e/a/ir;

    iput-object p3, p0, Lc/d/b/a/e/a/jx0;->b:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/jx0;->c:Lc/d/b/a/e/a/ib0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object p1, p0, Lc/d/b/a/e/a/jx0;->a:Lc/d/b/a/e/a/ir;

    iget-object v0, p0, Lc/d/b/a/e/a/jx0;->b:Lc/d/b/a/e/a/wf1;

    iget-object v1, p0, Lc/d/b/a/e/a/jx0;->c:Lc/d/b/a/e/a/ib0;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->H:Z

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->e0()V

    :cond_0
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->q0()V

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->onPause()V

    invoke-virtual {v1}, Lc/d/b/a/e/a/ib0;->h()Lc/d/b/a/e/a/hb0;

    move-result-object p1

    return-object p1
.end method
