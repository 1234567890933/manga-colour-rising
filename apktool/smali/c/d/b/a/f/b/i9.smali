.class public final Lc/d/b/a/f/b/i9;
.super Lc/d/b/a/f/b/i;
.source ""


# instance fields
.field public final synthetic e:Lc/d/b/a/f/b/m9;

.field public final synthetic f:Lc/d/b/a/f/b/j9;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/j9;Lc/d/b/a/f/b/v5;Lc/d/b/a/f/b/m9;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/i9;->f:Lc/d/b/a/f/b/j9;

    iput-object p3, p0, Lc/d/b/a/f/b/i9;->e:Lc/d/b/a/f/b/m9;

    invoke-direct {p0, p2}, Lc/d/b/a/f/b/i;-><init>(Lc/d/b/a/f/b/v5;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/i9;->f:Lc/d/b/a/f/b/j9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/j9;->s()V

    iget-object v0, p0, Lc/d/b/a/f/b/i9;->f:Lc/d/b/a/f/b/j9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v1, "Starting upload from DelayedRunnable"

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/f/b/i9;->e:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->Q()V

    return-void
.end method
