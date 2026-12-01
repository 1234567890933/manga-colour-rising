.class public final Lc/d/b/a/f/b/b8;
.super Lc/d/b/a/f/b/i;
.source ""


# instance fields
.field public final synthetic e:Lc/d/b/a/f/b/s7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/s7;Lc/d/b/a/f/b/v5;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/b8;->e:Lc/d/b/a/f/b/s7;

    invoke-direct {p0, p2}, Lc/d/b/a/f/b/i;-><init>(Lc/d/b/a/f/b/v5;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/b8;->e:Lc/d/b/a/f/b/s7;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    const-string v1, "Tasks have been queued for a long time"

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return-void
.end method
