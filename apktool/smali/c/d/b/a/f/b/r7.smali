.class public final Lc/d/b/a/f/b/r7;
.super Lc/d/b/a/f/b/i;
.source ""


# instance fields
.field public final synthetic e:Lc/d/b/a/f/b/s7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/s7;Lc/d/b/a/f/b/v5;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/r7;->e:Lc/d/b/a/f/b/s7;

    invoke-direct {p0, p2}, Lc/d/b/a/f/b/i;-><init>(Lc/d/b/a/f/b/v5;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/r7;->e:Lc/d/b/a/f/b/s7;

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->b()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/s7;->B()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 2
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v2, "Inactivity, disconnecting from the service"

    .line 3
    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    invoke-virtual {v0}, Lc/d/b/a/f/b/s7;->D()V

    :goto_0
    return-void
.end method
