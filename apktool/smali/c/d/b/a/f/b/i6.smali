.class public final Lc/d/b/a/f/b/i6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Z

.field public final synthetic c:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;Z)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iput-boolean p2, p0, Lc/d/b/a/f/b/i6;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->d()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->B()Z

    move-result v1

    iget-object v2, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v2, v2, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    iget-boolean v3, p0, Lc/d/b/a/f/b/i6;->b:Z

    .line 1
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    iput-object v3, v2, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    .line 2
    iget-boolean v2, p0, Lc/d/b/a/f/b/i6;->b:Z

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 4
    iget-boolean v2, p0, Lc/d/b/a/f/b/i6;->b:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const-string v3, "Default data collection state already set to"

    invoke-virtual {v1, v3, v2}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    iget-object v1, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->d()Z

    move-result v1

    if-eq v1, v0, :cond_1

    iget-object v1, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->d()Z

    move-result v1

    iget-object v2, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v2, v2, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v2}, Lc/d/b/a/f/b/w4;->B()Z

    move-result v2

    if-eq v1, v2, :cond_2

    :cond_1
    iget-object v1, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 5
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->k:Lc/d/b/a/f/b/u3;

    .line 6
    iget-boolean v2, p0, Lc/d/b/a/f/b/i6;->b:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v3, "Default data collection is different than actual status"

    invoke-virtual {v1, v3, v2, v0}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    iget-object v0, p0, Lc/d/b/a/f/b/i6;->c:Lc/d/b/a/f/b/e6;

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/f/b/e6;->P()V

    return-void
.end method
