.class public final synthetic Lc/d/b/a/f/b/c9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/f/b/d9;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/d9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/f/b/c9;->b:Lc/d/b/a/f/b/d9;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget-object v0, p0, Lc/d/b/a/f/b/c9;->b:Lc/d/b/a/f/b/d9;

    iget-object v1, v0, Lc/d/b/a/f/b/d9;->d:Lc/d/b/a/f/b/z8;

    iget-wide v5, v0, Lc/d/b/a/f/b/d9;->b:J

    iget-wide v2, v0, Lc/d/b/a/f/b/d9;->c:J

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->b()V

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->m:Lc/d/b/a/f/b/u3;

    const-string v4, "Application going to the background"

    .line 2
    invoke-virtual {v0, v4}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 4
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 5
    sget-object v4, Lc/d/b/a/f/b/r;->v0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v4}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->g()Lc/d/b/a/f/b/f4;

    move-result-object v0

    iget-object v0, v0, Lc/d/b/a/f/b/f4;->w:Lc/d/b/a/f/b/h4;

    invoke-virtual {v0, v4}, Lc/d/b/a/f/b/h4;->a(Z)V

    :cond_0
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    .line 6
    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 7
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 8
    invoke-virtual {v0}, Lc/d/b/a/f/b/c;->y()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    iget-object v0, v0, Lc/d/b/a/f/b/y8;->e:Lc/d/b/a/f/b/f9;

    .line 9
    iget-object v0, v0, Lc/d/b/a/f/b/f9;->c:Lc/d/b/a/f/b/i;

    invoke-virtual {v0}, Lc/d/b/a/f/b/i;->c()V

    .line 10
    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    .line 11
    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 12
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 13
    sget-object v8, Lc/d/b/a/f/b/r;->m0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v8}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    const/4 v8, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    .line 14
    iget-object v0, v0, Lc/d/b/a/f/b/y8;->e:Lc/d/b/a/f/b/f9;

    .line 15
    iget-wide v9, v0, Lc/d/b/a/f/b/f9;->b:J

    sub-long v9, v2, v9

    iput-wide v2, v0, Lc/d/b/a/f/b/f9;->b:J

    const-string v0, "_et"

    .line 16
    invoke-virtual {v7, v0, v9, v10}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->q()Lc/d/b/a/f/b/j7;

    move-result-object v0

    invoke-virtual {v0, v4}, Lc/d/b/a/f/b/j7;->w(Z)Lc/d/b/a/f/b/k7;

    move-result-object v0

    invoke-static {v0, v7, v4}, Lc/d/b/a/f/b/j7;->A(Lc/d/b/a/f/b/k7;Landroid/os/Bundle;Z)V

    goto :goto_0

    :cond_1
    move v4, v8

    :goto_0
    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0, v8, v4, v2, v3}, Lc/d/b/a/f/b/y8;->w(ZZJ)Z

    :cond_2
    iget-object v0, v1, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->i()Lc/d/b/a/f/b/e6;

    move-result-object v2

    const-string v3, "auto"

    const-string v4, "_ab"

    invoke-virtual/range {v2 .. v7}, Lc/d/b/a/f/b/e6;->E(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;)V

    return-void
.end method
