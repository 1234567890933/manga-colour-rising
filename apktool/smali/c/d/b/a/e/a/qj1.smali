.class public final synthetic Lc/d/b/a/e/a/qj1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/sj1;

.field public final c:Lc/d/b/a/e/a/ij1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/sj1;Lc/d/b/a/e/a/ij1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qj1;->b:Lc/d/b/a/e/a/sj1;

    iput-object p2, p0, Lc/d/b/a/e/a/qj1;->c:Lc/d/b/a/e/a/ij1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/qj1;->b:Lc/d/b/a/e/a/sj1;

    iget-object v1, p0, Lc/d/b/a/e/a/qj1;->c:Lc/d/b/a/e/a/ij1;

    iget-object v0, v0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/tj1;->c:Lc/d/b/a/e/a/uj1;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/uj1;->x0(Lc/d/b/a/e/a/ij1;)V

    return-void
.end method
