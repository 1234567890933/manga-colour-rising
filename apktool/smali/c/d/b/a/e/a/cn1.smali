.class public final Lc/d/b/a/e/a/cn1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/jm1;


# static fields
.field public static final g:Lc/d/b/a/e/a/cn1;

.field public static final h:Landroid/os/Handler;

.field public static i:Landroid/os/Handler;

.field public static final j:Ljava/lang/Runnable;

.field public static final k:Ljava/lang/Runnable;


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/bn1;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public final c:Lc/d/b/a/e/a/mm1;

.field public final d:Lc/d/b/a/e/a/vm1;

.field public final e:Lc/d/b/a/e/a/wm1;

.field public f:J


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/cn1;

    invoke-direct {v0}, Lc/d/b/a/e/a/cn1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/cn1;->g:Lc/d/b/a/e/a/cn1;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lc/d/b/a/e/a/cn1;->h:Landroid/os/Handler;

    const/4 v0, 0x0

    sput-object v0, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    new-instance v0, Lc/d/b/a/e/a/ym1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ym1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/cn1;->j:Ljava/lang/Runnable;

    new-instance v0, Lc/d/b/a/e/a/zm1;

    invoke-direct {v0}, Lc/d/b/a/e/a/zm1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/cn1;->k:Ljava/lang/Runnable;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/cn1;->a:Ljava/util/List;

    new-instance v0, Lc/d/b/a/e/a/vm1;

    invoke-direct {v0}, Lc/d/b/a/e/a/vm1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    new-instance v0, Lc/d/b/a/e/a/mm1;

    invoke-direct {v0}, Lc/d/b/a/e/a/mm1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/cn1;->c:Lc/d/b/a/e/a/mm1;

    new-instance v0, Lc/d/b/a/e/a/wm1;

    new-instance v1, Lc/d/b/a/e/a/fn1;

    invoke-direct {v1}, Lc/d/b/a/e/a/fn1;-><init>()V

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/wm1;-><init>(Lc/d/b/a/e/a/fn1;)V

    iput-object v0, p0, Lc/d/b/a/e/a/cn1;->e:Lc/d/b/a/e/a/wm1;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Lc/d/b/a/e/a/km1;Lorg/json/JSONObject;)V
    .locals 9

    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->t0(Landroid/view/View;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_a

    iget-object v0, p0, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/vm1;->d:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x3

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    iget-boolean v0, v0, Lc/d/b/a/e/a/vm1;->h:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x2

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    if-ne v0, v2, :cond_2

    return-void

    .line 2
    :cond_2
    invoke-interface {p2, p1}, Lc/d/b/a/e/a/km1;->c(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-static {p3, v1}, Lc/d/b/a/e/a/tm1;->c(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    iget-object p3, p0, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 3
    iget-object v2, p3, Lc/d/b/a/e/a/vm1;->a:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->size()I

    move-result v2

    if-nez v2, :cond_3

    const/4 p3, 0x0

    goto :goto_1

    :cond_3
    iget-object v2, p3, Lc/d/b/a/e/a/vm1;->a:Ljava/util/HashMap;

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_4

    iget-object p3, p3, Lc/d/b/a/e/a/vm1;->a:Ljava/util/HashMap;

    invoke-virtual {p3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    move-object p3, v2

    :goto_1
    if-eqz p3, :cond_5

    :try_start_0
    const-string p1, "adSessionId"

    .line 4
    invoke-virtual {v1, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    const-string p2, "Error with setting ad session id"

    invoke-static {p2, p1}, Lc/d/b/a/e/a/wh1;->V(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 5
    :goto_2
    iget-object p1, p0, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 6
    iput-boolean v3, p1, Lc/d/b/a/e/a/vm1;->h:Z

    goto :goto_5

    .line 7
    :cond_5
    iget-object p3, p0, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 8
    iget-object v2, p3, Lc/d/b/a/e/a/vm1;->b:Ljava/util/HashMap;

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/um1;

    if-eqz v2, :cond_6

    iget-object p3, p3, Lc/d/b/a/e/a/vm1;->b:Ljava/util/HashMap;

    invoke-virtual {p3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    const/4 p3, 0x0

    if-eqz v2, :cond_8

    .line 9
    iget-object v4, v2, Lc/d/b/a/e/a/um1;->a:Lc/d/b/a/e/a/em1;

    .line 10
    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 11
    iget-object v2, v2, Lc/d/b/a/e/a/um1;->b:Ljava/util/ArrayList;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    move v7, p3

    :goto_3
    if-ge v7, v6, :cond_7

    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v5, v8}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_7
    :try_start_1
    const-string v2, "isFriendlyObstructionFor"

    invoke-virtual {v1, v2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "friendlyObstructionClass"

    .line 13
    iget-object v5, v4, Lc/d/b/a/e/a/em1;->b:Ljava/lang/String;

    .line 14
    invoke-virtual {v1, v2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "friendlyObstructionPurpose"

    .line 15
    iget-object v5, v4, Lc/d/b/a/e/a/em1;->c:Lc/d/b/a/e/a/sl1;

    .line 16
    invoke-virtual {v1, v2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "friendlyObstructionReason"

    .line 17
    iget-object v4, v4, Lc/d/b/a/e/a/em1;->d:Ljava/lang/String;

    .line 18
    invoke-virtual {v1, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :catch_1
    move-exception v2

    const-string v4, "Error with setting friendly obstruction"

    invoke-static {v4, v2}, Lc/d/b/a/e/a/wh1;->V(Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_8
    :goto_4
    if-ne v0, v3, :cond_9

    move p3, v3

    .line 19
    :cond_9
    invoke-interface {p2, p1, v1, p0, p3}, Lc/d/b/a/e/a/km1;->a(Landroid/view/View;Lorg/json/JSONObject;Lc/d/b/a/e/a/jm1;Z)V

    .line 20
    :goto_5
    iget p1, p0, Lc/d/b/a/e/a/cn1;->b:I

    add-int/2addr p1, v3

    iput p1, p0, Lc/d/b/a/e/a/cn1;->b:I

    :cond_a
    return-void
.end method

.method public final b()V
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    if-nez v0, :cond_0

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    sget-object v1, Lc/d/b/a/e/a/cn1;->j:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    sget-object v0, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    sget-object v1, Lc/d/b/a/e/a/cn1;->k:Ljava/lang/Runnable;

    const-wide/16 v2, 0xc8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method
