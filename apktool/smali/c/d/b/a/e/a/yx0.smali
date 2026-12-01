.class public final synthetic Lc/d/b/a/e/a/yx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/cy0;

.field public final b:Lc/d/b/a/e/a/hg1;

.field public final c:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yx0;->a:Lc/d/b/a/e/a/cy0;

    iput-object p2, p0, Lc/d/b/a/e/a/yx0;->b:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/yx0;->c:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/yx0;->a:Lc/d/b/a/e/a/cy0;

    iget-object v1, p0, Lc/d/b/a/e/a/yx0;->b:Lc/d/b/a/e/a/hg1;

    iget-object v2, p0, Lc/d/b/a/e/a/yx0;->c:Lc/d/b/a/e/a/wf1;

    check-cast p1, Lorg/json/JSONArray;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v3

    const/4 v4, 0x3

    if-nez v3, :cond_0

    new-instance p1, Lc/d/b/a/e/a/wp0;

    invoke-direct {p1, v4}, Lc/d/b/a/e/a/wp0;-><init>(I)V

    .line 2
    new-instance v0, Lc/d/b/a/e/a/xs1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 3
    :cond_0
    iget-object v3, v1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v3, v3, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget v3, v3, Lc/d/b/a/e/a/mg1;->k:I

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-le v3, v6, :cond_3

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v3

    iget-object v6, v0, Lc/d/b/a/e/a/cy0;->d:Lc/d/b/a/e/a/ah1;

    iget-object v7, v1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v7, v7, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget v7, v7, Lc/d/b/a/e/a/mg1;->k:I

    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-virtual {v6, v7}, Lc/d/b/a/e/a/ah1;->a(I)V

    new-instance v6, Ljava/util/ArrayList;

    iget-object v7, v1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v7, v7, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget v7, v7, Lc/d/b/a/e/a/mg1;->k:I

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    iget-object v7, v1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v7, v7, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget v7, v7, Lc/d/b/a/e/a/mg1;->k:I

    if-ge v5, v7, :cond_2

    if-ge v5, v3, :cond_1

    invoke-virtual {p1, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v0, v1, v2, v7}, Lc/d/b/a/e/a/cy0;->c(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lorg/json/JSONObject;)Lc/d/b/a/e/a/ct1;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-instance v7, Lc/d/b/a/e/a/wp0;

    invoke-direct {v7, v4}, Lc/d/b/a/e/a/wp0;-><init>(I)V

    .line 4
    new-instance v8, Lc/d/b/a/e/a/xs1;

    invoke-direct {v8, v7}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    .line 5
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    invoke-static {v6}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    goto :goto_2

    :cond_3
    invoke-virtual {p1, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {v0, v1, v2, p1}, Lc/d/b/a/e/a/cy0;->c(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lorg/json/JSONObject;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    sget-object v1, Lc/d/b/a/e/a/ay0;->a:Lc/d/b/a/e/a/tp1;

    iget-object v0, v0, Lc/d/b/a/e/a/cy0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, v1, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    :goto_2
    return-object v0
.end method
