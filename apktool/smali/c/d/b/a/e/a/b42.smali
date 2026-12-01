.class public final Lc/d/b/a/e/a/b42;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/a42;

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/a42;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    .line 1
    sget-object v0, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    iput-object p0, p1, Lc/d/b/a/e/a/a42;->b:Lc/d/b/a/e/a/b42;

    return-void
.end method

.method public static final t(I)V
    .locals 0

    and-int/lit8 p0, p0, 0x3

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lc/d/b/a/e/a/j52;->f()Lc/d/b/a/e/a/j52;

    move-result-object p0

    throw p0
.end method

.method public static final u(I)V
    .locals 0

    and-int/lit8 p0, p0, 0x7

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lc/d/b/a/e/a/j52;->f()Lc/d/b/a/e/a/j52;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public final A()Lc/d/b/a/e/a/x32;
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->s()Lc/d/b/a/e/a/x32;

    move-result-object v0

    return-object v0
.end method

.method public final B()I
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    return v0
.end method

.method public final C(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/h42;

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/h42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/b42;->u(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->i()D

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/h42;->g(D)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->i()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/h42;->g(D)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/b42;->u(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->i()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    :goto_0
    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->i()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final D(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/r42;

    const/4 v1, 0x5

    const/4 v2, 0x2

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/r42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->j()F

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/r42;->g(F)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 1
    :cond_2
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/b42;->t(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int v3, v1, p1

    :cond_4
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->j()F

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/r42;->g(F)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v3, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->j()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 3
    :cond_8
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_9
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/b42;->t(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->j()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public final E(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/r52;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/r52;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->k()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->k()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->k()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->k()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final a(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/r52;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/r52;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->l()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->l()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->l()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->l()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final b(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/y42;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/y42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->m()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->m()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->m()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->m()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final c(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/r52;

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/r52;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/b42;->u(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->n()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->n()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/b42;->u(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->n()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    :goto_0
    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->n()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final d(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/y42;

    const/4 v1, 0x5

    const/4 v2, 0x2

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/y42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->o()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 1
    :cond_2
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/b42;->t(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int v3, v1, p1

    :cond_4
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->o()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v3, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->o()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 3
    :cond_8
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_9
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/b42;->t(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->o()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public final e(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/m32;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/m32;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->p()Z

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/m32;->g(Z)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->p()Z

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/m32;->g(Z)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->p()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->p()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final f(Ljava/util/List;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_6

    instance-of v0, p1, Lc/d/b/a/e/a/n52;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-nez p2, :cond_3

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/n52;

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/b42;->A()Lc/d/b/a/e/a/x32;

    move-result-object p1

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/n52;->e(Lc/d/b/a/e/a/x32;)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_2

    return-void

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget p2, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, p2, :cond_1

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_3
    :goto_0
    if-eqz p2, :cond_4

    .line 1
    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->r()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 2
    :cond_4
    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->q()Ljava/lang/String;

    move-result-object v0

    .line 3
    :goto_1
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_5

    return-void

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v2, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v2, :cond_3

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 4
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 5
    throw p1
.end method

.method public final g(Ljava/util/List;Lc/d/b/a/e/a/r62;Lc/d/b/a/e/a/k42;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lc/d/b/a/e/a/r62<",
            "TT;>;",
            "Lc/d/b/a/e/a/k42;",
            ")V"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v1, v0, 0x7

    const/4 v2, 0x2

    if-ne v1, v2, :cond_3

    :cond_0
    invoke-virtual {p0, p2, p3}, Lc/d/b/a/e/a/b42;->q(Lc/d/b/a/e/a/r62;Lc/d/b/a/e/a/k42;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v1

    if-nez v1, :cond_2

    iget v1, p0, Lc/d/b/a/e/a/b42;->d:I

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->f()I

    move-result v1

    if-eq v1, v0, :cond_0

    iput v1, p0, Lc/d/b/a/e/a/b42;->d:I

    :cond_2
    :goto_0
    return-void

    .line 1
    :cond_3
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1
.end method

.method public final h(Ljava/util/List;Lc/d/b/a/e/a/r62;Lc/d/b/a/e/a/k42;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lc/d/b/a/e/a/r62<",
            "TT;>;",
            "Lc/d/b/a/e/a/k42;",
            ")V"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v1, v0, 0x7

    const/4 v2, 0x3

    if-ne v1, v2, :cond_3

    :cond_0
    invoke-virtual {p0, p2, p3}, Lc/d/b/a/e/a/b42;->r(Lc/d/b/a/e/a/r62;Lc/d/b/a/e/a/k42;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v1

    if-nez v1, :cond_2

    iget v1, p0, Lc/d/b/a/e/a/b42;->d:I

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->f()I

    move-result v1

    if-eq v1, v0, :cond_0

    iput v1, p0, Lc/d/b/a/e/a/b42;->d:I

    :cond_2
    :goto_0
    return-void

    .line 1
    :cond_3
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1
.end method

.method public final i(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/x32;",
            ">;)V"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/b42;->A()Lc/d/b/a/e/a/x32;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_0

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 1
    :cond_2
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1
.end method

.method public final j(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/y42;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/y42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final k(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/y42;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/y42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->u()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->u()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->u()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->u()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final l(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/y42;

    const/4 v1, 0x5

    const/4 v2, 0x2

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/y42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->v()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 1
    :cond_2
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/b42;->t(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int v3, v1, p1

    :cond_4
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->v()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v3, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    .line 3
    :cond_8
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_9
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/b42;->t(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public final m(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/r52;

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/r52;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/b42;->u(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->w()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->w()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/b42;->u(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->w()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    :goto_0
    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->w()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final n(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/y42;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/y42;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->x()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->x()I

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/y42;->k(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->x()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->x()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final o(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/r52;

    const/4 v1, 0x2

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/r52;

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->t()I

    move-result p1

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->y()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->c()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 1
    :cond_1
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->y()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/r52;->k(J)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {p1}, Lc/d/b/a/e/a/a42;->f()I

    move-result p1

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void

    :cond_4
    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1}, Lc/d/b/a/e/a/a42;->c()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->y()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/b42;->s(I)V

    return-void

    .line 3
    :cond_6
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 4
    throw p1

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->y()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lc/d/b/a/e/a/b42;->d:I

    return-void
.end method

.method public final p(I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    and-int/lit8 v0, v0, 0x7

    if-ne v0, p1, :cond_0

    return-void

    .line 1
    :cond_0
    sget p1, Lc/d/b/a/e/a/j52;->b:I

    new-instance p1, Lc/d/b/a/e/a/i52;

    invoke-direct {p1}, Lc/d/b/a/e/a/i52;-><init>()V

    .line 2
    throw p1
.end method

.method public final q(Lc/d/b/a/e/a/r62;Lc/d/b/a/e/a/k42;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/r62<",
            "TT;>;",
            "Lc/d/b/a/e/a/k42;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->t()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    iget v2, v1, Lc/d/b/a/e/a/a42;->a:I

    const/16 v3, 0x64

    if-ge v2, v3, :cond_0

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/a42;->z(I)I

    move-result v0

    invoke-interface {p1}, Lc/d/b/a/e/a/r62;->zza()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    iget v3, v2, Lc/d/b/a/e/a/a42;->a:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v2, Lc/d/b/a/e/a/a42;->a:I

    invoke-interface {p1, v1, p0, p2}, Lc/d/b/a/e/a/r62;->i(Ljava/lang/Object;Lc/d/b/a/e/a/b42;Lc/d/b/a/e/a/k42;)V

    invoke-interface {p1, v1}, Lc/d/b/a/e/a/r62;->h(Ljava/lang/Object;)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/a42;->g(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    iget p2, p1, Lc/d/b/a/e/a/a42;->a:I

    add-int/lit8 p2, p2, -0x1

    iput p2, p1, Lc/d/b/a/e/a/a42;->a:I

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/a42;->a(I)V

    return-object v1

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/j52;

    const-string p2, "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/j52;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final r(Lc/d/b/a/e/a/r62;Lc/d/b/a/e/a/k42;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/r62<",
            "TT;>;",
            "Lc/d/b/a/e/a/k42;",
            ")TT;"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/b42;->c:I

    iget v1, p0, Lc/d/b/a/e/a/b42;->b:I

    ushr-int/lit8 v1, v1, 0x3

    shl-int/lit8 v1, v1, 0x3

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lc/d/b/a/e/a/b42;->c:I

    :try_start_0
    invoke-interface {p1}, Lc/d/b/a/e/a/r62;->zza()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1, v1, p0, p2}, Lc/d/b/a/e/a/r62;->i(Ljava/lang/Object;Lc/d/b/a/e/a/b42;Lc/d/b/a/e/a/k42;)V

    invoke-interface {p1, v1}, Lc/d/b/a/e/a/r62;->h(Ljava/lang/Object;)V

    iget p1, p0, Lc/d/b/a/e/a/b42;->b:I

    iget p2, p0, Lc/d/b/a/e/a/b42;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, p2, :cond_0

    iput v0, p0, Lc/d/b/a/e/a/b42;->c:I

    return-object v1

    :cond_0
    :try_start_1
    invoke-static {}, Lc/d/b/a/e/a/j52;->f()Lc/d/b/a/e/a/j52;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    iput v0, p0, Lc/d/b/a/e/a/b42;->c:I

    throw p1
.end method

.method public final s(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->c()I

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lc/d/b/a/e/a/j52;->a()Lc/d/b/a/e/a/j52;

    move-result-object p1

    throw p1
.end method

.method public final v()I
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/b42;->d:I

    if-eqz v0, :cond_0

    iput v0, p0, Lc/d/b/a/e/a/b42;->b:I

    const/4 v1, 0x0

    iput v1, p0, Lc/d/b/a/e/a/b42;->d:I

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->f()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/b42;->b:I

    :goto_0
    if-eqz v0, :cond_2

    iget v1, p0, Lc/d/b/a/e/a/b42;->c:I

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    ushr-int/lit8 v0, v0, 0x3

    return v0

    :cond_2
    :goto_1
    const v0, 0x7fffffff

    return v0
.end method

.method public final w()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->b()Z

    move-result v0

    if-nez v0, :cond_1

    iget v0, p0, Lc/d/b/a/e/a/b42;->b:I

    iget v1, p0, Lc/d/b/a/e/a/b42;->c:I

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/a42;->h(I)Z

    move-result v0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public final x()J
    .locals 2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->l()J

    move-result-wide v0

    return-wide v0
.end method

.method public final y()J
    .locals 2

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->n()J

    move-result-wide v0

    return-wide v0
.end method

.method public final z()I
    .locals 1

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/b42;->p(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/b42;->a:Lc/d/b/a/e/a/a42;

    invoke-virtual {v0}, Lc/d/b/a/e/a/a42;->o()I

    move-result v0

    return v0
.end method
