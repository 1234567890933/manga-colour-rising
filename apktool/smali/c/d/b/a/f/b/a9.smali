.class public final Lc/d/b/a/f/b/a9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:J

.field public final synthetic c:Lc/d/b/a/f/b/y8;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/y8;J)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/a9;->c:Lc/d/b/a/f/b/y8;

    iput-wide p2, p0, Lc/d/b/a/f/b/a9;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v0, p0, Lc/d/b/a/f/b/a9;->c:Lc/d/b/a/f/b/y8;

    iget-wide v5, p0, Lc/d/b/a/f/b/a9;->b:J

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->b()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/y8;->x()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 2
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 3
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const-string v3, "Activity paused, time"

    invoke-virtual {v1, v3, v2}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v7, v0, Lc/d/b/a/f/b/y8;->f:Lc/d/b/a/f/b/z8;

    .line 4
    new-instance v8, Lc/d/b/a/f/b/d9;

    iget-object v1, v7, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    .line 5
    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 6
    iget-object v1, v1, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    .line 7
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    move-object v1, v8

    move-object v2, v7

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/f/b/d9;-><init>(Lc/d/b/a/f/b/z8;JJ)V

    iput-object v8, v7, Lc/d/b/a/f/b/z8;->a:Lc/d/b/a/f/b/d9;

    iget-object v1, v7, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    .line 8
    iget-object v1, v1, Lc/d/b/a/f/b/y8;->c:Landroid/os/Handler;

    const-wide/16 v2, 0x7d0

    .line 9
    invoke-virtual {v1, v8, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 10
    iget-object v1, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 11
    iget-object v1, v1, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 12
    invoke-virtual {v1}, Lc/d/b/a/f/b/c;->y()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Lc/d/b/a/f/b/y8;->e:Lc/d/b/a/f/b/f9;

    .line 13
    iget-object v1, v1, Lc/d/b/a/f/b/f9;->c:Lc/d/b/a/f/b/i;

    invoke-virtual {v1}, Lc/d/b/a/f/b/i;->c()V

    .line 14
    :cond_0
    iget-object v0, v0, Lc/d/b/a/f/b/y8;->d:Lc/d/b/a/f/b/h9;

    iget-object v1, v0, Lc/d/b/a/f/b/h9;->a:Lc/d/b/a/f/b/y8;

    .line 15
    iget-object v1, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 16
    iget-object v1, v1, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 17
    sget-object v2, Lc/d/b/a/f/b/r;->v0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, v0, Lc/d/b/a/f/b/h9;->a:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->g()Lc/d/b/a/f/b/f4;

    move-result-object v0

    iget-object v0, v0, Lc/d/b/a/f/b/f4;->w:Lc/d/b/a/f/b/h4;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/h4;->a(Z)V

    :cond_1
    return-void
.end method
