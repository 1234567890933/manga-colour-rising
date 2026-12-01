.class public final Lc/d/b/a/e/a/fk2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/zj2;


# instance fields
.field public a:Z

.field public b:J

.field public c:J

.field public d:Lc/d/b/a/e/a/rd2;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lc/d/b/a/e/a/rd2;->c:Lc/d/b/a/e/a/rd2;

    iput-object v0, p0, Lc/d/b/a/e/a/fk2;->d:Lc/d/b/a/e/a/rd2;

    return-void
.end method


# virtual methods
.method public final B()J
    .locals 7

    iget-wide v0, p0, Lc/d/b/a/e/a/fk2;->b:J

    iget-boolean v2, p0, Lc/d/b/a/e/a/fk2;->a:Z

    if-eqz v2, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    iget-wide v4, p0, Lc/d/b/a/e/a/fk2;->c:J

    sub-long/2addr v2, v4

    iget-object v4, p0, Lc/d/b/a/e/a/fk2;->d:Lc/d/b/a/e/a/rd2;

    iget v5, v4, Lc/d/b/a/e/a/rd2;->a:F

    const/high16 v6, 0x3f800000    # 1.0f

    cmpl-float v5, v5, v6

    if-nez v5, :cond_0

    invoke-static {v2, v3}, Lc/d/b/a/e/a/bd2;->b(J)J

    move-result-wide v2

    add-long/2addr v0, v2

    goto :goto_0

    .line 1
    :cond_0
    iget v4, v4, Lc/d/b/a/e/a/rd2;->b:I

    int-to-long v4, v4

    mul-long/2addr v2, v4

    add-long/2addr v0, v2

    :cond_1
    :goto_0
    return-wide v0
.end method

.method public final a(J)V
    .locals 0

    iput-wide p1, p0, Lc/d/b/a/e/a/fk2;->b:J

    iget-boolean p1, p0, Lc/d/b/a/e/a/fk2;->a:Z

    if-eqz p1, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p1

    iput-wide p1, p0, Lc/d/b/a/e/a/fk2;->c:J

    :cond_0
    return-void
.end method

.method public final b(Lc/d/b/a/e/a/zj2;)V
    .locals 2

    invoke-interface {p1}, Lc/d/b/a/e/a/zj2;->B()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/fk2;->a(J)V

    invoke-interface {p1}, Lc/d/b/a/e/a/zj2;->q()Lc/d/b/a/e/a/rd2;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/fk2;->d:Lc/d/b/a/e/a/rd2;

    return-void
.end method

.method public final p(Lc/d/b/a/e/a/rd2;)Lc/d/b/a/e/a/rd2;
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/e/a/fk2;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/fk2;->B()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/fk2;->a(J)V

    :cond_0
    iput-object p1, p0, Lc/d/b/a/e/a/fk2;->d:Lc/d/b/a/e/a/rd2;

    return-object p1
.end method

.method public final q()Lc/d/b/a/e/a/rd2;
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method
