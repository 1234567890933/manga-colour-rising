.class public final Lc/d/b/a/e/a/ql1;
.super Lc/d/b/a/e/a/ml1;
.source ""


# static fields
.field public static final h:Ljava/util/regex/Pattern;


# instance fields
.field public final a:Lc/d/b/a/e/a/ol1;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/em1;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lc/d/b/a/e/a/jn1;

.field public d:Lc/d/b/a/e/a/pm1;

.field public e:Z

.field public f:Z

.field public final g:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "^[a-zA-Z0-9 ]+$"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/ql1;->h:Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/nl1;Lc/d/b/a/e/a/ol1;)V
    .locals 4

    invoke-direct {p0}, Lc/d/b/a/e/a/ml1;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/ql1;->b:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ql1;->e:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/ql1;->f:Z

    iput-object p2, p0, Lc/d/b/a/e/a/ql1;->a:Lc/d/b/a/e/a/ol1;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/ql1;->g:Ljava/lang/String;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/jn1;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/jn1;-><init>(Landroid/view/View;)V

    iput-object v1, p0, Lc/d/b/a/e/a/ql1;->c:Lc/d/b/a/e/a/jn1;

    .line 2
    iget-object v1, p2, Lc/d/b/a/e/a/ol1;->g:Lc/d/b/a/e/a/pl1;

    .line 3
    sget-object v2, Lc/d/b/a/e/a/pl1;->c:Lc/d/b/a/e/a/pl1;

    if-eq v1, v2, :cond_1

    sget-object v2, Lc/d/b/a/e/a/pl1;->e:Lc/d/b/a/e/a/pl1;

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/sm1;

    .line 4
    iget-object p2, p2, Lc/d/b/a/e/a/ol1;->d:Ljava/util/Map;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p2

    .line 5
    invoke-direct {v1, p2}, Lc/d/b/a/e/a/sm1;-><init>(Ljava/util/Map;)V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v1, Lc/d/b/a/e/a/qm1;

    .line 6
    iget-object p2, p2, Lc/d/b/a/e/a/ol1;->b:Landroid/webkit/WebView;

    .line 7
    invoke-direct {v1, p2}, Lc/d/b/a/e/a/qm1;-><init>(Landroid/webkit/WebView;)V

    :goto_1
    iput-object v1, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/pm1;->a()V

    .line 8
    sget-object p2, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    .line 9
    iget-object p2, p2, Lc/d/b/a/e/a/bm1;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    iget-object p2, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    invoke-virtual {p2}, Lc/d/b/a/e/a/pm1;->c()Landroid/webkit/WebView;

    move-result-object p2

    .line 11
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    iget-object v2, p1, Lc/d/b/a/e/a/nl1;->a:Lc/d/b/a/e/a/ul1;

    const-string v3, "impressionOwner"

    invoke-static {v1, v3, v2}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, p1, Lc/d/b/a/e/a/nl1;->c:Lc/d/b/a/e/a/rl1;

    if-eqz v2, :cond_2

    iget-object v2, p1, Lc/d/b/a/e/a/nl1;->d:Lc/d/b/a/e/a/tl1;

    if-eqz v2, :cond_2

    iget-object v2, p1, Lc/d/b/a/e/a/nl1;->b:Lc/d/b/a/e/a/ul1;

    const-string v3, "mediaEventsOwner"

    invoke-static {v1, v3, v2}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, p1, Lc/d/b/a/e/a/nl1;->c:Lc/d/b/a/e/a/rl1;

    const-string v3, "creativeType"

    invoke-static {v1, v3, v2}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p1, Lc/d/b/a/e/a/nl1;->d:Lc/d/b/a/e/a/tl1;

    const-string v2, "impressionType"

    goto :goto_2

    :cond_2
    iget-object p1, p1, Lc/d/b/a/e/a/nl1;->b:Lc/d/b/a/e/a/ul1;

    const-string v2, "videoEventsOwner"

    :goto_2
    invoke-static {v1, v2, p1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v2, "isolateVerificationScripts"

    invoke-static {v1, v2, p1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p1, 0x1

    new-array p1, p1, [Ljava/lang/Object;

    aput-object v1, p1, v0

    const-string v0, "init"

    .line 12
    invoke-static {p2, v0, p1}, Lc/d/b/a/e/a/hm1;->a(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-boolean v0, p0, Lc/d/b/a/e/a/ql1;->e:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/ql1;->e:Z

    .line 1
    sget-object v1, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/bm1;->c()Z

    move-result v2

    iget-object v1, v1, Lc/d/b/a/e/a/bm1;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez v2, :cond_2

    invoke-static {}, Lc/d/b/a/e/a/im1;->a()Lc/d/b/a/e/a/im1;

    move-result-object v1

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lc/d/b/a/e/a/dm1;->f:Lc/d/b/a/e/a/dm1;

    .line 4
    iput-object v1, v2, Lc/d/b/a/e/a/dm1;->e:Lc/d/b/a/e/a/im1;

    .line 5
    new-instance v3, Lc/d/b/a/e/a/cm1;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/cm1;-><init>(Lc/d/b/a/e/a/dm1;)V

    iput-object v3, v2, Lc/d/b/a/e/a/dm1;->b:Landroid/content/BroadcastReceiver;

    new-instance v3, Landroid/content/IntentFilter;

    invoke-direct {v3}, Landroid/content/IntentFilter;-><init>()V

    const-string v4, "android.intent.action.SCREEN_OFF"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "android.intent.action.SCREEN_ON"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "android.intent.action.USER_PRESENT"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v4, v2, Lc/d/b/a/e/a/dm1;->a:Landroid/content/Context;

    iget-object v5, v2, Lc/d/b/a/e/a/dm1;->b:Landroid/content/BroadcastReceiver;

    invoke-virtual {v4, v5, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    iput-boolean v0, v2, Lc/d/b/a/e/a/dm1;->c:Z

    invoke-virtual {v2}, Lc/d/b/a/e/a/dm1;->b()V

    .line 6
    iget-boolean v2, v2, Lc/d/b/a/e/a/dm1;->d:Z

    xor-int/2addr v2, v0

    if-eqz v2, :cond_1

    .line 7
    sget-object v2, Lc/d/b/a/e/a/cn1;->g:Lc/d/b/a/e/a/cn1;

    .line 8
    invoke-virtual {v2}, Lc/d/b/a/e/a/cn1;->b()V

    :cond_1
    iget-object v1, v1, Lc/d/b/a/e/a/im1;->b:Lc/d/b/a/e/a/zl1;

    .line 9
    invoke-virtual {v1}, Lc/d/b/a/e/a/zl1;->a()F

    move-result v2

    iput v2, v1, Lc/d/b/a/e/a/zl1;->c:F

    invoke-virtual {v1}, Lc/d/b/a/e/a/zl1;->b()V

    iget-object v2, v1, Lc/d/b/a/e/a/zl1;->a:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    sget-object v3, Landroid/provider/Settings$System;->CONTENT_URI:Landroid/net/Uri;

    invoke-virtual {v2, v3, v0, v1}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 10
    :cond_2
    invoke-static {}, Lc/d/b/a/e/a/im1;->a()Lc/d/b/a/e/a/im1;

    move-result-object v0

    .line 11
    iget v0, v0, Lc/d/b/a/e/a/im1;->a:F

    .line 12
    iget-object v1, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/pm1;->f(F)V

    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    iget-object v1, p0, Lc/d/b/a/e/a/ql1;->a:Lc/d/b/a/e/a/ol1;

    invoke-virtual {v0, p0, v1}, Lc/d/b/a/e/a/pm1;->d(Lc/d/b/a/e/a/ql1;Lc/d/b/a/e/a/ol1;)V

    return-void
.end method

.method public final b(Landroid/view/View;)V
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/ql1;->f:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/ql1;->g()Landroid/view/View;

    move-result-object v0

    if-ne v0, p1, :cond_1

    return-void

    .line 1
    :cond_1
    new-instance v0, Lc/d/b/a/e/a/jn1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/jn1;-><init>(Landroid/view/View;)V

    iput-object v0, p0, Lc/d/b/a/e/a/ql1;->c:Lc/d/b/a/e/a/jn1;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    iput-wide v1, v0, Lc/d/b/a/e/a/pm1;->b:J

    const/4 v1, 0x1

    iput v1, v0, Lc/d/b/a/e/a/pm1;->c:I

    .line 4
    sget-object v0, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/e/a/bm1;->a()Ljava/util/Collection;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    if-lez v1, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ql1;

    if-eq v1, p0, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/ql1;->g()Landroid/view/View;

    move-result-object v2

    if-ne v2, p1, :cond_2

    iget-object v1, v1, Lc/d/b/a/e/a/ql1;->c:Lc/d/b/a/e/a/jn1;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->clear()V

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final c()V
    .locals 6

    iget-boolean v0, p0, Lc/d/b/a/e/a/ql1;->f:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->c:Lc/d/b/a/e/a/jn1;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    iget-boolean v0, p0, Lc/d/b/a/e/a/ql1;->f:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/ql1;->f:Z

    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/pm1;->c()Landroid/webkit/WebView;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    const-string v3, "finishSession"

    .line 1
    invoke-static {v0, v3, v2}, Lc/d/b/a/e/a/hm1;->a(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    sget-object v0, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/bm1;->c()Z

    move-result v2

    iget-object v3, v0, Lc/d/b/a/e/a/bm1;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v3, v0, Lc/d/b/a/e/a/bm1;->b:Ljava/util/ArrayList;

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    invoke-virtual {v0}, Lc/d/b/a/e/a/bm1;->c()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-static {}, Lc/d/b/a/e/a/im1;->a()Lc/d/b/a/e/a/im1;

    move-result-object v0

    .line 4
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    sget-object v2, Lc/d/b/a/e/a/cn1;->g:Lc/d/b/a/e/a/cn1;

    .line 6
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    sget-object v4, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    if-eqz v4, :cond_2

    sget-object v5, Lc/d/b/a/e/a/cn1;->k:Ljava/lang/Runnable;

    invoke-virtual {v4, v5}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    sput-object v3, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    .line 8
    :cond_2
    iget-object v4, v2, Lc/d/b/a/e/a/cn1;->a:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->clear()V

    sget-object v4, Lc/d/b/a/e/a/cn1;->h:Landroid/os/Handler;

    new-instance v5, Lc/d/b/a/e/a/xm1;

    invoke-direct {v5, v2}, Lc/d/b/a/e/a/xm1;-><init>(Lc/d/b/a/e/a/cn1;)V

    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    sget-object v2, Lc/d/b/a/e/a/dm1;->f:Lc/d/b/a/e/a/dm1;

    .line 10
    iget-object v4, v2, Lc/d/b/a/e/a/dm1;->a:Landroid/content/Context;

    if-eqz v4, :cond_3

    iget-object v5, v2, Lc/d/b/a/e/a/dm1;->b:Landroid/content/BroadcastReceiver;

    if-eqz v5, :cond_3

    invoke-virtual {v4, v5}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    iput-object v3, v2, Lc/d/b/a/e/a/dm1;->b:Landroid/content/BroadcastReceiver;

    :cond_3
    iput-boolean v1, v2, Lc/d/b/a/e/a/dm1;->c:Z

    iput-boolean v1, v2, Lc/d/b/a/e/a/dm1;->d:Z

    iput-object v3, v2, Lc/d/b/a/e/a/dm1;->e:Lc/d/b/a/e/a/im1;

    .line 11
    iget-object v0, v0, Lc/d/b/a/e/a/im1;->b:Lc/d/b/a/e/a/zl1;

    .line 12
    iget-object v1, v0, Lc/d/b/a/e/a/zl1;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 13
    :cond_4
    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/pm1;->b()V

    iput-object v3, p0, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    return-void
.end method

.method public final d(Landroid/view/View;Lc/d/b/a/e/a/sl1;Ljava/lang/String;)V
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/ql1;->f:Z

    if-nez v0, :cond_4

    if-eqz p3, :cond_1

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x32

    if-gt v0, v1, :cond_0

    sget-object v0, Lc/d/b/a/e/a/ql1;->h:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "FriendlyObstruction has improperly formatted detailed reason"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/em1;

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/em1;->a:Lc/d/b/a/e/a/jn1;

    .line 2
    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p1, :cond_2

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_4

    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->b:Ljava/util/List;

    new-instance v1, Lc/d/b/a/e/a/em1;

    invoke-direct {v1, p1, p2, p3}, Lc/d/b/a/e/a/em1;-><init>(Landroid/view/View;Lc/d/b/a/e/a/sl1;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    return-void
.end method

.method public final e(Landroid/view/View;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/sl1;->e:Lc/d/b/a/e/a/sl1;

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1}, Lc/d/b/a/e/a/ql1;->d(Landroid/view/View;Lc/d/b/a/e/a/sl1;Ljava/lang/String;)V

    return-void
.end method

.method public final g()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ql1;->c:Lc/d/b/a/e/a/jn1;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    return-object v0
.end method
