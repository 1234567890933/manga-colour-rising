.class public final Lc/d/b/a/f/b/e9;
.super Lc/d/b/a/f/b/i;
.source ""


# instance fields
.field public final synthetic e:Lc/d/b/a/f/b/f9;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/f9;Lc/d/b/a/f/b/v5;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/e9;->e:Lc/d/b/a/f/b/f9;

    invoke-direct {p0, p2}, Lc/d/b/a/f/b/i;-><init>(Lc/d/b/a/f/b/v5;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/e9;->e:Lc/d/b/a/f/b/f9;

    .line 1
    iget-object v1, v0, Lc/d/b/a/f/b/f9;->d:Lc/d/b/a/f/b/y8;

    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->b()V

    iget-object v1, v0, Lc/d/b/a/f/b/f9;->d:Lc/d/b/a/f/b/y8;

    .line 2
    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v3, v1, v2}, Lc/d/b/a/f/b/f9;->a(ZZJ)Z

    iget-object v1, v0, Lc/d/b/a/f/b/f9;->d:Lc/d/b/a/f/b/y8;

    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->h()Lc/d/b/a/f/b/a;

    move-result-object v1

    iget-object v0, v0, Lc/d/b/a/f/b/f9;->d:Lc/d/b/a/f/b/y8;

    .line 5
    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 6
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    .line 7
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/f/b/a;->t(J)V

    return-void
.end method
