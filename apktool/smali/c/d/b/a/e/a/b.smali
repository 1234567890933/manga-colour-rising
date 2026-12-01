.class public final Lc/d/b/a/e/a/b;
.super Lc/d/b/a/e/a/e0;
.source ""


# instance fields
.field public final b:Lc/d/b/a/a/k;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/k;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/e0;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/a/k;->c()V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    return-void
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/a/k;->a()V

    :cond_0
    return-void
.end method

.method public final t0(Lc/d/b/a/e/a/xr2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/b;->b:Lc/d/b/a/a/k;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/xr2;->t()Lc/d/b/a/a/a;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/a/k;->b(Lc/d/b/a/a/a;)V

    :cond_0
    return-void
.end method
