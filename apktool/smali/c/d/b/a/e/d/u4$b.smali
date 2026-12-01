.class public Lc/d/b/a/e/d/u4$b;
.super Lc/d/b/a/e/d/n3;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/u4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lc/d/b/a/e/d/u4<",
        "TMessageType;TBuilderType;>;BuilderType:",
        "Lc/d/b/a/e/d/u4$b<",
        "TMessageType;TBuilderType;>;>",
        "Lc/d/b/a/e/d/n3<",
        "TMessageType;TBuilderType;>;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/d/u4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TMessageType;"
        }
    .end annotation
.end field

.field public c:Lc/d/b/a/e/d/u4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TMessageType;"
        }
    .end annotation
.end field

.field public d:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/u4;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TMessageType;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/d/n3;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/d/u4$b;->b:Lc/d/b/a/e/d/u4;

    const/4 v0, 0x4

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1}, Lc/d/b/a/e/d/u4;->m(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4;

    iput-object p1, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    return-void
.end method


# virtual methods
.method public synthetic clone()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->b:Lc/d/b/a/e/d/u4;

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Lc/d/b/a/e/d/u4;->m(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/u4$b;

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->i()Lc/d/b/a/e/d/e6;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/d/u4;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/d/u4$b;->f(Lc/d/b/a/e/d/u4;)Lc/d/b/a/e/d/u4$b;

    return-object v0
.end method

.method public final synthetic e()Lc/d/b/a/e/d/e6;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->b:Lc/d/b/a/e/d/u4;

    return-object v0
.end method

.method public final f(Lc/d/b/a/e/d/u4;)Lc/d/b/a/e/d/u4$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TMessageType;)TBuilderType;"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    .line 1
    sget-object v1, Lc/d/b/a/e/d/p6;->c:Lc/d/b/a/e/d/p6;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/d/p6;->b(Ljava/lang/Object;)Lc/d/b/a/e/d/s6;

    move-result-object v1

    invoke-interface {v1, v0, p1}, Lc/d/b/a/e/d/s6;->g(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method

.method public final g([BILc/d/b/a/e/d/h4;)Lc/d/b/a/e/d/u4$b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lc/d/b/a/e/d/h4;",
            ")TBuilderType;"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    .line 1
    :cond_0
    :try_start_0
    sget-object v0, Lc/d/b/a/e/d/p6;->c:Lc/d/b/a/e/d/p6;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/d/p6;->b(Ljava/lang/Object;)Lc/d/b/a/e/d/s6;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    const/4 v5, 0x0

    new-instance v7, Lc/d/b/a/e/d/s3;

    invoke-direct {v7, p3}, Lc/d/b/a/e/d/s3;-><init>(Lc/d/b/a/e/d/h4;)V

    move-object v4, p1

    move v6, p2

    invoke-interface/range {v2 .. v7}, Lc/d/b/a/e/d/s6;->h(Ljava/lang/Object;[BIILc/d/b/a/e/d/s3;)V
    :try_end_0
    .catch Lc/d/b/a/e/d/e5; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    :goto_0
    new-instance p2, Ljava/lang/RuntimeException;

    const-string p3, "Reading from byte array should not throw IOException."

    invoke-direct {p2, p3, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_2
    invoke-static {}, Lc/d/b/a/e/d/e5;->a()Lc/d/b/a/e/d/e5;

    move-result-object p1

    throw p1

    :goto_1
    throw p1
.end method

.method public h()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    const/4 v1, 0x4

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Lc/d/b/a/e/d/u4;->m(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/u4;

    iget-object v1, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    .line 1
    sget-object v2, Lc/d/b/a/e/d/p6;->c:Lc/d/b/a/e/d/p6;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/d/p6;->b(Ljava/lang/Object;)Lc/d/b/a/e/d/s6;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Lc/d/b/a/e/d/s6;->g(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3
    iput-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    return-void
.end method

.method public i()Lc/d/b/a/e/d/e6;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    .line 2
    sget-object v1, Lc/d/b/a/e/d/p6;->c:Lc/d/b/a/e/d/p6;

    .line 3
    invoke-virtual {v1, v0}, Lc/d/b/a/e/d/p6;->b(Ljava/lang/Object;)Lc/d/b/a/e/d/s6;

    move-result-object v1

    invoke-interface {v1, v0}, Lc/d/b/a/e/d/s6;->d(Ljava/lang/Object;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    return-object v0
.end method

.method public j()Lc/d/b/a/e/d/e6;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->i()Lc/d/b/a/e/d/e6;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/u4;

    invoke-virtual {v0}, Lc/d/b/a/e/d/u4;->h0()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Lc/d/b/a/e/d/d7;

    invoke-direct {v0}, Lc/d/b/a/e/d/d7;-><init>()V

    throw v0
.end method
