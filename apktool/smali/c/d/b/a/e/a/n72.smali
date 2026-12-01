.class public final Lc/d/b/a/e/a/n72;
.super Lc/d/b/a/e/a/p72;
.source ""


# direct methods
.method public constructor <init>(Lsun/misc/Unsafe;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/p72;-><init>(Lsun/misc/Unsafe;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;J)B
    .locals 1

    sget-boolean v0, Lc/d/b/a/e/a/q72;->i:Z

    if-eqz v0, :cond_0

    .line 1
    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/q72;->e(Ljava/lang/Object;J)B

    move-result p1

    return p1

    .line 2
    :cond_0
    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/q72;->f(Ljava/lang/Object;J)B

    move-result p1

    return p1
.end method

.method public final b(Ljava/lang/Object;JB)V
    .locals 1

    sget-boolean v0, Lc/d/b/a/e/a/q72;->i:Z

    if-eqz v0, :cond_0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lc/d/b/a/e/a/q72;->g(Ljava/lang/Object;JB)V

    return-void

    .line 2
    :cond_0
    invoke-static {p1, p2, p3, p4}, Lc/d/b/a/e/a/q72;->h(Ljava/lang/Object;JB)V

    return-void
.end method

.method public final c(Ljava/lang/Object;J)Z
    .locals 3

    sget-boolean v0, Lc/d/b/a/e/a/q72;->i:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 1
    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/q72;->e(Ljava/lang/Object;J)B

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    return v1

    .line 2
    :cond_1
    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/q72;->f(Ljava/lang/Object;J)B

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    move v1, v2

    :goto_1
    return v1
.end method

.method public final d(Ljava/lang/Object;JZ)V
    .locals 1

    sget-boolean v0, Lc/d/b/a/e/a/q72;->i:Z

    if-eqz v0, :cond_0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lc/d/b/a/e/a/q72;->g(Ljava/lang/Object;JB)V

    return-void

    .line 2
    :cond_0
    invoke-static {p1, p2, p3, p4}, Lc/d/b/a/e/a/q72;->h(Ljava/lang/Object;JB)V

    return-void
.end method

.method public final e(Ljava/lang/Object;J)F
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lc/d/b/a/e/a/p72;->n(Ljava/lang/Object;J)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    return p1
.end method

.method public final f(Ljava/lang/Object;JF)V
    .locals 0

    invoke-static {p4}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lc/d/b/a/e/a/p72;->o(Ljava/lang/Object;JI)V

    return-void
.end method

.method public final g(Ljava/lang/Object;J)D
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lc/d/b/a/e/a/p72;->p(Ljava/lang/Object;J)J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide p1

    return-wide p1
.end method

.method public final h(Ljava/lang/Object;JD)V
    .locals 6

    invoke-static {p4, p5}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v4

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/e/a/p72;->q(Ljava/lang/Object;JJ)V

    return-void
.end method
