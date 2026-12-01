.class public Lc/d/b/a/a/d;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/gs2;

.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/m;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/d;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/a/d;->c:Lc/d/b/a/e/a/m;

    iput-object p3, p0, Lc/d/b/a/a/d;->a:Lc/d/b/a/e/a/gs2;

    return-void
.end method


# virtual methods
.method public a(Lc/d/b/a/a/e;)V
    .locals 3
    .param p1    # Lc/d/b/a/a/e;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .line 1
    iget-object p1, p1, Lc/d/b/a/a/e;->a:Lc/d/b/a/e/a/h1;

    .line 2
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/a/d;->c:Lc/d/b/a/e/a/m;

    iget-object v1, p0, Lc/d/b/a/a/d;->a:Lc/d/b/a/e/a/gs2;

    iget-object v2, p0, Lc/d/b/a/a/d;->b:Landroid/content/Context;

    invoke-virtual {v1, v2, p1}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object p1

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/m;->T(Lc/d/b/a/e/a/ds2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "Failed to load ad."

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
