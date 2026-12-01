.class public final Lc/d/b/a/e/a/tj;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/yj;


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static final l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/concurrent/Future<",
            "Ljava/lang/Void;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc/d/b/a/e/a/c82;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public final b:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/x82;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public final e:Landroid/content/Context;

.field public f:Z

.field public final g:Lc/d/b/a/e/a/wj;

.field public final h:Ljava/lang/Object;

.field public i:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j:Z

.field public k:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/tj;->l:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/wj;Ljava/lang/String;Lc/d/b/a/e/a/vj;[B)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p5, Ljava/util/ArrayList;

    invoke-direct {p5}, Ljava/util/ArrayList;-><init>()V

    iput-object p5, p0, Lc/d/b/a/e/a/tj;->c:Ljava/util/List;

    new-instance p5, Ljava/util/ArrayList;

    invoke-direct {p5}, Ljava/util/ArrayList;-><init>()V

    iput-object p5, p0, Lc/d/b/a/e/a/tj;->d:Ljava/util/List;

    new-instance p5, Ljava/lang/Object;

    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    iput-object p5, p0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    new-instance p5, Ljava/util/HashSet;

    invoke-direct {p5}, Ljava/util/HashSet;-><init>()V

    iput-object p5, p0, Lc/d/b/a/e/a/tj;->i:Ljava/util/HashSet;

    const/4 p5, 0x0

    iput-boolean p5, p0, Lc/d/b/a/e/a/tj;->j:Z

    iput-boolean p5, p0, Lc/d/b/a/e/a/tj;->k:Z

    const-string p6, "SafeBrowsing config is not present."

    invoke-static {p3, p6}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p6

    if-eqz p6, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lc/d/b/a/e/a/tj;->e:Landroid/content/Context;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    iput-object p3, p0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-object p1, p3, Lc/d/b/a/e/a/wj;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    iget-object p6, p0, Lc/d/b/a/e/a/tj;->i:Ljava/util/HashSet;

    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p3, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p6, p3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/tj;->i:Ljava/util/HashSet;

    sget-object p3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string p6, "cookie"

    invoke-virtual {p6, p3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    invoke-static {}, Lc/d/b/a/e/a/c92;->y()Lc/d/b/a/e/a/c82;

    move-result-object p1

    sget-object p3, Lc/d/b/a/e/a/u82;->k:Lc/d/b/a/e/a/u82;

    .line 1
    iget-boolean p6, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p6, :cond_2

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object p6, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p6, Lc/d/b/a/e/a/c92;

    invoke-static {p6, p3}, Lc/d/b/a/e/a/c92;->A(Lc/d/b/a/e/a/c92;Lc/d/b/a/e/a/u82;)V

    .line 2
    iget-boolean p3, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_3

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object p3, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/c92;

    invoke-static {p3, p4}, Lc/d/b/a/e/a/c92;->B(Lc/d/b/a/e/a/c92;Ljava/lang/String;)V

    .line 3
    iget-boolean p3, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_4

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object p3, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/c92;

    invoke-static {p3, p4}, Lc/d/b/a/e/a/c92;->C(Lc/d/b/a/e/a/c92;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Lc/d/b/a/e/a/e82;->v()Lc/d/b/a/e/a/d82;

    move-result-object p3

    iget-object p4, p0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-object p4, p4, Lc/d/b/a/e/a/wj;->b:Ljava/lang/String;

    if-eqz p4, :cond_6

    .line 5
    iget-boolean p6, p3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p6, :cond_5

    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_5
    iget-object p6, p3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p6, Lc/d/b/a/e/a/e82;

    invoke-static {p6, p4}, Lc/d/b/a/e/a/e82;->x(Lc/d/b/a/e/a/e82;Ljava/lang/String;)V

    .line 6
    :cond_6
    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p3

    check-cast p3, Lc/d/b/a/e/a/e82;

    .line 7
    iget-boolean p4, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p4, :cond_7

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_7
    iget-object p4, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p4, Lc/d/b/a/e/a/c92;

    invoke-static {p4, p3}, Lc/d/b/a/e/a/c92;->D(Lc/d/b/a/e/a/c92;Lc/d/b/a/e/a/e82;)V

    .line 8
    invoke-static {}, Lc/d/b/a/e/a/b92;->v()Lc/d/b/a/e/a/a92;

    move-result-object p3

    iget-object p4, p0, Lc/d/b/a/e/a/tj;->e:Landroid/content/Context;

    invoke-static {p4}, Lc/d/b/a/b/l/b;->a(Landroid/content/Context;)Lc/d/b/a/b/l/a;

    move-result-object p4

    invoke-virtual {p4}, Lc/d/b/a/b/l/a;->c()Z

    move-result p4

    .line 9
    iget-boolean p6, p3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p6, :cond_8

    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_8
    iget-object p6, p3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p6, Lc/d/b/a/e/a/b92;

    invoke-static {p6, p4}, Lc/d/b/a/e/a/b92;->z(Lc/d/b/a/e/a/b92;Z)V

    .line 10
    iget-object p2, p2, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    if-eqz p2, :cond_a

    .line 11
    iget-boolean p4, p3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p4, :cond_9

    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_9
    iget-object p4, p3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p4, Lc/d/b/a/e/a/b92;

    invoke-static {p4, p2}, Lc/d/b/a/e/a/b92;->x(Lc/d/b/a/e/a/b92;Ljava/lang/String;)V

    .line 12
    :cond_a
    sget-object p2, Lc/d/b/a/b/d;->b:Lc/d/b/a/b/d;

    .line 13
    iget-object p4, p0, Lc/d/b/a/e/a/tj;->e:Landroid/content/Context;

    invoke-virtual {p2, p4}, Lc/d/b/a/b/d;->a(Landroid/content/Context;)I

    move-result p2

    int-to-long v0, p2

    const-wide/16 v2, 0x0

    cmp-long p2, v0, v2

    if-lez p2, :cond_c

    .line 14
    iget-boolean p2, p3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p2, :cond_b

    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_b
    iget-object p2, p3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p2, Lc/d/b/a/e/a/b92;

    invoke-static {p2, v0, v1}, Lc/d/b/a/e/a/b92;->y(Lc/d/b/a/e/a/b92;J)V

    .line 15
    :cond_c
    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/b92;

    .line 16
    iget-boolean p3, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_d

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean p5, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_d
    iget-object p3, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/c92;

    invoke-static {p3, p2}, Lc/d/b/a/e/a/c92;->J(Lc/d/b/a/e/a/c92;Lc/d/b/a/e/a/b92;)V

    .line 17
    iput-object p1, p0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/util/Map;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x3

    if-ne p3, v1, :cond_0

    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, p0, Lc/d/b/a/e/a/tj;->k:Z

    :cond_0
    iget-object v2, p0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p1}, Ljava/util/LinkedHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    if-ne p3, v1, :cond_2

    iget-object p2, p0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {p2, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/x82;

    invoke-static {v1}, Lc/d/b/a/e/a/w82;->d(I)Lc/d/b/a/e/a/w82;

    move-result-object p2

    .line 1
    iget-boolean p3, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_1

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object p1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/y82;

    invoke-static {p1, p2}, Lc/d/b/a/e/a/y82;->C(Lc/d/b/a/e/a/y82;Lc/d/b/a/e/a/w82;)V

    .line 2
    :cond_2
    monitor-exit v0

    return-void

    :cond_3
    invoke-static {}, Lc/d/b/a/e/a/y82;->x()Lc/d/b/a/e/a/x82;

    move-result-object v1

    invoke-static {p3}, Lc/d/b/a/e/a/w82;->d(I)Lc/d/b/a/e/a/w82;

    move-result-object p3

    if-eqz p3, :cond_5

    .line 3
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_4

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/y82;

    invoke-static {v2, p3}, Lc/d/b/a/e/a/y82;->C(Lc/d/b/a/e/a/y82;Lc/d/b/a/e/a/w82;)V

    .line 4
    :cond_5
    iget-object p3, p0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {p3}, Ljava/util/LinkedHashMap;->size()I

    move-result p3

    .line 5
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_6

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_6
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/y82;

    invoke-static {v2, p3}, Lc/d/b/a/e/a/y82;->z(Lc/d/b/a/e/a/y82;I)V

    .line 6
    iget-boolean p3, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_7

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_7
    iget-object p3, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/y82;

    invoke-static {p3, p1}, Lc/d/b/a/e/a/y82;->A(Lc/d/b/a/e/a/y82;Ljava/lang/String;)V

    .line 7
    invoke-static {}, Lc/d/b/a/e/a/k82;->v()Lc/d/b/a/e/a/h82;

    move-result-object p3

    iget-object v2, p0, Lc/d/b/a/e/a/tj;->i:Ljava/util/HashSet;

    invoke-virtual {v2}, Ljava/util/HashSet;->size()I

    move-result v2

    if-lez v2, :cond_e

    if-eqz p2, :cond_e

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_8
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_9

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    goto :goto_1

    :cond_9
    const-string v4, ""

    :goto_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    goto :goto_2

    :cond_a
    const-string v2, ""

    :goto_2
    sget-object v5, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {v4, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lc/d/b/a/e/a/tj;->i:Ljava/util/HashSet;

    invoke-virtual {v6, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-static {}, Lc/d/b/a/e/a/g82;->v()Lc/d/b/a/e/a/f82;

    move-result-object v5

    invoke-static {v4}, Lc/d/b/a/e/a/x32;->D(Ljava/lang/String;)Lc/d/b/a/e/a/x32;

    move-result-object v4

    .line 8
    iget-boolean v6, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_b

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_b
    iget-object v6, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/g82;

    invoke-static {v6, v4}, Lc/d/b/a/e/a/g82;->x(Lc/d/b/a/e/a/g82;Lc/d/b/a/e/a/x32;)V

    .line 9
    invoke-static {v2}, Lc/d/b/a/e/a/x32;->D(Ljava/lang/String;)Lc/d/b/a/e/a/x32;

    move-result-object v2

    .line 10
    iget-boolean v4, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_c

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_c
    iget-object v4, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/g82;

    invoke-static {v4, v2}, Lc/d/b/a/e/a/g82;->y(Lc/d/b/a/e/a/g82;Lc/d/b/a/e/a/x32;)V

    .line 11
    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/g82;

    .line 12
    iget-boolean v4, p3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_d

    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, p3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_d
    iget-object v4, p3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/k82;

    invoke-static {v4, v2}, Lc/d/b/a/e/a/k82;->x(Lc/d/b/a/e/a/k82;Lc/d/b/a/e/a/g82;)V

    goto :goto_0

    .line 13
    :cond_e
    invoke-virtual {p3}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/k82;

    .line 14
    iget-boolean p3, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_f

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_f
    iget-object p3, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/y82;

    invoke-static {p3, p2}, Lc/d/b/a/e/a/y82;->B(Lc/d/b/a/e/a/y82;Lc/d/b/a/e/a/k82;)V

    .line 15
    iget-object p2, p0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {p2, p1, v1}, Ljava/util/LinkedHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wj;->d:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lc/d/b/a/e/a/tj;->j:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final c(Landroid/view/View;)V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wj;->d:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/tj;->j:Z

    if-eqz v0, :cond_1

    return-void

    .line 1
    :cond_1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p1, :cond_2

    goto :goto_4

    .line 2
    :cond_2
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->isDrawingCacheEnabled()Z

    move-result v2

    invoke-virtual {p1, v0}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    invoke-virtual {p1}, Landroid/view/View;->getDrawingCache()Landroid/graphics/Bitmap;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-static {v3}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_0

    :cond_3
    move-object v3, v1

    :goto_0
    :try_start_1
    invoke-virtual {p1, v2}, Landroid/view/View;->setDrawingCacheEnabled(Z)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v2

    goto :goto_1

    :catch_1
    move-exception v2

    move-object v3, v1

    :goto_1
    const-string v4, "Fail to capture the web view"

    invoke-static {v4, v2}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    if-nez v3, :cond_6

    :try_start_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v3

    if-eqz v2, :cond_5

    if-nez v3, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v5

    sget-object v6, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    invoke-static {v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v4

    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v6, 0x0

    invoke-virtual {p1, v6, v6, v2, v3}, Landroid/view/View;->layout(IIII)V

    invoke-virtual {p1, v5}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    move-object v1, v4

    goto :goto_4

    :cond_5
    :goto_3
    const-string p1, "Width or height of view is zero"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_4

    :catch_2
    move-exception p1

    const-string v2, "Fail to capture the webview"

    invoke-static {v2, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_6
    move-object v1, v3

    :goto_4
    if-nez v1, :cond_7

    const-string p1, "Failed to capture the webview bitmap."

    invoke-static {p1}, Lb/v/c;->C0(Ljava/lang/String;)V

    return-void

    :cond_7
    iput-boolean v0, p0, Lc/d/b/a/e/a/tj;->j:Z

    new-instance p1, Lc/d/b/a/e/a/oj;

    invoke-direct {p1, p0, v1}, Lc/d/b/a/e/a/oj;-><init>(Lc/d/b/a/e/a/tj;Landroid/graphics/Bitmap;)V

    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-eq v0, v1, :cond_8

    invoke-virtual {p1}, Lc/d/b/a/e/a/oj;->run()V

    goto :goto_5

    :cond_8
    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    :goto_5
    return-void
.end method

.method public final d()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/pj;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/pj;-><init>(Lc/d/b/a/e/a/tj;)V

    sget-object v3, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v1, v2, v3}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    const-wide/16 v4, 0xa

    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    sget-object v6, Lc/d/b/a/e/a/zm;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v1, v4, v5, v2, v6}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    new-instance v4, Lc/d/b/a/e/a/sj;

    invoke-direct {v4, v2}, Lc/d/b/a/e/a/sj;-><init>(Lc/d/b/a/e/a/ct1;)V

    .line 1
    new-instance v5, Lc/d/b/a/e/a/vs1;

    invoke-direct {v5, v1, v4}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lc/d/b/a/e/a/ur1;

    :try_start_1
    invoke-virtual {v1, v5, v3}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 2
    sget-object v1, Lc/d/b/a/e/a/tj;->l:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final t(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x0

    if-nez p1, :cond_1

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    .line 1
    iget-boolean v2, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-object p1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/c92;

    invoke-static {p1}, Lc/d/b/a/e/a/c92;->H(Lc/d/b/a/e/a/c92;)V

    goto :goto_1

    .line 2
    :cond_1
    iget-object v2, p0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    .line 3
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/c92;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/c92;->G(Lc/d/b/a/e/a/c92;Ljava/lang/String;)V

    .line 4
    :goto_1
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final zza()Lc/d/b/a/e/a/wj;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    return-object v0
.end method
