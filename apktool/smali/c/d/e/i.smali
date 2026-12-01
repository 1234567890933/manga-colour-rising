.class public final Lc/d/e/i;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/e/i$a;
    }
.end annotation


# static fields
.field public static final i:Lc/d/e/b0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/b0/a<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/util/Map<",
            "Lc/d/e/b0/a<",
            "*>;",
            "Lc/d/e/i$a<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lc/d/e/b0/a<",
            "*>;",
            "Lc/d/e/x<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/e/a0/g;

.field public final d:Lc/d/e/a0/z/d;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/e/y;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Z

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/e/y;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/e/y;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    const-class v0, Ljava/lang/Object;

    .line 1
    new-instance v1, Lc/d/e/b0/a;

    invoke-direct {v1, v0}, Lc/d/e/b0/a;-><init>(Ljava/lang/reflect/Type;)V

    .line 2
    sput-object v1, Lc/d/e/i;->i:Lc/d/e/b0/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 9

    sget-object v0, Lc/d/e/a0/o;->d:Lc/d/e/a0/o;

    sget-object v1, Lc/d/e/c;->b:Lc/d/e/c;

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v2

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v3

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v4

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v6, Ljava/lang/ThreadLocal;

    invoke-direct {v6}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v6, p0, Lc/d/e/i;->a:Ljava/lang/ThreadLocal;

    new-instance v6, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v6}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v6, p0, Lc/d/e/i;->b:Ljava/util/Map;

    new-instance v6, Lc/d/e/a0/g;

    invoke-direct {v6, v2}, Lc/d/e/a0/g;-><init>(Ljava/util/Map;)V

    iput-object v6, p0, Lc/d/e/i;->c:Lc/d/e/a0/g;

    const/4 v2, 0x1

    iput-boolean v2, p0, Lc/d/e/i;->f:Z

    iput-object v3, p0, Lc/d/e/i;->g:Ljava/util/List;

    iput-object v4, p0, Lc/d/e/i;->h:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    sget-object v3, Lc/d/e/a0/z/o;->Y:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/h;->b:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    sget-object v3, Lc/d/e/a0/z/o;->D:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->m:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->g:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->i:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->k:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2
    sget-object v3, Lc/d/e/a0/z/o;->t:Lc/d/e/x;

    .line 3
    sget-object v4, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const-class v5, Ljava/lang/Long;

    .line 4
    new-instance v7, Lc/d/e/a0/z/q;

    invoke-direct {v7, v4, v5, v3}, Lc/d/e/a0/z/q;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lc/d/e/x;)V

    .line 5
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v4, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    const-class v5, Ljava/lang/Double;

    .line 6
    new-instance v7, Lc/d/e/e;

    invoke-direct {v7, p0}, Lc/d/e/e;-><init>(Lc/d/e/i;)V

    .line 7
    new-instance v8, Lc/d/e/a0/z/q;

    invoke-direct {v8, v4, v5, v7}, Lc/d/e/a0/z/q;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lc/d/e/x;)V

    .line 8
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v4, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const-class v5, Ljava/lang/Float;

    .line 9
    new-instance v7, Lc/d/e/f;

    invoke-direct {v7, p0}, Lc/d/e/f;-><init>(Lc/d/e/i;)V

    .line 10
    new-instance v8, Lc/d/e/a0/z/q;

    invoke-direct {v8, v4, v5, v7}, Lc/d/e/a0/z/q;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lc/d/e/x;)V

    .line 11
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v4, Lc/d/e/a0/z/o;->x:Lc/d/e/y;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v4, Lc/d/e/a0/z/o;->o:Lc/d/e/y;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v4, Lc/d/e/a0/z/o;->q:Lc/d/e/y;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-class v4, Ljava/util/concurrent/atomic/AtomicLong;

    .line 12
    new-instance v5, Lc/d/e/g;

    invoke-direct {v5, v3}, Lc/d/e/g;-><init>(Lc/d/e/x;)V

    .line 13
    new-instance v7, Lc/d/e/w;

    invoke-direct {v7, v5}, Lc/d/e/w;-><init>(Lc/d/e/x;)V

    .line 14
    new-instance v5, Lc/d/e/a0/z/p;

    invoke-direct {v5, v4, v7}, Lc/d/e/a0/z/p;-><init>(Ljava/lang/Class;Lc/d/e/x;)V

    .line 15
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-class v4, Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 16
    new-instance v5, Lc/d/e/h;

    invoke-direct {v5, v3}, Lc/d/e/h;-><init>(Lc/d/e/x;)V

    .line 17
    new-instance v3, Lc/d/e/w;

    invoke-direct {v3, v5}, Lc/d/e/w;-><init>(Lc/d/e/x;)V

    .line 18
    new-instance v5, Lc/d/e/a0/z/p;

    invoke-direct {v5, v4, v3}, Lc/d/e/a0/z/p;-><init>(Ljava/lang/Class;Lc/d/e/x;)V

    .line 19
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->s:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->z:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->F:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->H:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-class v3, Ljava/math/BigDecimal;

    sget-object v4, Lc/d/e/a0/z/o;->B:Lc/d/e/x;

    .line 20
    new-instance v5, Lc/d/e/a0/z/p;

    invoke-direct {v5, v3, v4}, Lc/d/e/a0/z/p;-><init>(Ljava/lang/Class;Lc/d/e/x;)V

    .line 21
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-class v3, Ljava/math/BigInteger;

    sget-object v4, Lc/d/e/a0/z/o;->C:Lc/d/e/x;

    .line 22
    new-instance v5, Lc/d/e/a0/z/p;

    invoke-direct {v5, v3, v4}, Lc/d/e/a0/z/p;-><init>(Ljava/lang/Class;Lc/d/e/x;)V

    .line 23
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->J:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->L:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->P:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->R:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->W:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->N:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->d:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/c;->b:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->U:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/l;->b:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/k;->b:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->S:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/a;->c:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lc/d/e/a0/z/o;->b:Lc/d/e/y;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Lc/d/e/a0/z/b;

    invoke-direct {v3, v6}, Lc/d/e/a0/z/b;-><init>(Lc/d/e/a0/g;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Lc/d/e/a0/z/g;

    const/4 v4, 0x0

    invoke-direct {v3, v6, v4}, Lc/d/e/a0/z/g;-><init>(Lc/d/e/a0/g;Z)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Lc/d/e/a0/z/d;

    invoke-direct {v3, v6}, Lc/d/e/a0/z/d;-><init>(Lc/d/e/a0/g;)V

    iput-object v3, p0, Lc/d/e/i;->d:Lc/d/e/a0/z/d;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v4, Lc/d/e/a0/z/o;->Z:Lc/d/e/y;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v4, Lc/d/e/a0/z/j;

    invoke-direct {v4, v6, v1, v0, v3}, Lc/d/e/a0/z/j;-><init>(Lc/d/e/a0/g;Lc/d/e/d;Lc/d/e/a0/o;Lc/d/e/a0/z/d;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lc/d/e/i;->e:Ljava/util/List;

    return-void
.end method

.method public static a(D)V
    .locals 2

    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p0, " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Type;",
            ")TT;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    new-instance v1, Ljava/io/StringReader;

    invoke-direct {v1, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 1
    new-instance p1, Lc/d/e/c0/a;

    invoke-direct {p1, v1}, Lc/d/e/c0/a;-><init>(Ljava/io/Reader;)V

    const/4 v1, 0x0

    .line 2
    iput-boolean v1, p1, Lc/d/e/c0/a;->c:Z

    const/4 v2, 0x1

    .line 3
    iput-boolean v2, p1, Lc/d/e/c0/a;->c:Z

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lc/d/e/c0/a;->x()Lc/d/e/c0/b;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    new-instance v2, Lc/d/e/b0/a;

    invoke-direct {v2, p2}, Lc/d/e/b0/a;-><init>(Ljava/lang/reflect/Type;)V

    .line 6
    invoke-virtual {p0, v2}, Lc/d/e/i;->c(Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object p2

    invoke-virtual {p2, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/AssertionError; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception p2

    move v2, v1

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_3

    :catch_1
    move-exception p2

    :try_start_2
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "AssertionError (GSON 2.8.6): "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/AssertionError;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, p2}, Ljava/lang/AssertionError;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0

    :catch_2
    move-exception p2

    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p2}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_3
    move-exception p2

    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p2}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catch_4
    move-exception p2

    :goto_0
    if-eqz v2, :cond_3

    .line 7
    :goto_1
    iput-boolean v1, p1, Lc/d/e/c0/a;->c:Z

    if-eqz v0, :cond_2

    .line 8
    :try_start_3
    invoke-virtual {p1}, Lc/d/e/c0/a;->x()Lc/d/e/c0/b;

    move-result-object p1

    sget-object p2, Lc/d/e/c0/b;->k:Lc/d/e/c0/b;

    if-ne p1, p2, :cond_1

    goto :goto_2

    :cond_1
    new-instance p1, Lc/d/e/o;

    const-string p2, "JSON document was not fully consumed."

    invoke-direct {p1, p2}, Lc/d/e/o;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_3
    .catch Lc/d/e/c0/d; {:try_start_3 .. :try_end_3} :catch_6
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_5

    :catch_5
    move-exception p1

    new-instance p2, Lc/d/e/o;

    invoke-direct {p2, p1}, Lc/d/e/o;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catch_6
    move-exception p1

    new-instance p2, Lc/d/e/v;

    invoke-direct {p2, p1}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_2
    :goto_2
    return-object v0

    .line 9
    :cond_3
    :try_start_4
    new-instance v0, Lc/d/e/v;

    invoke-direct {v0, p2}, Lc/d/e/v;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 10
    :goto_3
    iput-boolean v1, p1, Lc/d/e/c0/a;->c:Z

    .line 11
    throw p2
.end method

.method public c(Lc/d/e/b0/a;)Lc/d/e/x;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/e/b0/a<",
            "TT;>;)",
            "Lc/d/e/x<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/i;->b:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/e/x;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/e/i;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lc/d/e/i;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    const/4 v1, 0x1

    :cond_1
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/e/i$a;

    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    :try_start_0
    new-instance v2, Lc/d/e/i$a;

    invoke-direct {v2}, Lc/d/e/i$a;-><init>()V

    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, p0, Lc/d/e/i;->e:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/e/y;

    invoke-interface {v4, p0, p1}, Lc/d/e/y;->a(Lc/d/e/i;Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 1
    iget-object v3, v2, Lc/d/e/i$a;->a:Lc/d/e/x;

    if-nez v3, :cond_5

    iput-object v4, v2, Lc/d/e/i$a;->a:Lc/d/e/x;

    .line 2
    iget-object v2, p0, Lc/d/e/i;->b:Ljava/util/Map;

    invoke-interface {v2, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v1, :cond_4

    iget-object p1, p0, Lc/d/e/i;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    :cond_4
    return-object v4

    .line 3
    :cond_5
    :try_start_1
    new-instance v2, Ljava/lang/AssertionError;

    invoke-direct {v2}, Ljava/lang/AssertionError;-><init>()V

    throw v2

    .line 4
    :cond_6
    new-instance v2, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "GSON (2.8.6) cannot handle "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v2

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v1, :cond_7

    iget-object p1, p0, Lc/d/e/i;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    :cond_7
    throw v2
.end method

.method public d(Lc/d/e/y;Lc/d/e/b0/a;)Lc/d/e/x;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/e/y;",
            "Lc/d/e/b0/a<",
            "TT;>;)",
            "Lc/d/e/x<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/i;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p1, p0, Lc/d/e/i;->d:Lc/d/e/a0/z/d;

    :cond_0
    const/4 v0, 0x0

    iget-object v1, p0, Lc/d/e/i;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/e/y;

    if-nez v0, :cond_2

    if-ne v2, p1, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    invoke-interface {v2, p0, p2}, Lc/d/e/y;->a(Lc/d/e/i;Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v2

    if-eqz v2, :cond_1

    return-object v2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "GSON cannot serialize "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public e(Ljava/io/Writer;)Lc/d/e/c0/c;
    .locals 1

    new-instance v0, Lc/d/e/c0/c;

    invoke-direct {v0, p1}, Lc/d/e/c0/c;-><init>(Ljava/io/Writer;)V

    const/4 p1, 0x0

    .line 1
    iput-boolean p1, v0, Lc/d/e/c0/c;->j:Z

    return-object v0
.end method

.method public f(Ljava/lang/Object;)Ljava/lang/String;
    .locals 3

    if-nez p1, :cond_0

    sget-object p1, Lc/d/e/p;->a:Lc/d/e/p;

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Lc/d/e/i;->e(Ljava/io/Writer;)Lc/d/e/c0/c;

    move-result-object v1

    invoke-virtual {p0, p1, v1}, Lc/d/e/i;->g(Lc/d/e/n;Lc/d/e/c0/c;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    .line 4
    new-instance v0, Lc/d/e/o;

    invoke-direct {v0, p1}, Lc/d/e/o;-><init>(Ljava/lang/Throwable;)V

    throw v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    .line 6
    new-instance v1, Ljava/io/StringWriter;

    invoke-direct {v1}, Ljava/io/StringWriter;-><init>()V

    .line 7
    :try_start_1
    invoke-virtual {p0, v1}, Lc/d/e/i;->e(Ljava/io/Writer;)Lc/d/e/c0/c;

    move-result-object v2

    invoke-virtual {p0, p1, v0, v2}, Lc/d/e/i;->h(Ljava/lang/Object;Ljava/lang/reflect/Type;Lc/d/e/c0/c;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 8
    invoke-virtual {v1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catch_1
    move-exception p1

    .line 9
    new-instance v0, Lc/d/e/o;

    invoke-direct {v0, p1}, Lc/d/e/o;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public g(Lc/d/e/n;Lc/d/e/c0/c;)V
    .locals 6

    .line 1
    iget-boolean v0, p2, Lc/d/e/c0/c;->g:Z

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, p2, Lc/d/e/c0/c;->g:Z

    .line 3
    iget-boolean v1, p2, Lc/d/e/c0/c;->h:Z

    .line 4
    iget-boolean v2, p0, Lc/d/e/i;->f:Z

    .line 5
    iput-boolean v2, p2, Lc/d/e/c0/c;->h:Z

    .line 6
    iget-boolean v2, p2, Lc/d/e/c0/c;->j:Z

    const/4 v3, 0x0

    .line 7
    iput-boolean v3, p2, Lc/d/e/c0/c;->j:Z

    .line 8
    :try_start_0
    sget-object v3, Lc/d/e/a0/z/o;->X:Lc/d/e/x;

    invoke-virtual {v3, p2, p1}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iput-boolean v0, p2, Lc/d/e/c0/c;->g:Z

    .line 10
    iput-boolean v1, p2, Lc/d/e/c0/c;->h:Z

    .line 11
    iput-boolean v2, p2, Lc/d/e/c0/c;->j:Z

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 12
    :try_start_1
    new-instance v3, Ljava/lang/AssertionError;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "AssertionError (GSON 2.8.6): "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/AssertionError;->getMessage()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v3, p1}, Ljava/lang/AssertionError;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v3

    :catch_1
    move-exception p1

    new-instance v3, Lc/d/e/o;

    invoke-direct {v3, p1}, Lc/d/e/o;-><init>(Ljava/lang/Throwable;)V

    throw v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    :goto_0
    iput-boolean v0, p2, Lc/d/e/c0/c;->g:Z

    .line 14
    iput-boolean v1, p2, Lc/d/e/c0/c;->h:Z

    .line 15
    iput-boolean v2, p2, Lc/d/e/c0/c;->j:Z

    .line 16
    throw p1
.end method

.method public h(Ljava/lang/Object;Ljava/lang/reflect/Type;Lc/d/e/c0/c;)V
    .locals 5

    .line 1
    new-instance v0, Lc/d/e/b0/a;

    invoke-direct {v0, p2}, Lc/d/e/b0/a;-><init>(Ljava/lang/reflect/Type;)V

    .line 2
    invoke-virtual {p0, v0}, Lc/d/e/i;->c(Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object p2

    .line 3
    iget-boolean v0, p3, Lc/d/e/c0/c;->g:Z

    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p3, Lc/d/e/c0/c;->g:Z

    .line 5
    iget-boolean v1, p3, Lc/d/e/c0/c;->h:Z

    .line 6
    iget-boolean v2, p0, Lc/d/e/i;->f:Z

    .line 7
    iput-boolean v2, p3, Lc/d/e/c0/c;->h:Z

    .line 8
    iget-boolean v2, p3, Lc/d/e/c0/c;->j:Z

    const/4 v3, 0x0

    .line 9
    iput-boolean v3, p3, Lc/d/e/c0/c;->j:Z

    .line 10
    :try_start_0
    invoke-virtual {p2, p3, p1}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iput-boolean v0, p3, Lc/d/e/c0/c;->g:Z

    .line 12
    iput-boolean v1, p3, Lc/d/e/c0/c;->h:Z

    .line 13
    iput-boolean v2, p3, Lc/d/e/c0/c;->j:Z

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 14
    :try_start_1
    new-instance p2, Ljava/lang/AssertionError;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "AssertionError (GSON 2.8.6): "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/AssertionError;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p2, v3}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p2, p1}, Ljava/lang/AssertionError;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw p2

    :catch_1
    move-exception p1

    new-instance p2, Lc/d/e/o;

    invoke-direct {p2, p1}, Lc/d/e/o;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    :goto_0
    iput-boolean v0, p3, Lc/d/e/c0/c;->g:Z

    .line 16
    iput-boolean v1, p3, Lc/d/e/c0/c;->h:Z

    .line 17
    iput-boolean v2, p3, Lc/d/e/c0/c;->j:Z

    .line 18
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "{serializeNulls:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ",factories:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/d/e/i;->e:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ",instanceCreators:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/d/e/i;->c:Lc/d/e/a0/g;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
