.class public final Lc/d/b/a/e/a/sc0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/a10;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/a10<",
        "Lc/d/b/a/e/a/e10;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/hv0<",
            "Lc/d/b/a/e/a/e10;",
            ">;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/hv0<",
            "Lc/d/b/a/e/a/fe0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/vx0<",
            "Lc/d/b/a/e/a/fe0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/a10<",
            "Lc/d/b/a/e/a/yy;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/ue0;


# direct methods
.method public constructor <init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/ue0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/hv0<",
            "Lc/d/b/a/e/a/e10;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/hv0<",
            "Lc/d/b/a/e/a/fe0;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/vx0<",
            "Lc/d/b/a/e/a/fe0;",
            ">;>;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/a10<",
            "Lc/d/b/a/e/a/yy;",
            ">;>;",
            "Lc/d/b/a/e/a/ue0;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sc0;->a:Ljava/util/Map;

    iput-object p2, p0, Lc/d/b/a/e/a/sc0;->b:Ljava/util/Map;

    iput-object p3, p0, Lc/d/b/a/e/a/sc0;->c:Ljava/util/Map;

    iput-object p4, p0, Lc/d/b/a/e/a/sc0;->d:Lc/d/b/a/e/a/w92;

    iput-object p5, p0, Lc/d/b/a/e/a/sc0;->e:Lc/d/b/a/e/a/ue0;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/String;)Lc/d/b/a/e/a/hv0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Lc/d/b/a/e/a/hv0<",
            "Lc/d/b/a/e/a/e10;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/d10;->a:Lc/d/b/a/e/a/tp1;

    iget-object v1, p0, Lc/d/b/a/e/a/sc0;->a:Ljava/util/Map;

    invoke-interface {v1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/hv0;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq p1, v1, :cond_4

    const/4 v1, 0x4

    if-eq p1, v1, :cond_1

    return-object v2

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/sc0;->c:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/vx0;

    if-eqz p1, :cond_2

    .line 1
    new-instance v2, Lc/d/b/a/e/a/iv0;

    sget-object p2, Lc/d/b/a/e/a/c10;->a:Lc/d/b/a/e/a/tp1;

    invoke-direct {v2, p1, p2}, Lc/d/b/a/e/a/iv0;-><init>(Lc/d/b/a/e/a/hv0;Lc/d/b/a/e/a/tp1;)V

    goto :goto_0

    .line 2
    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/sc0;->b:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/hv0;

    if-nez p1, :cond_3

    :goto_0
    return-object v2

    .line 3
    :cond_3
    new-instance p2, Lc/d/b/a/e/a/iv0;

    invoke-direct {p2, p1, v0}, Lc/d/b/a/e/a/iv0;-><init>(Lc/d/b/a/e/a/hv0;Lc/d/b/a/e/a/tp1;)V

    return-object p2

    .line 4
    :cond_4
    iget-object v1, p0, Lc/d/b/a/e/a/sc0;->e:Lc/d/b/a/e/a/ue0;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/ue0;->d:Lc/d/b/a/e/a/o6;

    if-nez v1, :cond_5

    goto :goto_1

    .line 6
    :cond_5
    iget-object v1, p0, Lc/d/b/a/e/a/sc0;->d:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/a10;

    invoke-interface {v1, p1, p2}, Lc/d/b/a/e/a/a10;->a(ILjava/lang/String;)Lc/d/b/a/e/a/hv0;

    move-result-object p1

    if-eqz p1, :cond_6

    .line 7
    new-instance p2, Lc/d/b/a/e/a/iv0;

    invoke-direct {p2, p1, v0}, Lc/d/b/a/e/a/iv0;-><init>(Lc/d/b/a/e/a/hv0;Lc/d/b/a/e/a/tp1;)V

    return-object p2

    :cond_6
    :goto_1
    return-object v2
.end method
