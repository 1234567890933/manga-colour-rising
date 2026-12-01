.class public Lc/d/b/a/e/a/f92;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Iterator;
.implements Ljava/io/Closeable;
.implements Lc/d/b/a/e/a/uz;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lc/d/b/a/e/a/ty;",
        ">;",
        "Ljava/io/Closeable;",
        "Lc/d/b/a/e/a/uz;"
    }
.end annotation


# static fields
.field public static final h:Lc/d/b/a/e/a/ty;


# instance fields
.field public b:Lc/d/b/a/e/a/zv;

.field public c:Lc/d/b/a/e/a/aq;

.field public d:Lc/d/b/a/e/a/ty;

.field public e:J

.field public f:J

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ty;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/e92;

    invoke-direct {v0}, Lc/d/b/a/e/a/e92;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/f92;->h:Lc/d/b/a/e/a/ty;

    const-class v0, Lc/d/b/a/e/a/f92;

    invoke-static {v0}, Lc/d/b/a/e/a/k92;->b(Ljava/lang/Class;)Lc/d/b/a/e/a/k92;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lc/d/b/a/e/a/f92;->e:J

    iput-wide v0, p0, Lc/d/b/a/e/a/f92;->f:J

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f92;->g:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    return-void
.end method

.method public final f()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ty;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    sget-object v1, Lc/d/b/a/e/a/f92;->h:Lc/d/b/a/e/a/ty;

    if-eq v0, v1, :cond_0

    new-instance v0, Lc/d/b/a/e/a/j92;

    iget-object v1, p0, Lc/d/b/a/e/a/f92;->g:Ljava/util/List;

    invoke-direct {v0, v1, p0}, Lc/d/b/a/e/a/j92;-><init>(Ljava/util/List;Ljava/util/Iterator;)V

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/f92;->g:Ljava/util/List;

    return-object v0
.end method

.method public final g()Lc/d/b/a/e/a/ty;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    if-eqz v0, :cond_1

    sget-object v1, Lc/d/b/a/e/a/f92;->h:Lc/d/b/a/e/a/ty;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    return-object v0

    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    if-eqz v0, :cond_2

    iget-wide v1, p0, Lc/d/b/a/e/a/f92;->e:J

    iget-wide v3, p0, Lc/d/b/a/e/a/f92;->f:J

    cmp-long v1, v1, v3

    if-gez v1, :cond_2

    :try_start_0
    monitor-enter v0
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v1, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    iget-wide v2, p0, Lc/d/b/a/e/a/f92;->e:J

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/aq;->d(J)V

    iget-object v1, p0, Lc/d/b/a/e/a/f92;->b:Lc/d/b/a/e/a/zv;

    iget-object v2, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lc/d/b/a/e/a/av;

    :try_start_2
    invoke-virtual {v1, v2, p0}, Lc/d/b/a/e/a/av;->b(Lc/d/b/a/e/a/aq;Lc/d/b/a/e/a/uz;)Lc/d/b/a/e/a/ty;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    invoke-virtual {v2}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v2

    iput-wide v2, p0, Lc/d/b/a/e/a/f92;->e:J

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    throw v1
    :try_end_3
    .catch Ljava/io/EOFException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    :catch_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :catch_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_2
    sget-object v0, Lc/d/b/a/e/a/f92;->h:Lc/d/b/a/e/a/ty;

    iput-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final hasNext()Z
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    sget-object v1, Lc/d/b/a/e/a/f92;->h:Lc/d/b/a/e/a/ty;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    return v2

    :cond_0
    const/4 v1, 0x1

    if-eqz v0, :cond_1

    return v1

    :cond_1
    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/f92;->g()Lc/d/b/a/e/a/ty;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_0

    return v1

    :catch_0
    sget-object v0, Lc/d/b/a/e/a/f92;->h:Lc/d/b/a/e/a/ty;

    iput-object v0, p0, Lc/d/b/a/e/a/f92;->d:Lc/d/b/a/e/a/ty;

    return v2
.end method

.method public final bridge synthetic next()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/f92;->g()Lc/d/b/a/e/a/ty;

    move-result-object v0

    return-object v0
.end method

.method public final remove()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/f92;->g:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    if-lez v1, :cond_0

    const-string v2, ";"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    iget-object v2, p0, Lc/d/b/a/e/a/f92;->g:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ty;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
