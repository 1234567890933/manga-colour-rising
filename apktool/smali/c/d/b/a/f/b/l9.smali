.class public final Lc/d/b/a/f/b/l9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/t9;

.field public final synthetic c:Lc/d/b/a/f/b/m9;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m9;Lc/d/b/a/f/b/t9;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/l9;->c:Lc/d/b/a/f/b/m9;

    iput-object p2, p0, Lc/d/b/a/f/b/l9;->b:Lc/d/b/a/f/b/t9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/f/b/l9;->c:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->n()Lc/d/b/a/f/b/t4;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/f/b/t4;->b()V

    new-instance v1, Lc/d/b/a/f/b/g;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/g;-><init>(Lc/d/b/a/f/b/m9;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/k9;->j()V

    iput-object v1, v0, Lc/d/b/a/f/b/m9;->c:Lc/d/b/a/f/b/g;

    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object v1, v1, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 3
    iget-object v2, v0, Lc/d/b/a/f/b/m9;->a:Lc/d/b/a/f/b/r4;

    .line 4
    iput-object v2, v1, Lc/d/b/a/f/b/c;->c:Lc/d/b/a/f/b/e;

    .line 5
    new-instance v1, Lc/d/b/a/f/b/s8;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/s8;-><init>(Lc/d/b/a/f/b/m9;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/k9;->j()V

    iput-object v1, v0, Lc/d/b/a/f/b/m9;->i:Lc/d/b/a/f/b/s8;

    new-instance v1, Lc/d/b/a/f/b/fa;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/fa;-><init>(Lc/d/b/a/f/b/m9;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/k9;->j()V

    iput-object v1, v0, Lc/d/b/a/f/b/m9;->f:Lc/d/b/a/f/b/fa;

    new-instance v1, Lc/d/b/a/f/b/i7;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/i7;-><init>(Lc/d/b/a/f/b/m9;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/k9;->j()V

    iput-object v1, v0, Lc/d/b/a/f/b/m9;->h:Lc/d/b/a/f/b/i7;

    new-instance v1, Lc/d/b/a/f/b/j9;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/j9;-><init>(Lc/d/b/a/f/b/m9;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/k9;->j()V

    iput-object v1, v0, Lc/d/b/a/f/b/m9;->e:Lc/d/b/a/f/b/j9;

    new-instance v1, Lc/d/b/a/f/b/d4;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/d4;-><init>(Lc/d/b/a/f/b/m9;)V

    iput-object v1, v0, Lc/d/b/a/f/b/m9;->d:Lc/d/b/a/f/b/d4;

    iget v1, v0, Lc/d/b/a/f/b/m9;->o:I

    iget v2, v0, Lc/d/b/a/f/b/m9;->p:I

    if-eq v1, v2, :cond_0

    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 6
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 7
    iget v2, v0, Lc/d/b/a/f/b/m9;->o:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget v3, v0, Lc/d/b/a/f/b/m9;->p:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "Not all upload components initialized"

    invoke-virtual {v1, v4, v2, v3}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, v0, Lc/d/b/a/f/b/m9;->k:Z

    .line 8
    iget-object v0, p0, Lc/d/b/a/f/b/l9;->c:Lc/d/b/a/f/b/m9;

    .line 9
    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->n()Lc/d/b/a/f/b/t4;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/f/b/t4;->b()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->K()Lc/d/b/a/f/b/g;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/f/b/g;->i0()V

    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->j()Lc/d/b/a/f/b/f4;

    move-result-object v1

    iget-object v1, v1, Lc/d/b/a/f/b/f4;->e:Lc/d/b/a/f/b/j4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/j4;->a()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_1

    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->j()Lc/d/b/a/f/b/f4;

    move-result-object v1

    iget-object v1, v1, Lc/d/b/a/f/b/f4;->e:Lc/d/b/a/f/b/j4;

    iget-object v2, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 10
    iget-object v2, v2, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    .line 11
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/f/b/j4;->b(J)V

    :cond_1
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->w()V

    return-void
.end method
