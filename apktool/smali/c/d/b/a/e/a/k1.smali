.class public final Lc/d/b/a/e/a/k1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static b:Lc/d/b/a/e/a/k1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "InternalMobileAds.class"
    .end annotation
.end field


# instance fields
.field public a:Lc/d/b/a/a/o;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    new-instance v1, Lc/d/b/a/a/o;

    const/4 v2, -0x1

    const/4 v3, 0x0

    invoke-direct {v1, v2, v2, v3, v0}, Lc/d/b/a/a/o;-><init>(IILjava/lang/String;Ljava/util/List;)V

    .line 3
    iput-object v1, p0, Lc/d/b/a/e/a/k1;->a:Lc/d/b/a/a/o;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-void
.end method

.method public static a()Lc/d/b/a/e/a/k1;
    .locals 2

    const-class v0, Lc/d/b/a/e/a/k1;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/k1;->b:Lc/d/b/a/e/a/k1;

    if-nez v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/k1;

    invoke-direct {v1}, Lc/d/b/a/e/a/k1;-><init>()V

    sput-object v1, Lc/d/b/a/e/a/k1;->b:Lc/d/b/a/e/a/k1;

    :cond_0
    sget-object v1, Lc/d/b/a/e/a/k1;->b:Lc/d/b/a/e/a/k1;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
