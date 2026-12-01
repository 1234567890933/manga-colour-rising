.class public final Lc/d/b/a/e/a/nq1;
.super Lc/d/b/a/e/a/gq1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/nq1<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public a:[Ljava/lang/Object;

.field public b:I

.field public c:Z

.field public d:[Ljava/lang/Object;
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lc/d/b/a/e/a/gq1;-><init>()V

    new-array v0, p1, [Ljava/lang/Object;

    iput-object v0, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    .line 2
    invoke-static {p1}, Lc/d/b/a/e/a/oq1;->s(I)I

    move-result p1

    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    return-void
.end method

.method private final b(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lc/d/b/a/e/a/nq1<",
            "TE;>;"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/nq1;->e(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    iget v1, p0, Lc/d/b/a/e/a/nq1;->b:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lc/d/b/a/e/a/nq1;->b:I

    aput-object p1, v0, v1

    return-object p0
.end method

.method private final c(Ljava/lang/Iterable;)Lc/d/b/a/e/a/gq1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+TE;>;)",
            "Lc/d/b/a/e/a/gq1<",
            "TE;>;"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    add-int/2addr v1, v0

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/nq1;->e(I)V

    instance-of v0, p1, Lc/d/b/a/e/a/hq1;

    if-nez v0, :cond_1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 1
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/nq1;->d(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;

    goto :goto_0

    :cond_0
    return-object p0

    .line 2
    :cond_1
    check-cast p1, Lc/d/b/a/e/a/hq1;

    iget-object v0, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    iget v1, p0, Lc/d/b/a/e/a/nq1;->b:I

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/e/a/hq1;->p([Ljava/lang/Object;I)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/nq1;->b:I

    return-object p0
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lc/d/b/a/e/a/nq1<",
            "TE;>;"
        }
    .end annotation

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    if-eqz v0, :cond_2

    iget v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    invoke-static {v0}, Lc/d/b/a/e/a/oq1;->s(I)I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    array-length v1, v1

    if-gt v0, v1, :cond_2

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->b(I)I

    move-result v2

    :goto_0
    and-int/2addr v2, v1

    iget-object v3, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    aget-object v4, v3, v2

    if-nez v4, :cond_0

    aput-object p1, v3, v2

    iget v1, p0, Lc/d/b/a/e/a/nq1;->e:I

    add-int/2addr v1, v0

    iput v1, p0, Lc/d/b/a/e/a/nq1;->e:I

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/nq1;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;

    goto :goto_1

    :cond_0
    invoke-virtual {v4, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-object p0

    :cond_2
    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/nq1;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;

    return-object p0
.end method

.method public final e(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    array-length v1, v0

    const/4 v2, 0x0

    if-ge v1, p1, :cond_0

    invoke-static {v1, p1}, Lc/d/b/a/e/a/gq1;->a(II)I

    move-result p1

    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-boolean p1, p0, Lc/d/b/a/e/a/nq1;->c:Z

    if-eqz p1, :cond_1

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    :goto_0
    iput-boolean v2, p0, Lc/d/b/a/e/a/nq1;->c:Z

    :cond_1
    return-void
.end method

.method public final f(Ljava/lang/Iterable;)Lc/d/b/a/e/a/nq1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+TE;>;)",
            "Lc/d/b/a/e/a/nq1<",
            "TE;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/nq1;->d(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lc/d/b/a/e/a/nq1;->c(Ljava/lang/Iterable;)Lc/d/b/a/e/a/gq1;

    :cond_1
    return-object p0
.end method

.method public final g()Lc/d/b/a/e/a/oq1;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/oq1<",
            "TE;>;"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    if-eqz v0, :cond_4

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_3

    iget-object v3, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    if-eqz v3, :cond_2

    invoke-static {v0}, Lc/d/b/a/e/a/oq1;->s(I)I

    move-result v0

    iget-object v3, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    array-length v3, v3

    if-ne v0, v3, :cond_2

    iget v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    iget-object v3, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    array-length v4, v3

    shr-int/lit8 v5, v4, 0x1

    shr-int/lit8 v4, v4, 0x2

    add-int/2addr v5, v4

    if-ge v0, v5, :cond_0

    move v1, v2

    :cond_0
    if-eqz v1, :cond_1

    invoke-static {v3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    :cond_1
    move-object v5, v3

    new-instance v0, Lc/d/b/a/e/a/zq1;

    iget v6, p0, Lc/d/b/a/e/a/nq1;->e:I

    iget-object v7, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    array-length v1, v7

    add-int/lit8 v8, v1, -0x1

    iget v9, p0, Lc/d/b/a/e/a/nq1;->b:I

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, Lc/d/b/a/e/a/zq1;-><init>([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    goto :goto_0

    :cond_2
    iget v0, p0, Lc/d/b/a/e/a/nq1;->b:I

    iget-object v1, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    .line 1
    invoke-static {v0, v1}, Lc/d/b/a/e/a/oq1;->v(I[Ljava/lang/Object;)Lc/d/b/a/e/a/oq1;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    iput v1, p0, Lc/d/b/a/e/a/nq1;->b:I

    :goto_0
    iput-boolean v2, p0, Lc/d/b/a/e/a/nq1;->c:Z

    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/nq1;->d:[Ljava/lang/Object;

    return-object v0

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/nq1;->a:[Ljava/lang/Object;

    aget-object v0, v0, v1

    new-instance v1, Lc/d/b/a/e/a/ar1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ar1;-><init>(Ljava/lang/Object;)V

    return-object v1

    :cond_4
    sget-object v0, Lc/d/b/a/e/a/zq1;->j:Lc/d/b/a/e/a/zq1;

    return-object v0
.end method
