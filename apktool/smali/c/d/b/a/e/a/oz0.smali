.class public final synthetic Lc/d/b/a/e/a/oz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ss;


# instance fields
.field public final b:Lc/d/b/a/e/a/lk0;

.field public final c:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lk0;Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/oz0;->b:Lc/d/b/a/e/a/lk0;

    iput-object p2, p0, Lc/d/b/a/e/a/oz0;->c:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/oz0;->b:Lc/d/b/a/e/a/lk0;

    iget-object v0, p0, Lc/d/b/a/e/a/oz0;->c:Lc/d/b/a/e/a/ir;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lk0;->a()V

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->q0()V

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/pr;

    invoke-virtual {p1}, Lc/d/b/a/e/a/pr;->n()V

    return-void
.end method
