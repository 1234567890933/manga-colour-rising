.class public final Lc/d/b/a/f/b/m5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/ba;

.field public final synthetic c:Lc/d/b/a/f/b/b5;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/m5;->c:Lc/d/b/a/f/b/b5;

    iput-object p2, p0, Lc/d/b/a/f/b/m5;->b:Lc/d/b/a/f/b/ba;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/f/b/m5;->c:Lc/d/b/a/f/b/b5;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->R()V

    iget-object v0, p0, Lc/d/b/a/f/b/m5;->c:Lc/d/b/a/f/b/b5;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 4
    iget-object v1, p0, Lc/d/b/a/f/b/m5;->b:Lc/d/b/a/f/b/ba;

    invoke-static {}, Lc/d/b/a/e/d/v8;->a()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v2, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 6
    iget-object v2, v2, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 7
    sget-object v3, Lc/d/b/a/f/b/r;->J0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v2, v3}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/f/b/t4;->b()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->P()V

    iget-object v2, v1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-static {v2}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    iget-object v2, v1, Lc/d/b/a/f/b/ba;->x:Ljava/lang/String;

    invoke-static {v2}, Lc/d/b/a/f/b/d;->b(Ljava/lang/String;)Lc/d/b/a/f/b/d;

    move-result-object v2

    iget-object v3, v1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lc/d/b/a/f/b/m9;->a(Ljava/lang/String;)Lc/d/b/a/f/b/d;

    move-result-object v3

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v4

    .line 8
    iget-object v4, v4, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 9
    iget-object v5, v1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    const-string v6, "Setting consent, package, consent"

    invoke-virtual {v4, v6, v5, v2}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v4, v1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-virtual {v0, v4, v2}, Lc/d/b/a/f/b/m9;->s(Ljava/lang/String;Lc/d/b/a/f/b/d;)V

    invoke-virtual {v2, v3}, Lc/d/b/a/f/b/d;->f(Lc/d/b/a/f/b/d;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/m9;->p(Lc/d/b/a/f/b/ba;)V

    :cond_0
    return-void
.end method
