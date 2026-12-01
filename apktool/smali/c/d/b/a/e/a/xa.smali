.class public final Lc/d/b/a/e/a/xa;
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
.field public final synthetic a:Lc/d/b/a/e/a/mb;

.field public final synthetic b:Lc/d/b/a/e/a/ha;

.field public final synthetic c:Lc/d/b/a/e/a/nb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/xa;->c:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/xa;->a:Lc/d/b/a/e/a/mb;

    iput-object p3, p0, Lc/d/b/a/e/a/xa;->b:Lc/d/b/a/e/a/ha;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ob;

    iget-object p1, p0, Lc/d/b/a/e/a/xa;->c:Lc/d/b/a/e/a/nb;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object p2, p0, Lc/d/b/a/e/a/xa;->a:Lc/d/b/a/e/a/mb;

    invoke-virtual {p2}, Lc/d/b/a/e/a/kn;->c()I

    move-result p2

    const/4 v0, -0x1

    if-eq p2, v0, :cond_1

    iget-object p2, p0, Lc/d/b/a/e/a/xa;->a:Lc/d/b/a/e/a/mb;

    invoke-virtual {p2}, Lc/d/b/a/e/a/kn;->c()I

    move-result p2

    const/4 v0, 0x1

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lc/d/b/a/e/a/xa;->c:Lc/d/b/a/e/a/nb;

    const/4 v0, 0x0

    .line 3
    iput v0, p2, Lc/d/b/a/e/a/nb;->g:I

    .line 4
    iget-object p2, p0, Lc/d/b/a/e/a/xa;->b:Lc/d/b/a/e/a/ha;

    const-string v0, "/log"

    sget-object v1, Lc/d/b/a/e/a/e8;->h:Lc/d/b/a/e/a/f8;

    invoke-interface {p2, v0, v1}, Lc/d/b/a/e/a/ob;->M0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    const-string v0, "/result"

    sget-object v1, Lc/d/b/a/e/a/e8;->p:Lc/d/b/a/e/a/s8;

    invoke-interface {p2, v0, v1}, Lc/d/b/a/e/a/ob;->M0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object p2, p0, Lc/d/b/a/e/a/xa;->a:Lc/d/b/a/e/a/mb;

    iget-object v0, p0, Lc/d/b/a/e/a/xa;->b:Lc/d/b/a/e/a/ha;

    .line 5
    iget-object p2, p2, Lc/d/b/a/e/a/kn;->a:Lc/d/b/a/e/a/dn;

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    .line 6
    iget-object p2, p0, Lc/d/b/a/e/a/xa;->c:Lc/d/b/a/e/a/nb;

    iget-object v0, p0, Lc/d/b/a/e/a/xa;->a:Lc/d/b/a/e/a/mb;

    .line 7
    iput-object v0, p2, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    const-string p2, "Successfully loaded JS Engine."

    .line 8
    invoke-static {p2}, Lb/v/c;->w0(Ljava/lang/String;)V

    monitor-exit p1

    return-void

    :cond_1
    :goto_0
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
