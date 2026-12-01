.class public final Lc/d/b/a/e/a/rj1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ij1;

.field public final synthetic b:Lc/d/b/a/e/a/sj1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/sj1;Lc/d/b/a/e/a/ij1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/rj1;->b:Lc/d/b/a/e/a/sj1;

    iput-object p2, p0, Lc/d/b/a/e/a/rj1;->a:Lc/d/b/a/e/a/ij1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/rj1;->b:Lc/d/b/a/e/a/sj1;

    iget-object v0, v0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/tj1;->c:Lc/d/b/a/e/a/uj1;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/rj1;->a:Lc/d/b/a/e/a/ij1;

    invoke-interface {v0, v1, p1}, Lc/d/b/a/e/a/uj1;->b0(Lc/d/b/a/e/a/ij1;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/rj1;->b:Lc/d/b/a/e/a/sj1;

    iget-object p1, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/tj1;->c:Lc/d/b/a/e/a/uj1;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/rj1;->a:Lc/d/b/a/e/a/ij1;

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/uj1;->N(Lc/d/b/a/e/a/ij1;)V

    return-void
.end method
