.class public final Lc/d/b/a/f/b/i8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Z

.field public final synthetic c:Lc/d/b/a/f/b/na;

.field public final synthetic d:Lc/d/b/a/f/b/ba;

.field public final synthetic e:Lc/d/b/a/f/b/na;

.field public final synthetic f:Lc/d/b/a/f/b/s7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/s7;ZLc/d/b/a/f/b/na;Lc/d/b/a/f/b/ba;Lc/d/b/a/f/b/na;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/i8;->f:Lc/d/b/a/f/b/s7;

    iput-boolean p2, p0, Lc/d/b/a/f/b/i8;->b:Z

    iput-object p3, p0, Lc/d/b/a/f/b/i8;->c:Lc/d/b/a/f/b/na;

    iput-object p4, p0, Lc/d/b/a/f/b/i8;->d:Lc/d/b/a/f/b/ba;

    iput-object p5, p0, Lc/d/b/a/f/b/i8;->e:Lc/d/b/a/f/b/na;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/i8;->f:Lc/d/b/a/f/b/s7;

    .line 1
    iget-object v1, v0, Lc/d/b/a/f/b/s7;->d:Lc/d/b/a/f/b/k3;

    if-nez v1, :cond_0

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v1, "Discarding data. Failed to send conditional user property to service"

    .line 4
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-boolean v2, p0, Lc/d/b/a/f/b/i8;->b:Z

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lc/d/b/a/f/b/i8;->c:Lc/d/b/a/f/b/na;

    :goto_0
    iget-object v3, p0, Lc/d/b/a/f/b/i8;->d:Lc/d/b/a/f/b/ba;

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/f/b/s7;->w(Lc/d/b/a/f/b/k3;Lc/d/b/a/b/i/k/a;Lc/d/b/a/f/b/ba;)V

    iget-object v0, p0, Lc/d/b/a/f/b/i8;->f:Lc/d/b/a/f/b/s7;

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/f/b/s7;->F()V

    return-void
.end method
