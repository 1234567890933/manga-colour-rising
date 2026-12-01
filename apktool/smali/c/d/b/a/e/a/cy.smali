.class public final Lc/d/b/a/e/a/cy;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/mk1;

.field public final b:Lc/d/b/a/e/a/xm0;

.field public final c:Lc/d/b/a/e/a/hg1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/mk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lc/d/b/a/e/a/cy;->a:Lc/d/b/a/e/a/mk1;

    iput-object p1, p0, Lc/d/b/a/e/a/cy;->b:Lc/d/b/a/e/a/xm0;

    iput-object p2, p0, Lc/d/b/a/e/a/cy;->c:Lc/d/b/a/e/a/hg1;

    return-void
.end method

.method public static b(I)Ljava/lang/String;
    .locals 1

    add-int/lit8 p0, p0, -0x1

    if-eqz p0, :cond_4

    const/4 v0, 0x1

    if-eq p0, v0, :cond_3

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x3

    if-eq p0, v0, :cond_1

    const/4 v0, 0x4

    if-eq p0, v0, :cond_0

    const-string p0, "u"

    return-object p0

    :cond_0
    const-string p0, "ac"

    return-object p0

    :cond_1
    const-string p0, "cb"

    return-object p0

    :cond_2
    const-string p0, "cc"

    return-object p0

    :cond_3
    const-string p0, "bb"

    return-object p0

    :cond_4
    const-string p0, "h"

    return-object p0
.end method


# virtual methods
.method public final a(JI)V
    .locals 8

    sget-object v0, Lc/d/b/a/e/a/w2;->Z4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "acr"

    const-string v2, "app_open_ad"

    const-string v3, "ad_format"

    const-string v4, "show_time"

    const-string v5, "ad_closed"

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/cy;->a:Lc/d/b/a/e/a/mk1;

    invoke-static {v5}, Lc/d/b/a/e/a/lk1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v5

    iget-object v6, p0, Lc/d/b/a/e/a/cy;->c:Lc/d/b/a/e/a/hg1;

    iget-object v6, v6, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v6, v6, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v5, v6}, Lc/d/b/a/e/a/lk1;->e(Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/lk1;

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object p2, v5, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {p2, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v5, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {p1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {p3}, Lc/d/b/a/e/a/cy;->b(I)Ljava/lang/String;

    move-result-object p1

    .line 5
    iget-object p2, v5, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {p2, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {v0, v5}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/cy;->b:Lc/d/b/a/e/a/xm0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/xm0;->a()Lc/d/b/a/e/a/wm0;

    move-result-object v0

    iget-object v6, p0, Lc/d/b/a/e/a/cy;->c:Lc/d/b/a/e/a/hg1;

    iget-object v6, v6, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v6, v6, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/wm0;->a(Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/wm0;

    .line 7
    iget-object v6, v0, Lc/d/b/a/e/a/wm0;->a:Ljava/util/Map;

    const-string v7, "action"

    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    .line 9
    iget-object p2, v0, Lc/d/b/a/e/a/wm0;->a:Ljava/util/Map;

    invoke-interface {p2, v4, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v0, Lc/d/b/a/e/a/wm0;->a:Ljava/util/Map;

    invoke-interface {p1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-static {p3}, Lc/d/b/a/e/a/cy;->b(I)Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object p2, v0, Lc/d/b/a/e/a/wm0;->a:Ljava/util/Map;

    invoke-interface {p2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    invoke-virtual {v0}, Lc/d/b/a/e/a/wm0;->b()V

    return-void
.end method
