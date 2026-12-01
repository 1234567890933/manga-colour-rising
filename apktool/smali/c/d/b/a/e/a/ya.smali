.class public final Lc/d/b/a/e/a/ya;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/f8<",
        "Lc/d/b/a/e/a/ob;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ha;

.field public final synthetic b:Lc/d/b/a/a/v/b/m0;

.field public final synthetic c:Lc/d/b/a/e/a/nb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/ha;Lc/d/b/a/a/v/b/m0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ya;->c:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/ya;->a:Lc/d/b/a/e/a/ha;

    iput-object p3, p0, Lc/d/b/a/e/a/ya;->b:Lc/d/b/a/a/v/b/m0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ob;

    iget-object p1, p0, Lc/d/b/a/e/a/ya;->c:Lc/d/b/a/e/a/nb;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    const-string p2, "JS Engine is requesting an update"

    invoke-static {p2}, Lb/v/c;->s1(Ljava/lang/String;)V

    iget-object p2, p0, Lc/d/b/a/e/a/ya;->c:Lc/d/b/a/e/a/nb;

    .line 3
    iget p2, p2, Lc/d/b/a/e/a/nb;->g:I

    if-nez p2, :cond_0

    const-string p2, "Starting reload."

    .line 4
    invoke-static {p2}, Lb/v/c;->s1(Ljava/lang/String;)V

    iget-object p2, p0, Lc/d/b/a/e/a/ya;->c:Lc/d/b/a/e/a/nb;

    const/4 v0, 0x2

    .line 5
    iput v0, p2, Lc/d/b/a/e/a/nb;->g:I

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/nb;->a(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/mb;

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    :goto_0
    iget-object p2, p0, Lc/d/b/a/e/a/ya;->a:Lc/d/b/a/e/a/ha;

    const-string v0, "/requestReload"

    iget-object v1, p0, Lc/d/b/a/e/a/ya;->b:Lc/d/b/a/a/v/b/m0;

    .line 7
    iget-object v1, v1, Lc/d/b/a/a/v/b/m0;->a:Ljava/lang/Object;

    .line 8
    invoke-interface {p2, v0, v1}, Lc/d/b/a/e/a/ob;->x0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
