.class public final Lc/d/b/a/e/d/p6;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final c:Lc/d/b/a/e/d/p6;


# instance fields
.field public final a:Lc/d/b/a/e/d/r6;

.field public final b:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/lang/Class<",
            "*>;",
            "Lc/d/b/a/e/d/s6<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/d/p6;

    invoke-direct {v0}, Lc/d/b/a/e/d/p6;-><init>()V

    sput-object v0, Lc/d/b/a/e/d/p6;->c:Lc/d/b/a/e/d/p6;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/d/p6;->b:Ljava/util/concurrent/ConcurrentMap;

    new-instance v0, Lc/d/b/a/e/d/r5;

    invoke-direct {v0}, Lc/d/b/a/e/d/r5;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/d/p6;->a:Lc/d/b/a/e/d/r6;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lc/d/b/a/e/d/s6;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lc/d/b/a/e/d/s6<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/d/w4;->a:Ljava/nio/charset/Charset;

    const-string v0, "messageType"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/d/p6;->b:Ljava/util/concurrent/ConcurrentMap;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ConcurrentMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/s6;

    if-nez v0, :cond_b

    iget-object v0, p0, Lc/d/b/a/e/d/p6;->a:Lc/d/b/a/e/d/r6;

    check-cast v0, Lc/d/b/a/e/d/r5;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    const-class v1, Lc/d/b/a/e/d/u4;

    sget-object v2, Lc/d/b/a/e/d/u6;->a:Ljava/lang/Class;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, Lc/d/b/a/e/d/u6;->a:Ljava/lang/Class;

    if-eqz v2, :cond_1

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Message classes must extend GeneratedMessage or GeneratedMessageLite"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 5
    :cond_1
    :goto_0
    iget-object v0, v0, Lc/d/b/a/e/d/r5;->a:Lc/d/b/a/e/d/b6;

    invoke-interface {v0, p1}, Lc/d/b/a/e/d/b6;->a(Ljava/lang/Class;)Lc/d/b/a/e/d/c6;

    move-result-object v2

    invoke-interface {v2}, Lc/d/b/a/e/d/c6;->a()Z

    move-result v0

    const-string v3, "Protobuf runtime is not correctly loaded."

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v0, :cond_4

    if-eqz v1, :cond_2

    .line 6
    sget-object v0, Lc/d/b/a/e/d/u6;->d:Lc/d/b/a/e/d/f7;

    .line 7
    sget-object v1, Lc/d/b/a/e/d/k4;->a:Lc/d/b/a/e/d/j4;

    sget-object v1, Lc/d/b/a/e/d/k4;->a:Lc/d/b/a/e/d/j4;

    invoke-interface {v2}, Lc/d/b/a/e/d/c6;->b()Lc/d/b/a/e/d/e6;

    move-result-object v2

    .line 8
    new-instance v3, Lc/d/b/a/e/d/i6;

    invoke-direct {v3, v0, v1, v2}, Lc/d/b/a/e/d/i6;-><init>(Lc/d/b/a/e/d/f7;Lc/d/b/a/e/d/j4;Lc/d/b/a/e/d/e6;)V

    :goto_1
    move-object v0, v3

    goto :goto_4

    .line 9
    :cond_2
    sget-object v0, Lc/d/b/a/e/d/u6;->b:Lc/d/b/a/e/d/f7;

    .line 10
    sget-object v1, Lc/d/b/a/e/d/k4;->b:Lc/d/b/a/e/d/j4;

    if-eqz v1, :cond_3

    .line 11
    invoke-interface {v2}, Lc/d/b/a/e/d/c6;->b()Lc/d/b/a/e/d/e6;

    move-result-object v2

    .line 12
    new-instance v3, Lc/d/b/a/e/d/i6;

    invoke-direct {v3, v0, v1, v2}, Lc/d/b/a/e/d/i6;-><init>(Lc/d/b/a/e/d/f7;Lc/d/b/a/e/d/j4;Lc/d/b/a/e/d/e6;)V

    goto :goto_1

    .line 13
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const/4 v0, 0x0

    const/4 v4, 0x1

    if-eqz v1, :cond_7

    .line 14
    invoke-interface {v2}, Lc/d/b/a/e/d/c6;->zza()I

    move-result v1

    if-ne v1, v4, :cond_5

    move v0, v4

    :cond_5
    if-eqz v0, :cond_6

    .line 15
    sget-object v3, Lc/d/b/a/e/d/m6;->b:Lc/d/b/a/e/d/k6;

    .line 16
    sget-object v4, Lc/d/b/a/e/d/o5;->b:Lc/d/b/a/e/d/o5;

    .line 17
    sget-object v5, Lc/d/b/a/e/d/u6;->d:Lc/d/b/a/e/d/f7;

    .line 18
    sget-object v0, Lc/d/b/a/e/d/k4;->a:Lc/d/b/a/e/d/j4;

    sget-object v6, Lc/d/b/a/e/d/k4;->a:Lc/d/b/a/e/d/j4;

    goto :goto_2

    .line 19
    :cond_6
    sget-object v3, Lc/d/b/a/e/d/m6;->b:Lc/d/b/a/e/d/k6;

    .line 20
    sget-object v4, Lc/d/b/a/e/d/o5;->b:Lc/d/b/a/e/d/o5;

    .line 21
    sget-object v5, Lc/d/b/a/e/d/u6;->d:Lc/d/b/a/e/d/f7;

    const/4 v6, 0x0

    .line 22
    :goto_2
    sget-object v7, Lc/d/b/a/e/d/z5;->b:Lc/d/b/a/e/d/x5;

    goto :goto_3

    .line 23
    :cond_7
    invoke-interface {v2}, Lc/d/b/a/e/d/c6;->zza()I

    move-result v1

    if-ne v1, v4, :cond_8

    move v0, v4

    :cond_8
    if-eqz v0, :cond_a

    .line 24
    sget-object v0, Lc/d/b/a/e/d/m6;->a:Lc/d/b/a/e/d/k6;

    .line 25
    sget-object v4, Lc/d/b/a/e/d/o5;->a:Lc/d/b/a/e/d/o5;

    .line 26
    sget-object v5, Lc/d/b/a/e/d/u6;->b:Lc/d/b/a/e/d/f7;

    .line 27
    sget-object v6, Lc/d/b/a/e/d/k4;->b:Lc/d/b/a/e/d/j4;

    if-eqz v6, :cond_9

    .line 28
    sget-object v7, Lc/d/b/a/e/d/z5;->a:Lc/d/b/a/e/d/x5;

    move-object v3, v0

    goto :goto_3

    .line 29
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 30
    :cond_a
    sget-object v3, Lc/d/b/a/e/d/m6;->a:Lc/d/b/a/e/d/k6;

    .line 31
    sget-object v4, Lc/d/b/a/e/d/o5;->a:Lc/d/b/a/e/d/o5;

    .line 32
    sget-object v5, Lc/d/b/a/e/d/u6;->c:Lc/d/b/a/e/d/f7;

    const/4 v6, 0x0

    .line 33
    sget-object v7, Lc/d/b/a/e/d/z5;->a:Lc/d/b/a/e/d/x5;

    .line 34
    :goto_3
    invoke-static/range {v2 .. v7}, Lc/d/b/a/e/d/g6;->m(Lc/d/b/a/e/d/c6;Lc/d/b/a/e/d/k6;Lc/d/b/a/e/d/o5;Lc/d/b/a/e/d/f7;Lc/d/b/a/e/d/j4;Lc/d/b/a/e/d/x5;)Lc/d/b/a/e/d/g6;

    move-result-object v0

    .line 35
    :goto_4
    iget-object v1, p0, Lc/d/b/a/e/d/p6;->b:Ljava/util/concurrent/ConcurrentMap;

    invoke-interface {v1, p1, v0}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/s6;

    if-eqz p1, :cond_b

    move-object v0, p1

    :cond_b
    return-object v0
.end method

.method public final b(Ljava/lang/Object;)Lc/d/b/a/e/d/s6;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lc/d/b/a/e/d/s6<",
            "TT;>;"
        }
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/d/p6;->a(Ljava/lang/Class;)Lc/d/b/a/e/d/s6;

    move-result-object p1

    return-object p1
.end method
