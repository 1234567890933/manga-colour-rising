.class public final Lc/d/b/a/e/a/mv0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ms2;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/ms2;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/mv0;->c:Lc/d/b/a/e/a/wf1;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/mv0;->b:Ljava/util/Map;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/mv0;->a:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/wf1;JLc/d/b/a/e/a/xr2;)V
    .locals 2

    iget-object v0, p1, Lc/d/b/a/e/a/wf1;->v:Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/e/a/mv0;->b:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/mv0;->c:Lc/d/b/a/e/a/wf1;

    if-nez v1, :cond_1

    iput-object p1, p0, Lc/d/b/a/e/a/mv0;->c:Lc/d/b/a/e/a/wf1;

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/mv0;->b:Ljava/util/Map;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ms2;

    iput-wide p2, p1, Lc/d/b/a/e/a/ms2;->c:J

    iput-object p4, p1, Lc/d/b/a/e/a/ms2;->d:Lc/d/b/a/e/a/xr2;

    return-void
.end method
