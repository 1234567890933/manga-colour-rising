.class public final Lc/d/b/a/e/a/p62;
.super Ljava/io/InputStream;
.source ""


# instance fields
.field public b:Lc/d/b/a/e/a/o62;

.field public c:Lc/d/b/a/e/a/t32;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public final synthetic h:Lc/d/b/a/e/a/q62;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/q62;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/p62;->h:Lc/d/b/a/e/a/q62;

    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/p62;->c()V

    return-void
.end method


# virtual methods
.method public final a([BII)I
    .locals 4

    move v0, p3

    :goto_0
    if-lez v0, :cond_2

    invoke-virtual {p0}, Lc/d/b/a/e/a/p62;->d()V

    iget-object v1, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    iget v1, p0, Lc/d/b/a/e/a/p62;->d:I

    iget v2, p0, Lc/d/b/a/e/a/p62;->e:I

    sub-int/2addr v1, v2

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v1

    if-eqz p1, :cond_1

    iget-object v2, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    iget v3, p0, Lc/d/b/a/e/a/p62;->e:I

    invoke-virtual {v2, p1, v3, p2, v1}, Lc/d/b/a/e/a/x32;->G([BIII)V

    add-int/2addr p2, v1

    :cond_1
    iget v2, p0, Lc/d/b/a/e/a/p62;->e:I

    add-int/2addr v2, v1

    iput v2, p0, Lc/d/b/a/e/a/p62;->e:I

    sub-int/2addr v0, v1

    goto :goto_0

    :cond_2
    :goto_1
    sub-int/2addr p3, v0

    return p3
.end method

.method public final available()I
    .locals 3

    .line 1
    iget v0, p0, Lc/d/b/a/e/a/p62;->f:I

    iget v1, p0, Lc/d/b/a/e/a/p62;->e:I

    iget-object v2, p0, Lc/d/b/a/e/a/p62;->h:Lc/d/b/a/e/a/q62;

    .line 2
    iget v2, v2, Lc/d/b/a/e/a/q62;->e:I

    add-int/2addr v0, v1

    sub-int/2addr v2, v0

    return v2
.end method

.method public final c()V
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/o62;

    iget-object v1, p0, Lc/d/b/a/e/a/p62;->h:Lc/d/b/a/e/a/q62;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/o62;-><init>(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/m62;)V

    iput-object v0, p0, Lc/d/b/a/e/a/p62;->b:Lc/d/b/a/e/a/o62;

    invoke-virtual {v0}, Lc/d/b/a/e/a/o62;->a()Lc/d/b/a/e/a/t32;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x32;->m()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/p62;->d:I

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/p62;->e:I

    iput v0, p0, Lc/d/b/a/e/a/p62;->f:I

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    if-eqz v0, :cond_1

    iget v0, p0, Lc/d/b/a/e/a/p62;->e:I

    iget v1, p0, Lc/d/b/a/e/a/p62;->d:I

    if-ne v0, v1, :cond_1

    iget v0, p0, Lc/d/b/a/e/a/p62;->f:I

    add-int/2addr v0, v1

    iput v0, p0, Lc/d/b/a/e/a/p62;->f:I

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/p62;->e:I

    iget-object v1, p0, Lc/d/b/a/e/a/p62;->b:Lc/d/b/a/e/a/o62;

    invoke-virtual {v1}, Lc/d/b/a/e/a/o62;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/p62;->b:Lc/d/b/a/e/a/o62;

    invoke-virtual {v0}, Lc/d/b/a/e/a/o62;->a()Lc/d/b/a/e/a/t32;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x32;->m()I

    move-result v0

    :goto_0
    iput v0, p0, Lc/d/b/a/e/a/p62;->d:I

    return-void

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final mark(I)V
    .locals 1

    iget p1, p0, Lc/d/b/a/e/a/p62;->f:I

    iget v0, p0, Lc/d/b/a/e/a/p62;->e:I

    add-int/2addr p1, v0

    iput p1, p0, Lc/d/b/a/e/a/p62;->g:I

    return-void
.end method

.method public final markSupported()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final read()I
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/e/a/p62;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/p62;->c:Lc/d/b/a/e/a/t32;

    if-nez v0, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    iget v1, p0, Lc/d/b/a/e/a/p62;->e:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lc/d/b/a/e/a/p62;->e:I

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/x32;->j(I)B

    move-result v0

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public final read([BII)I
    .locals 1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-ltz p2, :cond_2

    if-ltz p3, :cond_2

    array-length v0, p1

    sub-int/2addr v0, p2

    if-gt p3, v0, :cond_2

    invoke-virtual {p0, p1, p2, p3}, Lc/d/b/a/e/a/p62;->a([BII)I

    move-result p1

    if-nez p1, :cond_1

    if-gtz p3, :cond_0

    .line 1
    iget p1, p0, Lc/d/b/a/e/a/p62;->f:I

    iget p2, p0, Lc/d/b/a/e/a/p62;->e:I

    iget-object p3, p0, Lc/d/b/a/e/a/p62;->h:Lc/d/b/a/e/a/q62;

    .line 2
    iget p3, p3, Lc/d/b/a/e/a/q62;->e:I

    add-int/2addr p1, p2

    sub-int/2addr p3, p1

    if-eqz p3, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :cond_1
    :goto_0
    return p1

    .line 3
    :cond_2
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method

.method public final declared-synchronized reset()V
    .locals 3

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/p62;->c()V

    const/4 v0, 0x0

    const/4 v1, 0x0

    iget v2, p0, Lc/d/b/a/e/a/p62;->g:I

    invoke-virtual {p0, v0, v1, v2}, Lc/d/b/a/e/a/p62;->a([BII)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final skip(J)J
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_1

    const-wide/32 v0, 0x7fffffff

    cmp-long v2, p1, v0

    if-lez v2, :cond_0

    move-wide p1, v0

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    long-to-int p1, p1

    invoke-virtual {p0, v0, v1, p1}, Lc/d/b/a/e/a/p62;->a([BII)I

    move-result p1

    int-to-long p1, p1

    return-wide p1

    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method
