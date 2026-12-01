.class public final Lc/d/b/a/e/a/j62;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final c:Lc/d/b/a/e/a/j62;


# instance fields
.field public final a:Lc/d/b/a/e/a/s62;

.field public final b:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/lang/Class<",
            "*>;",
            "Lc/d/b/a/e/a/r62<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/j62;

    invoke-direct {v0}, Lc/d/b/a/e/a/j62;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/j62;->c:Lc/d/b/a/e/a/j62;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/j62;->b:Ljava/util/concurrent/ConcurrentMap;

    new-instance v0, Lc/d/b/a/e/a/u52;

    invoke-direct {v0}, Lc/d/b/a/e/a/u52;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/j62;->a:Lc/d/b/a/e/a/s62;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lc/d/b/a/e/a/r62;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lc/d/b/a/e/a/r62<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    const-string v0, "messageType"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/j62;->b:Ljava/util/concurrent/ConcurrentMap;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ConcurrentMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/r62;

    if-nez v0, :cond_c

    iget-object v0, p0, Lc/d/b/a/e/a/j62;->a:Lc/d/b/a/e/a/s62;

    check-cast v0, Lc/d/b/a/e/a/u52;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    const-class v1, Lc/d/b/a/e/a/x42;

    sget-object v2, Lc/d/b/a/e/a/t62;->a:Ljava/lang/Class;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, Lc/d/b/a/e/a/t62;->a:Ljava/lang/Class;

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
    iget-object v0, v0, Lc/d/b/a/e/a/u52;->a:Lc/d/b/a/e/a/a62;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/a62;->b(Ljava/lang/Class;)Lc/d/b/a/e/a/z52;

    move-result-object v2

    invoke-interface {v2}, Lc/d/b/a/e/a/z52;->zza()Z

    move-result v0

    const-string v3, "Protobuf runtime is not correctly loaded."

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v0, :cond_4

    if-eqz v1, :cond_2

    .line 6
    sget-object v0, Lc/d/b/a/e/a/t62;->d:Lc/d/b/a/e/a/f72;

    .line 7
    sget-object v1, Lc/d/b/a/e/a/n42;->a:Lc/d/b/a/e/a/l42;

    sget-object v1, Lc/d/b/a/e/a/n42;->a:Lc/d/b/a/e/a/l42;

    invoke-interface {v2}, Lc/d/b/a/e/a/z52;->a()Lc/d/b/a/e/a/b62;

    move-result-object v2

    .line 8
    new-instance v3, Lc/d/b/a/e/a/f62;

    invoke-direct {v3, v0, v1, v2}, Lc/d/b/a/e/a/f62;-><init>(Lc/d/b/a/e/a/f72;Lc/d/b/a/e/a/l42;Lc/d/b/a/e/a/b62;)V

    :goto_1
    move-object v0, v3

    goto/16 :goto_5

    .line 9
    :cond_2
    sget-object v0, Lc/d/b/a/e/a/t62;->b:Lc/d/b/a/e/a/f72;

    .line 10
    sget-object v1, Lc/d/b/a/e/a/n42;->b:Lc/d/b/a/e/a/l42;

    if-eqz v1, :cond_3

    .line 11
    invoke-interface {v2}, Lc/d/b/a/e/a/z52;->a()Lc/d/b/a/e/a/b62;

    move-result-object v2

    .line 12
    new-instance v3, Lc/d/b/a/e/a/f62;

    invoke-direct {v3, v0, v1, v2}, Lc/d/b/a/e/a/f62;-><init>(Lc/d/b/a/e/a/f72;Lc/d/b/a/e/a/l42;Lc/d/b/a/e/a/b62;)V

    goto :goto_1

    .line 13
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const/4 v0, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_7

    .line 14
    invoke-interface {v2}, Lc/d/b/a/e/a/z52;->b()I

    move-result v1

    if-ne v1, v4, :cond_5

    move v0, v4

    :cond_5
    if-eqz v0, :cond_6

    .line 15
    sget-object v0, Lc/d/b/a/e/a/h62;->b:Lc/d/b/a/e/a/g62;

    .line 16
    sget-object v1, Lc/d/b/a/e/a/q52;->b:Lc/d/b/a/e/a/q52;

    .line 17
    sget-object v3, Lc/d/b/a/e/a/t62;->d:Lc/d/b/a/e/a/f72;

    .line 18
    sget-object v4, Lc/d/b/a/e/a/n42;->a:Lc/d/b/a/e/a/l42;

    sget-object v5, Lc/d/b/a/e/a/n42;->a:Lc/d/b/a/e/a/l42;

    goto :goto_2

    .line 19
    :cond_6
    sget-object v0, Lc/d/b/a/e/a/h62;->b:Lc/d/b/a/e/a/g62;

    .line 20
    sget-object v1, Lc/d/b/a/e/a/q52;->b:Lc/d/b/a/e/a/q52;

    .line 21
    sget-object v3, Lc/d/b/a/e/a/t62;->d:Lc/d/b/a/e/a/f72;

    .line 22
    :goto_2
    sget-object v4, Lc/d/b/a/e/a/y52;->b:Lc/d/b/a/e/a/x52;

    goto :goto_3

    .line 23
    :cond_7
    invoke-interface {v2}, Lc/d/b/a/e/a/z52;->b()I

    move-result v1

    if-ne v1, v4, :cond_8

    move v0, v4

    :cond_8
    if-eqz v0, :cond_a

    .line 24
    sget-object v0, Lc/d/b/a/e/a/h62;->a:Lc/d/b/a/e/a/g62;

    .line 25
    sget-object v1, Lc/d/b/a/e/a/q52;->a:Lc/d/b/a/e/a/q52;

    .line 26
    sget-object v4, Lc/d/b/a/e/a/t62;->b:Lc/d/b/a/e/a/f72;

    .line 27
    sget-object v5, Lc/d/b/a/e/a/n42;->b:Lc/d/b/a/e/a/l42;

    if-eqz v5, :cond_9

    .line 28
    sget-object v3, Lc/d/b/a/e/a/y52;->a:Lc/d/b/a/e/a/x52;

    move-object v7, v3

    move-object v6, v5

    move-object v3, v0

    move-object v5, v4

    move-object v4, v1

    goto :goto_4

    .line 29
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 30
    :cond_a
    sget-object v0, Lc/d/b/a/e/a/h62;->a:Lc/d/b/a/e/a/g62;

    .line 31
    sget-object v1, Lc/d/b/a/e/a/q52;->a:Lc/d/b/a/e/a/q52;

    .line 32
    sget-object v3, Lc/d/b/a/e/a/t62;->c:Lc/d/b/a/e/a/f72;

    .line 33
    sget-object v4, Lc/d/b/a/e/a/y52;->a:Lc/d/b/a/e/a/x52;

    :goto_3
    move-object v7, v4

    move-object v6, v5

    move-object v4, v1

    move-object v5, v3

    move-object v3, v0

    .line 34
    :goto_4
    invoke-static/range {v2 .. v7}, Lc/d/b/a/e/a/e62;->E(Lc/d/b/a/e/a/z52;Lc/d/b/a/e/a/g62;Lc/d/b/a/e/a/q52;Lc/d/b/a/e/a/f72;Lc/d/b/a/e/a/l42;Lc/d/b/a/e/a/x52;)Lc/d/b/a/e/a/e62;

    move-result-object v0

    .line 35
    :goto_5
    iget-object v1, p0, Lc/d/b/a/e/a/j62;->b:Ljava/util/concurrent/ConcurrentMap;

    invoke-interface {v1, p1, v0}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/r62;

    if-nez p1, :cond_b

    goto :goto_6

    :cond_b
    return-object p1

    :cond_c
    :goto_6
    return-object v0
.end method
