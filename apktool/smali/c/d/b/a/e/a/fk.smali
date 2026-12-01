.class public final Lc/d/b/a/e/a/fk;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static j:Lc/d/b/a/e/a/fk;


# instance fields
.field public final a:Lc/d/b/a/b/k/b;

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/yk;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/zj;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/bk;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/dk;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/cl;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/b/k/b;Lc/d/b/a/a/v/b/v0;Lc/d/b/a/e/a/yk;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lc/d/b/a/e/a/fk;->a:Lc/d/b/a/b/k/b;

    .line 3
    new-instance v0, Lc/d/b/a/e/a/r92;

    const-string v1, "instance cannot be null"

    .line 4
    invoke-static {p1, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-direct {v0, p1}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 6
    iput-object v0, p0, Lc/d/b/a/e/a/fk;->b:Lc/d/b/a/e/a/w92;

    .line 7
    new-instance p1, Lc/d/b/a/e/a/r92;

    .line 8
    invoke-static {p3, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    invoke-direct {p1, p3}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 10
    iput-object p1, p0, Lc/d/b/a/e/a/fk;->c:Lc/d/b/a/e/a/w92;

    .line 11
    new-instance p3, Lc/d/b/a/e/a/r92;

    .line 12
    invoke-static {p4, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    invoke-direct {p3, p4}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 14
    iput-object p3, p0, Lc/d/b/a/e/a/fk;->d:Lc/d/b/a/e/a/w92;

    new-instance p4, Lc/d/b/a/e/a/ak;

    invoke-direct {p4, v0, p1, p3}, Lc/d/b/a/e/a/ak;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 15
    sget-object v2, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    instance-of v2, p4, Lc/d/b/a/e/a/p92;

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Lc/d/b/a/e/a/p92;

    invoke-direct {v2, p4}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object p4, v2

    .line 16
    :goto_0
    iput-object p4, p0, Lc/d/b/a/e/a/fk;->e:Lc/d/b/a/e/a/w92;

    .line 17
    new-instance p4, Lc/d/b/a/e/a/r92;

    .line 18
    invoke-static {p2, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    invoke-direct {p4, p2}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 20
    iput-object p4, p0, Lc/d/b/a/e/a/fk;->f:Lc/d/b/a/e/a/w92;

    new-instance p2, Lc/d/b/a/e/a/ck;

    invoke-direct {p2, p4, p1, p3}, Lc/d/b/a/e/a/ck;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 21
    instance-of p1, p2, Lc/d/b/a/e/a/p92;

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/p92;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object p2, p1

    .line 22
    :goto_1
    iput-object p2, p0, Lc/d/b/a/e/a/fk;->g:Lc/d/b/a/e/a/w92;

    new-instance p1, Lc/d/b/a/e/a/ek;

    invoke-direct {p1, p4, p2}, Lc/d/b/a/e/a/ek;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    iput-object p1, p0, Lc/d/b/a/e/a/fk;->h:Lc/d/b/a/e/a/w92;

    new-instance p2, Lc/d/b/a/e/a/dl;

    invoke-direct {p2, v0, p1}, Lc/d/b/a/e/a/dl;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 23
    instance-of p1, p2, Lc/d/b/a/e/a/p92;

    if-eqz p1, :cond_2

    goto :goto_2

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/p92;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object p2, p1

    .line 24
    :goto_2
    iput-object p2, p0, Lc/d/b/a/e/a/fk;->i:Lc/d/b/a/e/a/w92;

    return-void
.end method

.method public static declared-synchronized b(Landroid/content/Context;)Lc/d/b/a/e/a/fk;
    .locals 9

    const-class v0, Lc/d/b/a/e/a/fk;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/fk;->j:Lc/d/b/a/e/a/fk;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_0

    monitor-exit v0

    return-object v1

    :cond_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {v2}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    check-cast v2, Lc/d/b/a/a/v/b/y0;

    :try_start_2
    invoke-virtual {v2, p0}, Lc/d/b/a/a/v/b/y0;->c(Landroid/content/Context;)V

    .line 3
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v3, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 5
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v1, v1, Lc/d/b/a/a/v/u;->x:Lc/d/b/a/e/a/yk;

    .line 7
    const-class v4, Landroid/content/Context;

    invoke-static {p0, v4}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    const-class v4, Lc/d/b/a/b/k/b;

    invoke-static {v3, v4}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    const-class v4, Lc/d/b/a/a/v/b/v0;

    invoke-static {v2, v4}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    const-class v4, Lc/d/b/a/e/a/yk;

    invoke-static {v1, v4}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v4, Lc/d/b/a/e/a/fk;

    invoke-direct {v4, p0, v3, v2, v1}, Lc/d/b/a/e/a/fk;-><init>(Landroid/content/Context;Lc/d/b/a/b/k/b;Lc/d/b/a/a/v/b/v0;Lc/d/b/a/e/a/yk;)V

    .line 8
    sput-object v4, Lc/d/b/a/e/a/fk;->j:Lc/d/b/a/e/a/fk;

    .line 9
    iget-object p0, v4, Lc/d/b/a/e/a/fk;->e:Lc/d/b/a/e/a/w92;

    invoke-interface {p0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/zj;

    .line 10
    iget-object v1, p0, Lc/d/b/a/e/a/zj;->b:Landroid/content/SharedPreferences;

    invoke-interface {v1, p0}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    iget-object v1, p0, Lc/d/b/a/e/a/zj;->b:Landroid/content/SharedPreferences;

    const-string v2, "IABTCF_PurposeConsents"

    invoke-virtual {p0, v1, v2}, Lc/d/b/a/e/a/zj;->onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V

    .line 11
    sget-object p0, Lc/d/b/a/e/a/fk;->j:Lc/d/b/a/e/a/fk;

    invoke-virtual {p0}, Lc/d/b/a/e/a/fk;->a()Lc/d/b/a/e/a/dk;

    move-result-object p0

    .line 12
    iget-object p0, p0, Lc/d/b/a/e/a/dk;->b:Lc/d/b/a/e/a/bk;

    invoke-virtual {p0}, Lc/d/b/a/e/a/bk;->b()V

    .line 13
    sget-object p0, Lc/d/b/a/e/a/fk;->j:Lc/d/b/a/e/a/fk;

    .line 14
    iget-object p0, p0, Lc/d/b/a/e/a/fk;->i:Lc/d/b/a/e/a/w92;

    invoke-interface {p0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/cl;

    .line 15
    sget-object v1, Lc/d/b/a/e/a/w2;->i0:Lc/d/b/a/e/a/o2;

    .line 16
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 17
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_3

    :cond_1
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    new-instance v3, Lorg/json/JSONObject;

    sget-object v4, Lc/d/b/a/e/a/w2;->j0:Lc/d/b/a/e/a/o2;

    .line 18
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 19
    invoke-virtual {v2, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v3}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v6

    if-eqz v6, :cond_2

    const/4 v7, 0x0

    :goto_1
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    move-result v8

    if-ge v7, v8, :cond_4

    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_3

    invoke-virtual {v5, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p0, v3}, Lc/d/b/a/e/a/cl;->a(Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    new-instance v2, Lc/d/b/a/e/a/zk;

    invoke-direct {v2, p0, v1}, Lc/d/b/a/e/a/zk;-><init>(Lc/d/b/a/e/a/cl;Ljava/util/Map;)V

    .line 20
    monitor-enter p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    iget-object v1, p0, Lc/d/b/a/e/a/cl;->b:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    monitor-exit p0

    goto :goto_3

    :catchall_0
    move-exception v1

    monitor-exit p0

    throw v1

    :catch_0
    move-exception p0

    const-string v1, "Failed to parse listening list"

    .line 21
    invoke-static {v1, p0}, Lb/v/c;->k1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    sget-object p0, Lc/d/b/a/e/a/fk;->j:Lc/d/b/a/e/a/fk;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    monitor-exit v0

    return-object p0

    :catchall_1
    move-exception p0

    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/dk;
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/dk;

    iget-object v1, p0, Lc/d/b/a/e/a/fk;->a:Lc/d/b/a/b/k/b;

    iget-object v2, p0, Lc/d/b/a/e/a/fk;->g:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/bk;

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/dk;-><init>(Lc/d/b/a/b/k/b;Lc/d/b/a/e/a/bk;)V

    return-object v0
.end method
