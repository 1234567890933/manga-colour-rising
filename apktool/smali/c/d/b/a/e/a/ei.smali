.class public final Lc/d/b/a/e/a/ei;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:J

.field public final b:Lc/d/b/a/e/a/ci;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ci;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/ei;->a:J

    iput-object p1, p0, Lc/d/b/a/e/a/ei;->b:Lc/d/b/a/e/a/ci;

    return-void
.end method
