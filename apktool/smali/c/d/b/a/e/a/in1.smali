.class public final Lc/d/b/a/e/a/in1;
.super Lc/d/b/a/e/a/dn1;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wm1;Ljava/util/HashSet;Lorg/json/JSONObject;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/wm1;",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;",
            "Lorg/json/JSONObject;",
            "J)V"
        }
    .end annotation

    invoke-direct/range {p0 .. p5}, Lc/d/b/a/e/a/dn1;-><init>(Lc/d/b/a/e/a/wm1;Ljava/util/HashSet;Lorg/json/JSONObject;J)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 6

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 1
    sget-object v0, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/bm1;->a()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ql1;

    iget-object v2, p0, Lc/d/b/a/e/a/dn1;->c:Ljava/util/HashSet;

    .line 3
    iget-object v3, v1, Lc/d/b/a/e/a/ql1;->g:Ljava/lang/String;

    .line 4
    invoke-virtual {v2, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    .line 6
    iget-wide v2, p0, Lc/d/b/a/e/a/dn1;->e:J

    .line 7
    iget-wide v4, v1, Lc/d/b/a/e/a/pm1;->b:J

    cmp-long v2, v2, v4

    if-ltz v2, :cond_0

    const/4 v2, 0x2

    iput v2, v1, Lc/d/b/a/e/a/pm1;->c:I

    invoke-virtual {v1}, Lc/d/b/a/e/a/pm1;->c()Landroid/webkit/WebView;

    move-result-object v1

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const-string v3, "setNativeViewHierarchy"

    .line 8
    invoke-static {v1, v3, v2}, Lc/d/b/a/e/a/hm1;->a(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    .line 9
    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/en1;->a:Lc/d/b/a/e/a/fn1;

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    .line 10
    iput-object v0, p1, Lc/d/b/a/e/a/fn1;->d:Lc/d/b/a/e/a/en1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/fn1;->b()V

    :cond_2
    return-void
.end method

.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/dn1;->d:Lorg/json/JSONObject;

    iget-object v0, p0, Lc/d/b/a/e/a/en1;->b:Lc/d/b/a/e/a/wm1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/wm1;->a:Lorg/json/JSONObject;

    .line 2
    invoke-static {p1, v0}, Lc/d/b/a/e/a/tm1;->e(Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/en1;->b:Lc/d/b/a/e/a/wm1;

    iget-object v0, p0, Lc/d/b/a/e/a/dn1;->d:Lorg/json/JSONObject;

    .line 3
    iput-object v0, p1, Lc/d/b/a/e/a/wm1;->a:Lorg/json/JSONObject;

    .line 4
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
