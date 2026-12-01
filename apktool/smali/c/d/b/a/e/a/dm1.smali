.class public final Lc/d/b/a/e/a/dm1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final f:Lc/d/b/a/e/a/dm1;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/content/BroadcastReceiver;

.field public c:Z

.field public d:Z

.field public e:Lc/d/b/a/e/a/im1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/dm1;

    invoke-direct {v0}, Lc/d/b/a/e/a/dm1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/dm1;->f:Lc/d/b/a/e/a/dm1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lc/d/b/a/e/a/dm1;Z)V
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/dm1;->d:Z

    if-eq v0, p1, :cond_1

    iput-boolean p1, p0, Lc/d/b/a/e/a/dm1;->d:Z

    iget-boolean p1, p0, Lc/d/b/a/e/a/dm1;->c:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/dm1;->b()V

    iget-object p1, p0, Lc/d/b/a/e/a/dm1;->e:Lc/d/b/a/e/a/im1;

    if-eqz p1, :cond_1

    .line 1
    iget-boolean p0, p0, Lc/d/b/a/e/a/dm1;->d:Z

    xor-int/lit8 p0, p0, 0x1

    if-eqz p0, :cond_0

    .line 2
    sget-object p0, Lc/d/b/a/e/a/cn1;->g:Lc/d/b/a/e/a/cn1;

    .line 3
    invoke-virtual {p0}, Lc/d/b/a/e/a/cn1;->b()V

    return-void

    .line 4
    :cond_0
    sget-object p0, Lc/d/b/a/e/a/cn1;->g:Lc/d/b/a/e/a/cn1;

    .line 5
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    sget-object p0, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    if-eqz p0, :cond_1

    sget-object p1, Lc/d/b/a/e/a/cn1;->k:Ljava/lang/Runnable;

    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const/4 p0, 0x0

    sput-object p0, Lc/d/b/a/e/a/cn1;->i:Landroid/os/Handler;

    :cond_1
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 6

    iget-boolean v0, p0, Lc/d/b/a/e/a/dm1;->d:Z

    .line 1
    sget-object v1, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/bm1;->a()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ql1;

    .line 3
    iget-object v2, v2, Lc/d/b/a/e/a/ql1;->d:Lc/d/b/a/e/a/pm1;

    .line 4
    iget-object v3, v2, Lc/d/b/a/e/a/pm1;->a:Lc/d/b/a/e/a/kn1;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_1

    move v3, v5

    goto :goto_1

    :cond_1
    move v3, v4

    :goto_1
    if-eqz v3, :cond_0

    if-eq v5, v0, :cond_2

    const-string v3, "foregrounded"

    goto :goto_2

    :cond_2
    const-string v3, "backgrounded"

    .line 5
    :goto_2
    invoke-virtual {v2}, Lc/d/b/a/e/a/pm1;->c()Landroid/webkit/WebView;

    move-result-object v2

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v3, v5, v4

    const-string v3, "setState"

    invoke-static {v2, v3, v5}, Lc/d/b/a/e/a/hm1;->a(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    return-void
.end method
