.class public final Lc/d/b/a/e/a/g42;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/f42;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/f42;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    iput-object p0, p1, Lc/d/b/a/e/a/f42;->a:Lc/d/b/a/e/a/g42;

    return-void
.end method


# virtual methods
.method public final a(IF)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/f42;->g(II)V

    return-void
.end method

.method public final b(ID)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    invoke-static {p2, p3}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p2

    invoke-virtual {v0, p1, p2, p3}, Lc/d/b/a/e/a/f42;->i(IJ)V

    return-void
.end method

.method public final c(II)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    add-int v1, p2, p2

    shr-int/lit8 p2, p2, 0x1f

    xor-int/2addr p2, v1

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/f42;->f(II)V

    return-void
.end method

.method public final d(IJ)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    add-long v1, p2, p2

    const/16 v3, 0x3f

    shr-long/2addr p2, v3

    xor-long/2addr p2, v1

    invoke-virtual {v0, p1, p2, p3}, Lc/d/b/a/e/a/f42;->h(IJ)V

    return-void
.end method

.method public final e(ILjava/lang/Object;Lc/d/b/a/e/a/r62;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    check-cast p2, Lc/d/b/a/e/a/b62;

    check-cast v0, Lc/d/b/a/e/a/d42;

    shl-int/lit8 p1, p1, 0x3

    or-int/lit8 p1, p1, 0x2

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/d42;->o(I)V

    move-object p1, p2

    check-cast p1, Lc/d/b/a/e/a/h32;

    invoke-virtual {p1}, Lc/d/b/a/e/a/h32;->f()I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    invoke-interface {p3, p1}, Lc/d/b/a/e/a/r62;->e(Ljava/lang/Object;)I

    move-result v1

    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/h32;->g(I)V

    :cond_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/d42;->o(I)V

    iget-object p1, v0, Lc/d/b/a/e/a/f42;->a:Lc/d/b/a/e/a/g42;

    invoke-interface {p3, p2, p1}, Lc/d/b/a/e/a/r62;->k(Ljava/lang/Object;Lc/d/b/a/e/a/g42;)V

    return-void
.end method

.method public final f(ILjava/lang/Object;Lc/d/b/a/e/a/r62;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/g42;->a:Lc/d/b/a/e/a/f42;

    check-cast p2, Lc/d/b/a/e/a/b62;

    const/4 v1, 0x3

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/f42;->d(II)V

    iget-object v1, v0, Lc/d/b/a/e/a/f42;->a:Lc/d/b/a/e/a/g42;

    invoke-interface {p3, p2, v1}, Lc/d/b/a/e/a/r62;->k(Ljava/lang/Object;Lc/d/b/a/e/a/g42;)V

    const/4 p2, 0x4

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/f42;->d(II)V

    return-void
.end method
