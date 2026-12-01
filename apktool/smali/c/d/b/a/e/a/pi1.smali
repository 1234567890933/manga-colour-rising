.class public final Lc/d/b/a/e/a/pi1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:J

.field public final b:Lc/d/b/a/e/a/oi1;

.field public c:J

.field public d:I

.field public e:I

.field public f:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/oi1;

    invoke-direct {v0}, Lc/d/b/a/e/a/oi1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/pi1;->b:Lc/d/b/a/e/a/oi1;

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/pi1;->d:I

    iput v0, p0, Lc/d/b/a/e/a/pi1;->e:I

    iput v0, p0, Lc/d/b/a/e/a/pi1;->f:I

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/pi1;->a:J

    iput-wide v0, p0, Lc/d/b/a/e/a/pi1;->c:J

    return-void
.end method
